# Validacio RA3 JavaFX starter

Data: 2026-08-17

## Projecte

```text
fonts-i-projectes-base/ComputerCenterShop_v2_javafx_starter/
```

## Comprovacions aplicades

| Comprovacio | Resultat |
| --- | --- |
| Variant starter separada | OK |
| POM amb JDK 25 LTS | OK |
| Dependencies JavaFX | OK |
| Dependencies Hibernate/MySQL conservades | OK |
| FXML editable amb Scene Builder | OK |
| `hibernate.cfg.xml` sense DTD externa per Eclipse | OK |
| Controladors sense imports Hibernate | OK |
| Servei separat entre JavaFX i DAO | OK |
| TODOs vinculats a issues RA3 | OK |
| Codi pendent situat en capa ORM | OK |
| DAO auxiliar de fitxer requerit per `Employee.login()` | OK |
| Sidecar modificat | NO |

## Pendents intencionats

- `RA3-ISSUE-02`: configuracio Hibernate.
- `RA3-ISSUE-03`: registre d'entitats.
- `RA3-ISSUE-04`: mapatge de `Product`.
- `RA3-ISSUE-05`: mapatge de `ProductHistory`.
- `RA3-ISSUE-06`: `HibernateUtil` i `SessionFactory`.
- `RA3-ISSUE-07` a `RA3-ISSUE-11`: operacions ORM.
- `RA3-ISSUE-13`: errors controlats.

## Validacio pendent

Cal executar en un entorn amb JDK 25, Maven i MySQL:

```powershell
mvn compile
mvn javafx:run
```

El projecte ha de compilar amb dependencias disponibles. En execucio, els missatges pendents son part del disseny del starter.

Correccio 2026-08-17: s'han incorporat `dao/Dao.java` i `dao/DaoImplFile.java` per satisfer la dependencia transitoria de `Employee.login()`. Aquesta dependencia queda com a suport heretat de login per fitxer i no substitueix el focus ORM de RA3.

Correccio 2026-08-17: s'ha retirat el `DOCTYPE` extern de `hibernate.cfg.xml` per evitar l'error d'Eclipse `downloading external resources is disabled`.

## Actualització del punt de partida — 2026-12-15

L'starter es distribueix amb el ZIP homònim, sense sortides `target/` ni binaris. Maven ha compilat les fonts en una còpia temporal amb JDK 25; la capa ORM continua intencionadament incompleta. Els usuaris de `files/users.txt` són dades fictícies del login de demostració, no credencials MySQL.

En aquella comprovació continuaven pendents l'execució visual normal a l'equip docent i una guia reproduïble de MySQL. La compilació no acredita l'execució de les operacions ORM abans de resoldre les issues.

El 2026-12-15 s'ha declarat al fitxer de configuració un compte didàctic públic `ra3_alumne`, només per a la base local de pràctiques. La guia del visor descriu com crear-lo. En una prova amb usuari i base temporals, aquests permisos han permès crear l'esquema i executar CRUD amb el projecte complet; els dos recursos temporals s'han eliminat. No s'han completat les tasques ORM ni modificat les issues. Cal mantenir una contrasenya d'administrador diferent i no utilitzar aquest compte en servidors compartits o de producció.

## Ajust del backlog ORM — 2026-12-15

Les 14 issues ORM i els TODO de seguiment s'han alineat amb les decisions docents; el starter conserva els mètodes ORM pendents i JavaFX. Maven compila l'starter en una còpia aïllada. S'ha comprovat la referència completa amb MySQL i JavaFX i també una còpia temporal del starter completada amb les fonts de referència: aquestes proves no equivalen a un pilot real issue per issue ni a una instal·lació neta de l'alumnat.
