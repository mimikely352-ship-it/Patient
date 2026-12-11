CREATE DATABASE extra;

use extra;


create table Patient(
    idPatient int auto_increment primary key,
    nom varchar(50),
    prenom varchar(50),
    dateNaissance date,
    email varchar(50),
    motDePasse varchar(20)
);