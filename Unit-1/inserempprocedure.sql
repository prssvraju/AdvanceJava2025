create or replace procedure insertemp(
e_id in varchar,
e_name in varchar,
e_sal in varchar,
result out varchar)
AS
BEGIN
    insert into emp values(e_id,e_name,e_sal);
    commit;
    result:='true';
    EXCEPTION
        WHEN OTHERS THEN
        result := 'false';
        ROLLBACK;
end;