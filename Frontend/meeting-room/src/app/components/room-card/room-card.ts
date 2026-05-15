import {Component, inject, Input} from '@angular/core';
import {MeetingRoom} from '../../data/interfaces/meeting-room';
import {MatDialog} from '@angular/material/dialog';
import {RoomBookingModal} from '../room-booking-modal/room-booking-modal';

@Component({
  selector: 'app-room-card',
  standalone: true,
  imports: [],
  templateUrl: './room-card.html',
  styleUrl: './room-card.scss',
})
export class RoomCard {
  @Input() room!: MeetingRoom;

  dialog = inject(MatDialog);

  openBookingModal() {
    console.log(this.room)
    const dialogRef = this.dialog.open(RoomBookingModal, {
      maxWidth: "200%",
      data: {room: this.room}
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        console.log('Бронирование завершено, можно обновить список!');
      }
    });
  }

}
