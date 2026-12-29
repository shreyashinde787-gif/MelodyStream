CREATE DATABASE MelodyStream;
USE MelodyStream;
CREATE TABLE SUBSCRIPTION_PLAN (
    Plan_id INT PRIMARY KEY,
    Plan_name VARCHAR(50) NOT NULL UNIQUE,
    Price DECIMAL(8,2) NOT NULL CHECK (Price >= 0),
    Duration INT NOT NULL CHECK (Duration > 0)
);
CREATE TABLE USER (
    User_id INT PRIMARY KEY,
    User_name VARCHAR(50) NOT NULL,
    Email VARCHAR(100) NOT NULL UNIQUE,
    Phone_no VARCHAR(15) UNIQUE,
    DOB DATE,
    Password VARCHAR(100) NOT NULL,
    Plan_id INT,
    Start_date DATE,
    End_date DATE,

    FOREIGN KEY (Plan_id)
        REFERENCES SUBSCRIPTION_PLAN(Plan_id),

    CHECK (End_date IS NULL OR Start_date IS NULL OR End_date >= Start_date)
);
CREATE TABLE PLAYLIST (
    Playlist_id INT PRIMARY KEY,
    Playlist_name VARCHAR(100) NOT NULL,
    Created_date DATE NOT NULL,
    User_id INT NOT NULL,

    FOREIGN KEY (User_id)
        REFERENCES USER(User_id)
        ON DELETE CASCADE
);
CREATE TABLE ARTIST (
    Artist_name VARCHAR(100) PRIMARY KEY,
    Country VARCHAR(50) NOT NULL
);
CREATE TABLE ALBUM (
    Album_id INT PRIMARY KEY,
    Album_name VARCHAR(100) NOT NULL,
    Release_date DATE
);
CREATE TABLE SONGS (
    Song_id INT PRIMARY KEY,
    Song_title VARCHAR(100) NOT NULL,
    Song_duration INT NOT NULL CHECK (Song_duration > 0),
    Genre VARCHAR(50) NOT NULL,
    Language VARCHAR(30) NOT NULL,
    Artist_name VARCHAR(100),
    Album_id INT,

    FOREIGN KEY (Artist_name)
        REFERENCES ARTIST(Artist_name),

    FOREIGN KEY (Album_id)
        REFERENCES ALBUM(Album_id)
);
CREATE TABLE PLAYLIST_SONG (
    Playlist_id INT,
    Song_id INT,

    PRIMARY KEY (Playlist_id, Song_id),

    FOREIGN KEY (Playlist_id)
        REFERENCES PLAYLIST(Playlist_id)
        ON DELETE CASCADE,

    FOREIGN KEY (Song_id)
        REFERENCES SONGS(Song_id)
        ON DELETE CASCADE
);
INSERT INTO SUBSCRIPTION_PLAN
VALUES
(1, 'Free', 0.00, 30),
(2, 'Premium', 199.00, 30),
(3, 'Family', 299.00, 30),
(4, 'Student', 99.00, 30),
(5, 'Annual Premium', 1999.00, 365);
INSERT INTO USER
VALUES
(101, 'Aarav Sharma', 'aarav@gmail.com', '9876543210',
 '2004-05-12', 'aarav123', 2, '2026-01-01', '2026-01-30'),

(102, 'Riya Patil', 'riya@gmail.com', '9876543211',
 '2005-08-20', 'riya123', 4, '2026-02-01', '2026-03-02'),

(103, 'Ananya Joshi', 'ananya@gmail.com', '9876543212',
 '2004-11-10', 'ananya123', 3, '2026-01-15', '2026-02-14'),

(104, 'Rahul Kulkarni', 'rahul@gmail.com', '9876543213',
 '2003-03-18', 'rahul123', 1, '2026-02-05', '2026-03-06'),

(105, 'Sneha Deshmukh', 'sneha@gmail.com', '9876543214',
 '2005-07-25', 'sneha123', 2, '2026-02-10', '2026-03-11'),

(106, 'Karan Mehta', 'karan@gmail.com', '9876543215',
 '2004-01-30', 'karan123', 5, '2026-01-01', '2026-12-31');
INSERT INTO ARTIST
VALUES
('Arijit Singh', 'India'),
('Shreya Ghoshal', 'India'),
('Ed Sheeran', 'UK'),
('Taylor Swift', 'USA'),
('A.R. Rahman', 'India'),
('The Weeknd', 'Canada'),
('Justin Bieber', 'Canada'),
('Adele', 'UK');
INSERT INTO ALBUM
VALUES
(201, 'Aashiqui 2', '2013-04-26'),
(202, 'Aashiqui 2 Collection', '2013-04-26'),
(203, 'Divide', '2017-03-03'),
(204, 'Midnights', '2022-10-21'),
(205, 'Rockstar', '2007-11-15'),
(206, 'After Hours', '2020-03-20'),
(207, 'Justice', '2021-03-19'),
(208, '30', '2021-11-19');
INSERT INTO SONGS
VALUES
(301, 'Tum Hi Ho', 262, 'Romantic', 'Hindi',
 'Arijit Singh', 201),

(302, 'Channa Mereya', 252, 'Romantic', 'Hindi',
 'Arijit Singh', 202),

(303, 'Teri Ore', 305, 'Romantic', 'Hindi',
 'Shreya Ghoshal', 202),

(304, 'Perfect', 263, 'Pop', 'English',
 'Ed Sheeran', 203),

(305, 'Shape of You', 234, 'Pop', 'English',
 'Ed Sheeran', 203),

(306, 'Anti-Hero', 200, 'Pop', 'English',
 'Taylor Swift', 204),

(307, 'Kun Faya Kun', 470, 'Sufi', 'Hindi',
 'A.R. Rahman', 205),

(308, 'Blinding Lights', 200, 'Pop', 'English',
 'The Weeknd', 206),

(309, 'Peaches', 198, 'Pop', 'English',
 'Justin Bieber', 207),

(310, 'Easy On Me', 224, 'Pop', 'English',
 'Adele', 208);
INSERT INTO PLAYLIST
VALUES
(401, 'My Favorites', '2026-01-05', 101),
(402, 'Romantic Songs', '2026-01-10', 102),
(403, 'Workout Mix', '2026-01-15', 103),
(404, 'English Hits', '2026-02-01', 104),
(405, 'Chill Vibes', '2026-02-05', 105),
(406, 'Travel Songs', '2026-02-10', 106);
INSERT INTO PLAYLIST_SONG VALUES
(401, 301),
(401, 304),
(401, 306),
(402, 301),
(402, 302),
(402, 303),
(403, 307),
(403, 308),
(403, 309),
(404, 304),
(404, 305),
(404, 306),
(404, 308),
(405, 301),
(405, 303),
(405, 310),
(406, 305),
(406, 308),
(406, 309);
SELECT * FROM SONGS;
SELECT Song_id, Song_title, Genre, Language
FROM SONGS;
SELECT *
FROM SONGS
WHERE Language = 'Hindi';
SELECT Song_title, Song_duration
FROM SONGS
WHERE Song_duration > 250;
SELECT Song_title, Song_duration
FROM SONGS
ORDER BY Song_duration ASC;
SELECT Song_title, Song_duration
FROM SONGS
ORDER BY Song_duration DESC;
SELECT DISTINCT Genre
FROM SONGS;
SELECT COUNT(*) AS Total_Songs
FROM SONGS;
SELECT AVG(Song_duration) AS Average_Duration
FROM SONGS;
SELECT MAX(Song_duration) AS Maximum_Duration
FROM SONGS;
SELECT MIN(Song_duration) AS Minimum_Duration
FROM SONGS;
SELECT Genre, COUNT(*) AS Number_of_Songs
FROM SONGS
GROUP BY Genre;
SELECT Genre, COUNT(*) AS Number_of_Songs
FROM SONGS
GROUP BY Genre
HAVING COUNT(*) > 1;
SELECT S.Song_title, A.Artist_name, A.Country
FROM SONGS S
INNER JOIN ARTIST A
ON S.Artist_name = A.Artist_name;
SELECT S.Song_title, AL.Album_name
FROM SONGS S
INNER JOIN ALBUM AL
ON S.Album_id = AL.Album_id;
SELECT S.Song_title,
       A.Artist_name,
       AL.Album_name
FROM SONGS S
JOIN ARTIST A
ON S.Artist_name = A.Artist_name
JOIN ALBUM AL
ON S.Album_id = AL.Album_id;
SELECT P.Playlist_name,
       U.User_name
FROM PLAYLIST P
JOIN USER U
ON P.User_id = U.User_id;
SELECT P.Playlist_name,
       S.Song_title
FROM PLAYLIST P
JOIN PLAYLIST_SONG PS
ON P.Playlist_id = PS.Playlist_id
JOIN SONGS S
ON PS.Song_id = S.Song_id
WHERE P.Playlist_name = 'Romantic Songs';
SELECT Song_title, Song_duration
FROM SONGS
WHERE Artist_name = 'Arijit Singh';
SELECT Song_title, Song_duration
FROM SONGS
WHERE Song_duration >
      (SELECT AVG(Song_duration)
       FROM SONGS);
SELECT U.User_name,
       P.Plan_name
FROM USER U
JOIN SUBSCRIPTION_PLAN P
ON U.Plan_id = P.Plan_id
WHERE P.Plan_name = 'Premium';
SELECT P.Plan_name,
       COUNT(U.User_id) AS Number_of_Users
FROM SUBSCRIPTION_PLAN P
LEFT JOIN USER U
ON P.Plan_id = U.Plan_id
GROUP BY P.Plan_id, P.Plan_name;
INSERT INTO ARTIST
VALUES ('Neha Kakkar', 'India');
UPDATE SONGS
SET Genre = 'Romantic Pop'
WHERE Song_id = 304;
SELECT *
FROM SONGS
WHERE Song_id = 304;
DELETE FROM ARTIST
WHERE Artist_name = 'Neha Kakkar';
DELIMITER //

CREATE PROCEDURE GetSongsByGenre(IN p_genre VARCHAR(50))
BEGIN
    SELECT Song_id,
           Song_title,
           Song_duration,
           Language,
           Artist_name
    FROM SONGS
    WHERE Genre = p_genre;
END //

DELIMITER ;
CALL GetSongsByGenre('Pop');
DELIMITER //

CREATE PROCEDURE GetSongsByArtist(IN p_artist VARCHAR(100))
BEGIN
    SELECT Song_id,
           Song_title,
           Song_duration,
           Genre,
           Language
    FROM SONGS
    WHERE Artist_name = p_artist;
END //

DELIMITER ;
CALL GetSongsByArtist('Arijit Singh');
DELIMITER //

CREATE FUNCTION GetDurationMinutes(
    p_seconds INT
)
RETURNS DECIMAL(10,2)
DETERMINISTIC
BEGIN
    RETURN p_seconds / 60;
END //

DELIMITER ;
SELECT Song_title,
       Song_duration,
       GetDurationMinutes(Song_duration) AS Duration_In_Minutes
FROM SONGS;
DELIMITER //

CREATE FUNCTION CountSongsByArtist(
    p_artist VARCHAR(100)
)
RETURNS INT
DETERMINISTIC
BEGIN
    DECLARE total INT;

    SELECT COUNT(*)
    INTO total
    FROM SONGS
    WHERE Artist_name = p_artist;

    RETURN total;
END //

DELIMITER ;
SELECT CountSongsByArtist('Arijit Singh')
AS Number_of_Songs;
DELIMITER //

CREATE TRIGGER BeforeSongInsert
BEFORE INSERT ON SONGS
FOR EACH ROW
BEGIN
    IF NEW.Song_duration <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Song duration must be greater than zero';
    END IF;
END //

DELIMITER ;
/*
INSERT INTO SONGS
VALUES
(311, 'Test Song', -100, 'Pop', 'English',
 'Adele', 208);
*/
DELIMITER //

CREATE TRIGGER BeforePlaylistInsert
BEFORE INSERT ON PLAYLIST
FOR EACH ROW
BEGIN
    IF NEW.Created_date IS NULL THEN
        SET NEW.Created_date = CURDATE();
    END IF;
END //

DELIMITER ;
INSERT INTO PLAYLIST
(Playlist_id, Playlist_name, Created_date, User_id)
VALUES
(407, 'New Playlist', NULL, 101);
SELECT *
FROM PLAYLIST
WHERE Playlist_id = 407;
