import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {AuthService} from '../services/auth/auth.service';
import {AuthModel} from '../models/customer.model';

@Component({
  selector: 'app-login',
  imports: [
    ReactiveFormsModule
  ],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent implements OnInit{

  loginFormGroup !: FormGroup;

  constructor(private fb: FormBuilder, private authService: AuthService) {
  }

  ngOnInit(): void {
    this.loginFormGroup = this.fb.group({
      name: ['', Validators.required],
      password: ['', Validators.required]
    })
  }

  login() {
     const userDetails : AuthModel = this.loginFormGroup.value
     this.authService.login(userDetails).subscribe({
       next: value => {
         this.authService.loadProfile(value.accessToken);
       }
     });
  }
}
