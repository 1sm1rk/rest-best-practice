/* create schema */
CREATE TABLE public.projects (
    id UUID,
    status int2 NOT NULL,
    "name" varchar(255) NOT NULL UNIQUE,
    CONSTRAINT projects_pkey PRIMARY KEY (id),
    CONSTRAINT projects_status_check CHECK (((status >= 0) AND (status <= 5)))
);

/* insert data */
/*insert into public.projects () values ("",0,"Testproject 1");*/
insert into public.projects (id,status,"name") values ('019d3575-650f-71cb-ace6-a7afee5f4360',0,'Testproject 1');
insert into public.projects (id,status,"name") values ('019d3575-6510-75ea-a613-544341109e3d',0,'Testproject 2');
insert into public.projects (id,status,"name") values ('019d3575-6510-7d18-bdd5-73066b37549a',0,'Testproject 3');
insert into public.projects (id,status,"name") values ('019d3575-6510-7891-8180-1b4c900cf211',0,'Testproject 4');
insert into public.projects (id,status,"name") values ('019d3575-6510-7e99-926a-7c72bb3c9b01',0,'Testproject 5');
insert into public.projects (id,status,"name") values ('019d3575-6510-79ad-a6e2-ef4ff5197091',0,'Testproject 6');