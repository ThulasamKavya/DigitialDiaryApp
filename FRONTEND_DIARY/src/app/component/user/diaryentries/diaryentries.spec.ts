import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Diaryentries } from './diaryentries';

describe('Diaryentries', () => {
  let component: Diaryentries;
  let fixture: ComponentFixture<Diaryentries>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Diaryentries]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Diaryentries);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
