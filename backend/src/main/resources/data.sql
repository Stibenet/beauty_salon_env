-- Вставляем тестового администратора (пароль: encoded 'admin123' через BCrypt)
-- Для простоты примера, я вставлю хешированный пароль 'admin123' с 10 раундами BCrypt (для BCrypt $2a$10$)
-- BCrypt хеш для 'admin123': $2a$10$... (используйте онлайн генератор или код для получения хеша)
INSERT INTO users (email, password, role) VALUES
                                              ('admin@example.com', '$2a$12$7VdpbSRRm8ZJDF.ovaIc9e59axF73xem3ym/M.xC/j0Vt6xE8PDpC', 'ADMIN'), -- пароль: password123
                                              ('user1@example.com', '$2a$12$7VdpbSRRm8ZJDF.ovaIc9e59axF73xem3ym/M.xC/j0Vt6xE8PDpC', 'USER'), -- пароль: password123
                                              ('user2@example.com', '$2a$12$7VdpbSRRm8ZJDF.ovaIc9e59axF73xem3ym/M.xC/j0Vt6xE8PDpC', 'USER'); -- пароль: password123

-- Вставляем тестовые слоты времени (например, на 21 ноября 2025)
-- Убедитесь, что формат даты соответствует формату вашей БД (PostgreSQL обычно принимает ISO 8601)
INSERT INTO time_slots (start_time, end_time, is_booked, booked_by_user_id) VALUES
                                                                                ('2025-11-21T10:00:00', '2025-11-21T11:00:00', false, NULL),
                                                                                ('2025-11-21T11:00:00', '2025-11-21T12:00:00', false, NULL),
                                                                                ('2025-11-21T12:00:00', '2025-11-21T13:00:00', false, NULL),
                                                                                ('2025-11-21T14:00:00', '2025-11-21T15:00:00', true, 2), -- забронирован пользователем user1
                                                                                ('2025-11-21T15:00:00', '2025-11-21T16:00:00', false, NULL);

-- Вставляем тестовую запись (appointment) для проверки связи
-- Пользователь 2 (user1@example.com) записался на слот 4
-- (ID записи будет сгенерирован автоматически, остальные поля указываем)
-- Нам нужно вручную указать user_id и time_slot_id, соответствующие записям выше
-- ВНИМАНИЕ: Если вы используете ddl-auto: create, ID могут начинаться с 1. Если update, и таблицы были, ID могут быть другими.
-- В этом примере предполагаем, что ID будут 1, 2, 3... для users и time_slots.
-- Вставим запись только если слот 4 (ID=4) и пользователь 2 (ID=2) существуют.
-- !! ВАЖНО !!: Использование INSERT INTO ... SELECT позволяет избежать жёсткого кодирования ID, но в data.sql это сложнее.
-- В реальности, для сложных связей лучше использовать ApplicationRunner.
-- Для простоты в этом примере будем использовать жёстко заданные ID, понимая, что это хрупко при ddl-auto: update.
-- ПРЕДПОЛАГАЕМ: ID юзера user1@example.com = 2, ID time_slot = 4
-- INSERT INTO appointments (user_id, time_slot_id) VALUES (2, 4);
-- Лучше использовать INSERT ... ON CONFLICT DO NOTHING (PostgreSQL) или игнорировать ошибки, если связи нет.
-- Или не вставлять appointments в data.sql, а создать их через ApplicationRunner.
-- Оставим пока без appointments в data.sql.

-- (Опционально) Вставляем ещё один забронированный слот
INSERT INTO time_slots (start_time, end_time, is_booked, booked_by_user_id) VALUES
    ('2025-11-22T10:00:00', '2025-11-22T11:00:00', true, 3); -- забронирован пользователем user2
