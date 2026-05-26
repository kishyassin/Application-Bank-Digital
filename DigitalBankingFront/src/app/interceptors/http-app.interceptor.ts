import { HttpInterceptorFn } from '@angular/common/http';
import {inject} from '@angular/core';
import {AuthService} from '../services/auth/auth.service';
import {catchError, throwError} from 'rxjs';



export const httpAppInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const token = authService.accessToken;

 if (!req.url.endsWith("/login")) {
   const authReq = req.clone({
     setHeaders: {Authorization: `Bearer ${token}`}
   })
   return next(authReq).pipe(
     catchError(err => {
       if (err.status == 401) authService.logout();
       return throwError(() => err);
     })
   );
 }else {
   return next(req);
 }


};
