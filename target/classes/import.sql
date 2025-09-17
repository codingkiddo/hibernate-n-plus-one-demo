-- Seed 5 authors, each with 3 books
INSERT INTO AUTHOR (id, name) VALUES (1, 'Alice');
INSERT INTO AUTHOR (id, name) VALUES (2, 'Bob');
INSERT INTO AUTHOR (id, name) VALUES (3, 'Carol');
INSERT INTO AUTHOR (id, name) VALUES (4, 'Dave');
INSERT INTO AUTHOR (id, name) VALUES (5, 'Eve');

INSERT INTO BOOK (id, title, author_id) VALUES (1, 'A1', 1);
INSERT INTO BOOK (id, title, author_id) VALUES (2, 'A2', 1);
INSERT INTO BOOK (id, title, author_id) VALUES (3, 'A3', 1);

INSERT INTO BOOK (id, title, author_id) VALUES (4, 'B1', 2);
INSERT INTO BOOK (id, title, author_id) VALUES (5, 'B2', 2);
INSERT INTO BOOK (id, title, author_id) VALUES (6, 'B3', 2);

INSERT INTO BOOK (id, title, author_id) VALUES (7, 'C1', 3);
INSERT INTO BOOK (id, title, author_id) VALUES (8, 'C2', 3);
INSERT INTO BOOK (id, title, author_id) VALUES (9, 'C3', 3);

INSERT INTO BOOK (id, title, author_id) VALUES (10, 'D1', 4);
INSERT INTO BOOK (id, title, author_id) VALUES (11, 'D2', 4);
INSERT INTO BOOK (id, title, author_id) VALUES (12, 'D3', 4);

INSERT INTO BOOK (id, title, author_id) VALUES (13, 'E1', 5);
INSERT INTO BOOK (id, title, author_id) VALUES (14, 'E2', 5);
INSERT INTO BOOK (id, title, author_id) VALUES (15, 'E3', 5);

-- Reset sequences for identity (H2 with IDENTITY uses auto-increment; explicit IDs used for clarity)
