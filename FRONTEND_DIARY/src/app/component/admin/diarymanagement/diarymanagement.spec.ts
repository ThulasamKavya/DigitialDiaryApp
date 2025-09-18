import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Diarymanagement } from './diarymanagement';

describe('Diarymanagement', () => {
  let component: Diarymanagement;
  let fixture: ComponentFixture<Diarymanagement>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Diarymanagement]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Diarymanagement);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
