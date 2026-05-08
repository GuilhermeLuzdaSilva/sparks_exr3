CREATE SEQUENCE public."id-usuario"
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    MAXVALUE 1000000
    CACHE 1;

ALTER TABLE public."id-usuario" OWNER TO ti2cc;

CREATE TABLE public.usuario (
    codigo  integer DEFAULT nextval('public."id-usuario"'::regclass) NOT NULL,
    login   text    NOT NULL,
    senha   text    NOT NULL,
    sexo    char(1) NOT NULL
);

ALTER TABLE public.usuario OWNER TO ti2cc;

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (codigo);