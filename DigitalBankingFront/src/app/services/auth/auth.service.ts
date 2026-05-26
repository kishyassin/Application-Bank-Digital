import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { AuthModel, TokenModel } from '../../models/customer.model';
import { Observable } from 'rxjs';
import { jwtDecode } from 'jwt-decode';
import { Router } from '@angular/router';
import { isPlatformBrowser } from '@angular/common'; // <-- Important

interface CustomJwtPayload {
  sub: string;
  scope: string;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  host: string = "http://localhost:8085/api/users/";

  isAuthenticated: boolean = false;
  username!: string | undefined;
  role!: string | undefined;
  accessToken: string | undefined;

  // 1. Injecter le PLATFORM_ID dans le constructeur
  constructor(
    private http: HttpClient,
    private router: Router,
    @Inject(PLATFORM_ID) private platformId: Object
  ) { }

  login(userDetails: AuthModel): Observable<TokenModel> {
    return this.http.post<TokenModel>(this.host + "login", userDetails);
  }

  loadProfile(accessToken: string) {
    this.accessToken = accessToken;
    this.isAuthenticated = true;
    let jwt = jwtDecode<CustomJwtPayload>(accessToken);
    this.username = jwt.sub;
    this.role = jwt.scope;
    this.router.navigateByUrl("/admin/customers");

    // 2. Vérifier si on est sur le navigateur avant d'écrire dans le localStorage
    if (isPlatformBrowser(this.platformId)) {
      window.localStorage.setItem("accessToken", accessToken);
    }
  }

  logout() {
    this.isAuthenticated = false;
    this.role = undefined;
    this.username = undefined;
    this.accessToken = undefined;

    // 3. Vérifier ici aussi avant de vider le localStorage
    if (isPlatformBrowser(this.platformId)) {
      window.localStorage.clear();
    }

    this.router.navigateByUrl("/login");
  }
}
