import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { About } from './pages/about/about';
import { Courses } from './pages/courses/courses';
import { Contact } from './pages/contact/contact';

export const routes: Routes = [
  { path: '', component: Home, data: { animation: 'home' } },
  { path: 'about', component: About, data: { animation: 'about' } },
  { path: 'courses', component: Courses, data: { animation: 'courses' } },
  { path: 'contact', component: Contact, data: { animation: 'contact' } },
  { path: '**', redirectTo: '' }
];
