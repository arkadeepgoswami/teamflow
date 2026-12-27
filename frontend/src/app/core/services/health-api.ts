import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class HealthApi {

  private http = inject(HttpClient);
  private apiUrl='http://localhost:8080/api';

getHealth(): Observable<HealthResponse> {

    return this.http.get<HealthResponse>(
      `${this.apiUrl}/health`
    );
  }
}

export interface HealthResponse {
  status: string;
  application: string;
}
