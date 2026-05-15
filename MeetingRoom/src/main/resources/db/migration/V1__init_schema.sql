CREATE TABLE booking
(
    id              serial      NOT NULL,
    meeting_room_id BIGINT      NOT NULL,
    firstname       VARCHAR(255),
    lastname        VARCHAR(255),
    start_date_time TIMESTAMPTZ NOT NULL,
    end_date_time   TIMESTAMPTZ NOT NULL,
    CONSTRAINT pk_booking PRIMARY KEY (id)
);

CREATE TABLE meeting_room
(
    id       serial       NOT NULL,
    name     VARCHAR(255) NOT NULL,
    capacity INTEGER      NOT NULL,
    CONSTRAINT pk_meeting_room PRIMARY KEY (id)
);

ALTER TABLE booking
    ADD CONSTRAINT FK_BOOKING_ON_MEETING_ROOM FOREIGN KEY (meeting_room_id) REFERENCES meeting_room (id);

INSERT INTO meeting_room(id, name, capacity)
VALUES (1, 'A1', 10),
       (2, 'A2', 3),
       (3, 'A3', 4),
       (4, 'B1', 2),
       (5, 'B2', 5),
       (6, 'C1', 8),
       (7, 'D1', 12)