import {Component, OnInit} from '@angular/core';
import {Router, RouterLink} from '@angular/router';
import {AuthService} from '../services/auth/auth.service';

@Component({
  selector: 'app-navbar',
  imports: [
    RouterLink
  ],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent implements OnInit{

  userName: string | undefined;

 constructor(protected authService: AuthService, private router: Router) {
 }

  ngOnInit(): void {
   this.userName = this.authService.username;
  }


  handleLogout() {
    this.authService.logout();
  }
}
