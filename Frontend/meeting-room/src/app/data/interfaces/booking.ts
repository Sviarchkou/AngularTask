export interface Booking {
  id: number;
  meetingRoomId: number;
  firstname: string | null;
  lastname: string | null;
  startDateTime: Date;
  endDateTime: Date;
}
