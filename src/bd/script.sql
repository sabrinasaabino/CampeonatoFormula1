CREATE SCHEMA IF NOT EXISTS `automobilismo`
DEFAULT CHARACTER SET utf8mb4;

USE `automobilismo`;

CREATE TABLE IF NOT EXISTS `equipe` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `descricao` VARCHAR(45) NOT NULL,
    PRIMARY KEY (`codigo`),
    UNIQUE (`descricao`)
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `campeonato` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `descricao` VARCHAR(100) NOT NULL,
    `temporada` INT NOT NULL,
    PRIMARY KEY (`codigo`)
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `circuito` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `nome` VARCHAR(100) NOT NULL,
    `pais` VARCHAR(60) NOT NULL,
    PRIMARY KEY (`codigo`)
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `piloto` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `nome` VARCHAR(100) NOT NULL,
    `numero` INT NOT NULL,
    `codigo_equipe` INT NOT NULL,

    PRIMARY KEY (`codigo`),
    UNIQUE (`numero`),

    INDEX `fk_piloto_equipe_idx`
        (`codigo_equipe` ASC),

    CONSTRAINT `fk_piloto_equipe`
        FOREIGN KEY (`codigo_equipe`)
        REFERENCES `equipe` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `veiculo` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `identificacao` VARCHAR(100) NOT NULL,
    `codigo_equipe` INT NOT NULL,

    PRIMARY KEY (`codigo`),

    INDEX `fk_veiculo_equipe_idx`
        (`codigo_equipe` ASC),

    CONSTRAINT `fk_veiculo_equipe`
        FOREIGN KEY (`codigo_equipe`)
        REFERENCES `equipe` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `corrida` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `etapa` INT NOT NULL,
    `data_corrida` DATE NOT NULL,
    `codigo_campeonato` INT NOT NULL,
    `codigo_circuito` INT NOT NULL,

    PRIMARY KEY (`codigo`),

    UNIQUE (`codigo_campeonato`, `etapa`),

    INDEX `fk_corrida_campeonato_idx`
        (`codigo_campeonato` ASC),

    INDEX `fk_corrida_circuito_idx`
        (`codigo_circuito` ASC),

    CONSTRAINT `fk_corrida_campeonato`
        FOREIGN KEY (`codigo_campeonato`)
        REFERENCES `campeonato` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION,

    CONSTRAINT `fk_corrida_circuito`
        FOREIGN KEY (`codigo_circuito`)
        REFERENCES `circuito` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `resultado` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `codigo_corrida` INT NOT NULL,
    `codigo_piloto` INT NOT NULL,
    `codigo_veiculo` INT NOT NULL,
    `posicao` INT NOT NULL,
    `situacao` VARCHAR(20) NOT NULL,

    PRIMARY KEY (`codigo`),

    UNIQUE (`codigo_corrida`, `codigo_piloto`),
    UNIQUE (`codigo_corrida`, `codigo_veiculo`),

    INDEX `fk_resultado_corrida_idx`
        (`codigo_corrida` ASC),

    INDEX `fk_resultado_piloto_idx`
        (`codigo_piloto` ASC),

    INDEX `fk_resultado_veiculo_idx`
        (`codigo_veiculo` ASC),

    CONSTRAINT `fk_resultado_corrida`
        FOREIGN KEY (`codigo_corrida`)
        REFERENCES `corrida` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION,

    CONSTRAINT `fk_resultado_piloto`
        FOREIGN KEY (`codigo_piloto`)
        REFERENCES `piloto` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION,

    CONSTRAINT `fk_resultado_veiculo`
        FOREIGN KEY (`codigo_veiculo`)
        REFERENCES `veiculo` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `volta` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `codigo_resultado` INT NOT NULL,
    `numero` INT NOT NULL,
    `tempo_ms` INT NOT NULL,

    PRIMARY KEY (`codigo`),

    UNIQUE (`codigo_resultado`, `numero`),

    INDEX `fk_volta_resultado_idx`
        (`codigo_resultado` ASC),

    CONSTRAINT `fk_volta_resultado`
        FOREIGN KEY (`codigo_resultado`)
        REFERENCES `resultado` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION
)
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `penalidade` (
    `codigo` INT NOT NULL AUTO_INCREMENT,
    `codigo_resultado` INT NOT NULL,
    `descricao` VARCHAR(150) NOT NULL,
    `segundos` INT NOT NULL,

    PRIMARY KEY (`codigo`),

    INDEX `fk_penalidade_resultado_idx`
        (`codigo_resultado` ASC),

    CONSTRAINT `fk_penalidade_resultado`
        FOREIGN KEY (`codigo_resultado`)
        REFERENCES `resultado` (`codigo`)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION
)
ENGINE = InnoDB;


USE `automobilismo`;

SHOW TABLES;

DESCRIBE equipe;

