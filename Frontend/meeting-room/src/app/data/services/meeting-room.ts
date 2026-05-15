import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {MeetingRoom} from '../interfaces/meeting-room';

@Injectable({
  providedIn: 'root',
})
export class MeetingRoomService {

  http = inject(HttpClient)
  baseApiUrl: string = "http://localhost:8080/api/rooms"

  getMeetingRooms(){
    return this.http.get<MeetingRoom[]>(this.baseApiUrl)
  }
}
