import { Routes } from '@angular/router';
import {CustomersComponent} from './customers/customers.component';
import {AccountsComponent} from './accounts/accounts.component';
import {NewCustomerComponent} from './new-customer/new-customer.component';
import {CustomerAccountsComponent} from './customer-accounts/customer-accounts.component';
import {LoginComponent} from './login/login.component';
import {AdminTemplateComponent} from './admin-template/admin-template.component';
import {authenticationGuard} from './guards/authentication.guard';
import {authorizationGuard} from './guards/authorization.guard';
import {UnauthorizedComponent} from './unauthorized/unauthorized.component';

export const routes: Routes = [
  {path: "admin", component: AdminTemplateComponent, canActivate: [authenticationGuard] ,children: [
      {path: "customers", component: CustomersComponent},
      {path: "accounts", component: AccountsComponent},
      {path: 'customer-accounts/:id', component: CustomerAccountsComponent},
      {path: "newCustomer", component: NewCustomerComponent, canActivate: [authorizationGuard]}
    ]},
  // Route par défaut : redirection vers 'customers'
  {path: "login", component: LoginComponent},
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  {path: "unauthorized", component: UnauthorizedComponent}

];
