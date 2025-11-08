
-- =========================================
-- DATOS INICIALES DE CATEGORÍAS
-- =========================================
INSERT INTO categorias (nombreCategoria) VALUES
('Corte'),
('Barba'),
('Cejas'),
('Tinte');

-- =========================================
-- DATOS PARA SERVICIOS
-- =========================================
INSERT INTO servicios (nombre, descripcion, precio, tiempo_duracion, disponible, imagen, barberos, idCategoria)
VALUES
-- ====== CATEGORÍA 1: CORTES ======
('Corte Clasico Ejecutivo', 'Estilo tradicional con acabado profesional, ideal para oficina o eventos formales.', 18000, 30, TRUE, 'Corte De Pelo Quiff.jpg', 'Juan,Pedro', 1),
('Corte Degradado Medio', 'Fade intermedio con definicion en contornos, incluye lavado y styling.', 20000, 40, TRUE, 'corte2.jpg', 'Juan,Carlos', 1),
('Corte en Tijera Premium', 'Corte completo realizado solo con tijera para un acabado natural y pulido.', 22000, 35, TRUE, 'Corte3.jpg', 'Pedro', 1),
('Corte Juvenil Moderno', 'Diseño moderno con degradado bajo, perfecto para estilos urbanos.', 18000, 30, TRUE, 'corte4.jpg', 'Juan,Carlos', 1),
('Corte Militar', 'Corte rápido y limpio con máquina, ideal para quienes buscan practicidad.', 15000, 25, TRUE, 'corte5.jpeg', 'Carlos', 1),
('Corte con Diseño', 'Corte personalizado con líneas o figuras a eleccion del cliente.', 25000, 45, TRUE, 'corte6.jpg', 'Pedro,Juan', 1),

-- ====== CATEGORÍA 2: BARBA ======
('Afeitado con Toalla Caliente', 'Afeitado completo con preparación de piel, toalla caliente y balsamo hidratante.', 12000, 25, TRUE, 'barba1.webp', 'Pedro', 2),
('Perfilado de Barba Clásico', 'Diseño de barba con navaja, incluye limpieza facial ligera.', 13000, 20, TRUE, 'barba2.jpg', 'Pedro', 2),
('Afeitado Premium', 'Afeitado con productos de alta gama, incluye exfoliacion y toalla caliente.', 18000, 30, TRUE, 'barba3.webp', 'Juan', 2),
('Afeitado con Espuma Natural', 'Uso de espuma orgánica para piel sensible y acabado perfecto.', 15000, 25, TRUE, 'barba4.jpg', 'Carlos', 2),
('Diseño de Barba Completa', 'Moldeado de barba completa con precisión profesional.', 16000, 30, TRUE, 'barba5.jpg', 'Pedro,Carlos', 2),
('Alineado de Barba', 'Mantenimiento rápido para definir contornos sin rasurar por completo.', 10000, 15, TRUE, 'barba6.jpg', 'Martin', 2),

-- ====== CATEGORÍA 3: CEJAS ======
('Perfilado de Cejas', 'Diseño y limpieza de cejas con navaja o pinza.', 8000, 15, TRUE, 'cejas1.jpg', 'Maria', 3),
('Cejas Naturales', 'Moldeado suave para mantener la forma natural de las cejas.', 9000, 15, TRUE, 'cejas2.jpg', 'Maria', 3),
('Depilación de Cejas con Cera', 'Eliminacion de vello con cera caliente para un acabado limpio y duradero.', 10000, 20, TRUE, 'cejas3.jpg', 'Maria', 3),
('Diseño de Cejas Masculinas', 'Perfilado discreto para hombres, manteniendo el aspecto natural.', 9000, 15, TRUE, 'cejas4.jpg', 'Carlos', 3),
('Cejas con Henna', 'Tinte temporal para dar forma y color a las cejas.', 12000, 25, TRUE, 'cejas5.jpg', 'Maria', 3),
('Cejas Perfectas Deluxe', 'Disenio completo con tinte, depilacion y peinado.', 15000, 30, TRUE, 'cejas6.jpg', 'Maria', 3),

-- ====== CATEGORÍA 4: TINTE ======
('Tinte de Cabello', 'Aplicación de tinte profesional para cambio o retoque de color.', 35000, 60, TRUE, 'tinte1.jpg', 'Carlos,Juan', 4),
('Tinte en Mechas', 'Coloración parcial tipo mechas con acabado natural.', 40000, 70, TRUE, 'tinte2.webp', 'Juan', 4),
('Tinte Fantasía', 'Aplicación de colores vivos o combinados para estilos creativos.', 45000, 80, TRUE, 'tinte3.jpg', 'Carlos', 4),
('Tinte con Hidratacion', 'Coloración acompañada de tratamiento hidratante para mantener el brillo.', 38000, 65, TRUE, 'tinte4.jpg', 'Pedro', 4),
('Retoque de Raices', 'Aplicacion de tinte en raíces para mantener un color uniforme.', 30000, 50, TRUE, 'tinte5.jpg', 'Maria', 4),
('Tinte Total Premium', 'Cobertura completa con productos sin amoniaco para un acabado natural.', 42000, 70, TRUE, 'tinte6.jpg', 'Carlos,Juan', 4);
