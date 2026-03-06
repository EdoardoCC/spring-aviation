drop table flottes_passagers cascade constraints;
drop table avions_ligne cascade constraints;
drop table compagnies_aeriennes cascade constraints;
drop sequence seq_compagnie;

create table compagnies_aeriennes (
   id_compagnie varchar2(5) primary key,
   nom          varchar2(100) not null
);

create table avions_ligne (
   id_al        varchar2(10) primary key,
   constructeur varchar2(50),
   modele       varchar2(50),
   nbrepassmax  number
);

create table flottes_passagers (
   id_fpass     varchar2(10) primary key,
   id_compagnie varchar2(5)
      references compagnies_aeriennes ( id_compagnie ),
   id_al        varchar2(10)
      references avions_ligne ( id_al ),
   nombre       number
);

create sequence seq_compagnie start with 100 increment by 1;

insert into compagnies_aeriennes (
   id_compagnie,
   nom
) values ( 'AF',
           'Air France' );
insert into compagnies_aeriennes (
   id_compagnie,
   nom
) values ( 'LH',
           'Lufthansa' );
insert into avions_ligne (
   id_al,
   constructeur,
   modele,
   nbrepassmax
) values ( 'A320',
           'Airbus',
           'A320',
           180 );
insert into avions_ligne (
   id_al,
   constructeur,
   modele,
   nbrepassmax
) values ( 'B737',
           'Boeing',
           '737-800',
           189 );
insert into flottes_passagers (
   id_fpass,
   id_compagnie,
   id_al,
   nombre
) values ( 'F1',
           'AF',
           'A320',
           12 );
insert into flottes_passagers (
   id_fpass,
   id_compagnie,
   id_al,
   nombre
) values ( 'F2',
           'LH',
           'B737',
           8 );

commit;