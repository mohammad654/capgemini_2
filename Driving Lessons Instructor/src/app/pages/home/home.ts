import { Component, AfterViewInit, CUSTOM_ELEMENTS_SCHEMA } from '@angular/core';

@Component({
  selector: 'app-home',
  imports: [],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
  templateUrl: './home.html',
  styleUrl: './home.scss',
})
export class Home implements AfterViewInit {
  openFaqIndex: number | null = 0;

  toggleFaq(index: number): void {
    this.openFaqIndex = this.openFaqIndex === index ? null : index;
  }

  ngAfterViewInit() {
    // Initialize carousel after DOM is fully ready
    setTimeout(() => {
      try {
        const carouselElement = document.getElementById('header-carousel');
        if (!carouselElement) {
          console.error('Carousel element not found');
          return;
        }
        
        // Import and initialize Bootstrap Carousel dynamically
        import('bootstrap').then((bootstrap) => {
          if (bootstrap.Carousel) {
            new bootstrap.Carousel(carouselElement, {
              interval: 5000,
              wrap: true,
              touch: true,
              pause: false,
              ride: 'carousel'
            });
            console.log('✓ Carousel initialized successfully');
          }
        }).catch(error => {
          console.error('Failed to import Bootstrap:', error);
        });
      } catch (error) {
        console.error('Carousel initialization error:', error);
      }
    }, 200);
  }
}
