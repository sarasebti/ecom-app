import { Injectable } from '@angular/core';
import { Product } from '../models/product.model';

@Injectable({
    providedIn: 'root'
})
export class CartService {

    private cartItems: Map<number, { product: Product, quantity: number }> = new Map();

    constructor() { }

    addToCart(product: Product) {
        if (this.cartItems.has(product.id)) {
            const item = this.cartItems.get(product.id)!;
            item.quantity += 1;
        } else {
            this.cartItems.set(product.id, { product: product, quantity: 1 });
        }
        console.log('Cart:', Array.from(this.cartItems.values()));
    }

    getCartItems() {
        return Array.from(this.cartItems.values());
    }

    clearCart() {
        this.cartItems.clear();
    }
}
