import { Routes } from '@angular/router';
import { StudentList } from './student-list/student-list';
import { SaveStudent } from './save-student/save-student';
import { SendEmail } from './send-email/send-email';

export const routes: Routes = [
  { path: '', component: StudentList ,  runGuardsAndResolvers: 'always'},
  { path: 'add-student', component: SaveStudent },
  { path: 'email-builder', component: SendEmail }
];

