-- ═══════════════════════════════════════════════════════
--  SpringEduManager — datos iniciales (data.sql)
--  Spring Boot ejecuta este archivo tras crear el esquema
-- ═══════════════════════════════════════════════════════

-- Usuarios del sistema
INSERT INTO app_user (username, password, role, enabled)
VALUES
  ('admin',    '{noop}admin123',      'ROLE_ADMIN', true),
  ('prof1',    '{noop}profesor123',   'ROLE_ADMIN', true),
  ('maria',    '{noop}estudiante123', 'ROLE_USER',  true),
  ('carlos',   '{noop}estudiante123', 'ROLE_USER',  true),
  ('ana',      '{noop}estudiante123', 'ROLE_USER',  true);

-- Cursos
INSERT INTO curso (nombre, descripcion, creditos, activo)
VALUES
  ('Fundamentos de Programación',  'Lógica y algoritmos con Java',          4, true),
  ('Programación Orientada a Objetos', 'POO con Java y patrones de diseño', 4, true),
  ('Desarrollo Web con Spring',    'Spring Boot, MVC, JPA y REST',          5, true),
  ('Bases de Datos Relacionales',  'SQL, normalización y JDBC',             3, true),
  ('Infraestructura y DevOps',     'Docker, CI/CD y despliegue',            3, true);

-- Estudiantes
INSERT INTO estudiante (nombre, apellido, email, rut, activo)
VALUES
  ('María',   'González', 'maria@bootcamp.cl',   '12.345.678-9', true),
  ('Carlos',  'Torres',   'carlos@bootcamp.cl',  '13.456.789-0', true),
  ('Ana',     'Ramírez',  'ana@bootcamp.cl',      '14.567.890-1', true),
  ('Pedro',   'Soto',     'pedro@bootcamp.cl',   '15.678.901-2', true),
  ('Lucía',   'Vidal',    'lucia@bootcamp.cl',   '16.789.012-3', true);

-- Inscripciones (curso_id, estudiante_id)
INSERT INTO inscripcion (curso_id, estudiante_id, fecha_inscripcion)
VALUES
  (1, 1, '2024-03-01'), (1, 2, '2024-03-01'), (1, 3, '2024-03-01'),
  (2, 1, '2024-03-01'), (2, 4, '2024-03-01'),
  (3, 2, '2024-03-01'), (3, 3, '2024-03-01'), (3, 5, '2024-03-01'),
  (4, 1, '2024-03-01'), (4, 2, '2024-03-01'),
  (5, 3, '2024-03-01'), (5, 4, '2024-03-01'), (5, 5, '2024-03-01');

-- Evaluaciones
INSERT INTO evaluacion (titulo, descripcion, puntaje_maximo, curso_id)
VALUES
  ('Tarea 1 — Variables y Tipos',    'Ejercicios básicos de Java',          100, 1),
  ('Examen Parcial',                 'Algoritmos y estructuras de control', 100, 1),
  ('Proyecto Final',                 'Aplicación de consola funcional',     100, 1),
  ('Práctica POO',                   'Clases, herencia y polimorfismo',     100, 2),
  ('Examen Spring MVC',              'Controladores y vistas Thymeleaf',    100, 3),
  ('Proyecto REST API',              'CRUD con Spring Boot y JPA',          100, 3);

-- Notas (evaluacion_id, estudiante_id, nota)
INSERT INTO nota (evaluacion_id, estudiante_id, nota, fecha)
VALUES
  (1, 1, 92.0, '2024-03-15'), (1, 2, 78.0, '2024-03-15'), (1, 3, 85.0, '2024-03-15'),
  (2, 1, 88.0, '2024-04-10'), (2, 2, 65.0, '2024-04-10'), (2, 3, 91.0, '2024-04-10'),
  (3, 1, 95.0, '2024-05-20'), (3, 2, 72.0, '2024-05-20'),
  (4, 1, 87.0, '2024-04-05'), (4, 4, 80.0, '2024-04-05'),
  (5, 2, 90.0, '2024-04-20'), (5, 3, 83.0, '2024-04-20'), (5, 5, 77.0, '2024-04-20');
