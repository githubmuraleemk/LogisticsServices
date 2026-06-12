export interface UserSession {
  userId: number;
  username: string;
  role: string;
  branchId: number;
  regionalId: number;
  permissions: string[];
  issuedAt: number;
  expiresAt: number;
}
