# Development Notes

## Known Improvements

- `session.save()`, `session.update()`, `session.delete()` are deprecated in Hibernate 5.x.
  Replace with `persist()`, `merge()`, and `remove()` respectively.
- No input validation in `BookManagementApp` — invalid input will throw `InputMismatchException`.
- `commons-io` and `commons-lang3` are declared as dependencies but not used in code.
- `commons-lang3` is declared twice in `pom.xml` — duplicate should be removed.
- `HibernateUtil` does not close the `SessionFactory` on shutdown — consider adding a shutdown hook.
- No connection pool configured — Hibernate defaults to single-connection mode.

## Future Enhancements

- Add input validation and error handling
- Integrate a connection pool (HikariCP or C3P0)
- Add unit tests with JUnit and Mockito
- Externalize DB credentials using environment variables or a properties file
