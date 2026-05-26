import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {CustomerService} from '../services/customer.service';
import {CustomerDTO} from '../models/customer.model';

@Component({
  selector: 'app-new-customer',
  imports: [
    ReactiveFormsModule,
  ],
  templateUrl: './new-customer.component.html',
  standalone: true,
  styleUrl: './new-customer.component.css'
})
export class NewCustomerComponent implements OnInit {

  saveCustomerForm!: FormGroup;
  customerResult!: CustomerDTO;

  constructor(private customerService: CustomerService, private fb: FormBuilder) {
  }

  ngOnInit(): void {
    this.saveCustomerForm = this.fb.group({
      name: ['', [
        Validators.required,
        Validators.minLength(3),
        Validators.maxLength(50)
      ]],
      email: ['', [
        Validators.required,
        Validators.email
      ]],
      password: ['', [
        Validators.required,
      ]]
    });
  }

  handleSaveCustomer() {
    const customer: CustomerDTO = this.saveCustomerForm.value;
    this.customerService.addCustomer(customer).subscribe({
      next: data => {
        this.customerResult = data;
        this.saveCustomerForm.reset();
      }
    });
  }
}
