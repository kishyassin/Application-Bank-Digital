import {Component, OnInit} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {CustomerDTO} from '../models/customer.model';
import {CustomerService} from '../services/customer.service';
import {catchError, map, Observable, of, throwError} from 'rxjs';
import {AsyncPipe, NgIf} from '@angular/common';
import {FormBuilder, FormGroup, ReactiveFormsModule} from '@angular/forms';
import {Router, RouterLink} from '@angular/router';
import {routes} from '../app.routes';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [
    AsyncPipe,
    NgIf,
    ReactiveFormsModule,
  ],
  templateUrl: './customers.component.html',
  styleUrl: './customers.component.css'
})
export class CustomersComponent implements OnInit {

  customers : Observable<Array<CustomerDTO>> | undefined ;
  error : String | undefined;
  searchFormGroup!: FormGroup;


  constructor(private customerService: CustomerService, private fb: FormBuilder, private router: Router) {
  }


  ngOnInit(): void {

    this.searchFormGroup=this.fb.group({
      keyword: ['']
    })

   this.handleSearchCustomers();
  }

  handleSearchCustomers() {
    const kw = this.searchFormGroup.value.keyword;
    this.customers = this.customerService.getCustomers(kw).pipe(
      catchError(err => {
        this.error = err.message;
        return throwError(() => err);
      })
    );
  }

  handleDeleteCustomer(id: string) {
    let conf = confirm("Êtes-vous sûr de vouloir supprimer ce client ?");
    if (!conf) return;

    this.customerService.deleteCustomer(id).subscribe({
      next: () => {
        // On met à jour l'Observable customers localement
        this.customers = this.customers?.pipe(
          map(data => data.filter(c => c.id !== id))
        );
      },
      error: err => {
        this.error = err.message;
      }
    });
  }

  handleCustomerAccounts(c: CustomerDTO) {
    this.router.navigateByUrl("/admin/customer-accounts/"+c.id);
  }
}
