# REGISTRO_PR_SHA_ISW622

ISW-622 Pruebas de Software · UTN Sede San Carlos
Práctica QA de terceros y contribución a software libre

| Dato | Valor |
|---|---|
| Integrantes | Valery Salas Vargas (Persona A, coordinadora) · Maykel Meoño González (Persona B) |
| Proyecto | Apache Commons CSV (Java, licencia Apache 2.0) |
| Upstream | https://github.com/apache/commons-csv |
| Rama base upstream | `master` |
| Baseline SHA (común) | `e4e283337c8284782d64918b34b922bef70fca08` |
| Fecha del baseline | 2026-12-05 (commit del 2026-11-30: "Bump github/codeql-action/init from 4.39.4 to 4.39.5") |
| Build baseline | `mvn -B -ntp` → BUILD SUCCESS · 989 pruebas, 0 fallos, 0 errores, 11 omitidas (EV-A-001) |
| Ambiente (Valery, laptop) | Windows 11 · JDK Eclipse Adoptium 21.0.13 · Apache Maven 3.10.2 |
| Ambiente (Valery, PC) | Windows 11 · JDK Eclipse Adoptium 21.0.12 · Apache Maven 3.10.2 |

## Persona A · Valery Salas Vargas

| Dato | Valor |
|---|---|
| Fork | https://github.com/valesv24-ui/commons-csv |
| Issue | https://issues.apache.org/jira/browse/CSV-152 |
| Ramas | `valesv24-ui:CSV-152-isSet-null` → `apache:master` (rama creada desde el baseline `e4e283337c8284782d64918b34b922bef70fca08`; rebase el 2026-12-11) |
| Commit 1 antes del rebase (test que falla) | `b2e00b185565c6c90635d8dd17f662e18c3fa8cf` · [CSV-152] Add test for CSVRecord.isSet(String) with a null value · RUN-A-002 FAIL (EV-A-003) |
| Commit 2 antes del rebase (corrección) | `06eb21d7ebb8b652f56a699947db08485ad7e685` · [CSV-152] Check that the value is not null in CSVRecord.isSet(String) · RUN-A-003 PASS (EV-A-004) |
| Commit 3 antes del rebase (changes.xml) | `03be58df198b6a28565334218bb4270b711170ee` · [CSV-152] Add changes.xml entry (amend tras revisión de Maykel: orden de atributos; reemplaza a `056529e6ed5aa0bdb044ce4bca861b7a7b0284be`) |
| No regresión | `mvn -B -ntp` sobre `056529e6ed5aa0bdb044ce4bca861b7a7b0284be` → BUILD SUCCESS · 990 pruebas, 0 fallos, 0 errores, 11 omitidas · RUN-A-004 PASS (EV-A-005) |
| Rebase sobre upstream | Base del PR: `a8e8154e2a6deeeac20d9d2ca0938f6eda53d5c2` (upstream/master al 2026-12-11). Conflicto en changes.xml resuelto conservando las entradas de upstream. Commits tras el rebase: test `1acfeb1267cb92de8dee3634efc3fe8ec5f2ca11` · fix `165492a3677f430bb19a31d480a242a3dd24f839` · changes.xml `5b1525080648d21d80dea4c14863105eaf4caa71` |
| Build post-rebase | `mvn -B -ntp` → BUILD SUCCESS · 1649 pruebas, 0 fallos, 0 errores, 11 omitidas · RUN-A-005 PASS (EV-A-009) |
| Discusión con el mantenedor | 2026-12-11: Gary D. Gregory respondió en CSV-152 que isSet(int) e isSet(String) deben ser consistentes (EV-A-011). Respuesta con la investigación y el enlace al PR (EV-A-012) |
| Commit 4 (test isSet(int)) | `b2b88994aaed06f8bf00d74b3ad7bb6b10721b17` · [CSV-152] Add test for CSVRecord.isSet(int) with a null value · RUN-A-006 FAIL (EV-A-013) |
| Commit 5 (fix isSet(int)) | `497806c404fcb849bbaabe4a7631fede14acf7f9` · [CSV-152] Check that the value is not null in CSVRecord.isSet(int) · RUN-A-007 PASS (EV-A-014) |
| Build final | `mvn -B -ntp` → BUILD SUCCESS · 1650 pruebas, 0 fallos, 0 errores, 11 omitidas · RUN-A-008 PASS (EV-A-015) |
| Revisión del mantenedor en el PR | 2026-12-11: Gary D. Gregory dejó 3 comentarios (reformular el Javadoc de los dos isSet y unir los dos tests). Atendidos en el commit 6 |
| Commit 6 (revisión) | `36da0902f7fc60a2a2b4e30728bc9929e0b0042c` · [CSV-152] Reword isSet Javadoc and merge the null value tests |
| Build tras la revisión | `mvn -B -ntp` → BUILD SUCCESS · 1649 pruebas, 0 fallos, 0 errores, 11 omitidas · RUN-A-015 PASS (EV-A-017) |
| Decisión del mantenedor | 2026-12-11: G. Gregory indicó que isSet() comprueba la presencia del campo (un campo presente con null y uno faltante son estados distintos) y que prefiere aclarar el comportamiento existente. Se conserva la lógica original |
| Commit 7 (test del contrato) | `746dd54528f5acb30071d1f112d05fcfadbb6801` · [CSV-152] Test that isSet reports present null fields as set · RUN-A-016 FAIL (EV-A-018) |
| Commit 8 (lógica original + Javadoc) | `398e24f4a9992e2e6982ced80bc5ea8e82f98016` · [CSV-152] Keep isSet as a field presence check and clarify its Javadoc |
| Build final | `mvn -B -ntp` → BUILD SUCCESS · 1649 pruebas, 0 fallos, 0 errores, 11 omitidas · RUN-A-017 PASS (EV-A-019) |
| PR final HEAD SHA | `398e24f4a9992e2e6982ced80bc5ea8e82f98016` (antes `36da0902f7fc60a2a2b4e30728bc9929e0b0042c`, `497806c404fcb849bbaabe4a7631fede14acf7f9` y `5b1525080648d21d80dea4c14863105eaf4caa71`) |
| PR original | https://github.com/apache/commons-csv/pull/652 · [CSV-152] [javadoc] Clarify that CSVRecord.isSet() tests field presence (título final; antes "CSVRecord.isSet(String) returns false when the value is null" y "CSVRecord.isSet() returns false when the value is null") |
| Fecha/hora de apertura | 2026-12-11 13:03 (UTC-6) · 2026-12-11T19:03:06Z (EV-A-010) |
| Estado | Abierto, 8 commits, sin conflictos con la base. El cambio final es una aclaración del Javadoc de isSet y un test del contrato; la corrección de código se retiró por decisión del mantenedor (al 2026-12-11). PR creado ≠ aprobado o fusionado |
| CI | Java CI, CodeQL y Dependency Review en "action_required": GitHub Actions espera la aprobación de un mantenedor por ser la primera contribución. Build local equivalente: EV-A-009 |

## Persona B · Maykel Meoño González

| Dato | Valor |
|---|---|
| Fork | https://github.com/maykel0/commons-csv |
| Baseline SHA (Persona B) | `a8e8154e2a6deeeac20d9d2ca0938f6eda53d5c2` (23 commits después del baseline común) |
| Ambiente | Windows 11 · JDK Eclipse Adoptium 17.0.21 · Apache Maven 3.10.3 · `core.eol=lf` · `JAVA_TOOL_OPTIONS=-Dfile.encoding=UTF-8` |
| Build baseline | `mvn` → BUILD SUCCESS · 1648 pruebas, 0 fallos, 0 errores, 11 omitidas · RUN-B-05 PASS (EV-B-006), 2026-12-10 |
| Corridas previas del baseline | RUN-B-02 FAIL, 3 fallos (EV-B-002) · RUN-B-03 FAIL, 3 fallos (EV-B-004) · RUN-B-04 FAIL, 2 fallos (EV-B-005). Causa: saltos de línea CRLF y codificación Cp1252 en Windows |
| Reproducción del issue | `CSVFormat.RFC4180.format("", "", "", "")` imprime `"",,,` · RUN-B-01 (EV-B-003) |
| Issue | https://issues.apache.org/jira/browse/CSV-165 |
| Ramas | `maykel0:CSV-165-empty-record` → `apache:master` (rama creada desde `a8e8154e2a6deeeac20d9d2ca0938f6eda53d5c2`) |
| Commit 1 (test) | `09373f673bbdecc74edde01f1546af45a1d02f37` · [CSV-165] Add test for a record with several empty values |
| Commit 2 (test) | `ce11973427671b18f6bd0c6d3c8e97d885e7fb43` · [CSV-165] Add test for a record with a single empty value |
| Commit 3 (corrección) | `b4f710ffd7001f9a0e081343dfc24b03f29934cf` · [CSV-165] Omit quotes for an empty first value in records with several values |
| Commit 4 (changes.xml) | `9b3d031ea6bfdd0ab67981add86605e60199270b` · [CSV-165] Add changes.xml entry |
| Revisión cruzada | 2026-12-11: Valery dejó 4 comentarios (printRecord(Stream), justificación de pruebas existentes, lectura de vuelta, estilo) (EV-A-007). Atendidos en los commits 5 a 7 |
| Commit 5 (tests Stream) | `faa48b84ecd575c295ce8cec783f0e444b8d1127` · [CSV-165] Add tests for printRecord(Stream) |
| Commit 6 (corrección Stream) | `61195996866fdcf30125b52a022e06b27d10879b` · [CSV-165] Apply the empty first value rule to printRecord(Stream) |
| Commit 7 (tests) | `d4f49b367f285443a881822681231b962b74ae51` · [CSV-165] Simplify JiraCsv165Test and check the unquoted record is read back |
| Build final | `mvn` sobre `d4f49b367f285443a881822681231b962b74ae51` → BUILD SUCCESS · 1652 pruebas, 0 fallos, 11 omitidas · RUN-B-21 PASS (EV-B-017). Ciclo TDD documentado en EV-B-009 a EV-B-016 |
| PR final HEAD SHA | `d4f49b367f285443a881822681231b962b74ae51` |
| PR original | https://github.com/apache/commons-csv/pull/653 · [CSV-165] Omit quotes for an empty first value in records with several values |
| Fecha/hora de apertura | 2026-12-11 18:57 (UTC-6) · 2026-12-12T00:57:58Z |
| Estado | Abierto, 7 commits, sin revisiones aún (al 2026-12-11). PR creado ≠ aprobado o fusionado |
| CI | Java CI, CodeQL y Dependency Review en "action_required" (primera contribución; esperan aprobación de un mantenedor) |

## Notas

- Cuentas de Jira solicitadas por el portal de autoservicio de la ASF el 2026-12-05. Cuenta de Valery (vsalasv24) creada el 2026-12-05 a las 11:44 (EV-A-002); primer ingreso el 2026-12-08.
- Al 2026-12-09, `upstream/master` avanzó a `a8e8154e2a6deeeac20d9d2ca0938f6eda53d5c2` (23 commits después del baseline; ninguno cambia `CSVRecord.isSet(String)`). Antes de abrir el PR se hará rebase sobre `upstream/master` y se registrará aquí el nuevo SHA base.
- 2026-12-11: revisión cruzada. Maykel comentó los commits de CSV-152 (orden de atributos en changes.xml, corregido con amend; consistencia de isSet(int), planteada en Jira y en la descripción del PR). Valery comentó los commits de CSV-165 (EV-A-007).
- No usar SHA abreviados. Actualizar el HEAD final si hay pushes posteriores al PR.
- "PR creado" no equivale a "PR aprobado o fusionado".
- Cuenta de Jira de Maykel activa (usuario `maykelmg0311`, verificada el 2026-12-10).
