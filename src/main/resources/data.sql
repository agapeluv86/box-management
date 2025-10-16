-- BOXES
INSERT INTO BOX (id, txref, weight_limit, battery_capacity, state)
VALUES 
(1, 'BOX001', 500, 90, 'IDLE'),
(2, 'BOX002', 400, 80, 'LOADING'),
(3, 'BOX003', 350, 65, 'LOADED'),
(4, 'BOX004', 300, 40, 'DELIVERING'),
(5, 'BOX005', 200, 30, 'RETURNING'),
(6, 'BOX006', 450, 95, 'DELIVERED'),

-- LOW BATTERY (should not allow LOADING)
(7, 'BOX007', 400, 20, 'LOADING'),

-- OVERWEIGHT (items exceed weight limit)
(8, 'BOX008', 200, 90, 'IDLE');

-- ITEMS
INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_1', 50, 'ITEM_001', 1),
('item_2', 60, 'ITEM_002', 1),
('item_3', 80, 'ITEM_003', 1),
('item_4', 90, 'ITEM_004', 1),
('item_5', 100, 'ITEM_005', 1);

INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_A1', 40, 'ITEM_A01', 2),
('item_A2', 70, 'ITEM_A02', 2),
('item_A3', 60, 'ITEM_A03', 2),
('item_A4', 80, 'ITEM_A04', 2),
('item_A5', 90, 'ITEM_A05', 2);

INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_X1', 50, 'ITEM_X01', 3),
('item_X2', 60, 'ITEM_X02', 3),
('item_X3', 70, 'ITEM_X03', 3),
('item_X4', 80, 'ITEM_X04', 3),
('item_X5', 90, 'ITEM_X05', 3);

INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_B1', 40, 'ITEM_B01', 4),
('item_B2', 60, 'ITEM_B02', 4),
('item_B3', 50, 'ITEM_B03', 4),
('item_B4', 70, 'ITEM_B04', 4),
('item_B5', 80, 'ITEM_B05', 4);

INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_C1', 30, 'ITEM_C01', 5),
('item_C2', 40, 'ITEM_C02', 5),
('item_C3', 50, 'ITEM_C03', 5),
('item_C4', 30, 'ITEM_C04', 5),
('item_C5', 40, 'ITEM_C05', 5);

INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_D1', 60, 'ITEM_D01', 6),
('item_D2', 70, 'ITEM_D02', 6),
('item_D3', 80, 'ITEM_D03', 6),
('item_D4', 90, 'ITEM_D04', 6),
('item_D5', 100, 'ITEM_D05', 6);

-- LOW BATTERY BOX ITEMS (battery = 20%)
INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_E1', 50, 'ITEM_E01', 7),
('item_E2', 50, 'ITEM_E02', 7),
('item_E3', 60, 'ITEM_E03', 7);

-- OVERWEIGHT BOX ITEMS (weight > 200)
INSERT INTO ITEM (name, weight, code, box_id) VALUES
('item_F1', 100, 'ITEM_F01', 8),
('item_F2', 120, 'ITEM_F02', 8);
