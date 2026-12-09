-- 100 authors, 2 books each (H2 SYSTEM_RANGE generates the rows)
INSERT INTO author (id, name) SELECT X, 'Author ' || X FROM SYSTEM_RANGE(1, 100);
INSERT INTO book (id, title, author_id) SELECT X, 'Book ' || X, ((X - 1) / 2) + 1 FROM SYSTEM_RANGE(1, 200);
