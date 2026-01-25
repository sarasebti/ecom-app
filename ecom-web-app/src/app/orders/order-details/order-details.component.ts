import { Component, OnInit } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { OrderService } from '../../services/order.service';

@Component({
    selector: 'app-order-details',
    standalone: true,
    imports: [CommonModule, DatePipe],
    templateUrl: './order-details.component.html',
    styleUrl: './order-details.component.css'
})
export class OrderDetailsComponent implements OnInit {

    orderId!: number;
    orderDetails: any;

    constructor(private route: ActivatedRoute, private orderService: OrderService) { }

    ngOnInit(): void {
        this.orderId = this.route.snapshot.params['id'];
        this.orderService.getOrderDetails(this.orderId).subscribe({
            next: (data) => {
                this.orderDetails = data;
            },
            error: (err) => {
                console.error('Error fetching order details:', err);
            }
        });
    }
}
