import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ChangeDetectorRef, Component } from '@angular/core';
import { NavigationEnd, Router } from '@angular/router';
import { filter } from 'rxjs/operators';


@Component({
  selector: 'app-student-list',
  imports: [CommonModule],
  templateUrl: './student-list.html',
  styleUrl: './student-list.css',
})
export class StudentList {
  students: any[] = [];

  constructor(private http: HttpClient, private router: Router,  private cd: ChangeDetectorRef) {}

  ngOnInit() {
    this.loadStudents();

    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe(() => {
        this.loadStudents();
      });
  }
  loadStudents() {
    this.http.get<any[]>('http://localhost:8080/api/student/getAll')
      .subscribe(res => {
        this.students = res;
        this.cd.detectChanges(); // ensure template updates
      });
  }


  openAddStudent() {
    this.router.navigate(['/add-student']);
  }

  sendMail(student: any) {
  this.router.navigate(['/email-builder'], {
    state: { student }
  });
}

}
