create or replace procedure getEmpSal(
emp_id IN varchar,
emp_sal OUT varchar)
AS
BEGIN
    select esal into emp_sal from emp where eid =emp_id;
END;