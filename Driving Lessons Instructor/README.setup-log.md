# Driving Lessons Instructor - Full Step-by-Step Guide

This document contains all tutorial steps for building your Angular web app with Bootstrap and SCSS, plus your current progress.

## Current Status (June 17, 2026)
1. Angular project already created in this folder.
2. SCSS is enabled (`src/styles.scss` and `src/app/app.scss` exist).
3. Routing is enabled (`src/app/app.routes.ts` exists).
4. Dependencies are installed (`node_modules` exists).

## Step 1: Environment Setup

### Goal
Install prerequisites for Angular development.

### Commands
```powershell
node -v
npm -v
npm install -g @angular/cli@latest
ng version
```

### What each command does
1. `node -v`: shows the installed Node.js version.
2. `npm -v`: shows the npm version.
3. `npm install -g @angular/cli@latest`: installs Angular CLI globally.
4. `ng version`: verifies Angular CLI installation.

## Step 2: Create Angular App with SCSS and Routing

### Goal
Create the project scaffold with the right defaults.

### Commands
```powershell
ng new driving-lessons-instructor --directory . --style=scss --routing --skip-git --defaults
ng serve --open
```

### What each command does
1. `ng new ... --style=scss --routing`: creates Angular app in current folder, SCSS styling, router enabled.
2. `ng serve --open`: starts dev server and opens the app in a browser.

## Step 3: Install and Integrate Bootstrap

### Goal
Add Bootstrap package and wire it into global styles.

### Commands
```powershell
npm install bootstrap @popperjs/core
```

### Update `src/styles.scss`
```scss
@use "bootstrap/scss/bootstrap";

html,
body {
  height: 100%;
}

body {
  margin: 0;
}
```

### What this does
1. Installs Bootstrap and Popper (required for dropdowns/tooltips).
2. Imports Bootstrap SCSS globally so all components can use Bootstrap utility and layout classes.

## Step 4: Understand Angular Project Structure

### Key folders/files
1. `src/main.ts`: Angular app bootstrap entry point.
2. `src/app/app.ts`: root standalone component class.
3. `src/app/app.html`: root component template.
4. `src/app/app.scss`: root component-local styles.
5. `src/styles.scss`: global SCSS styles.
6. `src/app/app.routes.ts`: route definitions.
7. `angular.json`: build configuration.

### Why it matters
Knowing what is global (`styles.scss`) vs component-local (`*.scss`) is core to maintainable Angular architecture.

## Step 5: Create App Layout Components

### Goal
Split UI into reusable parts.

### Commands
```powershell
ng generate component shared/topbar
ng generate component shared/navbar
ng generate component shared/footer
ng generate component pages/home
ng generate component pages/courses
ng generate component pages/contact
```

### What this does
Generates component folders, templates, styles, and tests for each section.

## Step 5.5: How to Import and Use Generated Components

### When you run `ng generate component shared/topbar`, it creates:
- `src/app/shared/topbar/topbar.ts` (component class)
- `src/app/shared/topbar/topbar.html` (template)
- `src/app/shared/topbar/topbar.scss` (component styles)
- `src/app/shared/topbar/topbar.spec.ts` (tests)

### To use it in your app:

**1. Import it in `app.ts`:**
```ts
import { Topbar } from './shared/topbar/topbar';
```

**2. Add it to the imports array in the @Component decorator:**
```ts
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, Topbar, Navbar, Footer],
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
```

**3. Use the selector in `app.html`:**
```html
<app-topbar></app-topbar>
```

### Pattern for all components:
- **Shared components** (topbar, navbar, footer): Import in `app.ts`, use in `app.html`
- **Page components** (home, courses, contact): Import in `app.routes.ts`, reference in route definitions

### Example for page components in `app.routes.ts`:
```ts
import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { Courses } from './pages/courses/courses';
import { Contact } from './pages/contact/contact';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'courses', component: Courses },
  { path: 'contact', component: Contact },
  { path: '**', redirectTo: '' }
];
```

**Note:** The component is exported as `Topbar` (not `TopbarComponent`). Use the exact name from the generated `.ts` file.


## Step 6: Configure Routes

### Goal
Use Angular router for page navigation.

### Update `src/app/app.routes.ts`
```ts
import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { Courses } from './pages/courses/courses';
import { Contact } from './pages/contact/contact';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'courses', component: Courses },
  { path: 'contact', component: Contact },
  { path: '**', redirectTo: '' }
];
```

### What this does
Defines URLs and the component each URL should render.

## Step 7: Build Root Shell Layout

### Goal
Render shared layout once and pages via router outlet.

### Update `src/app/app.html`
```html
<app-topbar></app-topbar>
<app-navbar></app-navbar>

<main class="container-xxl py-4">
  <router-outlet></router-outlet>
</main>

<app-footer></app-footer>
```

### What this does
Creates a page shell and injects routed page components into `<router-outlet>`.

## Step 8: Move Template Sections into Angular Components

### Goal
Convert static HTML into Angular templates in chunks.

### Suggested mapping from your HTML
1. Top bar section -> `shared/topbar` template.
2. Navbar section -> `shared/navbar` template.
3. Courses section -> `pages/courses` template.
4. Footer + copyright -> `shared/footer` template.

### Best practice
Move section-by-section, run app after each move, and verify no broken markup.

## Step 9: SCSS Organization Best Practice

### Goal
Keep styling scalable.

### Suggested structure
1. `src/styles.scss`: global imports, CSS variables, utilities.
2. `src/styles/_variables.scss`: design tokens (colors, spacing, fonts).
3. Component `*.scss`: local styles only.

### Example global setup
```scss
@use "bootstrap/scss/bootstrap";

:root {
  --brand-primary: #0d6efd;
  --brand-dark: #212529;
}

body {
  background: linear-gradient(180deg, #f8fafc 0%, #eef2f7 100%);
}
```

## Step 10: Add Bootstrap JS (only if needed)

### Goal
Enable interactive components like dropdowns/collapse.

### Option A (recommended)
Use Bootstrap classes and Angular logic first; no direct JS import needed for many UIs.

### Option B (when required)
Add JS bundle in `angular.json` scripts section.

```json
"scripts": [
  "node_modules/bootstrap/dist/js/bootstrap.bundle.min.js"
]
```

## Step 11: Run and Verify

### Commands
```powershell
ng serve
```

Open `http://localhost:4200` and verify:
1. Navigation works.
2. Bootstrap styling is visible.
3. SCSS changes reflect instantly.

## Step 12: Build for Production

### Commands
```powershell
ng build
```

### What this does
Creates optimized production files in `dist/`.

## Troubleshooting

1. `ng` not recognized:
   - Open a new terminal and run `ng version`.
   - If still failing: `npm install -g @angular/cli@latest`.

2. Bootstrap styles not applied:
   - Confirm `@use "bootstrap/scss/bootstrap";` exists in `src/styles.scss`.

3. Node warning for v25:
   - Use an even-numbered LTS Node version for production stability.

## Suggested Next Action (from current state)

Start with Step 3 now:
```powershell
npm install bootstrap @popperjs/core
```
