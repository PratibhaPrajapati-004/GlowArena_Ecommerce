--
-- PostgreSQL database dump
--

\restrict T5vx3YvfWRjyi4cZ1WhnpBnHbxiKdjafa0dMNZT0YWdzwPoA8UlbE7vIS6nqdl5

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

-- Started on 2026-12-10 17:34:05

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

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 220 (class 1259 OID 16483)
-- Name: admin; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.admin (
    admin_id integer NOT NULL,
    name character varying(100),
    email_id character varying(100),
    password character varying(100)
);


ALTER TABLE public.admin OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 16482)
-- Name: admin_admin_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.admin_admin_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.admin_admin_id_seq OWNER TO postgres;

--
-- TOC entry 5077 (class 0 OID 0)
-- Dependencies: 219
-- Name: admin_admin_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.admin_admin_id_seq OWNED BY public.admin.admin_id;


--
-- TOC entry 230 (class 1259 OID 16565)
-- Name: category; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.category (
    category_id integer NOT NULL,
    category_name character varying(100) NOT NULL
);


ALTER TABLE public.category OWNER TO postgres;

--
-- TOC entry 229 (class 1259 OID 16564)
-- Name: category_category_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.category ALTER COLUMN category_id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.category_category_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 232 (class 1259 OID 16598)
-- Name: order_items; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.order_items (
    item_id integer NOT NULL,
    order_id integer NOT NULL,
    product_id integer NOT NULL,
    quantity integer NOT NULL,
    price numeric(10,2) NOT NULL
);


ALTER TABLE public.order_items OWNER TO postgres;

--
-- TOC entry 231 (class 1259 OID 16597)
-- Name: order_items_item_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.order_items ALTER COLUMN item_id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.order_items_item_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 226 (class 1259 OID 16511)
-- Name: orders; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.orders (
    order_id integer NOT NULL,
    user_id integer,
    total_amount numeric(10,2),
    order_status character varying(100),
    order_date date,
    delivery_address character varying(200),
    customer_name character varying(100),
    customer_mobile character varying(15),
    customer_email character varying(100)
);


ALTER TABLE public.orders OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 16510)
-- Name: orders_order_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.orders_order_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.orders_order_id_seq OWNER TO postgres;

--
-- TOC entry 5078 (class 0 OID 0)
-- Dependencies: 225
-- Name: orders_order_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.orders_order_id_seq OWNED BY public.orders.order_id;


--
-- TOC entry 228 (class 1259 OID 16532)
-- Name: payments; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.payments (
    payment_id integer NOT NULL,
    order_id integer,
    payment_amount numeric(10,2),
    payment_method character varying(50),
    payment_status character varying(100),
    payment_date date
);


ALTER TABLE public.payments OWNER TO postgres;

--
-- TOC entry 227 (class 1259 OID 16531)
-- Name: payments_payment_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.payments_payment_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.payments_payment_id_seq OWNER TO postgres;

--
-- TOC entry 5079 (class 0 OID 0)
-- Dependencies: 227
-- Name: payments_payment_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.payments_payment_id_seq OWNED BY public.payments.payment_id;


--
-- TOC entry 224 (class 1259 OID 16501)
-- Name: products; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.products (
    product_id integer NOT NULL,
    product_name character varying(100),
    description character varying(200),
    brand character varying(50),
    image character varying(200),
    price numeric(10,2),
    skin_type character varying(50),
    category character varying(50),
    stock integer
);


ALTER TABLE public.products OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 16500)
-- Name: products_product_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.products_product_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.products_product_id_seq OWNER TO postgres;

--
-- TOC entry 5080 (class 0 OID 0)
-- Dependencies: 223
-- Name: products_product_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.products_product_id_seq OWNED BY public.products.product_id;


--
-- TOC entry 222 (class 1259 OID 16491)
-- Name: users; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.users (
    user_id integer NOT NULL,
    user_name character varying(100),
    email character varying(100),
    phone_no bigint,
    address character varying(200),
    password character varying(100),
    status character varying(50),
    security_question character varying(200),
    security_answer character varying(100)
);


ALTER TABLE public.users OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 16490)
-- Name: users_user_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.users_user_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.users_user_id_seq OWNER TO postgres;

--
-- TOC entry 5081 (class 0 OID 0)
-- Dependencies: 221
-- Name: users_user_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.users_user_id_seq OWNED BY public.users.user_id;


--
-- TOC entry 4886 (class 2604 OID 16486)
-- Name: admin admin_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.admin ALTER COLUMN admin_id SET DEFAULT nextval('public.admin_admin_id_seq'::regclass);


--
-- TOC entry 4889 (class 2604 OID 16514)
-- Name: orders order_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.orders ALTER COLUMN order_id SET DEFAULT nextval('public.orders_order_id_seq'::regclass);


--
-- TOC entry 4890 (class 2604 OID 16535)
-- Name: payments payment_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payments ALTER COLUMN payment_id SET DEFAULT nextval('public.payments_payment_id_seq'::regclass);


--
-- TOC entry 4888 (class 2604 OID 16504)
-- Name: products product_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products ALTER COLUMN product_id SET DEFAULT nextval('public.products_product_id_seq'::regclass);


--
-- TOC entry 4887 (class 2604 OID 16494)
-- Name: users user_id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.users ALTER COLUMN user_id SET DEFAULT nextval('public.users_user_id_seq'::regclass);


--
-- TOC entry 5059 (class 0 OID 16483)
-- Dependencies: 220
-- Data for Name: admin; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.admin (admin_id, name, email_id, password) FROM stdin;
1	Admin	admin@glowarena.com	240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9
2	Admin	admin@glowarena.com	240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9
\.


--
-- TOC entry 5069 (class 0 OID 16565)
-- Dependencies: 230
-- Data for Name: category; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.category (category_id, category_name) FROM stdin;
3	Face Wash
4	Serum
5	Moisturizer
6	Sunscreen
7	Body Wash
8	Toner
9	Body Lotion
\.


--
-- TOC entry 5071 (class 0 OID 16598)
-- Dependencies: 232
-- Data for Name: order_items; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.order_items (item_id, order_id, product_id, quantity, price) FROM stdin;
1	1	2	1	314.00
2	1	6	1	299.00
3	1	9	1	495.00
4	2	2	1	314.00
5	2	12	1	445.00
\.


--
-- TOC entry 5065 (class 0 OID 16511)
-- Dependencies: 226
-- Data for Name: orders; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.orders (order_id, user_id, total_amount, order_status, order_date, delivery_address, customer_name, customer_mobile, customer_email) FROM stdin;
1	6	1108.00	Placed	2026-12-10	\N	KP	1234567890	kp@gmail.com
2	6	759.00	Placed	2026-12-10	\N	KP	1234567890	kp@gmail.com
\.


--
-- TOC entry 5067 (class 0 OID 16532)
-- Dependencies: 228
-- Data for Name: payments; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.payments (payment_id, order_id, payment_amount, payment_method, payment_status, payment_date) FROM stdin;
1	1	1108.00	Cash	Paid	2026-12-10
2	2	759.00	Cash	Paid	2026-12-10
\.


--
-- TOC entry 5063 (class 0 OID 16501)
-- Dependencies: 224
-- Data for Name: products; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.products (product_id, product_name, description, brand, image, price, skin_type, category, stock) FROM stdin;
3	2% Salicylic Acid + LHA Face Wash	Mainly for Acne prone skin	Minimalist	\N	248.00	All skin types	Face Wash	45
4	Barrier Repair + Hydrating Gentle Face Wash	Hydrates and supports skin barrier	Dot & Key	\N	308.00	Dry	Face Wash	60
5	Cica Calming Blemish Clearing Gel Face Wash	Gently cleanses excess oil	Dot & Key	\N	214.00	Oily	Face Wash	50
7	Nivea Lemon & Oil Shower Gel	Cleases the skin and leaves it feeling fresh and it has a citrus fragrance.	Nivea	\N	249.00	Normal	Body Wash	35
8	Himalaya Aloe Vera Body Wash	Gently cleanses the skin and refreshes it.	Himalaya	\N	199.00	Dry	Body Wash	40
10	Mamaearth Oil-Free Face Moisturizer	Hydrates the skin without a heavy or greasy feeling.	Mamaearth	\N	299.00	Oily	Moisturizer	30
11	Hyphen 2% Cica Exosomes Oil-Free Moisturizer	Moisturizer with Cica Exosomes and 5% Niacinamide.	Hyphen	\N	425.00	Combination	Moisturizer	25
13	Mamaearth Ultra Light Indian Sunscreen SPF 50	Protects skin against harmful UV rays.	Mamaearth	\N	359.00	All skin types	Sunscreen	35
14	Hyphen Sun Milk 100% Mineral Sunscreen SPF 50 PA++++	It has a light weight sun-milk texture.	Hyphen	\N	649.00	All skin types	Sunscreen	25
15	Hyphen Double Shot Radiance-Lift Serum	Contains 5% Niacinamide, hydrates skin	Hyphen	\N	649.00	All skin types	Serum	45
6	Dove Deeply Nourishing Body Wash	Clenses the skin while helping maintain its softness and moisture.	Dove	\N	299.00	Normal	Body Wash	49
9	72HR Gel Moisturizer + Probiotics	A light weight gel moisturizer, designed to provide long lasting hydration.	Dot & Key	\N	495.00	Combination	Moisturizer	44
2	1% Salicylic Acid Gel Face Wash	Mainly for open pores, oily, and acne-prone skin	The Derma Co	\N	314.00	All skin types	Face Wash	32
12	Vitamin C + E Super Bright Sunscreen SPF 50+ PA++++	Designed to provide broad-spectrum sun protection.	Dot & Key	\N	445.00	All skin types	Sunscreen	39
\.


--
-- TOC entry 5061 (class 0 OID 16491)
-- Dependencies: 222
-- Data for Name: users; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.users (user_id, user_name, email, phone_no, address, password, status, security_question, security_answer) FROM stdin;
3	Pratibha Prajapati	pratibha@gmail.com	9336212377	\N	8bb0cf6eb9b17d0f7d22b456f121257dc1254e1f01665370476383ea776df414	approved	What is your pet's name?	044f4b3501cd8e8131d40c057893f4fdff66bf4032ecae159e0c892a28cf6c8e
4	Anshika	anshika@gmail.com	1212121212	\N	1ea2f89d934cb4a2af0b486736609cf9cb4bdafdc6e946e79aecb02b9d9dceb4	approved	What was your first school's name?	f056885e0e4adccfce09bf52bc13a9f2ff679267b4f02be72379bc73ac5ffdf3
5	Sumit Prajapati	sumit@gmail.com	2345234545	\N	65e84be33532fb784c48129675f9eff3a682b27168c0ea744b2cf58ee02337c5	approved	What was your first school's name?	69552b8b622e64b7573a1ab0c54806b40c5ff17a8e8f1db074abd7e0a1207d93
6	KP	kp@gmail.com	1234567890	\N	8588310a98676af6e22563c1559e1ae20f85950792bdcd0c8f334867c54581cd	approved	What is your favourite colour?	c006c7e3ab14d686f63524136f1ec7c5e553d839bc01c851e4dc9de2bdbfc589
7	Vishal Singh	vishal@gmail.com	7355285374	\N	5994471abb01112afcc18159f6cc74b4f511b99806da59b3caf5a9c173cacfc5	approved	What is your mother's maiden name?	8646802fc86765c994efa10af415181a57edd84e735fc969b214db9b432c4e2e
8	OP	op@gmail.com	1234561234	\N	f236409092ecf7f18c82b81b605fa9dd6ae1d292d8ecb88765d5afa9b3a71e36	rejected	What is your pet's name?	49de576cb9ebe86ab7befc140ac78049ae3f429f4c1654da47f0ee8419e0b5f4
9	op	op1@gmail.com	7355285374	\N	8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92	rejected	What is your pet's name?	cd6357efdd966de8c0cb2f876cc89ec74ce35f0968e11743987084bd42fb8944
\.


--
-- TOC entry 5082 (class 0 OID 0)
-- Dependencies: 219
-- Name: admin_admin_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.admin_admin_id_seq', 2, true);


--
-- TOC entry 5083 (class 0 OID 0)
-- Dependencies: 229
-- Name: category_category_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.category_category_id_seq', 9, true);


--
-- TOC entry 5084 (class 0 OID 0)
-- Dependencies: 231
-- Name: order_items_item_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.order_items_item_id_seq', 5, true);


--
-- TOC entry 5085 (class 0 OID 0)
-- Dependencies: 225
-- Name: orders_order_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.orders_order_id_seq', 2, true);


--
-- TOC entry 5086 (class 0 OID 0)
-- Dependencies: 227
-- Name: payments_payment_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.payments_payment_id_seq', 2, true);


--
-- TOC entry 5087 (class 0 OID 0)
-- Dependencies: 223
-- Name: products_product_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.products_product_id_seq', 15, true);


--
-- TOC entry 5088 (class 0 OID 0)
-- Dependencies: 221
-- Name: users_user_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.users_user_id_seq', 9, true);


--
-- TOC entry 4892 (class 2606 OID 16489)
-- Name: admin admin_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.admin
    ADD CONSTRAINT admin_pkey PRIMARY KEY (admin_id);


--
-- TOC entry 4902 (class 2606 OID 16573)
-- Name: category category_category_name_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.category
    ADD CONSTRAINT category_category_name_key UNIQUE (category_name);


--
-- TOC entry 4904 (class 2606 OID 16571)
-- Name: category category_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.category
    ADD CONSTRAINT category_pkey PRIMARY KEY (category_id);


--
-- TOC entry 4906 (class 2606 OID 16607)
-- Name: order_items order_items_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_items
    ADD CONSTRAINT order_items_pkey PRIMARY KEY (item_id);


--
-- TOC entry 4898 (class 2606 OID 16517)
-- Name: orders orders_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.orders
    ADD CONSTRAINT orders_pkey PRIMARY KEY (order_id);


--
-- TOC entry 4900 (class 2606 OID 16538)
-- Name: payments payments_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payments
    ADD CONSTRAINT payments_pkey PRIMARY KEY (payment_id);


--
-- TOC entry 4896 (class 2606 OID 16509)
-- Name: products products_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.products
    ADD CONSTRAINT products_pkey PRIMARY KEY (product_id);


--
-- TOC entry 4894 (class 2606 OID 16499)
-- Name: users users_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (user_id);


--
-- TOC entry 4908 (class 2606 OID 16539)
-- Name: payments fk_order_id; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.payments
    ADD CONSTRAINT fk_order_id FOREIGN KEY (order_id) REFERENCES public.orders(order_id);


--
-- TOC entry 4907 (class 2606 OID 16518)
-- Name: orders fk_user_id; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.orders
    ADD CONSTRAINT fk_user_id FOREIGN KEY (user_id) REFERENCES public.users(user_id);


--
-- TOC entry 4909 (class 2606 OID 16608)
-- Name: order_items order_items_order_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_items
    ADD CONSTRAINT order_items_order_id_fkey FOREIGN KEY (order_id) REFERENCES public.orders(order_id);


--
-- TOC entry 4910 (class 2606 OID 16613)
-- Name: order_items order_items_product_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.order_items
    ADD CONSTRAINT order_items_product_id_fkey FOREIGN KEY (product_id) REFERENCES public.products(product_id);


-- Completed on 2026-12-10 17:34:06

--
-- PostgreSQL database dump complete
--

\unrestrict T5vx3YvfWRjyi4cZ1WhnpBnHbxiKdjafa0dMNZT0YWdzwPoA8UlbE7vIS6nqdl5

