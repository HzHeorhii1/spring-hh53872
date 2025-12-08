import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { PersonService } from '../../services/person.service';
import { Person } from '../../models/person.interface';

@Component({
  selector: 'app-add-person',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './add-person.component.html',
  styleUrl: './add-person.component.css'
})
export class AddPersonComponent {
  person: Person = {
    address: {}
  };

  constructor(
    private personService: PersonService,
    private router: Router
  ) { }

  save(): void {
    this.personService.addPerson(this.person);
    this.router.navigate(['/']);
  }
}

