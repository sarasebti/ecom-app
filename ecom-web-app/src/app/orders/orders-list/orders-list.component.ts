import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { Router, RouterModule } from '@angular/router';
import { Order } from '../../models/order.model';
import { OrderService } from '../../services/order.service';

@Component({
  selector: 'app-orders-list',
  standalone: true,
  imports: [CommonModule, HttpClientModule, RouterModule],
  templateUrl: './orders-list.component.html',
  styleUrl: './orders-list.component.css',
})
export class OrdersListComponent implements OnInit {

  orders: Order[] = [];

  constructor(private orderService: OrderService, private router: Router) { }

  ngOnInit(): void {
    this.getOrder();
  }

  getOrder(): void {
    this.orderService.getOrders().subscribe({
      next: (data) => {
        this.orders = data;
      },
      error: (err) => {
        console.error('Error fetching orders:', err);
      }
    });
  }

  viewOrder(order: Order): void {
    console.log('Navigating to order details for id:', order.id);
    this.router.navigate(['/order-details', order.id]);
  }

  deleteOrder(order: Order): void {
    if (confirm("Etes vous sure?")) {
      this.orderService.deleteOrder(order.id).subscribe({
        next: () => {
          this.getOrder();
        },
        error: (err) => {
          console.error("error", err);
        }
      });
    }
  }
}
