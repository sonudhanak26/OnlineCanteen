# Online Canteen (Java + JSP + Servlet + MySQL + Tomcat)

## How to Run (Eclipse + Tomcat)
1. Create MySQL DB and tables (see `db/canteen.sql`). Update credentials in `DBUtil.java` if needed.
2. In Eclipse: `File > Import > Maven > Existing Maven Projects` and select this folder.
3. Add Apache Tomcat 9/10 and set as server.
4. Right click project > `Run As > Run on Server`.
5. Visit `http://localhost:8080/OnlineCanteen/`

## Default Admin
After running SQL, update any user role to `admin` in DB to access admin page.

## Notes
- Simple session-based cart.
- Plain JDBC (no frameworks) for clarity.
