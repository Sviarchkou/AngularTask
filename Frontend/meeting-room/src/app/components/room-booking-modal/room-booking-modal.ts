import {Component, inject, OnInit} from '@angular/core';
import {MatSnackBar} from '@angular/material/snack-bar';
import {
  AbstractControl,
  FormControl,
  FormGroup,
  ReactiveFormsModule,
  ValidationErrors,
  Validators
} from '@angular/forms';
import {BookingService} from '../../data/services/booking';
import {MAT_DIALOG_DATA, MatDialogModule, MatDialogRef} from '@angular/material/dialog';
import {MeetingRoom} from '../../data/interfaces/meeting-room';
import {CommonModule} from '@angular/common';
import {Booking} from '../../data/interfaces/booking';

@Component({
  selector: 'app-room-booking-modal',
  standalone: true,
  imports: [ReactiveFormsModule, MatDialogModule, CommonModule],
  templateUrl: './room-booking-modal.html',
  styleUrl: './room-booking-modal.scss',
})
export class RoomBookingModal implements OnInit {
  room!: MeetingRoom;
  bookingService = inject(BookingService);

  data = inject(MAT_DIALOG_DATA);
  dialogRef = inject(MatDialogRef<RoomBookingModal>);
  snackBar = inject(MatSnackBar);

  form = new FormGroup({
    firstname: new FormControl<string | null>(null),
    lastname: new FormControl<string | null>(null, Validators.required),
    startDate: new FormControl<string>('', Validators.required),
    startTime: new FormControl<string>('', Validators.required),
    endDate: new FormControl<string>('', Validators.required),
    endTime: new FormControl<string>('', Validators.required),
  }, {validators: [this.validateDateRange]});

  ngOnInit() {
    this.room = this.data?.room;
    this.setInitialValues();
  }

  private setInitialValues() {
    const now = new Date();
    // Round up to nearest 15 minutes
    const minutes = now.getMinutes();
    const roundedMinutes = Math.ceil(minutes / 15) * 15;
    now.setMinutes(roundedMinutes, 0, 0);

    const start = new Date(now);
    const end = new Date(now.getTime() + 60 * 60 * 1000); // + 1 hour

    this.form.patchValue({
      startDate: this.toISODate(start),
      startTime: this.toISOTime(start),
      endDate: this.toISODate(end),
      endTime: this.toISOTime(end)
    });
  }

  get sortedBookings(): Booking[] {
    if (!this.room?.bookings) return [];
    return [...this.room.bookings].sort((a, b) =>
      new Date(a.startDateTime).getTime() - new Date(b.startDateTime).getTime()
    );
  }

  private toISODate(d: Date) {
    return d.toISOString().split('T')[0];
  }

  private toISOTime(d: Date) {
    return d.toTimeString().slice(0, 5);
  }

  validateDateRange(group: AbstractControl): ValidationErrors | null {
    const v = group.value;
    if (!v.startDate || !v.startTime || !v.endDate || !v.endTime) return null;

    const start = new Date(`${v.startDate}T${v.startTime}`);
    const end = new Date(`${v.endDate}T${v.endTime}`);
    const now = new Date();
    const threeDaysFromNow = new Date(now.getTime() + 3 * 24 * 60 * 60 * 1000);

    const errors: any = {};

    if (start < now) errors.startInPast = true;
    if (end <= start) errors.endBeforeStart = true;
    if (end > threeDaysFromNow) errors.tooFarInFuture = true;

    return Object.keys(errors).length ? errors : null;
  }

  onSubmit() {
    if (this.form.invalid) {
      this.snackBar.open("Form is invalid", 'Retry', {duration: 5000});

    }

    const rawValue = this.form.getRawValue();

    const payload = {
      meetingRoomId: this.room.id,
      firstname: rawValue.firstname,
      lastname: rawValue.lastname,
      startDateTime: new Date(`${rawValue.startDate}T${rawValue.startTime}`).toISOString(),
      endDateTime: new Date(`${rawValue.endDate}T${rawValue.endTime}`).toISOString(),
    };

    this.bookingService.bookMeetingRoom(payload).subscribe({
      next: (newBooking: Booking) => {
        this.room.bookings = [...this.room.bookings, newBooking];
        this.snackBar.open('Room booked successfully!', 'Close', {duration: 3000});
        this.dialogRef.close(true);
      },
      error: (err: Error) => {
        const message = err.message === 'ROOM_ALREADY_OCCUPIED'
          ? 'The Room is Occupied. This time slot is already taken!'
          : 'Failed to book room. Check your input.';

        this.snackBar.open(message, 'OK', {duration: 5000});
      }
    });

    if (!this.form.valid) {
      const val = this.form.getRawValue();
      const startInstant = new Date(`${val.startDate}T${val.startTime}`).toISOString();
      const endInstant = new Date(`${val.endDate}T${val.endTime}`).toISOString();

      this.bookingService.bookMeetingRoom({
        meetingRoomId: this.room.id,
        firstname: val.firstname,
        lastname: val.lastname,
        startDateTime: startInstant,
        endDateTime: endInstant
      }).subscribe({
        next: () => {
          this.snackBar.open('Room booked successfully!', 'Close', {
            duration: 4000,
            panelClass: ['success-snackbar']
          });
          this.dialogRef.close(true);
        },
        error: (err) => {
          const message = err.status === 409 ? 'Room already occupied!' : 'Something went wrong';
          this.snackBar.open(message, 'OK', {
            duration: 5000,
            panelClass: ['error-snackbar']
          });
        }
      });
    }
  }

  close() {
    this.dialogRef.close();
  }
}
