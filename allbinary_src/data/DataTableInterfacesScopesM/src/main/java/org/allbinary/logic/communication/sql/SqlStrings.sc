# Generated Code Do Not Modify
# jpackage org.allbinary.logic.communication.sql
# jclass SqlStrings extends Object
# jfield SqlStrings CREATE_DATABASE DROP_TABLE CREATE_TABLE START SELECT FROM SELECT_ALL WHERE AND UPDATE SET SELECT_ALL_FROM DELETE LIKE_QUOTE INSERT_INTO VALUES ORDER_BY COUNT ASC DESC PRIMARY_KEY END EQUAL_QUOTE CLOSE_QUOTE EQUAL_QUOTE_NO_SPACE ESCAPE DOUBLE_ESCAPE MORE_THAN_QUOTE LESS_THAN_QUOTE SINGLE_QUOTE_COMMA_SEP ID SQL_STATEMENT_LABEL COLUMN_VALUE CREATE_RETURN FIELD_VALUE
global SqlStrings__sinit = 0:i64
global SqlStrings__sv_instance = 0:i64
# jsig SqlStrings__sget_instance -> i64
fn SqlStrings__sget_instance ()
    returning i64
    (SqlStrings__clinit)
    return (deref SqlStrings__sv_instance)
# jsig SqlStrings__sset_instance i64 -> i64
fn SqlStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (SqlStrings__clinit)
    SqlStrings__sv_instance = v
    return v
# jsig SqlStrings__clinit -> i64
fn SqlStrings__clinit ()
    returning i64
    if ((deref SqlStrings__sinit) != 0:i64)
        return 0:i64
    SqlStrings__sinit = 1:i64
    (Object__clinit)
    SqlStrings__sv_instance = (SqlStrings__new_0)
    return 0:i64
# jsig SqlStrings__initFields i64 -> i64
fn SqlStrings__initFields (this)
    returning i64
    let this = (jI this)
    (SqlStrings__uset_CREATE_DATABASE this (jr_str "CREATE DATABASE "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_DROP_TABLE this (jr_str "DROP TABLE "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_CREATE_TABLE this (jr_str "CREATE TABLE "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_START this (jr_str " ("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_SELECT this (jr_str "SELECT "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_FROM this (jr_str " FROM "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_SELECT_ALL this (jr_str "SELECT *"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_WHERE this (jr_str " WHERE "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_AND this (jr_str " AND "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_UPDATE this (jr_str "UPDATE "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_SET this (jr_str " SET "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_SELECT_ALL_FROM this (jr_concat (SqlStrings__uget_SELECT_ALL this) (SqlStrings__uget_FROM this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_DELETE this (jr_str "DELETE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_LIKE_QUOTE this (jr_str " LIKE \""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_INSERT_INTO this (jr_str "INSERT INTO "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_VALUES this (jr_str " VALUES ('"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_ORDER_BY this (jr_str "ORDER BY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_COUNT this (jr_str "COUNT("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_ASC this (jr_str "ASC"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_DESC this (jr_str "DESC"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_PRIMARY_KEY this (jr_str "PRIMARY KEY("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_END this (jr_str ") )"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_EQUAL_QUOTE this (jr_str " = \""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_CLOSE_QUOTE this (jgetf_QUOTE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_EQUAL_QUOTE_NO_SPACE this (jr_str "=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_ESCAPE this (jr_str "\\"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_DOUBLE_ESCAPE this (jr_str "\\\\"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_MORE_THAN_QUOTE this (jr_str " > \""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_LESS_THAN_QUOTE this (jr_str " < \""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_SINGLE_QUOTE_COMMA_SEP this (jr_str "','"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_ID this (jr_str "ID"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_SQL_STATEMENT_LABEL this (jr_str "SQL Statement: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_COLUMN_VALUE this (jr_str "\x0AColumn Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_CREATE_RETURN this (jr_str " Created Successfully"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlStrings__uset_FIELD_VALUE this (jr_str "\x0AField Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SqlStrings__init_0 i64 -> i64
fn SqlStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SqlStrings__initFields this)
# jsig SqlStrings__new_0 -> i64
fn SqlStrings__new_0 ()
    returning i64
    (SqlStrings__clinit)
    local this : i64 = (jnew (deref jcid_SqlStrings) (deref jsize_SqlStrings))
    (SqlStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SqlStrings__s_getInstance_0 -> i64
fn SqlStrings__s_getInstance_0 ()
    returning i64
    (SqlStrings__clinit)
    return (SqlStrings__sget_instance)

