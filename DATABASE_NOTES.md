# Database notes

The app uses Spring Data JPA with `spring.jpa.hibernate.ddl-auto=update`, so the database and entity tables are created/updated at startup.

Tables:
- `users`: student/admin account details; password values are BCrypt hashes.
- `career`: career title, description, skills and category.

Do not commit real passwords, exports containing personal student data, or production database credentials.
