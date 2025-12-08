import { Injectable } from '@angular/core';
import { Person } from '../models/person.interface';

@Injectable({
  providedIn: 'root'
})
export class PersonService {
  private readonly STORAGE_KEY = 'persons';

  constructor() { }

  getAllPersons(): Person[] {
    const data = localStorage.getItem(this.STORAGE_KEY);
    if (data) {
      try {
        return JSON.parse(data);
      } catch (error) {
        console.error('Error parsing persons from localStorage:', error);
        return [];
      }
    }
    return [];
  }

  getPersonById(index: number): Person | null {
    const persons = this.getAllPersons();
    if (index >= 0 && index < persons.length) {
      return persons[index];
    }
    return null;
  }

  addPerson(person: Person): void {
    const persons = this.getAllPersons();
    persons.push(person);
    localStorage.setItem(this.STORAGE_KEY, JSON.stringify(persons));
  }

  deletePerson(index: number): void {
    const persons = this.getAllPersons();
    if (index >= 0 && index < persons.length) {
      persons.splice(index, 1);
      localStorage.setItem(this.STORAGE_KEY, JSON.stringify(persons));
    }
  }
}

