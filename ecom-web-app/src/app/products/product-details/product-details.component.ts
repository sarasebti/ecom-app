import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, ActivatedRoute } from '@angular/router';
import { Product } from '../../models/product.model';

@Component({
  selector: 'app-product-details',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './product-details.component.html',
  styleUrls: ['./product-details.component.css']
})
export class ProductDetailsComponent {
  product: Product | null = null;
  shortId = 0;

  constructor(private router: Router, private route: ActivatedRoute) {
    const nav = this.router.getCurrentNavigation();
    this.product = nav?.extras.state?.['product'] ?? null;
    this.shortId = Number(this.route.snapshot.params['id']);

    if (!this.product) {
      // Si on actualise la page, on revient à la liste (simple)
      this.router.navigate(['/products']);
    }
  }

  backToList(): void {
    this.router.navigate(['/products']);
  }
}


