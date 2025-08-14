create database product_manager;
use product_manager;

create table category
(
    category_id   int primary key auto_increment,
    category_name varchar(70) not null unique,
    description   text,
    status        bit default 1
);




create table product
(
    product_id   int primary key auto_increment,
    product_name varchar(100) not null,
    description  text,
    price        double,
    image_url    varchar(255),
    status       bit default 1,
    created_at   datetime,
    category_id  int          not null,
    CONSTRAINT fk_category FOREIGN KEY (category_id) REFERENCES category (category_id)

);

DELIMITER $$

CREATE PROCEDURE sp_getAllCategory()
BEGIN
SELECT category_id, category_name, description, status
FROM category
ORDER BY category_id DESC;
END$$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_addCategory(
    IN p_name VARCHAR(70),
    IN p_description TEXT
)
BEGIN
INSERT INTO category(category_name, description, status)
VALUES(p_name, p_description, 1);
END$$

DELIMITER ;


DELIMITER $$

CREATE PROCEDURE sp_getCategoryById(
    IN p_id INT
)
BEGIN
SELECT category_id, category_name, description, status
FROM category
WHERE category_id = p_id;
END$$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_updateCategory(
    IN p_id INT,
    IN p_name VARCHAR(70),
    IN p_description TEXT,
    IN p_status BIT
)
BEGIN
UPDATE category
SET category_name = p_name,
    description = p_description,
    status = p_status
WHERE category_id = p_id;
END$$

DELIMITER ;


DELIMITER $$

CREATE PROCEDURE sp_searchCategory(
    IN p_keyword VARCHAR(70)
)
BEGIN
SELECT category_id, category_name, description, status
FROM category
WHERE category_name LIKE CONCAT('%', p_keyword, '%');
END$$

DELIMITER ;

DELIMITER $$

CREATE PROCEDURE sp_deleteCategory(
    IN p_id INT
)
BEGIN
    DECLARE productCount INT;


SELECT COUNT(*) INTO productCount
FROM product
WHERE category_id = p_id;

IF productCount = 0 THEN
DELETE FROM category
WHERE category_id = p_id;
ELSE
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Không thể xóa danh mục đang có sản phẩm';
END IF;
END$$

DELIMITER ;



INSERT INTO category (category_id, category_name, description)
VALUES ('1', 'category1', 'category_des1'),
       ('2', 'category2', 'category_des2'),
       ('3', 'category3', 'category_des3')








