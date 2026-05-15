import {Booking} from './booking';

export interface MeetingRoom {
  id: number;
  name: string;
  capacity: number;
  bookings: Booking[]
}
