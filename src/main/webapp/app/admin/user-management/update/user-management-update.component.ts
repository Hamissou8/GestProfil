import { Component, OnInit, inject, signal } from '@angular/core';
import { FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { LANGUAGES } from 'app/config/language.constants';
import { IUser } from '../user-management.model';
import { UserManagementService } from '../service/user-management.service';
import { ProfilService } from '../../../entities/profil/service/profil.service';

const userTemplate = {} as IUser;

const newUser: IUser = {
  langKey: 'fr',
  activated: true,
} as IUser;

@Component({
  selector: 'jhi-user-mgmt-update',
  standalone: true,
  templateUrl: './user-management-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export default class UserManagementUpdateComponent implements OnInit {
  languages = LANGUAGES;
  authorities = signal<string[]>([]);
  profils = signal<string[]>([]); // Utiliser un signal pour les profils
  isSaving = signal(false);
  editForm = new FormGroup({
    id: new FormControl(userTemplate.id),
    login: new FormControl(userTemplate.login, {
      nonNullable: true,
      validators: [
        Validators.required,
        Validators.minLength(1),
        Validators.maxLength(50),
        Validators.pattern('^[a-zA-Z0-9!$&*+=?^_`{|}~.-]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*$|^[_.@A-Za-z0-9-]+$'),
      ],
    }),
    firstName: new FormControl(userTemplate.firstName, { validators: [Validators.maxLength(50)] }),
    lastName: new FormControl(userTemplate.lastName, { validators: [Validators.maxLength(50)] }),
    email: new FormControl(userTemplate.email, {
      nonNullable: true,
      validators: [Validators.minLength(5), Validators.maxLength(254), Validators.email],
    }),
    activated: new FormControl(userTemplate.activated, { nonNullable: true }),
    langKey: new FormControl(userTemplate.langKey, { nonNullable: true }),
    authorities: new FormControl(userTemplate.authorities, { nonNullable: true }),
    profil: new FormControl(userTemplate.profil!),
  });

  private readonly userService = inject(UserManagementService);
  private readonly route = inject(ActivatedRoute);
  private readonly profilService = inject(ProfilService);

  ngOnInit(): void {
    this.route.data.subscribe(({ user }) => {
      if (user) {
        const userData = {user,
          profil: user.profil ?? null
        };
        this.editForm.reset(user);
      } else {
        this.editForm.reset(newUser);
      }
    });

    this.userService.authorities().subscribe(authorities => this.authorities.set(authorities));

    this.ChargerProfils();
  }

  private ChargerProfils(): void {
    this.profilService.getAllNomsProfils().subscribe({
      next: (profils) => {
        const stringProfils = profils.map(p => String(p));
        this.profils.set(stringProfils);
        console.log('Profils chargés:', profils);
      },
      error: (err) => {
        console.error('Erreur lors du chargement des profils:', err);
        this.profils.set(['chef_agence', 'analyste', 'support', 'utilisateur_standard']);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving.set(true);
    const user = this.editForm.getRawValue();

    console.log('Utilisateur à sauvegarder:', user);

    if (user.id !== null) {
      this.userService.update(user).subscribe({
        next: () => this.onSaveSuccess(),
        error: () => this.onSaveError(),
      });
    } else {
      this.userService.create(user).subscribe({
        next: () => this.onSaveSuccess(),
        error: (error) => {
          console.error('Erreur lors de la création:', error);
          this.onSaveError();
        },
      });
    }
  }

  private onSaveSuccess(): void {
    this.isSaving.set(false);
    this.previousState();
  }

  private onSaveError(): void {
    this.isSaving.set(false);
  }
}
