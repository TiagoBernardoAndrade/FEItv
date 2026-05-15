-- FEItv - Execute no pgAdmin com o banco "feitv" selecionado

CREATE TABLE usuario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    senha VARCHAR(100) NOT NULL
);

CREATE TABLE video (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descricao TEXT,
    ano_lancamento INT,
    genero VARCHAR(100),
    tipo VARCHAR(10) NOT NULL CHECK (tipo IN ('FILME', 'SERIE')),
    curtidas INT DEFAULT 0
);

CREATE TABLE filme (
    id INT PRIMARY KEY REFERENCES video(id) ON DELETE CASCADE,
    duracao_minutos INT,
    diretor VARCHAR(150)
);

CREATE TABLE serie (
    id INT PRIMARY KEY REFERENCES video(id) ON DELETE CASCADE,
    numero_temporadas INT,
    numero_episodios INT,
    situacao VARCHAR(30) DEFAULT 'EM_ANDAMENTO'
        CHECK (situacao IN ('EM_ANDAMENTO', 'ENCERRADA', 'CANCELADA'))
);

CREATE TABLE lista_reproducao (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    descricao TEXT,
    usuario_id INT NOT NULL REFERENCES usuario(id) ON DELETE CASCADE
);

CREATE TABLE lista_video (
    lista_id INT REFERENCES lista_reproducao(id) ON DELETE CASCADE,
    video_id INT REFERENCES video(id) ON DELETE CASCADE,
    PRIMARY KEY (lista_id, video_id)
);

CREATE TABLE usuario_curtida (
    usuario_id INT REFERENCES usuario(id) ON DELETE CASCADE,
    video_id INT REFERENCES video(id) ON DELETE CASCADE,
    PRIMARY KEY (usuario_id, video_id)
);

-- ── Filmes ────────────────────────────────────────────────────────────────────
INSERT INTO video (titulo, descricao, ano_lancamento, genero, tipo) VALUES
('Interestelar',         'Astronautas viajam por um buraco de minhoca em busca de um novo lar para a humanidade.',                                   2014, 'Ficção Científica', 'FILME'),
('O Poderoso Chefão',    'A saga da família Corleone, uma das mais poderosas famílias da máfia americana.',                                           1972, 'Drama',             'FILME'),
('Parasita',             'Uma família pobre se infiltra na vida de uma família rica com consequências imprevisíveis.',                                 2019, 'Suspense',          'FILME'),
('O Senhor dos Anéis: A Sociedade do Anel', 'Um hobbit parte em uma jornada épica para destruir um anel mágico e salvar a Terra Média.',             2001, 'Fantasia',          'FILME'),
('Matrix',               'Um hacker descobre que a realidade é uma simulação criada por máquinas.',                                                   1999, 'Ficção Científica', 'FILME'),
('Clube da Luta',        'Um homem insatisfeito com sua vida cria um clube de luta clandestino com um estranho vendedor de sabão.',                   1999, 'Drama',             'FILME'),
('Coringa',              'A origem do maior vilão do Batman, um comediante fracassado que enlouquece após uma série de tragédias.',                   2019, 'Drama',             'FILME'),
('Vingadores: Ultimato', 'Os heróis sobreviventes se unem em uma última tentativa de reverter o estalo de Thanos.',                                   2019, 'Ação',              'FILME'),
('Cidade de Deus',       'A história de jovens que crescem no crime nas favelas do Rio de Janeiro nos anos 70 e 80.',                                 2002, 'Drama',             'FILME'),
('Oppenheimer',          'A história do físico que liderou o projeto de desenvolvimento da primeira bomba atômica.',                                  2023, 'Drama',             'FILME'),
('Duna',                 'O filho de uma família nobre assume o controle do planeta deserto mais importante do universo.',                             2021, 'Ficção Científica', 'FILME'),
('Top Gun: Maverick',    'Maverick retorna para treinar novos pilotos em uma das missões mais perigosas já realizadas.',                               2022, 'Ação',              'FILME');

INSERT INTO filme (id, duracao_minutos, diretor) VALUES
(1,  169, 'Christopher Nolan'),
(2,  175, 'Francis Ford Coppola'),
(3,  132, 'Bong Joon-ho'),
(4,  178, 'Peter Jackson'),
(5,  136, 'Lana Wachowski'),
(6,  139, 'David Fincher'),
(7,  122, 'Todd Phillips'),
(8,  181, 'Anthony Russo'),
(9,  130, 'Fernando Meirelles'),
(10, 180, 'Christopher Nolan'),
(11, 155, 'Denis Villeneuve'),
(12, 131, 'Joseph Kosinski');

-- ── Séries ───────────────────────────────────────────────────────────────────
INSERT INTO video (titulo, descricao, ano_lancamento, genero, tipo) VALUES
('Breaking Bad',      'Um professor de química diagnosticado com câncer se torna fabricante de metanfetamina.',                            2008, 'Drama',             'SERIE'),
('Stranger Things',   'Um grupo de amigos enfrenta forças sobrenaturais e experimentos secretos do governo em sua cidade.',                2016, 'Ficção Científica', 'SERIE'),
('Game of Thrones',   'Famílias nobres travam uma guerra pelo controle do Trono de Ferro dos Sete Reinos de Westeros.',                    2011, 'Fantasia',          'SERIE'),
('The Last of Us',    'Um sobrevivente endurece e protege uma jovem imune em um mundo pós-apocalíptico dominado por fungos.',              2023, 'Ficção Científica', 'SERIE'),
('Dark',              'Quatro famílias de uma pequena cidade alemã descobrem uma conspiração temporal que dura gerações.',                  2017, 'Suspense',          'SERIE'),
('Chernobyl',         'A série retrata os eventos do desastre nuclear de 1986 e a batalha para conter a catástrofe.',                      2019, 'Drama',             'SERIE'),
('The Bear',          'Um chef de alta gastronomia retorna a Chicago para administrar o sanduíche da família após uma tragédia.',           2022, 'Drama',             'SERIE'),
('Severance',         'Funcionários de uma empresa se submetem a um procedimento que divide suas memórias pessoais das profissionais.',    2022, 'Suspense',          'SERIE'),
('Peaky Blinders',    'Uma gangue de Birmingham no pós-Primeira Guerra Mundial busca poder e riqueza sob liderança da família Shelby.',    2013, 'Drama',             'SERIE'),
('The Witcher',       'Um caçador de monstros luta para encontrar seu lugar num mundo em que humanos e bestas são igualmente perigosos.',  2019, 'Fantasia',          'SERIE');

INSERT INTO serie (id, numero_temporadas, numero_episodios, situacao) VALUES
(13, 5, 62,  'ENCERRADA'),
(14, 4, 34,  'EM_ANDAMENTO'),
(15, 8, 73,  'ENCERRADA'),
(16, 2, 18,  'EM_ANDAMENTO'),
(17, 3, 26,  'ENCERRADA'),
(18, 1,  5,  'ENCERRADA'),
(19, 3, 28,  'EM_ANDAMENTO'),
(20, 3, 27,  'EM_ANDAMENTO'),
(21, 6, 36,  'ENCERRADA'),
(22, 4, 32,  'EM_ANDAMENTO');
