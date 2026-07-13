import { Component, HostListener, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { animate, group, query, style, transition, trigger } from '@angular/animations';
import { Topbar } from './shared/topbar/topbar';
import { Navbar } from './shared/navbar/navbar';
import { Footer } from './shared/footer/footer';
// import { Contact } from './pages/contact/contact';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, Topbar, Navbar, Footer],
  templateUrl: './app.html',
  styleUrl: './app.scss',
  animations: [
    trigger('routeAnimations', [
      transition('* <=> *', [
        style({ position: 'relative' }),
        query(':enter, :leave', [
          style({ position: 'absolute', width: '100%', top: 0, left: 0 }),
        ], { optional: true }),
        group([
          query(':leave', [
            animate(
              '260ms cubic-bezier(0.4, 0, 0.2, 1)',
              style({
                opacity: 0,
                transform: 'translate3d(0, -10px, 0) scale(0.985)',
                filter: 'blur(4px)',
              })
            ),
          ], { optional: true }),
          query(':enter', [
            style({
              opacity: 0,
              transform: 'translate3d(0, 16px, 0) scale(0.985)',
              filter: 'blur(8px)',
            }),
            animate(
              '520ms 60ms cubic-bezier(0.22, 1, 0.36, 1)',
              style({
                opacity: 1,
                transform: 'translate3d(0, 0, 0) scale(1)',
                filter: 'blur(0)',
              })
            ),
          ], { optional: true }),
        ]),
      ]),
    ]),
  ],
})
export class App {
  private scrollAnimationFrameId?: number;

  protected readonly title = signal('driving-lessons-instructor');
  showBackToTop = false;
  backToTopAnimating = false;

  @HostListener('window:scroll')
  onWindowScroll(): void {
    this.showBackToTop = window.scrollY > 300;
  }

  scrollToTop(): void {
    this.backToTopAnimating = true;
    this.animateScrollToTop(1100);
  }

  getRouteAnimationData(outlet: RouterOutlet): string {
    return outlet?.activatedRouteData?.['animation'] ?? 'page';
  }

  private animateScrollToTop(duration: number): void {
    if (this.scrollAnimationFrameId !== undefined) {
      cancelAnimationFrame(this.scrollAnimationFrameId);
    }

    const startY = window.scrollY;
    const startTime = performance.now();

    const step = (currentTime: number) => {
      const elapsed = currentTime - startTime;
      const progress = Math.min(elapsed / duration, 1);
      const easedProgress = 1 - Math.pow(1 - progress, 3);

      window.scrollTo(0, startY * (1 - easedProgress));

      if (progress < 1) {
        this.scrollAnimationFrameId = requestAnimationFrame(step);
        return;
      }

      this.scrollAnimationFrameId = undefined;
      this.backToTopAnimating = false;
    };

    this.scrollAnimationFrameId = requestAnimationFrame(step);
  }
}
