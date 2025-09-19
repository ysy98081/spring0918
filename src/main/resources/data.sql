-- -- team 데이터 추가
-- insert into team (name) values ('FC 서울');
-- insert into team (name) values ('FC 부산');
-- insert into team (name) values ('토트넘');
--
-- -- member 데이터 추가
-- insert into member (name, team_id) values ('홍길동', 1);
-- insert into member (name, team_id) values ('김철수', 2);
-- insert into member (name, team_id) values ('이영희', 3);
-- insert into member (name, team_id) values ('손흥민', 3);


-- Subscription 데이터 추가
insert into Subscription (name) values ('NAVER');
insert into Subscription (name) values ('NETFLIX');
insert into Subscription (name) values ('MELON');

-- member 데이터 추가
insert into member (name, subscription_id) values ('홍길동', 1);
insert into member (name, subscription_id) values ('김철수', 2);
insert into member (name, subscription_id) values ('이영희', 3);
insert into member (name, subscription_id) values ('손흥민', 3);


-- ORDERS  데이터 추가
insert into ORDERS (name, number) values ('홍길동', '010-1234-1234');
insert into ORDERS (name, number) values ('김철수', '010-1111-1111');
insert into ORDERS (name, number) values ('이영희', '010-2222-2222');

-- PRODUCT 데이터 추가
insert into PRODUCT (name, count, order_id) values ('해리포터', 1, 1);
insert into PRODUCT (name, count, order_id) values ('나니아연대기', 2, 2);
insert into PRODUCT (name, count, order_id) values ('셜록홈즈', 2, 3);

-- DELIVERY 데이터 추가
insert into DELIVERY (address, order_id) values ('용인', 1);
insert into DELIVERY (address, order_id) values ('수원', 2);
insert into DELIVERY (address, order_id) values ('부산', 3);