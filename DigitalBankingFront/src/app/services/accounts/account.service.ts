import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from '@angular/common/http';
import {Observable} from 'rxjs';
import {AccountHistoryModel, CustomerAccountModel} from '../../models/account.model';

@Injectable({
  providedIn: 'root'
})
export class AccountService {


  host: string = "http://localhost:8085/api/operation"
  constructor(private http: HttpClient) { }

  getAccounts(accountId: string,page: number, size: number):Observable<AccountHistoryModel> {
    let params = new HttpParams().set("page", page).set("size", size);
    return this.http.get<AccountHistoryModel>( `${this.host}/bankAccount/${accountId}/operationsHistory`, {params});
  }

  credit(accountID: string, amount: number, description: string) {
    const body = {
      accountId: accountID,
      amount: amount,
      description: description
    };
    return this.http.post(this.host+"/credit", body);

  }

  debit(accountID: string, amount: number, description: string) {
    const body = {
      accountId: accountID,
      amount: amount,
      description: description
    }
    return this.http.post(this.host+"/debit", body);
  }

  transfer(accountID: string, destinationAccountID: string, amount: number) {
    const body = {
      accountIdSource: accountID,
      accountIdDestination: destinationAccountID,
      amount: amount,
    }
    return this.http.post(this.host+"/transfer", body);
  }

  getCustomerAccounts(id: string) : Observable<Array<CustomerAccountModel>> {
    return this.http.get<Array<CustomerAccountModel>>("http://localhost:8085/api/account/customer/"+id);
  }
}
