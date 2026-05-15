-- ═══════════════════════════════════════════════════════════════
-- Données de démonstration — Système RH
-- ═══════════════════════════════════════════════════════════════

-- Départements
INSERT INTO departement (id, nom, code, responsable)
VALUES
    (1, 'Informatique',    'INFO', 'Karim Alaoui'),
    (2, 'Ressources Humaines', 'RH', 'Fatima Benali'),
    (3, 'Finance',         'FIN',  'Omar Tazi'),
    (4, 'Marketing',       'MKT',  'Sara Idrissi')
    ON CONFLICT (id) DO NOTHING;

-- Employés
INSERT INTO employe (id, matricule, nom, prenom, email, poste, salaire, date_embauche, departement_id, statut)
VALUES
    (1, 'EMP001', 'Alaoui',   'Karim',   'k.alaoui@rh.ma',   'Directeur IT',       25000, '2019-03-01', 1, 'ACTIF'),
    (2, 'EMP002', 'Benali',   'Fatima',  'f.benali@rh.ma',   'DRH',                22000, '2018-06-15', 2, 'ACTIF'),
    (3, 'EMP003', 'Idrissi',  'Youssef', 'y.idrissi@rh.ma',  'Dev Senior Java',    18000, '2021-01-10', 1, 'ACTIF'),
    (4, 'EMP004', 'Tazi',     'Sara',    's.tazi@rh.ma',     'Dev Angular',        15000, '2022-04-05', 1, 'ACTIF'),
    (5, 'EMP005', 'Moukrim',  'Hassan',  'h.moukrim@rh.ma',  'Analyste Financier', 16000, '2020-09-20', 3, 'ACTIF'),
    (6, 'EMP006', 'Rachidi',  'Amina',   'a.rachidi@rh.ma',  'Chef Projet',        20000, '2017-11-01', 1, 'ACTIF'),
    (7, 'EMP007', 'Berrada',  'Mehdi',   'm.berrada@rh.ma',  'Marketing Manager',  17000, '2023-02-14', 4, 'ACTIF'),
    (8, 'EMP008', 'El Fassi', 'Nadia',   'n.elfassi@rh.ma',  'RH Assistante',      12000, '2023-07-01', 2, 'ACTIF')
    ON CONFLICT (id) DO NOTHING;

-- Congés
INSERT INTO conge (id, employe_id, type_conge, date_debut, date_fin, nb_jours, statut, motif)
VALUES
    (1, 3, 'ANNUEL',  '2025-07-01', '2025-07-15', 12, 'APPROUVE',  'Vacances été'),
    (2, 4, 'ANNUEL',  '2025-08-01', '2025-08-10', 8,  'EN_ATTENTE','Voyage famille'),
    (3, 5, 'MALADIE', '2025-05-05', '2025-05-07', 3,  'APPROUVE',  'Ordonnance médicale'),
    (4, 3, 'ANNUEL',  '2024-12-23', '2024-12-31', 7,  'APPROUVE',  'Fêtes fin année'),
    (5, 6, 'ANNUEL',  '2025-06-01', '2025-06-05', 4,  'APPROUVE',  'Congé personnel'),
    (6, 7, 'RTT',     '2025-05-19', '2025-05-19', 1,  'APPROUVE',  'RTT journée')
    ON CONFLICT (id) DO NOTHING;

-- Projets
INSERT INTO projet (id, nom, code, date_debut, date_fin_prevue, statut, budget, client)
VALUES
    (1, 'Refonte SI Interne',  'PRJ-001', '2024-01-01', '2025-06-30', 'EN_COURS',  500000, 'Interne'),
    (2, 'App Mobile Client',   'PRJ-002', '2024-06-01', '2025-12-31', 'EN_COURS',  800000, 'Maroc Telecom'),
    (3, 'ERP Finance',         'PRJ-003', '2023-03-01', '2024-09-30', 'TERMINE',   350000, 'Banque Populaire'),
    (4, 'Portail RH Digital',  'PRJ-004', '2025-03-01', '2025-10-31', 'EN_COURS',  200000, 'Interne')
    ON CONFLICT (id) DO NOTHING;

-- Affectations projet-employé
INSERT INTO projet_employe (projet_id, employe_id, role_projet, taux_affectation)
VALUES
    (1, 3, 'Tech Lead',       100),
    (1, 4, 'Dev Frontend',    80),
    (1, 6, 'Chef Projet',     50),
    (2, 4, 'Dev Angular',     20),
    (2, 3, 'Dev Backend',     0),
    (4, 8, 'Coordinatrice',  100),
    (4, 2, 'Sponsor RH',      20)
    ON CONFLICT DO NOTHING;

-- Soldes congés
INSERT INTO solde_conge (id, employe_id, annee, jours_acquis, jours_pris, jours_restants)
VALUES
    (1, 3, 2025, 26, 12, 14),
    (2, 4, 2025, 26, 8,  18),
    (3, 5, 2025, 26, 3,  23),
    (4, 6, 2025, 26, 4,  22),
    (5, 7, 2025, 26, 1,  25),
    (6, 8, 2025, 26, 0,  26)
    ON CONFLICT (id) DO NOTHING;