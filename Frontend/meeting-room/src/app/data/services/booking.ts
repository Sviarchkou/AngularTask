import {inject, Injectable} from '@angular/core';
import {HttpClient, HttpErrorResponse} from '@angular/common/http';
import {Booking} from '../interfaces/booking';
import {catchError, throwError} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class BookingService {

  http = inject(HttpClient)
  baseApiUrl: string = "http://localhost:8080/api/booking"

  bookMeetingRoom(payload: {
    meetingRoomId: number;
    firstname: string | null;
    lastname: string | null;
    startDateTime: string;
    endDateTime: string;
  }){
    return this.http.post<Booking>(this.baseApiUrl, payload).pipe(
      catchError((error: HttpErrorResponse) => {
        let errorKey = 'UNKNOWN_ERROR';

        if (error.status === 409) {
          errorKey = 'ROOM_ALREADY_OCCUPIED';
        } else if (error.status === 400) {
          errorKey = 'INVALID_BOOKING_DATA';
        }

        return throwError(() => new Error(errorKey));
      }));
  }
}
