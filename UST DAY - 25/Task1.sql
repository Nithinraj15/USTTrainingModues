CREATE TABLE Products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10, 2),
    stock_quantity INT
);
	

INSERT INTO Products (product_id ,product_name ,category, price,stock_quantity) 
values (101,'Smart-Watch','Gadgets',7999.99,3),
(102,'Pencil','Stationery',10.00,50),
(104,'Washing-Machine','HomeAppliances',24500.79,23);
   

update Products set price = 12.34, stock_quantity = 48 
where product_id = 102;


delete from Products where product_id = 104;

select*from Products;
