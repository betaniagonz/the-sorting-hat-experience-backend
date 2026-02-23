-- Seed de casas (H2 usa data.sql con defer-datasource-initialization)
INSERT INTO house (name, color_primary, color_secondary, description) VALUES
('Gryffindor', '#c41e3a', '#ffd700', 'Valentía, osadía y caballerosidad'),
('Hufflepuff', '#ffd700', '#000000', 'Lealtad, paciencia y trabajo duro'),
('Ravenclaw', '#0e1a40', '#946b2d', 'Inteligencia, sabiduría y creatividad'),
('Slytherin', '#1a472a', '#c0c0c0', 'Ambición, astucia y determinación');

-- Seed de varitas por casa (1=Gryffindor, 2=Hufflepuff, 3=Ravenclaw, 4=Slytherin)
INSERT INTO wand (wood_type, core_type, compatible_house_id, description) VALUES
('Roble', 'Nervio de Dragón', 1, 'Varita de roble, ideal para magos valientes.'),
('Fresno', 'Fibra de Corazón de Dragón', 2, 'Varita de fresno, leal a su dueño.'),
('Avellano', 'Fibra de Corazón de Dragón', 2, 'Varita de avellano, pacífica y constante.'),
('Ébano', 'Pelo de Unicornio', 3, 'Varita de ébano, para mentes brillantes.'),
('Tejo', 'Pluma de Fénix', 4, 'La varita de tejo elige a su dueño. Famosamente conocida.');
