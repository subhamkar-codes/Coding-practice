# LeetCode: SQL Practice (MySQL)

Solutions to LeetCode database problems, written in **MySQL** while learning SQL alongside my Java and Spring Boot work.

I started SQL practice here because my projects use MySQL, and I want to write queries confidently instead of only relying on the ORM.

**Status:** In progress

**Solved:** 1 problem

---

## Problems

| # | Problem | File | Difficulty | Approach |
|---|---------|------|------------|----------|
| 175 | Combine Two Tables | `P0175_CombineTwoTables.sql` | Easy | `LEFT JOIN` from `Person` to `Address` on `personId`, so every person is kept. When there is no matching address, `city` and `state` come back as `NULL`. |
| 181 | Employees Earning More Than Their Managers | `P0181_EmployeesEarningMoreThanTheirManagers.sql` | Easy | Self-join `Employee` as `e` (employee) and `m` (manager) on `e.managerId = m.id`,then keep rows where `e.salary > m.salary`. Employees with no manager drop out of the inner join. |
| 182 | Duplicate Emails | `P0182_DuplicateEmails.sql` | Easy | Group rows by `email` and keep only groups with more than one row using `HAVING COUNT(email) > 1`. |
| 183 | Customers Who Never Order | `P0183_CustomersWhoNeverOrder.sql` | Easy | `LEFT JOIN` `Customers` to `Orders` on `id = customerId`, then keep rows where `Orders.customerId IS NULL`, meaning the customer had no match. |
| 196 | Delete Duplicate Emails | `P0196_DeleteDuplicateEmails.sql` | Easy | Self-join `Person` as `p` and `q` on `email`, and `DELETE p` where `p.id > q.id`, so only the smallest `id` per email remains. |
| 197 | Rising Temperature | `P0197_RisingTemperature.sql` | Easy | Self-join `Weather` as `today` and `yesterday` on `yesterday.recordDate = DATE_SUB(today.recordDate, INTERVAL 1 DAY)`, then keep rows where `today.temperature > yesterday.temperature`. |
| 511 | Game Play Analysis I | `P0511_GamePlayAnalysisI.sql` | Easy | `GROUP BY player_id` and take `MIN(event_date)` as `first_login`, so each player appears once with their earliest date. |
| 577 | Employee Bonus | P0577_EmployeeBonus.sql | Easy | `LEFT JOIN` `Employee` to `Bonus` on `empId` so every employee is kept, then keep rows where `bonus < 1000` or `bonus IS NULL` (no bonus row). |
| 584 | Find Customer Referee | P0584_FindCustomerReferee.sql | Easy | Select `name` from `Customer` where `referee_id != 2` or `referee_id IS NULL`, because `NULL != 2` is not true. |
| 586 | Customer Placing the Largest Number of Orders | P0586_CustomerPlacingTheLargestNumberOfOrders.sql | Easy | Use a CTE to calculate each customer's order count, then a scalar subquery with MAX() to find the customer with the highest count. |
| 595 | Big Countries | P0595_BigCountries.sql | Easy | Select name, population, and area from World using WHERE with OR to filter countries having population >= 25,000,000 or area >= 3,000,000. |
| 596 | Classes With at Least 5 Students | P0596_ClassesWithAtLeast5Students.sql | Easy | Group rows by class and use COUNT() with HAVING to find classes containing at least 5 students. |
| 607 | Sales Person | P0607_SalesPerson.sql | Easy | Use a subquery with JOIN and NOT IN to exclude salespeople who have made at least one sale to the company named RED. |
| 610 | Triangle Judgement | P0610_TriangleJudgement.sql | Easy | Apply the Triangle Inequality Theorem using GREATEST(), arithmetic operations, and CASE WHEN to determine whether three sides form a valid triangle. |
| 619 | Biggest Single Number | P0619_BiggestSingleNumber.sql | Easy | Use GROUP BY and HAVING COUNT() to identify single-occurrence numbers, then a derived table and MAX() to find the greatest. |
| 620 | Not Boring Movies | P0620_NotBoringMovies.sql | Easy | Filter movies using modulo (%) to identify odd IDs, exclude specific descriptions using WHERE, and sort results by rating with ORDER BY DESC. |
| 627 | Swap Sex of Employees | P0627_SwapSexOfEmployees.sql | Easy | Update existing table values using UPDATE and SET, with CASE WHEN to conditionally swap employee gender values. |
| 1050 | Actors and Directors Who Cooperated At Least Three Times | P1050_ActorsAndDirectorsWhoCooperatedAtLeastThreeTimes.sql | Easy | Group records by actor-director pairs using GROUP BY, then filter groups with at least three collaborations using HAVING and COUNT(). |
New rows are added only for problems marked solved on LeetCode.
| 1068 | Product Sales Analysis I | P1068_ProductSalesAnalysisI.sql | Easy | Combine sales and product information using INNER JOIN on the common product_id column to retrieve product name, year, and price. |
| 1075 | Project Employees I | P1075_ProjectEmployeesI.sql | Easy | Join Project and Employee tables, group employees by project_id, calculate average experience using SUM() and COUNT(), and round the result using ROUND(). |
| 1084 | Sales Analysis III | P1084_SalesAnalysisIII.sql | Easy | Use a subquery with GROUP BY and HAVING to identify products whose earliest and latest sales dates both fall within Q1 2019 using MIN() and MAX(). |
| 1141 | User Activity for the Past 30 Days I | P1141_UserActivityForThePast30DaysI.sql | Easy | Filter activity records within a 30-day date range using WHERE, group by activity_date, and count unique daily users using COUNT(DISTINCT user_id). |
---

## Example

**175. Combine Two Tables**

```sql
SELECT p.firstName,
       p.lastName,
       a.city,
       a.state
FROM Person p
LEFT JOIN Address a
    ON a.personId = p.personId;
```

---

## Concepts practised

- Selecting specific columns instead of `SELECT *`
- `LEFT JOIN` to keep every row from the left table
- Joining two tables on a shared key (`personId`)
- How `NULL` appears when a join finds no match
- Table aliases for shorter, clearer queries
- Self-join: joining a table to itself with two aliases
- `GROUP BY` with `HAVING` to filter groups, and why `WHERE` can't filter aggregates
- `DELETE` with a self-join, and testing a delete with a `SELECT` first
This list grows only when a new idea comes up, not with every problem.
- Date arithmetic in a join with `DATE_SUB`, so rows are matched by calendar day and not by row order


---

## How I work on each problem

1. Read the table schemas and the sample output first.
2. Create the tables and a few rows in MySQL Workbench, including edge cases such as a person with no address.
3. Write the query and compare the result with the expected output by hand.
4. Clean it up: uppercase keywords, one clause per line, aliases, no unused columns.
5. Submit on LeetCode, then add the row to the table once the problem is marked solved.

---

## Query style

- Keywords in uppercase (`SELECT`, `FROM`, `LEFT JOIN`, `ON`)
- One clause per line
- Short aliases for tables once a query has a join
- Column names listed explicitly instead of `SELECT *`
- Only the final query is saved in the file; scratch queries used for checking data are left out

---

## Running a query

Each file holds one solution query.

1. Open MySQL Workbench and connect to a local MySQL server.
2. Create the tables from the problem's SQL schema, and insert the sample data.
3. Paste the query from the `.sql` file and run it.

On LeetCode, paste the same query into the MySQL editor and submit.

---

## Notes

- Problems belong to LeetCode, linked by title on the platform. This folder holds only my own solutions.
- Related folders in this repo: `solutions/src` (Java solutions).
- Related project: `sql-basics`, where I keep my own SQL learning notes.
