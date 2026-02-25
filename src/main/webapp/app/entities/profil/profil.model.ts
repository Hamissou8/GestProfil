export interface IProfil {
  id: number;
  nomProfil?: string | null;
  authorities?: [];
}

export type NewProfil = Omit<IProfil, 'id'> & { id: null };
