-- database: ..\DataBase\AirPort.Sqlite
DROP TABLE IF EXISTS Reserva;

DROP TABLE IF EXISTS Vuelo;

DROP TABLE IF EXISTS Pasajero;

DROP TABLE IF EXISTS PaisOrigen;

DROP TABLE IF EXISTS Avion;

DROP TABLE IF EXISTS Sexo;

CREATE TABLE
    Sexo (
        IdSexo INTEGER PRIMARY KEY AUTOINCREMENT,
        Nombre VARCHAR(15) NOT NULL UNIQUE,
        Descripcion VARCHAR(100) NULL,
        Estado VARCHAR(1) NOT NULL DEFAULT 'A',
        FechaCreacion DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime')),
        FechaModifica DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime'))
    );

CREATE TABLE
    Avion (
        IdAvion INTEGER PRIMARY KEY AUTOINCREMENT,
        Serie VARCHAR(15) NOT NULL UNIQUE,
        CantidadAsientos INTEGER NOT NULL,
        Estado VARCHAR(1) NOT NULL DEFAULT 'A',
        FechaCreacion DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime')),
        FechaModifica DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime'))
    );

CREATE TABLE
    PaisOrigen (
        IdPaisOrigen INTEGER PRIMARY KEY AUTOINCREMENT,
        Nombre VARCHAR(15) NOT NULL UNIQUE,
        Estado VARCHAR(1) NOT NULL DEFAULT 'A',
        FechaCreacion DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime')),
        FechaModifica DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime'))
    );

CREATE TABLE
    PaisDestino (
        IdPaisDestino INTEGER PRIMARY KEY AUTOINCREMENT,
        Nombre VARCHAR(15) NOT NULL UNIQUE,
        Estado VARCHAR(1) NOT NULL DEFAULT 'A',
        FechaCreacion DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime')),
        FechaModifica DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime'))
    );

CREATE TABLE
    Pasajero (
        IdPasajero INTEGER PRIMARY KEY AUTOINCREMENT,
        IdSexo INTEGER NOT NULL REFERENCES Sexo (IdSexo),
        Nombre VARCHAR(20) NOT NULL,
        Apellido VARCHAR(20) NOT NULL,
        Cedula VARCHAR(20) NOT NULL UNIQUE,
        UidRfid VARCHAR(30) NOT NULL UNIQUE,
        Email VARCHAR(30) NOT NULL,
        FechaNacimiento DATETIME NOT NULL,
        Estado VARCHAR(1) NOT NULL DEFAULT 'A',
        FechaCreacion DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime')),
        FechaModifica DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime'))
    );

CREATE TABLE
    Vuelo (
        IdVuelo INTEGER PRIMARY KEY AUTOINCREMENT,
        IdPaisOrigen INTEGER NOT NULL REFERENCES PaisOrigen (IdPaisOrigen),
        IdPaisDestino INTEGER NOT NULL REFERENCES PaisDestino (IdPaisDestino),
        IdAvion INTEGER NOT NULL REFERENCES Avion (IdAvion),
        Estado VARCHAR(1) NOT NULL DEFAULT 'A',
        FechaCreacion DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime')),
        FechaModifica DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime'))
    );

CREATE TABLE
    Reserva (
        IdReserva INTEGER PRIMARY KEY AUTOINCREMENT,
        IdVuelo INTEGER NOT NULL REFERENCES Vuelo (IdVuelo),
        IdPasajero INTEGER NOT NULL REFERENCES Pasajero (IdPasajero),
        EstadoCheckin VARCHAR(1) NOT NULL DEFAULT 'F',
        Asiento VARCHAR(2) NOT NULL,
        Estado VARCHAR(1) NOT NULL DEFAULT 'A',
        FechaCreacion DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime')),
        FechaModifica DATETIME NOT NULL DEFAULT (datetime ('now', 'localtime'))
    );

INSERT INTO Sexo (Nombre, Descripcion) VALUES
                 ('Masculino', 'Sexo Masculino'),
                 ('Femenino', 'Sexo Femenino'),
                 ('Asexual', 'Sexo Asexual');

INSERT INTO PaisOrigen (Nombre) VALUES
    ('USA'),
    ('Canada'),
    ('Mexico'),
    ('UK'),
    ('France');

INSERT INTO PaisDestino (Nombre) VALUES
    ('USA'),
    ('Canada'),
    ('Mexico'),
    ('UK'),
    ('France');

INSERT INTO Avion (Serie, CantidadAsientos) VALUES
    ('A320', 180),
    ('B737', 160),
    ('E190', 100);



-- End of Script