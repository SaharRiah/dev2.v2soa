import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddLunetteComponent } from './add-lunette.component';

describe('AddLunetteComponent', () => {
  let component: AddLunetteComponent;
  let fixture: ComponentFixture<AddLunetteComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddLunetteComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddLunetteComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
