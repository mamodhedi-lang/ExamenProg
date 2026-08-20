--
-- PostgreSQL database dump
--

\restrict 8knnmMm26aakI9jlMbzLn5U06OyTTT9gGCzTiP26T3lq1fsczRSq1GCAtRXNG6J

-- Dumped from database version 18.1
-- Dumped by pg_dump version 18.1

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: movementtype; Type: TYPE; Schema: public; Owner: -
--

CREATE TYPE public.movementtype AS ENUM (
    'IN',
    'OUT'
);


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: product; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.product (
    id character varying(10) NOT NULL,
    name character varying(10),
    unitprice numeric(8,3)
);


--
-- Name: stockmovement; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.stockmovement (
    id character varying(10) NOT NULL,
    createdat timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    movementtype public.movementtype NOT NULL,
    quantity integer,
    id_product character varying(10)
);


--
-- Name: product product_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.product
    ADD CONSTRAINT product_pkey PRIMARY KEY (id);


--
-- Name: stockmovement stockmovement_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.stockmovement
    ADD CONSTRAINT stockmovement_pkey PRIMARY KEY (id);


--
-- Name: stockmovement stockmovement_id_product_fkey; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.stockmovement
    ADD CONSTRAINT stockmovement_id_product_fkey FOREIGN KEY (id_product) REFERENCES public.product(id);


--
-- PostgreSQL database dump complete
--

\unrestrict 8knnmMm26aakI9jlMbzLn5U06OyTTT9gGCzTiP26T3lq1fsczRSq1GCAtRXNG6J

