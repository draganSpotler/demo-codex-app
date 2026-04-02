export type Role = 'ADMIN' | 'DOCTOR' | 'NURSE' | 'RECEPTIONIST';

export interface AuthResponse { token: string; username: string; role: Role; displayName: string; }
export interface Patient { id: number; firstName: string; lastName: string; mrn: string; gender?: string; }
export interface Appointment { id: number; patientId: number; startTime: string; status: string; reason?: string; }
