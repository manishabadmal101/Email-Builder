import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-save-student',
  standalone: true, // ✅ REQUIRED
  imports: [
    CommonModule,
    ReactiveFormsModule,
    HttpClientModule // ✅ REQUIRED
  ],
  templateUrl: './save-student.html',
  styleUrl: './save-student.css',
})
export class SaveStudent {
  
  studentForm!: FormGroup;

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.studentForm = this.fb.group({
      firstName: [''],
      lastName: [''],
      emailId: [''],
      phoneNumber: [''],
      customerId: ['']
    });
  }

  saveStudent() {
    if (this.studentForm.invalid) return;

    this.http.post(
      'http://localhost:8080/api/student/save',
      this.studentForm.value
    ).subscribe({
      next: () => {
        alert('Student saved successfully');
        // Clear the form
        this.studentForm.reset();

        // Optionally navigate to list
        this.router.navigateByUrl('/');
      },
      error: err => {
        console.error(err);
        alert('Failed to save student');
      }
    });
  }

  goToList() {
  this.router.navigateByUrl('/');
}


}
