import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { PersonService } from '../../services/person.service';
import { Person } from '../../models/person.interface';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatDialogModule, MatDialog } from '@angular/material/dialog';
import { MatSnackBarModule } from '@angular/material/snack-bar';

@Component({
  selector: 'app-list',
  standalone: true,
  imports: [
    CommonModule, 
    RouterModule,
    MatCardModule,
    MatButtonModule,
    MatProgressSpinnerModule,
    MatDialogModule,
    MatSnackBarModule
  ],
  templateUrl: './list.component.html',
  styleUrl: './list.component.css'
})
export class ListComponent implements OnInit {
  persons: Person[] = [];
  loading = false;
  error: string | null = null;

  constructor(
    private personService: PersonService,
    private dialog: MatDialog
  ) { }

  ngOnInit(): void {
    this.loadPersons();
  }

  loadPersons(): void {
    this.loading = true;
    this.error = null;
    this.personService.getAllPersons().subscribe({
      next: (data) => {
        this.persons = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = err.message || 'Wystąpił błąd podczas ładowania danych';
        this.loading = false;
        console.error('Error loading persons:', err);
      }
    });
  }

  delete(person: Person): void {
    if (!person.id) {
      console.error('Person ID is missing');
      return;
    }

    if (confirm('Czy na pewno chcesz usunąć tę osobę?')) {
      this.loading = true;
      this.error = null;
      this.personService.deletePerson(person.id).subscribe({
        next: () => {
      this.loadPersons();
        },
        error: (err) => {
          this.error = err.message || 'Wystąpił błąd podczas usuwania osoby';
          this.loading = false;
          console.error('Error deleting person:', err);
        }
      });
    }
  }
}

