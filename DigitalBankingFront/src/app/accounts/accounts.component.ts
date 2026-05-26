import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';

import {Observable} from 'rxjs';
import {AccountHistoryModel} from '../models/account.model';
import {AsyncPipe, DatePipe, DecimalPipe, NgIf, NgSwitch} from '@angular/common';
import {AccountService} from '../services/accounts/account.service';

@Component({
  selector: 'app-accounts',
  imports: [
    ReactiveFormsModule,
    AsyncPipe,
    NgIf,
    DecimalPipe,
    DatePipe,

  ],
  templateUrl: './accounts.component.html',
  styleUrl: './accounts.component.css'
})
export class AccountsComponent implements OnInit{

  serachFromGroup!: FormGroup
  accountHistory!: Observable<AccountHistoryModel>;
  operationFormGroup!: FormGroup;

  constructor(private fb: FormBuilder, private accountService: AccountService) {
  }

  ngOnInit(): void {
    this.serachFromGroup= this.fb.group({
      accountID: ['', [
        Validators.required
      ]]
    });

    this.operationFormGroup = this.fb.group({
      operationType: ['CREDIT', Validators.required], // Valeur par défaut
      destinationAccountID: [''],
      amount: [0, [Validators.required, Validators.min(1)]],
      description: ['']
    })

  }

  handleSearchAccount(page: number = 0, size: number = 5) {
    let accountID :string = this.serachFromGroup.value.accountID;
    this.accountHistory = this.accountService.getAccounts(accountID, page, size);
  }

  doOperation() {
    const { operationType, destinationAccountID, amount, description } = this.operationFormGroup.value;
    let accountID :string = this.serachFromGroup.value.accountID;
    if (operationType === 'CREDIT')   {
      this.accountService.credit(accountID, amount, description).subscribe({
        next: value => {
          this.handleSearchAccount();
          this.operationFormGroup.reset();
        },
        error: err => {
         console.log("error");
        }
      })
    }
    if (operationType === 'DEBIT')   {
      console.log("teste");
      console.log(accountID);
      this.accountService.debit(accountID, amount, description).subscribe({
        next: value => {
          this.handleSearchAccount();
          this.operationFormGroup.reset();
        },
        error: err => {
          console.log(err);
        }
      })
    }
    if (operationType === 'TRANSFER') {
      this.accountService.transfer(accountID, destinationAccountID, amount).subscribe({
        next: value => {
          this.handleSearchAccount();
          this.operationFormGroup.reset();
        },
        error: err => {
          console.log(err);
        }
      })
    }
  }
}
