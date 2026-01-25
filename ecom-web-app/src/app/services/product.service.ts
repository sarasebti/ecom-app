import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Product } from '../models/product.model';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  // via Gateway (qui route maintenant vers /api/products sur inventory-service)
  private baseUrl = 'http://localhost:8888/api/products';


  constructor(private http: HttpClient) {}

  getProducts(): Observable<Product[]> {
    return this.http.get<any>(this.baseUrl).pipe(
      map((res) => {
        // Cas 1 : le backend renvoie déjà un tableau simple
        if (Array.isArray(res)) {
          return res as Product[];
        }

        // Cas 2 : Spring Data REST / HAL : {_embedded: {products: [...]}, page: {...}}
        if (res && res._embedded) {
          if (Array.isArray(res._embedded.products)) {
            return res._embedded.products as Product[];
          }
          // Fallback : prendre le premier tableau trouvé dans _embedded
          const firstKey = Object.keys(res._embedded)[0];
          if (Array.isArray(res._embedded[firstKey])) {
            return res._embedded[firstKey] as Product[];
          }
        }

        // Cas 3 : page.content
        if (res && Array.isArray(res.content)) {
          return res.content as Product[];
        }

        // Fallback : pas de données exploitables
        console.warn('Format de réponse inattendu pour /products :', res);
        return [] as Product[];
      })
    );
  }
}
