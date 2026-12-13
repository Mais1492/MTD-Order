import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly TOKEN_KEY = 'auth_token';

  constructor() {
    // Do not keep a previously persisted token after upgrading to session storage.
    localStorage.removeItem(this.TOKEN_KEY);
  }

  saveToken(token: string): void {
    this.removeToken();
    if (!this.isTokenExpired(token)) {
      sessionStorage.setItem(this.TOKEN_KEY, token);
    }
  }

  getToken(): string | null {
    const token = sessionStorage.getItem(this.TOKEN_KEY);
    if (!token || this.isTokenExpired(token)) {
      this.removeToken();
      return null;
    }
    return token;
  }

  removeToken(): void {
    sessionStorage.removeItem(this.TOKEN_KEY);
    localStorage.removeItem(this.TOKEN_KEY);
  }

  isAuthenticated(): boolean {
    return !!this.getToken();
  }

  private isTokenExpired(token: string): boolean {
    try {
      const payload = token.split('.')[1];
      if (!payload) {
        return true;
      }

      const base64 = payload.replace(/-/g, '+').replace(/_/g, '/');
      const paddedBase64 = base64.padEnd(base64.length + (4 - base64.length % 4) % 4, '=');
      const claims = JSON.parse(atob(paddedBase64));
      return typeof claims.exp !== 'number' || claims.exp * 1000 <= Date.now();
    } catch {
      return true;
    }
  }
}
