import { IProfil, NewProfil } from './profil.model';

export const sampleWithRequiredData: IProfil = {
  id: 21388,
};

export const sampleWithPartialData: IProfil = {
  id: 4798,
};

export const sampleWithFullData: IProfil = {
  id: 31533,
  nomProfil: 'psitt',
};

export const sampleWithNewData: NewProfil = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
