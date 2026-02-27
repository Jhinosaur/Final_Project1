DROP TABLE IF EXISTS location_test_cases;

CREATE TABLE location_test_cases (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     area VARCHAR(255),
                                     expected_min_results INT
);

INSERT INTO location_test_cases (area, expected_min_results)
VALUES
    ('ვაკე', 2),
    ('საბურთალო', 2),
    ('Batumi', 1),
    ('გლდანი', 1);