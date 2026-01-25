import { Routes } from '@angular/router';
import { CustomersListComponent } from './customers/customers-list/customers-list.component';
import { ProductsListComponent } from './products/products-list/products-list.component';
import { OrdersListComponent } from './orders/orders-list/orders-list.component';
import { ProductDetailsComponent } from './products/product-details/product-details.component';
import { OrderDetailsComponent } from './orders/order-details/order-details.component';

export const routes: Routes = [
  { path: 'customers', component: CustomersListComponent },
  { path: 'products', component: ProductsListComponent },
  { path: 'products/:id', component: ProductDetailsComponent },
  { path: 'orders', component: OrdersListComponent },
  { path: 'order-details/:id', component: OrderDetailsComponent },
  { path: '', redirectTo: 'customers', pathMatch: 'full' },
  { path: '**', redirectTo: 'customers' }
];
