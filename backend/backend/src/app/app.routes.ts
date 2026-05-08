import { Routes } from '@angular/router';

import { Landing } from './landing/landing';

import { RegisterComponent } from './auth/register/register';
import { LoginComponent as Login } from './auth/login/login';

import { Layout } from './layout/layout';
import { Dashboard } from './dashboard/dashboard';
import { ResourcesComponent } from './resources/resources';
import { AllocationsComponent } from './allocations/allocations';
import { Users } from './users/users';
import { Activity } from './activity/activity';
import { Requests } from './requests/requests';
import { MyResources } from './my-resources/my-resources';
import { Reports } from './reports/reports';
import { Settings } from './pages/settings/settings';

import { EmployeeLayoutComponent } from './employee/employee-layout/employee-layout';
import { EmployeeDashboardComponent } from './employee/employee-dashboard/employee-dashboard';
import { EmployeeRequests } from './employee/employee-requests/employee-requests';
import { EmployeeResourcesComponent } from './employee/employee-resources/employee-resources';


import { AuthGuard } from './core/auth.guard';
import { ProfileComponent } from './employee/profile/employee-profile';

export const routes: Routes = [

  { path: '', component: Landing },

  { path: 'login', component: Login },
  { path: 'register', component: RegisterComponent },

  /* ADMIN ROUTES */

  {
    path: 'admin',
    component: Layout,
    canActivate: [AuthGuard],
    children: [

      { path: 'dashboard', component: Dashboard },
      { path: 'resources', component: ResourcesComponent },
      { path: 'allocations', component: AllocationsComponent },
      { path: 'requests', component: Requests },
      { path: 'my-resources', component: MyResources },
      { path: 'reports', component: Reports },
      { path: 'settings', component: Settings },
      { path: 'activity', component: Activity },
      { path: 'users', component: Users }

    ]
  },

  /* EMPLOYEE ROUTES */

  {
    path: 'employee',
    component: EmployeeLayoutComponent,
    canActivate: [AuthGuard],
    children: [

      { path: 'dashboard', component: EmployeeDashboardComponent },
      { path: 'requests', component: EmployeeRequests },
      { path: 'my-resources', component: EmployeeResourcesComponent },
      { path: 'profile', component: ProfileComponent }
      

    ]
  }

];