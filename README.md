# ComputerCenterShop v2 JavaFX starter

Projecte inicial d'alumnat per a RA3. Manté JavaFX com a acces visible i deixa pendents controlats en la capa ORM.

## Requisits

- JDK 25 LTS.
- Maven.
- MySQL local.
- Base de dades `computercenter_v2`.
- Scene Builder per editar FXML si cal.

## Execucio

```powershell
mvn compile
mvn javafx:run
```

La primera execucio pot mostrar missatges pendents vinculats a issues RA3. Aixo es intencionat: el backlog guia la implementacio.

La compilació no implica que la persistència ORM estigui implementada: les entitats, la factoria de sessions i el DAO es completen durant les issues. Consulta la guia de preparació de MySQL del visor: cal crear el compte local de pràctiques `ra3_alumne` amb la contrasenya didàctica indicada. Aquest compte i la contrasenya distribuïda són públics i només s'han d'utilitzar per a una base local de pràctiques. No incorporis contrasenyes reals als commits.

El fitxer `files/users.txt` només conté usuaris ficticis per al login de demostració. No són usuaris de MySQL ni credencials aptes per a un sistema real. El `.gitignore` exclou sortides de compilació i alguns fitxers locals, però no protegeix automàticament el contingut d'un fitxer versionat: no substitueixis la contrasenya didàctica de `hibernate.cfg.xml` per una contrasenya real i després la publiquis.

## Flux de treball

El professorat proporciona el repositori GitHub de treball basat en aquest starter. Clona'l localment, importa'l com a projecte Maven a Eclipse i treballa una issue cada vegada. Després de cada canvi o validació, fes `commit` i `push`, anota la prova local al `README.md` del teu repositori i actualitza l'estat de la issue. Si una prova integrada depèn d'una issue posterior, deixa-la indicada com a pendent i executa-la després. A les issues de validació pots registrar la prova al README sense forçar un canvi de codi.

## Issues vinculats al codi pendent

| Issue | Fitxer principal |
| --- | --- |
| RA3-ISSUE-02 | `src/main/resources/hibernate.cfg.xml` |
| RA3-ISSUE-03 | `src/main/resources/hibernate.cfg.xml` |
| RA3-ISSUE-04 | `src/model/Product.java` |
| RA3-ISSUE-05 | `src/model/ProductHistory.java` |
| RA3-ISSUE-06 | `src/dao/hibernate/HibernateUtil.java` i inicialització del DAO |
| RA3-ISSUE-07 | `src/dao/hibernate/ProductDaoImplHibernate.java` |
| RA3-ISSUE-08 | `src/dao/hibernate/ProductDaoImplHibernate.java` |
| RA3-ISSUE-09 | `src/dao/hibernate/ProductDaoImplHibernate.java` |
| RA3-ISSUE-10 | `src/dao/hibernate/ProductDaoImplHibernate.java` |
| RA3-ISSUE-11 | `src/dao/hibernate/ProductDaoImplHibernate.java` |
| RA3-ISSUE-12 | `src/main/Ra3ObjectStateDemo.java` |
| RA3-ISSUE-13 | `src/dao/hibernate/ProductDaoImplHibernate.java` |

## Decisions

- La UI JavaFX no conte logica Hibernate.
- El codi pendent esta a configuracio, entitats, utilitat de sessions i DAO ORM.
- El projecte complet és una referència docent, no el punt de partida de l'alumnat.
- El sidecar RA3 declara aquest starter com a punt de partida del repositori de treball.

## Fora d'abast

No substituir Hibernate per JDBC, ObjectDB, MongoDB, fitxers ni serveis externs.
