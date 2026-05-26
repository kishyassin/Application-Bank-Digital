import { Injectable } from '@angular/core';
import {HttpClient, HttpParams} from '@angular/common/http';
import {Observable} from 'rxjs';
import {CustomerDTO} from '../models/customer.model';

@Injectable({
  providedIn: 'root'
})
export class CustomerService {
  private host: string = "http://localhost:8085/";
  constructor(private http: HttpClient) { }


  public getCustomers(keyword: string = "") : Observable<Array<CustomerDTO>> {
    let params = new HttpParams().set("keyword", keyword);
    return this.http.get<Array<CustomerDTO>>(this.host+"api/customer", {params});
  }

  public addCustomer(customer: CustomerDTO) : Observable<CustomerDTO> {
    return this.http.post<CustomerDTO>(this.host+"api/users/register/customer",customer);
  }

  deleteCustomer(id: string) {
    return this.http.delete(this.host+"api/customer/"+id);
  }
}
