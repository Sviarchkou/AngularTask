import {Component, inject, signal} from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {RoomCard} from './components/room-card/room-card';
import {MeetingRoomService} from './data/services/meeting-room';
import {MeetingRoom} from './data/interfaces/meeting-room';
import {AsyncPipe} from '@angular/common';
import {RoomBookingModal} from './components/room-booking-modal/room-booking-modal';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RoomCard, AsyncPipe, RoomBookingModal],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {

  meetingRoomService = inject(MeetingRoomService)
  protected readonly meetingRooms$ = this.meetingRoomService.getMeetingRooms();

}
