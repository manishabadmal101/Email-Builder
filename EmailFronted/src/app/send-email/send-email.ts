import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Component, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { EmailEditorComponent, EmailEditorModule } from 'angular-email-editor';

@Component({
  selector: 'app-send-email',
  imports: [ 
    EmailEditorModule,
    ReactiveFormsModule ,
    CommonModule,
    HttpClientModule  ],
  templateUrl: './send-email.html',
  styleUrl: './send-email.css',
})
export class SendEmail {
   inputOptions = [
  { value: 'firstName', label: 'firstName' },
  { value: 'lastName', label: 'lastName' },
  { value: 'emailId', label: 'emailId' },
  { value: 'customerId', label: 'customerId' },
  { value: 'phoneNumber', label: 'phoneNumber' }
];
variableValues: Record<string, string> = {};
student: any;
  userForm!: FormGroup;   // ✅ NOT undefined


  ngOnInit(): void {

    this.student = history.state.student;

  if (this.student) {
    this.variableValues = {
      firstName: this.student.firstName,
      lastName: this.student.lastName,
      email: this.student.emailId,
      phone: this.student.phoneNumber
    };
  }
   this.userForm = this.fb.group({
  templateName: [''],
  Subject: [''],
  assignTo: [''],

  name: [''],
  email: [''],
  mobile: [''],
  address: [''],
  city: [''],
  country: ['']
});

  }
  constructor(private http: HttpClient,private fb: FormBuilder, private router: Router) {} // ✅ Inject HttpClient

  @ViewChild(EmailEditorComponent)
  emailEditor!: EmailEditorComponent;

  isEditorReady = false;
  selectedVariable: string = '';

  onEditorReady() {
    this.isEditorReady = true;
    console.log('editorReady');
  }
  
  exportHtml() {
  if (!this.isEditorReady) return;

  this.emailEditor.editor.exportHtml((data: any) => {
    let html = data.html;

    // 🔥 Replace {{variables}} with real student data
    Object.keys(this.variableValues).forEach(key => {
      const value = this.variableValues[key] ?? '';
      const regex = new RegExp(`{{\\s*${key}\\s*}}`, 'g');
      html = html.replace(regex, value);
    });

    const formValues = this.userForm.value;

    const payload = {
      name: 'My Template',
      html: html, // ✅ processed HTML
      design: JSON.stringify(data.design),
      templateName: formValues.templateName,
      subject: formValues.Subject,
      assignTo: formValues.assignTo,
    };

    this.http.post('http://localhost:8080/api/email/save', payload)
      .subscribe({
        next: () => alert('Template saved successfully'),
        
        error: err => console.error(err)
      });
  });
}

clearFormAndEditor() {
    // Reset the form
    if (this.userForm) this.userForm.reset();

    // Clear the email editor safely
    if (this.emailEditor && this.isEditorReady) {
      const emptyDesign: any = {
        id: undefined,
        body: [
          {
            id: 'body',
            rows: [],
            cells: [],
            values: {}
          }
        ],
        schemaVersion: '1.0',
        version: '6.0.0',
        counters: {}
      };
      this.emailEditor.editor.loadDesign(emptyDesign);
    }

    // Reset variable selection
    this.selectedVariable = '';
    this.copied = false;
  }

 goToList() {
      this.clearFormAndEditor(); // ✅ Clear before navigating
  this.router.navigateByUrl('/');
}
copied = false;

onVariableChange(event: Event) {
  const select = event.target as HTMLSelectElement;
  this.selectedVariable = select.value;
}

copyPlaceholder() {
  if (!this.selectedVariable) return;

  const text = `{{${this.selectedVariable}}}`;

  navigator.clipboard.writeText(text).then(() => {
    this.copied = true;
    setTimeout(() => this.copied = false, 1200);
  });
}

}
