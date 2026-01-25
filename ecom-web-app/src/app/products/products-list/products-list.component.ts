import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { ProductService } from '../../services/product.service';
import { Product } from '../../models/product.model';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-products-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './products-list.component.html',
  styleUrls: ['./products-list.component.css']
})
export class ProductsListComponent implements OnInit {
  products: Product[] = [];
  loading = false;
  error: string | null = null;

  constructor(
    private productService: ProductService,
    private router: Router,
    private cartService: CartService
  ) { }

  ngOnInit(): void {
    this.loading = true;
    this.productService.getProducts().subscribe({
      next: (data: Product[]) => {
        this.products = data;
        this.loading = false;
      },
      error: (err: any) => {
        console.error('Erreur chargement produits :', err);
        this.error = 'Impossible de charger les produits.';
        this.loading = false;
      }
    });
  }

  // ID court affiché pour l'utilisateur (1, 2, 3, ...) basé sur l'index
  getDisplayId(index: number): number {
    return index + 1;
  }

  viewDetails(product: Product, index: number): void {
    const displayId = this.getDisplayId(index);
    this.router.navigate(['/products', displayId], { state: { product } });
  }

  addToCart(product: Product): void {
    this.cartService.addToCart(product);
  }
}
