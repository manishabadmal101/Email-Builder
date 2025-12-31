import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SaveStudent } from './save-student';

describe('SaveStudent', () => {
  let component: SaveStudent;
  let fixture: ComponentFixture<SaveStudent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SaveStudent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SaveStudent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
