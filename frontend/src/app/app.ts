import { Component, inject, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { HealthApi } from './core/services/health-api';

@Component({
  selector: 'app-root',
  standalone:true,
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('teamflow-ui');

  private healthApi = inject(HealthApi);

  backendStatus = signal('Checking backend...');

  ngOnInit(): void {

    this.healthApi.getHealth().subscribe({

      next: (response) => {
        this.backendStatus.set(
          `${response.application} : ${response.status}`
        );
      },

      error: (error) => {
        console.error(error);

        this.backendStatus.set(
          'Backend connection failed!'
        );
      }

    });

  }
}
