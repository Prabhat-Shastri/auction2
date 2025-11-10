Start with migrations, 
cd into migration

You need a .env file inside migrations 
This is the structure to be followed:-

MYSQL_HOST=localhost
MYSQL_PORT=3306
MYSQL_USER=root
MYSQL_PASS=password
DB_NAME=buyme

^^ Change these credentials to your DB credentials. 

npm install
npm run migrate 

Instructions to setup the remaining
mvn clean package
mvn tomcat7:run
Run it on localhost:8080

Test with these credentials:-
- Username: 'demo', Password: 'demo123'
- Username: 'alice', Password: `alicepw'
- Usernmae: 'vamsi', Password: 'vamsi123'
