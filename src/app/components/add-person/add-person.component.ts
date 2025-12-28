import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { PersonService } from '../../services/person.service';
import { Person } from '../../models/person.interface';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatCardModule } from '@angular/material/card';
import { MatSnackBarModule } from '@angular/material/snack-bar';

@Component({
  selector: 'app-add-person',
  standalone: true,
  imports: [
    CommonModule, 
    FormsModule, 
    RouterModule,
    MatInputModule,
    MatButtonModule,
    MatFormFieldModule,
    MatCardModule,
    MatSnackBarModule
  ],
  templateUrl: './add-person.component.html',
  styleUrl: './add-person.component.css'
})
export class AddPersonComponent {
  person: Person = {
    address: {}
  };
  loading = false;
  error: string | null = null;

  constructor(
    private personService: PersonService,
    private router: Router
  ) { }

  save(): void {
    this.loading = true;
    this.error = null;
    this.personService.addPerson(this.person).subscribe({
      next: () => {
    this.router.navigate(['/']);
      },
      error: (err) => {
        this.error = err.message || 'Wystąpił błąd podczas zapisywania osoby';
        this.loading = false;
        console.error('Error adding person:', err);
      }
    });
  }
}

