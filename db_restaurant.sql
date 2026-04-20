-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1:3306
-- Généré le : mer. 15 avr. 2026 à 02:48
-- Version du serveur : 8.4.7
-- Version de PHP : 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `db_restaurant`
--

-- --------------------------------------------------------

--
-- Structure de la table `client`
--

DROP TABLE IF EXISTS `client`;
CREATE TABLE IF NOT EXISTS `client` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(50) DEFAULT NULL,
  `prenom` varchar(50) DEFAULT NULL,
  `telephone` varchar(15) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb3;

--
-- Déchargement des données de la table `client`
--

INSERT INTO `client` (`id`, `nom`, `prenom`, `telephone`) VALUES
(1, 'NDIAYE', 'Amady', '775011208'),
(2, 'SECK', 'Andel Pierre Seck', '774321457');

-- --------------------------------------------------------

--
-- Structure de la table `commande`
--

DROP TABLE IF EXISTS `commande`;
CREATE TABLE IF NOT EXISTS `commande` (
  `id` int NOT NULL AUTO_INCREMENT,
  `date_commande` datetime DEFAULT NULL,
  `total` double DEFAULT '0',
  `id_table` int DEFAULT NULL,
  `id_client` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `id_table` (`id_table`),
  KEY `id_client` (`id_client`)
) ENGINE=MyISAM AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb3;

--
-- Déchargement des données de la table `commande`
--

INSERT INTO `commande` (`id`, `date_commande`, `total`, `id_table`, `id_client`) VALUES
(1, '2026-04-29 23:41:49', 5000, 1, 1),
(2, '2026-04-27 23:47:56', 5000, 1, 1),
(3, '2026-04-27 23:47:57', 0, 2, 2),
(4, NULL, 5000, 1, 1),
(5, NULL, 5500, 1, 1),
(6, NULL, 6700, 2, 1);

-- --------------------------------------------------------

--
-- Structure de la table `ligne_commande`
--

DROP TABLE IF EXISTS `ligne_commande`;
CREATE TABLE IF NOT EXISTS `ligne_commande` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_commande` int DEFAULT NULL,
  `id_produit` int DEFAULT NULL,
  `quantite` int DEFAULT NULL,
  `sous_total` double DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `id_commande` (`id_commande`),
  KEY `id_produit` (`id_produit`)
) ENGINE=MyISAM AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb3;

--
-- Déchargement des données de la table `ligne_commande`
--

INSERT INTO `ligne_commande` (`id`, `id_commande`, `id_produit`, `quantite`, `sous_total`) VALUES
(1, 1, 1, 2, 2500),
(2, 1, 1, 1, 5000),
(3, 4, 2, 1, 2500),
(4, 4, 3, 1, 2500),
(5, 5, 2, 1, 2500),
(6, 5, 9, 1, 1200),
(7, 5, 6, 1, 1800),
(8, 6, 9, 1, 1200),
(9, 6, 11, 1, 500),
(10, 6, 15, 1, 5000);

-- --------------------------------------------------------

--
-- Structure de la table `produit`
--

DROP TABLE IF EXISTS `produit`;
CREATE TABLE IF NOT EXISTS `produit` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) DEFAULT NULL,
  `prix` double DEFAULT NULL,
  `categorie` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb3;

--
-- Déchargement des données de la table `produit`
--

INSERT INTO `produit` (`id`, `nom`, `prix`, `categorie`) VALUES
(1, '0', 2500, 'Plat'),
(2, 'Yassa', 2500, 'Plat'),
(3, 'Thieboudienne', 2500, 'Plat'),
(4, 'Thieboudienne Rouge', 2500, 'Plat'),
(5, 'Yassa Poulet', 2000, 'Plat'),
(6, 'Mafé Viande', 1800, 'Plat'),
(7, 'Soupou Kandja', 2500, 'Plat'),
(8, 'Pastels (10 pièces)', 1000, 'Entrée'),
(9, 'Accras de Morue', 1200, 'Entrée'),
(10, 'Bissap Glacé', 500, 'Boisson'),
(11, 'Bouye (Pain de singe)', 500, 'Boisson'),
(12, 'Ditakh', 600, 'Boisson'),
(13, 'Thiakry (Dessert)', 1000, 'Dessert'),
(14, 'Hamburger géant', 3500, 'Plat'),
(15, 'Pizza Margarita', 5000, 'Plat'),
(16, 'Coca-Cola', 600, 'Boisson');

-- --------------------------------------------------------

--
-- Structure de la table `table_restaurant`
--

DROP TABLE IF EXISTS `table_restaurant`;
CREATE TABLE IF NOT EXISTS `table_restaurant` (
  `id` int NOT NULL AUTO_INCREMENT,
  `numero` int DEFAULT NULL,
  `capacite` int DEFAULT NULL,
  `statut` varchar(20) DEFAULT 'Libre',
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb3;

--
-- Déchargement des données de la table `table_restaurant`
--

INSERT INTO `table_restaurant` (`id`, `numero`, `capacite`, `statut`) VALUES
(1, 1, 4, 'Occupée'),
(2, 2, 2, 'Occupée');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
