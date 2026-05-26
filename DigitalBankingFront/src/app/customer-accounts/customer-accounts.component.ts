import {Component, OnInit} from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import {Observable} from 'rxjs';
import {CustomerAccountModel} from '../models/account.model';
import {AsyncPipe} from '@angular/common';
import {AccountService} from '../services/accounts/account.service';

@Component({
  selector: 'app-customer-accounts',
  imports: [
    AsyncPipe
  ],
  templateUrl: './customer-accounts.component.html',
  styleUrl: './customer-accounts.component.css'
})
export class CustomerAccountsComponent implements OnInit {

  customerId! : string;
  customerAccounts : Observable<Array<CustomerAccountModel>> | undefined;

  constructor(private route: ActivatedRoute, private accountService: AccountService ) {
  }

  ngOnInit(): void {
    this.customerId = this.route.snapshot.params['id'];
    console.log("test");
    this.customerAccounts = this.accountService.getCustomerAccounts(this.customerId);
  }






}
