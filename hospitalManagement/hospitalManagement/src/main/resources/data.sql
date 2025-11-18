--TRUNCATE TABLE patient;

delete from appointment;
delete from doctor;
delete from patient;

INSERT INTO patient (name, gender, birth_date, email, blood_group)
VALUES
    ('Aman Sharma', 'Male', '2003-07-21', 'aman@example.com', 'O_positive'),
    ('Priya Verma', 'Female', '2001-03-15', 'priya@example.com', 'A_positive'),
    ('Rohan Gupta', 'Male', '2002-11-05', 'rohan@example.com', 'B_negative'),
    ('Sneha Iyer', 'Female', '2000-09-28', 'sneha@example.com', 'AB_positive'),
    ('Vikram Singh', 'Male', '1999-12-10', 'vikram@example.com', 'O_negative'),
    ('Ananya Das', 'Female', '2004-05-19', 'ananya@example.com', 'B_positive');

insert into doctor (name, specialization, email)
values
    ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh@example.com'),
    ('Dr. Sneha Kapoor', 'Dermatology', 'sneha@example.com'),
    ('Dr. Arjun Nair', 'Orthopedics', 'arjun@example.com');

insert into appointment (appointment_time, reason, doctor_id, patient_id)
values
    ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
    ('2025-07-02 09:00:00', 'Dental Cleaning', 2, 3),
    ('2025-07-03 14:15:00', 'Eye Examination', 3, 4),
    ('2025-07-04 11:45:00', 'Follow-up Consultation', 1, 5),
    ('2025-07-05 16:00:00', 'Physiotherapy Session', 2, 2),
    ('2025-07-06 13:30:00', 'Cardiology Checkup', 3, 6);
