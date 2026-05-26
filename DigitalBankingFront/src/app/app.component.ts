import {Component, OnInit} from '@angular/core';
import {Router, RouterOutlet} from '@angular/router';
import {NavbarComponent} from './navbar/navbar.component';
import {AuthService} from './services/auth/auth.service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit{
  title = 'digital-banking-front';

  constructor(private authService: AuthService, private router: Router) {
  }

  ngOnInit(): void {
    let accessToken: string | null = window.localStorage.getItem("accessToken")
    if (accessToken != null) {
      this.authService.loadProfile(accessToken);
      this.router.navigateByUrl("/admin/customers");
    }
  }
}
