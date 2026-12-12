-- Database creation script for TN Government Exam Eligibility Checker
-- Target Database: MySQL 8.0+

CREATE DATABASE IF NOT EXISTS tn_exam_checker;
USE tn_exam_checker;

-- 1. Create 'exams' table
DROP TABLE IF EXISTS exams;
CREATE TABLE exams (
    id INT AUTO_INCREMENT PRIMARY KEY,
    exam_name VARCHAR(150) NOT NULL,
    exam_category VARCHAR(80) NOT NULL DEFAULT 'TN State Govt',
    min_age INT NOT NULL,
    max_age_general INT NOT NULL,
    max_age_bc INT NOT NULL,
    max_age_mbc INT NOT NULL,
    max_age_sc_st INT NOT NULL,
    required_qualification VARCHAR(50) NOT NULL,
    cutoff_date DATE NOT NULL,
    source_url VARCHAR(255),
    govt_type VARCHAR(50) DEFAULT 'State Govt',
    recruiting_authority VARCHAR(80) DEFAULT 'TN Govt',
    job_role VARCHAR(150) DEFAULT 'General Services',
    notification_status VARCHAR(60) DEFAULT 'Notification Awaited',
    state VARCHAR(80) DEFAULT 'Tamil Nadu',
    department VARCHAR(100) DEFAULT 'General Administration',
    max_age_ews INT DEFAULT 0,
    max_age_obc INT DEFAULT 0,
    max_age_pwbd INT DEFAULT 0,
    max_age_esm INT DEFAULT 0,
    min_height_male INT DEFAULT 0,
    min_height_female INT DEFAULT 0,
    requires_typing TINYINT(1) DEFAULT 0,
    requires_driving_license TINYINT(1) DEFAULT 0,
    experience_years INT DEFAULT 0,
    eligible_streams VARCHAR(255) DEFAULT 'Any'
);

-- 2. Create 'admins' table
DROP TABLE IF EXISTS admins;
CREATE TABLE admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- 3. Insert Comprehensive Sample Exam Data Across Categories

-- A. Tamil Nadu State Government Exams
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('TNPSC Group 1 (Civil Services)', 'TN State Govt', 21, 34, 39, 39, 39, 'UG Degree', '2026-07-01', 'https://www.tnpsc.gov.in/'),
('TNPSC Group 2 & 2A (Combined Subordinate Services)', 'TN State Govt', 18, 32, 34, 34, 37, 'UG Degree', '2026-07-01', 'https://www.tnpsc.gov.in/'),
('TNPSC Group 4 & VAO', 'TN State Govt', 18, 32, 34, 34, 37, '10th', '2026-07-01', 'https://www.tnpsc.gov.in/'),
('TNPSC Combined Engineering Services (Assistant Engineer)', 'TN State Govt', 21, 32, 34, 34, 37, 'UG Degree', '2026-07-01', 'https://www.tnpsc.gov.in/'),
('TNUSRB Sub-Inspector (SI) of Police', 'TN State Govt', 20, 30, 32, 32, 35, 'UG Degree', '2026-07-01', 'https://tnusrb.tn.gov.in/'),
('TNUSRB Police Constable / Fireman / Jail Warder', 'TN State Govt', 18, 26, 28, 28, 31, '10th', '2026-07-01', 'https://tnusrb.tn.gov.in/'),
('TN TRB Assistant Professor', 'TN State Govt', 21, 42, 45, 45, 47, 'PG Degree', '2026-07-01', 'https://trb.tn.gov.in/'),
('TANGEDCO / TNEB Junior Assistant', 'TN State Govt', 18, 30, 32, 32, 35, 'UG Degree', '2026-07-01', 'https://www.tangedco.gov.in/');

-- B. Central Government Exams (SSC & UPSC)
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('SSC CGL (Combined Graduate Level)', 'Central Govt (SSC/UPSC)', 18, 30, 33, 33, 35, 'UG Degree', '2026-08-01', 'https://ssc.gov.in/'),
('SSC CHSL (Combined Higher Secondary 10+2 Level)', 'Central Govt (SSC/UPSC)', 18, 27, 30, 30, 32, '12th', '2026-08-01', 'https://ssc.gov.in/'),
('SSC MTS (Multi-Tasking Non-Technical Staff)', 'Central Govt (SSC/UPSC)', 18, 25, 28, 28, 30, '10th', '2026-08-01', 'https://ssc.gov.in/'),
('SSC CPO (Sub-Inspector in CAPF & Delhi Police)', 'Central Govt (SSC/UPSC)', 20, 25, 28, 28, 30, 'UG Degree', '2026-08-01', 'https://ssc.gov.in/'),
('UPSC Civil Services Examination (IAS / IPS / IFS)', 'Central Govt (SSC/UPSC)', 21, 32, 35, 35, 37, 'UG Degree', '2026-08-01', 'https://upsc.gov.in/'),
('UPSC Combined Defence Services (CDS)', 'Central Govt (SSC/UPSC)', 19, 24, 24, 24, 24, 'UG Degree', '2026-07-01', 'https://upsc.gov.in/'),
('UPSC National Defence Academy (NDA)', 'Central Govt (SSC/UPSC)', 16, 19, 19, 19, 19, '12th', '2026-07-01', 'https://upsc.gov.in/');

-- C. Railway Examinations (RRB / RRC)
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('RRB NTPC Graduate Posts (Station Master / Goods Guard)', 'Railways (RRB)', 18, 33, 36, 36, 38, 'UG Degree', '2026-07-01', 'https://www.rrbchennai.gov.in/'),
('RRB NTPC Under-Graduate Posts (Junior Clerk / Typist)', 'Railways (RRB)', 18, 30, 33, 33, 35, '12th', '2026-07-01', 'https://www.rrbchennai.gov.in/'),
('RRB Group D (Track Maintainer / Assistant)', 'Railways (RRB)', 18, 33, 36, 36, 38, '10th', '2026-07-01', 'https://www.rrbchennai.gov.in/'),
('RRB Assistant Loco Pilot (ALP)', 'Railways (RRB)', 18, 30, 33, 33, 35, 'Diploma', '2026-07-01', 'https://www.rrbchennai.gov.in/'),
('RRB Junior Engineer (JE)', 'Railways (RRB)', 18, 33, 36, 36, 38, 'Diploma', '2026-07-01', 'https://www.rrbchennai.gov.in/');

-- D. Banking & Financial Sector Exams (IBPS, SBI, RBI, LIC)
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('IBPS PO (Probationary Officer)', 'Banking & Finance', 20, 30, 33, 33, 35, 'UG Degree', '2026-08-01', 'https://www.ibps.in/'),
('IBPS Clerk (Customer Support Associate)', 'Banking & Finance', 20, 28, 31, 31, 33, 'UG Degree', '2026-08-01', 'https://www.ibps.in/'),
('IBPS RRB Office Assistant (Gramin Bank Clerk)', 'Banking & Finance', 18, 28, 31, 31, 33, 'UG Degree', '2026-08-01', 'https://www.ibps.in/'),
('SBI PO (Probationary Officer)', 'Banking & Finance', 21, 30, 33, 33, 35, 'UG Degree', '2026-04-01', 'https://sbi.co.in/web/careers'),
('SBI Clerk (Junior Associate)', 'Banking & Finance', 20, 28, 31, 31, 33, 'UG Degree', '2026-04-01', 'https://sbi.co.in/web/careers'),
('RBI Assistant', 'Banking & Finance', 20, 28, 31, 31, 33, 'UG Degree', '2026-09-01', 'https://www.rbi.org.in/'),
('LIC AAO (Assistant Administrative Officer)', 'Banking & Finance', 21, 30, 33, 33, 35, 'UG Degree', '2026-01-01', 'https://licindia.in/');

-- ============================================================
-- E. UPSC Additional Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('UPSC Indian Forest Service (IFoS)', 'Central Govt (SSC/UPSC)', 21, 32, 35, 35, 37, 'UG Degree', '2026-08-01', 'https://upsc.gov.in/'),
('UPSC CAPF (Assistant Commandant)', 'Central Govt (SSC/UPSC)', 20, 25, 28, 28, 30, 'UG Degree', '2026-07-01', 'https://upsc.gov.in/'),
('UPSC EPFO Enforcement Officer / Accounts Officer', 'Central Govt (SSC/UPSC)', 21, 30, 33, 33, 35, 'UG Degree', '2026-08-01', 'https://upsc.gov.in/'),
('UPSC CMS (Combined Medical Services)', 'Central Govt (SSC/UPSC)', 21, 32, 35, 35, 37, 'UG Degree', '2026-07-01', 'https://upsc.gov.in/'),
('UPSC Engineering Services Examination (IES)', 'Central Govt (SSC/UPSC)', 21, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://upsc.gov.in/'),
('UPSC Geo-Scientist (Combined Geo-Scientist)', 'Central Govt (SSC/UPSC)', 21, 32, 35, 35, 37, 'PG Degree', '2026-07-01', 'https://upsc.gov.in/'),
('UPSC IES/ISS (Indian Economic/Statistical Service)', 'Central Govt (SSC/UPSC)', 21, 30, 33, 33, 35, 'PG Degree', '2026-07-01', 'https://upsc.gov.in/'),
('UPSC CISF AC (Limited Departmental Competitive)', 'Central Govt (SSC/UPSC)', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://upsc.gov.in/');

-- ============================================================
-- F. SSC Additional Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('SSC GD Constable (General Duty Constable in CAPFs)', 'Central Govt (SSC/UPSC)', 18, 23, 26, 26, 28, '10th', '2026-07-01', 'https://ssc.gov.in/'),
('SSC JE (Junior Engineer Civil/Electrical/Mechanical)', 'Central Govt (SSC/UPSC)', 18, 32, 35, 35, 37, 'Diploma', '2026-08-01', 'https://ssc.gov.in/'),
('SSC Stenographer Grade C & D', 'Central Govt (SSC/UPSC)', 18, 27, 30, 30, 32, '12th', '2026-08-01', 'https://ssc.gov.in/'),
('SSC Delhi Police Constable Executive', 'Central Govt (SSC/UPSC)', 18, 25, 28, 28, 30, '12th', '2026-08-01', 'https://ssc.gov.in/'),
('SSC Selection Post (Phase XII)', 'Central Govt (SSC/UPSC)', 18, 30, 33, 33, 35, '10th', '2026-08-01', 'https://ssc.gov.in/'),
('SSC JHT (Junior Hindi Translator)', 'Central Govt (SSC/UPSC)', 18, 30, 33, 33, 35, 'PG Degree', '2026-07-01', 'https://ssc.gov.in/'),
('SSC Scientific Assistant (IMD)', 'Central Govt (SSC/UPSC)', 18, 30, 33, 33, 35, '12th', '2026-07-01', 'https://ssc.gov.in/'),
('SSC Havaldar (CBIC & CBN)', 'Central Govt (SSC/UPSC)', 18, 27, 30, 30, 32, '12th', '2026-07-01', 'https://ssc.gov.in/');

-- ============================================================
-- G. Railway / RRB Additional Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('RRB Technician Grade I & III', 'Railways (RRB)', 18, 33, 36, 36, 38, 'Diploma', '2026-07-01', 'https://indianrailways.gov.in/'),
('RPF Constable (Railway Protection Force)', 'Railways (RRB)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://indianrailways.gov.in/'),
('RPF Sub-Inspector (SI)', 'Railways (RRB)', 20, 25, 28, 28, 30, 'UG Degree', '2026-07-01', 'https://indianrailways.gov.in/'),
('RRB Paramedical (Nurse / Health & Malaria Inspector)', 'Railways (RRB)', 18, 42, 45, 45, 47, 'Diploma', '2026-07-01', 'https://indianrailways.gov.in/'),
('RRB Ministerial & Isolated Categories (Steno/Translator)', 'Railways (RRB)', 18, 33, 36, 36, 38, '12th', '2026-07-01', 'https://indianrailways.gov.in/');

-- ============================================================
-- H. Banking & Insurance Additional Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('IBPS RRB Office Scale I PO (Regional Rural Bank PO)', 'Banking & Finance', 18, 30, 33, 33, 35, 'UG Degree', '2026-08-01', 'https://www.ibps.in/'),
('IBPS RRB Office Scale II Specialist Officer', 'Banking & Finance', 21, 32, 35, 35, 37, 'UG Degree', '2026-08-01', 'https://www.ibps.in/'),
('IBPS RRB Office Scale III Senior Manager', 'Banking & Finance', 21, 40, 43, 43, 45, 'UG Degree', '2026-08-01', 'https://www.ibps.in/'),
('IBPS SO (Specialist Officer - IT/HR/Agriculture/Law/Marketing)', 'Banking & Finance', 20, 30, 33, 33, 35, 'UG Degree', '2026-08-01', 'https://www.ibps.in/'),
('SBI SO (Specialist Cadre Officer)', 'Banking & Finance', 21, 35, 38, 38, 40, 'UG Degree', '2026-04-01', 'https://sbi.co.in/web/careers'),
('RBI Grade B Officer (Phase I & II)', 'Banking & Finance', 21, 30, 33, 33, 35, 'UG Degree', '2026-09-01', 'https://www.rbi.org.in/'),
('NABARD Grade A Development Assistant', 'Banking & Finance', 21, 30, 33, 33, 35, 'UG Degree', '2026-09-01', 'https://www.nabard.org/'),
('LIC Assistant (Clerical Cadre)', 'Banking & Finance', 18, 28, 31, 31, 33, 'UG Degree', '2026-07-01', 'https://licindia.in/'),
('NIACL AO (Administrative Officer)', 'Banking & Finance', 21, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.niacl.in/'),
('NIACL Assistant', 'Banking & Finance', 18, 28, 31, 31, 33, 'UG Degree', '2026-07-01', 'https://www.niacl.in/'),
('UIIC AO (Administrative Officer)', 'Banking & Finance', 21, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.uiic.co.in/'),
('ECGC PO (Export Credit Guarantee Corporation)', 'Banking & Finance', 21, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.ecgc.in/');

-- ============================================================
-- I. Defence Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('Army Agniveer (Agnipath Scheme - Indian Army)', 'Defence', 17, 21, 21, 21, 21, '10th', '2026-07-01', 'https://joinindianarmy.nic.in/'),
('Navy Agniveer (Agnipath Scheme - Indian Navy)', 'Defence', 17, 21, 21, 21, 21, '12th', '2026-07-01', 'https://www.joinindiannavy.gov.in/'),
('Air Force Agniveer (Agnipath Scheme - IAF)', 'Defence', 17, 21, 21, 21, 21, '12th', '2026-07-01', 'https://agnipathvayu.cdac.in/'),
('Indian Navy SSR (Senior Secondary Recruit)', 'Defence', 17, 20, 20, 20, 20, '12th', '2026-07-01', 'https://www.joinindiannavy.gov.in/'),
('Indian Navy MR (Matric Recruit - Cook/Steward)', 'Defence', 17, 20, 20, 20, 20, '10th', '2026-07-01', 'https://www.joinindiannavy.gov.in/'),
('AFCAT (Air Force Common Admission Test)', 'Defence', 20, 26, 26, 26, 26, 'UG Degree', '2026-07-01', 'https://afcat.cdac.in/'),
('Indian Coast Guard Navik & Yantrik (General Duty)', 'Defence', 18, 22, 22, 22, 22, '12th', '2026-07-01', 'https://joinindiancoastguard.cdac.in/'),
('Territorial Army Officer (Part-time Army Service)', 'Defence', 18, 42, 42, 42, 42, 'UG Degree', '2026-07-01', 'https://www.territorialarmy.in/'),
('BSF Head Constable / Constable GD', 'Defence', 18, 23, 26, 26, 28, '12th', '2026-07-01', 'https://bsf.gov.in/'),
('CRPF Head Constable / Constable GD', 'Defence', 18, 23, 26, 26, 28, '10th', '2026-07-01', 'https://crpf.gov.in/'),
('CISF Head Constable / Constable GD', 'Defence', 18, 23, 26, 26, 28, '10th', '2026-07-01', 'https://www.cisf.gov.in/'),
('ITBP Constable GD (Indo-Tibetan Border Police)', 'Defence', 18, 23, 26, 26, 28, '10th', '2026-07-01', 'https://www.itbpolice.nic.in/'),
('SSB SI & Constable (Sashastra Seema Bal)', 'Defence', 18, 25, 28, 28, 30, '12th', '2026-07-01', 'https://www.ssbrectt.gov.in/'),
('Assam Rifles Technical & Tradesmen', 'Defence', 18, 23, 26, 26, 28, '10th', '2026-07-01', 'https://www.assamrifles.gov.in/'),
('DRDO Scientist B (CEPTAM)', 'Defence', 18, 28, 31, 31, 33, 'UG Degree', '2026-07-01', 'https://www.drdo.gov.in/'),
('Indian Ordnance Factory (OFB Tradesman Mate)', 'Defence', 18, 32, 35, 35, 37, '10th', '2026-07-01', 'https://ofbindia.gov.in/');

-- ============================================================
-- J. Teaching Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('CTET (Central Teacher Eligibility Test - Paper I & II)', 'Teaching', 18, 35, 38, 38, 40, 'UG Degree', '2026-08-01', 'https://ctet.nic.in/'),
('TN TET (Tamil Nadu Teacher Eligibility Test)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://trb.tn.gov.in/'),
('AP TET (Andhra Pradesh Teacher Eligibility Test)', 'Teaching', 18, 44, 47, 47, 49, 'UG Degree', '2026-07-01', 'https://aptet.apcfss.in/'),
('TS TET (Telangana Teacher Eligibility Test)', 'Teaching', 18, 44, 47, 47, 49, 'UG Degree', '2026-07-01', 'https://tstet.cgg.gov.in/'),
('KAR TET (Karnataka Teacher Eligibility Test)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://schooleducation.kar.nic.in/'),
('HTET (Haryana Teacher Eligibility Test)', 'Teaching', 18, 42, 45, 45, 47, 'UG Degree', '2026-07-01', 'https://bseh.org.in/'),
('REET (Rajasthan Eligibility Examination for Teachers)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://rajeduboard.rajasthan.gov.in/'),
('UP TET (Uttar Pradesh Teacher Eligibility Test)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://updeled.gov.in/'),
('MP TET (Madhya Pradesh Teacher Eligibility Test)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://peb.mp.gov.in/'),
('Bihar TET (BTET)', 'Teaching', 18, 37, 40, 40, 42, 'UG Degree', '2026-07-01', 'https://biharboardonline.gov.in/'),
('WB TET (West Bengal Teacher Eligibility Test)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://wbcsc.wb.gov.in/'),
('MH TET (Maharashtra Teacher Eligibility Test)', 'Teaching', 18, 38, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://mahatet.in/'),
('Gujarat TET (GTAT Paper I & II)', 'Teaching', 18, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://www.gujarat-education.gov.in/'),
('Punjab TET (PSTET)', 'Teaching', 18, 37, 40, 40, 42, 'UG Degree', '2026-07-01', 'https://ssapunjab.org/'),
('HP TET (Himachal Pradesh Teacher Eligibility Test)', 'Teaching', 18, 45, 48, 48, 50, 'UG Degree', '2026-07-01', 'https://hpbose.org/'),
('Uttarakhand TET (UTET)', 'Teaching', 18, 42, 45, 45, 47, 'UG Degree', '2026-07-01', 'https://ubse.uk.gov.in/'),
('J&K TET (Jammu & Kashmir Teacher Eligibility Test)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://jkbose.nic.in/'),
('Goa TET', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://www.goa.gov.in/'),
('Kerala TET (KTET)', 'Teaching', 18, 43, 46, 46, 48, 'UG Degree', '2026-07-01', 'https://ktet.kerala.gov.in/'),
('Odisha TET (OTET)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://bseodisha.nic.in/'),
('Chhattisgarh TET (CGTET)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://cgbse.nic.in/'),
('Jharkhand TET (JTET)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://jac.jharkhand.gov.in/'),
('Assam TET (ATET)', 'Teaching', 18, 38, 41, 41, 43, 'UG Degree', '2026-07-01', 'https://www.madhyamik.in/'),
('Manipur TET', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://manbse.org/'),
('Meghalaya TET', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://mbose.in/'),
('Mizoram TET', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://mbse.edu.in/'),
('Nagaland TET', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://nbse.nagaland.gov.in/'),
('Tripura TET (TTET)', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://tbse.tripura.gov.in/'),
('Sikkim TET', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://www.sikkimhrdd.org/'),
('Arunachal Pradesh TET', 'Teaching', 18, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://arpedu.in/'),
('KVS Teacher (Kendriya Vidyalaya TGT/PGT/PRT)', 'Teaching', 21, 30, 33, 33, 35, 'UG Degree', '2026-08-01', 'https://kvsangathan.nic.in/'),
('NVS Teacher (Navodaya Vidyalaya TGT/PGT)', 'Teaching', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://navodaya.gov.in/'),
('DSSSB Teacher (Delhi Subordinate Services Selection Board)', 'Teaching', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://dsssb.delhi.gov.in/'),
('EMRS Teacher (Eklavya Model Residential School)', 'Teaching', 18, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://emrs.tribal.gov.in/'),
('Army Public School Teacher (AWES TGT/PGT)', 'Teaching', 21, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://www.aps-csb.in/'),
('UGC NET (National Eligibility Test - JRF/Assistant Professor)', 'Teaching', 21, 30, 33, 33, 35, 'PG Degree', '2026-09-01', 'https://ugcnet.nta.ac.in/'),
('CSIR NET (Science / Engineering - JRF/Lectureship)', 'Teaching', 21, 28, 31, 31, 33, 'PG Degree', '2026-09-01', 'https://csirnet.nta.ac.in/');

-- ============================================================
-- K. Engineering & PSU Exams (GATE-based & Direct)
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('GATE (Graduate Aptitude Test in Engineering)', 'Engineering/PSU', 18, 99, 99, 99, 99, 'UG Degree', '2026-11-01', 'https://gate2025.iitroorkee.ac.in/'),
('ISRO Scientist/Engineer (ICRB)', 'Engineering/PSU', 18, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://www.isro.gov.in/'),
('BARC Scientific Officer (OCES/DGFS)', 'Engineering/PSU', 21, 30, 33, 33, 35, 'UG Degree', '2026-09-01', 'https://www.barc.gov.in/'),
('BEL Probationary Engineer (Bharat Electronics)', 'Engineering/PSU', 18, 28, 31, 31, 33, 'UG Degree', '2026-07-01', 'https://bel-india.in/'),
('HAL Management Trainee (Hindustan Aeronautics)', 'Engineering/PSU', 18, 28, 31, 31, 33, 'UG Degree', '2026-07-01', 'https://hal-india.co.in/'),
('ONGC Graduate Trainee (Oil & Natural Gas Corporation)', 'Engineering/PSU', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.ongcindia.com/'),
('IOCL Graduate Apprentice (Indian Oil Corporation)', 'Engineering/PSU', 18, 26, 29, 29, 31, 'UG Degree', '2026-07-01', 'https://www.iocl.com/'),
('BPCL Engineer Officer (Bharat Petroleum)', 'Engineering/PSU', 18, 27, 30, 30, 32, 'UG Degree', '2026-07-01', 'https://www.bharatpetroleum.com/'),
('HPCL Officer Trainee (Hindustan Petroleum)', 'Engineering/PSU', 18, 25, 28, 28, 30, 'UG Degree', '2026-07-01', 'https://hindustanpetroleum.com/'),
('NTPC Executive Trainee (National Thermal Power)', 'Engineering/PSU', 18, 27, 30, 30, 32, 'UG Degree', '2026-07-01', 'https://www.ntpc.co.in/'),
('Power Grid Engineer Executive Trainee (PGCIL)', 'Engineering/PSU', 18, 28, 31, 31, 33, 'UG Degree', '2026-07-01', 'https://www.powergridindia.com/'),
('SAIL Management Trainee (Steel Authority of India)', 'Engineering/PSU', 18, 28, 31, 31, 33, 'UG Degree', '2026-07-01', 'https://www.sail.co.in/'),
('GAIL Executive Trainee (Gas Authority of India)', 'Engineering/PSU', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.gail.nic.in/'),
('BHEL Supervisor Trainee (Bharat Heavy Electricals)', 'Engineering/PSU', 18, 29, 32, 32, 34, 'Diploma', '2026-07-01', 'https://www.bhel.com/'),
('NHAI Junior Manager (National Highways Authority)', 'Engineering/PSU', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://nhai.gov.in/'),
('AAI Junior Executive (Airports Authority of India)', 'Engineering/PSU', 18, 27, 30, 30, 32, 'UG Degree', '2026-07-01', 'https://www.aai.aero/'),
('NIC Scientist B (National Informatics Centre)', 'Engineering/PSU', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.nic.in/'),
('C-DAC Scientist B / Project Engineer', 'Engineering/PSU', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.cdac.in/');

-- ============================================================
-- L. Health Sector Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('AIIMS Nursing Officer (AIIMS Recruitment)', 'Health', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://aiimsexams.ac.in/'),
('ESIC Medical Officer (Employee State Insurance)', 'Health', 21, 45, 48, 48, 50, 'UG Degree', '2026-07-01', 'https://www.esic.nic.in/'),
('ESIC Nursing Officer / MTS (ESIC Recruitment)', 'Health', 18, 30, 33, 33, 35, 'Diploma', '2026-07-01', 'https://www.esic.nic.in/'),
('NHM Staff Nurse / ANM / MPW (National Health Mission)', 'Health', 18, 35, 38, 38, 40, 'Diploma', '2026-07-01', 'https://nhm.gov.in/'),
('Railway Paramedical Staff Nurse / Health Inspector', 'Health', 18, 42, 45, 45, 47, 'Diploma', '2026-07-01', 'https://indianrailways.gov.in/'),
('Central Government Nursing Officer (CGHS / Hospitals)', 'Health', 18, 30, 33, 33, 35, 'Diploma', '2026-07-01', 'https://mohfw.gov.in/'),
('State Government Nursing Officer (State Health Dept)', 'Health', 18, 35, 38, 38, 40, 'Diploma', '2026-07-01', 'https://nhm.gov.in/'),
('Pharmacist (Central / State Government)', 'Health', 18, 30, 33, 33, 35, 'Diploma', '2026-07-01', 'https://mohfw.gov.in/'),
('Lab Technician (DMLT / Central & State Govt)', 'Health', 18, 30, 33, 33, 35, 'Diploma', '2026-07-01', 'https://mohfw.gov.in/'),
('Community Health Officer / CHO (ASHA/MPW Supervisor)', 'Health', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://nhm.gov.in/'),
('Medical Officer (AYUSH / Allopathic - State & Central)', 'Health', 21, 45, 48, 48, 50, 'UG Degree', '2026-07-01', 'https://mohfw.gov.in/'),
('FSSAI Technical Officer / Food Safety Officer', 'Health', 21, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://fssai.gov.in/');

-- ============================================================
-- M. Law & Judiciary Exams
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('State Judicial Services (Civil Judge / Munsiff)', 'Law & Judiciary', 22, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://districts.ecourts.gov.in/'),
('Assistant Public Prosecutor / Junior Prosecutor (State)', 'Law & Judiciary', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://doj.gov.in/'),
('Public Prosecutor (District Sessions Court)', 'Law & Judiciary', 25, 45, 48, 48, 50, 'UG Degree', '2026-07-01', 'https://doj.gov.in/'),
('Legal Officer - Public Sector Banks (IBPS/SBI)', 'Law & Judiciary', 20, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://www.ibps.in/'),
('Law Officer in Central PSUs (ONGC/SAIL/BHEL etc.)', 'Law & Judiciary', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://dpe.gov.in/'),
('High Court Law Clerk cum Research Assistant', 'Law & Judiciary', 21, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://hcraj.nic.in/');

-- ============================================================
-- N. State PSC - Andhra Pradesh
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('APPSC Group I (Andhra Pradesh - Deputy Collector)', 'State PSC (AP)', 18, 42, 45, 45, 47, 'UG Degree', '2026-07-01', 'https://psc.ap.gov.in/'),
('APPSC Group II (Andhra Pradesh - Sub-Registrar / Dy. Tahsildar)', 'State PSC (AP)', 18, 42, 45, 45, 47, 'UG Degree', '2026-07-01', 'https://psc.ap.gov.in/'),
('APPSC Group III (Andhra Pradesh - Junior Assistant)', 'State PSC (AP)', 18, 42, 45, 45, 47, 'UG Degree', '2026-07-01', 'https://psc.ap.gov.in/'),
('AP Police SI & Constable Recruitment', 'State PSC (AP)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://slprb.ap.gov.in/');

-- ============================================================
-- O. State PSC - Telangana
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('TSPSC Group I (Telangana - Deputy Collector / DSP)', 'State PSC (Telangana)', 18, 44, 47, 47, 49, 'UG Degree', '2026-07-01', 'https://www.tspsc.gov.in/'),
('TSPSC Group II (Telangana - Mandal Revenue Officer)', 'State PSC (Telangana)', 18, 44, 47, 47, 49, 'UG Degree', '2026-07-01', 'https://www.tspsc.gov.in/'),
('TSPSC Group IV (Telangana - Junior Assistant)', 'State PSC (Telangana)', 18, 44, 47, 47, 49, 'UG Degree', '2026-07-01', 'https://www.tspsc.gov.in/'),
('Telangana Police SI / Constable Recruitment', 'State PSC (Telangana)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://tslprb.telangana.gov.in/');

-- ============================================================
-- P. State PSC - Karnataka
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('KPSC KAS (Karnataka Administrative Service)', 'State PSC (Karnataka)', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://kpsc.kar.nic.in/'),
('KPSC FDA / SDA (First/Second Division Assistant)', 'State PSC (Karnataka)', 18, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://kpsc.kar.nic.in/'),
('Karnataka Police Constable / PSI Recruitment', 'State PSC (Karnataka)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://www.ksp.karnataka.gov.in/'),
('Karnataka Forest Guard / Forester Recruitment', 'State PSC (Karnataka)', 18, 25, 28, 28, 30, '12th', '2026-07-01', 'https://www.aranya.gov.in/');

-- ============================================================
-- Q. State PSC - Kerala
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('Kerala PSC Degree Level Main Examination (KAS)', 'State PSC (Kerala)', 22, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://www.keralapsc.gov.in/'),
('Kerala PSC LDC (Lower Division Clerk)', 'State PSC (Kerala)', 18, 41, 44, 44, 46, '12th', '2026-07-01', 'https://www.keralapsc.gov.in/'),
('Kerala Police Constable (Civil Police Officer)', 'State PSC (Kerala)', 18, 26, 29, 29, 31, '10th', '2026-07-01', 'https://www.keralapsc.gov.in/'),
('Kerala PSC Nurse / Pharmacist (Health Services)', 'State PSC (Kerala)', 18, 40, 43, 43, 45, 'Diploma', '2026-07-01', 'https://www.keralapsc.gov.in/');

-- ============================================================
-- R. State PSC - Maharashtra
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('MPSC State Services (Maharashtra - Deputy Collector)', 'State PSC (Maharashtra)', 21, 38, 43, 43, 43, 'UG Degree', '2026-07-01', 'https://mpsc.gov.in/'),
('MPSC Assistant Section Officer (Maharashtra)', 'State PSC (Maharashtra)', 18, 38, 43, 43, 43, 'UG Degree', '2026-07-01', 'https://mpsc.gov.in/'),
('Maharashtra Police Constable & SI Recruitment', 'State PSC (Maharashtra)', 18, 28, 33, 33, 33, '12th', '2026-07-01', 'https://mahapolice.gov.in/'),
('MAHA Arogya Bharti (Maharashtra Health Recruitment)', 'State PSC (Maharashtra)', 18, 38, 43, 43, 43, 'UG Degree', '2026-07-01', 'https://arogya.maharashtra.gov.in/');

-- ============================================================
-- S. State PSC - Uttar Pradesh
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('UPPSC PCS (UP Combined State / Upper Subordinate Services)', 'State PSC (UP)', 21, 40, 45, 45, 45, 'UG Degree', '2026-07-01', 'https://uppsc.up.nic.in/'),
('UPPSC RO/ARO (Review Officer / Assistant Review Officer)', 'State PSC (UP)', 21, 40, 45, 45, 45, 'UG Degree', '2026-07-01', 'https://uppsc.up.nic.in/'),
('UP Police SI & Constable Recruitment (UPPRPB)', 'State PSC (UP)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://uppbpb.gov.in/'),
('UP Lekhpal / Revenue Lekhpal Recruitment', 'State PSC (UP)', 18, 38, 41, 41, 43, '12th', '2026-07-01', 'https://upsssc.gov.in/'),
('UPSSSC PET (Preliminary Eligibility Test)', 'State PSC (UP)', 18, 40, 45, 45, 45, '10th', '2026-09-01', 'https://upsssc.gov.in/');

-- ============================================================
-- T. State PSC - Rajasthan
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('RPSC RAS (Rajasthan Administrative Service)', 'State PSC (Rajasthan)', 21, 40, 45, 45, 45, 'UG Degree', '2026-07-01', 'https://rpsc.rajasthan.gov.in/'),
('RPSC RTS (Rajasthan Taxation / Sub-Ordinate Services)', 'State PSC (Rajasthan)', 21, 40, 45, 45, 45, 'UG Degree', '2026-07-01', 'https://rpsc.rajasthan.gov.in/'),
('Rajasthan Police Constable / SI Recruitment', 'State PSC (Rajasthan)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://police.rajasthan.gov.in/'),
('RSMSSB Patwari / Gram Sevak (Rajasthan)', 'State PSC (Rajasthan)', 18, 40, 45, 45, 45, '12th', '2026-07-01', 'https://rsmssb.rajasthan.gov.in/');

-- ============================================================
-- U. State PSC - Madhya Pradesh
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('MPPSC State Service Exam (MP - Deputy Collector/DSP)', 'State PSC (MP)', 21, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://mppsc.nic.in/'),
('MP Police SI & Constable Recruitment (MPPEB)', 'State PSC (MP)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://peb.mp.gov.in/'),
('MP Patwari / Gram Sevak Recruitment', 'State PSC (MP)', 18, 40, 43, 43, 45, '12th', '2026-07-01', 'https://peb.mp.gov.in/');

-- ============================================================
-- V. State PSC - Gujarat
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('GPSC Class I & II (Gujarat Administrative Service)', 'State PSC (Gujarat)', 20, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://gpsc.gujarat.gov.in/'),
('GSSSB Bin Sachivalay Clerk / Talati Mantri', 'State PSC (Gujarat)', 18, 33, 36, 36, 38, '12th', '2026-07-01', 'https://gsssb.gujarat.gov.in/'),
('Gujarat Police Constable / PSI Recruitment', 'State PSC (Gujarat)', 18, 30, 33, 33, 35, '12th', '2026-07-01', 'https://www.gujarat.gov.in/'),
('Gujarat Forest Guard / Forester (GFRD)', 'State PSC (Gujarat)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://forests.gujarat.gov.in/');

-- ============================================================
-- W. State PSC - Bihar
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('BPSC Integrated Combined Competitive Exam (BAS/BPCS)', 'State PSC (Bihar)', 20, 37, 40, 40, 42, 'UG Degree', '2026-07-01', 'https://www.bpsc.bih.nic.in/'),
('Bihar Police Constable / SI Recruitment (CSBC/BPSSC)', 'State PSC (Bihar)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://csbc.bih.nic.in/'),
('Bihar Panchayat Secretary / Revenue Inspector', 'State PSC (Bihar)', 18, 37, 40, 40, 42, '12th', '2026-07-01', 'https://bssc.bihar.gov.in/');

-- ============================================================
-- X. State PSC - West Bengal
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('WBPSC WBCS (West Bengal Civil Service)', 'State PSC (WB)', 21, 36, 39, 39, 41, 'UG Degree', '2026-07-01', 'https://www.pscwb.org.in/'),
('WBPSC Miscellaneous Services (Clerkship Exam)', 'State PSC (WB)', 18, 36, 39, 39, 41, '12th', '2026-07-01', 'https://www.pscwb.org.in/'),
('WB Police Constable / SI Recruitment (WBPRB)', 'State PSC (WB)', 18, 27, 30, 30, 32, '12th', '2026-07-01', 'https://wbpolice.gov.in/');

-- ============================================================
-- Y. State PSC - Punjab, Haryana & Himachal Pradesh
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('PPSC (Punjab PSC - Deputy Collector / AEO)', 'State PSC (Punjab)', 18, 37, 42, 42, 42, 'UG Degree', '2026-07-01', 'https://www.ppsc.gov.in/'),
('Punjab Police SI & Constable Recruitment', 'State PSC (Punjab)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://www.punjabpolice.gov.in/'),
('HPSC HAS (Himachal Pradesh Administrative Service)', 'State PSC (HP)', 21, 45, 48, 48, 50, 'UG Degree', '2026-07-01', 'https://www.hppsc.hp.gov.in/'),
('HP Police Constable / SI Recruitment', 'State PSC (HP)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://www.himachalpolice.gov.in/'),
('HSSC Group C & D (Haryana SSC - Clerk / Patwari)', 'State PSC (Haryana)', 18, 42, 45, 45, 47, '12th', '2026-07-01', 'https://hssc.gov.in/'),
('Haryana Police Constable / SI Recruitment', 'State PSC (Haryana)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://www.haryanapolice.gov.in/');

-- ============================================================
-- Z. State PSC - North-East & Other States
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('APSC (Assam PSC - ACS / APS)', 'State PSC (Assam)', 21, 38, 41, 41, 43, 'UG Degree', '2026-07-01', 'https://apsc.nic.in/'),
('Assam Police Constable / SI Recruitment', 'State PSC (Assam)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://www.assampolice.gov.in/'),
('MPSC Manipur Civil Services', 'State PSC (Manipur)', 21, 38, 41, 41, 43, 'UG Degree', '2026-07-01', 'https://mpscmanipur.gov.in/'),
('Meghalaya PSC (MPSC - MCS)', 'State PSC (Meghalaya)', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://mpsc.nic.in/'),
('Mizoram PSC (MPSC Civil Services)', 'State PSC (Mizoram)', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://mpsc.mizoram.gov.in/'),
('Nagaland PSC (NPSC Civil Services)', 'State PSC (Nagaland)', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://npsc.nagaland.gov.in/'),
('Tripura PSC (TPSC Civil Services)', 'State PSC (Tripura)', 21, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://tpsc.tripura.gov.in/'),
('Sikkim PSC (SPSC Civil Services)', 'State PSC (Sikkim)', 21, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://spsc.sikkim.gov.in/'),
('Arunachal Pradesh PSC (APPSC)', 'State PSC (Arunachal)', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://appsc.gov.in/'),
('Goa PSC (GPSC Civil Services)', 'State PSC (Goa)', 21, 45, 48, 48, 50, 'UG Degree', '2026-07-01', 'https://gpsc.goa.gov.in/'),
('Odisha PSC (OPSC OAS / OPS)', 'State PSC (Odisha)', 21, 38, 41, 41, 43, 'UG Degree', '2026-07-01', 'https://opsc.gov.in/'),
('Odisha Police Constable / SI (OSSSC/OSAP)', 'State PSC (Odisha)', 18, 23, 26, 26, 28, '10th', '2026-07-01', 'https://osssc.gov.in/'),
('Chhattisgarh PSC (CGPSC State Service Exam)', 'State PSC (CG)', 21, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://psc.cg.gov.in/'),
('Chhattisgarh Police Constable / SI (CG Police)', 'State PSC (CG)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://cgpolice.gov.in/'),
('Jharkhand PSC (JPSC Civil Services)', 'State PSC (Jharkhand)', 21, 35, 38, 38, 40, 'UG Degree', '2026-07-01', 'https://jpsc.gov.in/'),
('JSSC (Jharkhand SSC - Clerk / Excise Constable)', 'State PSC (Jharkhand)', 18, 35, 38, 38, 40, '12th', '2026-07-01', 'https://jssc.nic.in/'),
('Uttarakhand PSC (UKPSC - PCS / APS)', 'State PSC (Uttarakhand)', 21, 42, 45, 45, 47, 'UG Degree', '2026-07-01', 'https://psc.uk.gov.in/'),
('Uttarakhand Police Constable / SI (UKPOL)', 'State PSC (Uttarakhand)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://www.uttarakhandpolice.uk.gov.in/'),
('J&K PSC (JKPSC - KAS / KPS)', 'State PSC (JK)', 21, 40, 43, 43, 45, 'UG Degree', '2026-07-01', 'https://jkpsc.nic.in/'),
('J&K Police Sub-Inspector / Constable (JKSSB)', 'State PSC (JK)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://jkssb.nic.in/'),
('Himachal Pradesh Court Subordinate Services (HP Court)', 'State PSC (HP)', 18, 45, 48, 48, 50, '12th', '2026-07-01', 'https://hphc.nic.in/'),
('Delhi DSSSB (Group B & C Multi-tasking / Clerk)', 'State PSC (Delhi)', 18, 27, 30, 30, 32, '12th', '2026-07-01', 'https://dsssb.delhi.gov.in/'),
('Puducherry PSC (PPSC Civil Services)', 'State PSC (Puducherry)', 18, 30, 33, 33, 35, 'UG Degree', '2026-07-01', 'https://www.pondicherry.gov.in/'),
('Lakshadweep Administration Recruitment', 'State PSC (Lakshadweep)', 18, 25, 28, 28, 30, '10th', '2026-07-01', 'https://ut.lakshadweep.gov.in/'),
('Andaman & Nicobar Island Administration Recruitment', 'State PSC (A&N)', 18, 30, 33, 33, 35, '10th', '2026-07-01', 'https://www.andaman.gov.in/'),
('Chandigarh Administration Recruitment', 'State PSC (Chandigarh)', 18, 27, 30, 30, 32, '12th', '2026-07-01', 'https://chandigarh.gov.in/'),
('Dadra & Nagar Haveli / Daman & Diu Recruitment', 'State PSC (DNH&DD)', 18, 30, 33, 33, 35, '10th', '2026-07-01', 'https://ddd.gov.in/'),
('Ladakh Administration Recruitment (LAHDC)', 'State PSC (Ladakh)', 18, 28, 31, 31, 33, '12th', '2026-07-01', 'https://lahdc.nic.in/');

-- ============================================================
-- AA. Additional State PSC - Revenue / Court / Municipality
-- ============================================================
INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url) VALUES
('TN Revenue Inspector / Village Administrative Officer (VAO)', 'TN State Govt', 18, 32, 34, 34, 37, '12th', '2026-07-01', 'https://www.tnpsc.gov.in/'),
('TN Forest Guard / Forest Ranger (TNFUSRC)', 'TN State Govt', 18, 30, 32, 32, 35, '12th', '2026-07-01', 'https://forests.tn.gov.in/'),
('TN District Court Recruitment (Process Server / Office Asst)', 'TN State Govt', 18, 30, 32, 32, 35, '10th', '2026-07-01', 'https://districts.ecourts.gov.in/'),
('TNPSC Combined Civil Services Group 3 (Deputy Tahsildar)', 'TN State Govt', 18, 32, 34, 34, 37, 'UG Degree', '2026-07-01', 'https://www.tnpsc.gov.in/'),
('Chennai Metro Rail (CMRL Technical / Non-Technical)', 'TN State Govt', 18, 30, 33, 33, 35, 'Diploma', '2026-07-01', 'https://chennaimetrorail.org/'),
('TWAD Board (TN Water & Drainage - AE / JE)', 'TN State Govt', 18, 30, 32, 32, 35, 'Diploma', '2026-07-01', 'https://twadboard.tn.gov.in/'),
('Greater Chennai Corporation (GCC) Recruitment', 'TN State Govt', 18, 30, 32, 32, 35, '10th', '2026-07-01', 'https://www.chennaicorporation.gov.in/');

-- 4. Insert Demo Admin Account
INSERT INTO admins (username, password) VALUES
('admin', 'admin123');
