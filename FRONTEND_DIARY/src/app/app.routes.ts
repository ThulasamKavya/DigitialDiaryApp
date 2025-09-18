import { Routes } from '@angular/router';

// Admin Components
import { Login } from './component/admin/login/login';
import { Usermanagement } from './component/admin/usermanagement/usermanagement';
import { Dashboard } from './component/admin/dashboard/dashboard';
import { Diarymanagement } from './component/admin/diarymanagement/diarymanagement';

// User Components

import { Landingpage } from './component/user/landingpage/landingpage';
import { Diaryentries } from './component/user/diaryentries/diaryentries';
import { Addentry } from './component/user/addentry/addentry';
import { Profile } from './component/user/profile/profile';
import { Register } from './component/user/register/register';
import { Notification } from './component/user/notification/notification';


export const routes: Routes = [
  // Default redirect
  { path: '', redirectTo: 'user/login', pathMatch: 'full' },

  // Admin Routes
  { path: 'admin/dashboard', component: Dashboard },
  { path: 'admin/login', component: Login },
  { path: 'admin/usermanagement', component: Usermanagement },
  { path: 'admin/diarymanagement', component: Diarymanagement },


  // User Routes
  { path: 'user/login', component: Login },   // Added login route
  { path: 'user/landingpage', component: Landingpage },
  { path: 'user/diaryentries', component: Diaryentries },
  { path: 'user/addentry', component: Addentry },
  { path: 'user/profile', component: Profile },
  { path: 'user/register', component:Register},
  { path: 'user/notification',component:Notification},
  

  // Fallback
  { path: '**', redirectTo: 'user/login' } 
];
