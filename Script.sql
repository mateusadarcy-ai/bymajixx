create database bymajixx;

use bymajixx;
 
INSERT INTO roles (rol, descripcion) VALUES
('ROLE_ADMIN', 'Administrador general con acceso total a la configuración, usuarios y reportes del sistema'),
('ROLE_VETERINARIO', 'Médico veterinario autorizado para gestionar consultas, diagnósticos, fórmulas y cirugías'),
('ROLE_AUXILIAR', 'Personal de apoyo operativo para recepción, agenda de citas, peluquería y ventas de almacén'),
('ROLE_CLIENTE', 'Propietario de mascota con acceso a su historial clínico, citas y compras');
 
INSERT INTO tipos_trabajador (nom_tipo_tra, rol_id) VALUES
    ('Manicurista', 1),
    ('Persona especializada en depilaciones', 2),
    ('lashista', 3);
 
 
INSERT INTO tipo_cliente (id,nomtipo) VALUES
(1,'Natural'),
(2,'Juridico'),
(3,'VIP');
 
INSERT INTO localidades (codigo, nombre) VALUES
('01', 'Usaquén'),
('02', 'Chapinero'),
('03', 'Santa Fe'),
('04', 'San Cristóbal'),
('05', 'Usme'),
('06', 'Tunjuelito'),
('07', 'Bosa'),
('08', 'Kennedy'),
('09', 'Fontibón'),
('10', 'Engativá'),
('11', 'Suba'),
('12', 'Barrios Unidos'),
('13', 'Teusaquillo'),
('14', 'Los Mártires'),
('15', 'Antonio Nariño'),
('16', 'Puente Aranda'),
('17', 'La Candelaria'),
('18', 'Rafael Uribe Uribe'),
('19', 'Ciudad Bolívar'),
('20', 'Sumapaz');
 
INSERT INTO barrios (codigo, nombre, localidad_codigo) VALUES
('01', 'Cedritos', '01'),
('02', 'Santa Bárbara', '01'),
('03', 'Verbenal', '01'),
('04', 'Chicó Norte', '02'),
('05', 'El Retiro', '02'),
('06', 'Quinta Camacho', '02'),
('07', 'Las Nieves', '03'),
('08', 'La Macarena', '03'),
('09', '20 de Julio', '04'),
('10', 'Los Libertadores', '04'),
('11', 'Yomasa', '05'),
('12', 'Comuneros', '05'),
('13', 'Venecia', '06'),
('14', 'San Carlos', '06'),
('15', 'El Porvenir', '07'),
('16', 'Apogeo', '07'),
('17', 'Castilla', '08'),
('18', 'Timiza', '08'),
('19', 'Patio Bonito', '08'),
('20', 'Modelia', '09'),
('21', 'Hayuelos', '09'),
('22', 'Minuto de Dios', '10'),
('23', 'Boyacá Real', '10'),
('24', 'Las Ferias', '10'),
('25', 'Niza', '11'),
('26', 'La Gaitana', '11'),
('27', 'Prado Veraniego', '11'),
('28', '7 de Agosto', '12'),
('29', 'Los Alcázares', '12'),
('30', 'La Soledad', '13'),
('31', 'Galerías', '13'),
('32', 'Palermo', '13'),
('33', 'Samper Mendoza', '14'),
('34', 'Voto Nacional', '14'),
('35', 'Restrepo', '15'),
('36', 'Ciudad Jardín', '15'),
('37', 'Muzú', '16'),
('38', 'Ciudad Montes', '16'),
('39', 'Belén', '17'),
('40', 'Egipto', '17'),
('41', 'Quiroga', '18'),
('42', 'Marruecos', '18'),
('43', 'Lucero', '19'),
('44', 'Ismael Perdomo', '19'),
('45', 'San Juan de Sumapaz', '20'),
('46', 'Nazareth', '20');
