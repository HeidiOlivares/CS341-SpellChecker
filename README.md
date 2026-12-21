# Fitness Aide App

CS222 Final Project --- a membership-based web application that allows
users to create an account, log in with a virtual numeric keypad, and
view exercises by muscle group.

## Technologies

-   **Frontend:** HTML, CSS, JavaScript
-   **Backend:** PHP
-   **Database:** MySQL

## Project Files

  -----------------------------------------------------------------------
  File                                Purpose
  ----------------------------------- -----------------------------------
  `index.php`                         Login page with a virtual keypad;
                                      password digits are masked.

  `signup.php`                        Member registration form.

  `welcome.php`                       Protected page where logged-in
                                      members select a muscle group and
                                      view its exercises.

  `logout.php`                        Ends the member's session.

  `config.php`                        Stores the MySQL connection
                                      settings.

  `schema.sql`                        SQL used to create the `members`
                                      and `exercises` tables and insert
                                      sample exercises.

  `keypad.js`                         Handles the virtual keypad
                                      behavior.

  `style.css`                         Styles the application interface.
  -----------------------------------------------------------------------

## Database

The application uses two MySQL tables:

-   **`members`** --- stores member names, email addresses, hashed
    passwords, and account creation dates.
-   **`exercises`** --- stores muscle groups and the exercise activities
    associated with them.

Passwords are stored as hashes rather than plain text. Database queries
use prepared statements, and the exercise lookup page requires a
logged-in session.

## Setup and Deployment (GoDaddy cPanel)

1.  In GoDaddy, open **My Products → Web Hosting → Manage → cPanel
    Admin**.
2.  In cPanel, open **MySQL Databases**. Create a database and a MySQL
    user with a password.
3.  Add the MySQL user to the database and grant it **All Privileges**.
    Record the exact database name and username shown in cPanel; GoDaddy
    may add an account prefix.
4.  Open **phpMyAdmin** in cPanel and select the database you created.
5.  Open `schema.sql` in a code editor. If the database was already
    created in cPanel, remove the `CREATE DATABASE` and `USE` statements
    before running the remaining SQL in phpMyAdmin's **SQL** tab. Run
    the schema only once to avoid inserting duplicate sample exercises.
6.  In `config.php`, enter the database connection details:
    -   Database host (commonly `localhost` on cPanel hosting; confirm
        with your hosting settings if needed).
    -   Full database name.
    -   Full MySQL username.
    -   MySQL user's password.
7.  Upload the application files to a folder under `public_html`, such
    as `public_html/fitness_aide/`. Keep the files together in that
    folder.
8.  Visit `https://yourdomain.com/fitness_aide/` and replace the example
    domain with the actual domain for the hosted site.

## Testing

Before submitting the project, test the following:

-   Create a new member account.
-   Log in using the virtual keypad.
-   Confirm that the password is masked on the login screen.
-   Select each available muscle group and submit the selection.
-   Confirm that the matching exercises appear.
-   Log out and confirm that the protected page requires login.
-   Try an incorrect password and an email address that has already been
    registered.
-   Open the public site in a private/incognito browser window to
    confirm that it is accessible without being logged in to GoDaddy.

## Submission Checklist

Refer to the assignment instructions for the final required
deliverables. The project checklist discussed during setup was:

-   Public URL for the live application.
-   Screenshot of the **Structure** tab for the `members` table.
-   Screenshot of the **Structure** tab for the `exercises` table.
-   PHP source files: `index.php`, `signup.php`, `welcome.php`,
    `logout.php`, and `config.php`.

Include `style.css`, `keypad.js`, and `schema.sql` as well if the
instructor requests all project files.

## Security Notes

-   Do not publish your real database password in a public GitHub
    repository.
-   Keep real database credentials on the hosting server. If sharing
    `config.php` as part of a source-code submission, follow your
    instructor's directions and replace sensitive credentials with
    placeholders in the copy you share.
-   Use the exact database credentials configured in GoDaddy; the
    GoDaddy account password is not the MySQL user's password.

## Live Application

Replace this example URL with the public URL of your deployed
application:

`https://yourdomain.com/fitness_aide/`
