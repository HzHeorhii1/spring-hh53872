import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, MatToolbarModule],
  template: `
    <div class="container">
      <mat-toolbar color="primary">
        <h1>Zarządzanie Danymi Osobowymi</h1>
      </mat-toolbar>
      <main>
        <router-outlet></router-outlet>
      </main>
    </div>
  `,
  styles: [`
    mat-toolbar {
      margin-bottom: 20px;
      border-radius: 8px;
      box-shadow: 0 2px 4px rgba(0,0,0,0.1);
      padding: 20px;
    }

    mat-toolbar h1 {
      margin: 0;
      font-size: 26px;
      font-weight: 500;
      letter-spacing: 0.5px;
    }

    main {
      min-height: 400px;
    }
  `]
})
export class AppComponent {
  title = 'Person Management App';
}

