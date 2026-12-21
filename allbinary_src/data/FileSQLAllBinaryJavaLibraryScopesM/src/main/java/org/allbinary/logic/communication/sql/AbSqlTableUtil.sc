#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.communication.sql
# jclass AbSqlTableUtil extends Object
# jfield AbSqlTableUtil logUtil EXTENSION END SAVING_BACKUP_PATH FILE_LABEL METHOD_RESTORE_TABLE METHOD_BACKUP_TABLE METHOD_BACKUP_FILE METHOD_GET_OUTPUT_STREAM TABLE_CREATION_SUCCESS DROPPED_SUCCESS SAVING APPENDING TABLE_LABEL BACKUP_SUCCESS ERROR_CREATING TOTAL_LABEL SECTION_LABEL DASH PORTION_RESTORED specialCharArray NEW_LINE stringUtil commonStrings commonSeps sqlStrings
global AbSqlTableUtil__sinit = 0:i64
global AbSqlTableUtil__sv_instance = 0:i64
# jsig AbSqlTableUtil__sget_instance -> i64
fn AbSqlTableUtil__sget_instance ()
    returning i64
    (AbSqlTableUtil__clinit)
    return (deref AbSqlTableUtil__sv_instance)
# jsig AbSqlTableUtil__sset_instance i64 -> i64
fn AbSqlTableUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbSqlTableUtil__clinit)
    AbSqlTableUtil__sv_instance = v
    return v
# jsig AbSqlTableUtil__clinit -> i64
fn AbSqlTableUtil__clinit ()
    returning i64
    if ((deref AbSqlTableUtil__sinit) != 0:i64)
        return 0:i64
    AbSqlTableUtil__sinit = 1:i64
    (Object__clinit)
    AbSqlTableUtil__sv_instance = (AbSqlTableUtil__new_0)
    return 0:i64
# jsig AbSqlTableUtil__initFields i64 -> i64
fn AbSqlTableUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AbSqlTableUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_EXTENSION this (jr_str ".adb"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_END this (jr_str "')\x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_SAVING_BACKUP_PATH this (jr_str "Saving Backup: Path: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_FILE_LABEL this (jr_str " File: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_METHOD_RESTORE_TABLE this (jr_str "restoreTable()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_METHOD_BACKUP_TABLE this (jr_str "backupTable()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_METHOD_BACKUP_FILE this (jr_str "backupFile()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_METHOD_GET_OUTPUT_STREAM this (jr_str "getOutputStream()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_TABLE_CREATION_SUCCESS this (jr_str "Table Creation Successful: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_DROPPED_SUCCESS this (jr_str " Dropped Successfully"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_SAVING this (jr_str "Saving: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_APPENDING this (jr_str "Appending: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_TABLE_LABEL this (jr_str "Table: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_BACKUP_SUCCESS this (jr_str " Backup Success"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_ERROR_CREATING this (jr_str "Error Creating: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_TOTAL_LABEL this (jr_str " Total: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_SECTION_LABEL this (jr_str " Section: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_DASH this (jr_str " - "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_PORTION_RESTORED this (jr_str " Portion Restored"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_specialCharArray this (do (let ja1 = (jr_newArray 3:i64)) (jr_aput ja1 0:i64 10:i64) (jr_aput ja1 1:i64 12:i64) (jr_aput ja1 2:i64 13:i64) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_NEW_LINE this (jr_str "\\n"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_sqlStrings this (SqlStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlTableUtil__init_0 i64 -> i64
fn AbSqlTableUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbSqlTableUtil__initFields this)
# jsig AbSqlTableUtil__new_0 -> i64
fn AbSqlTableUtil__new_0 ()
    returning i64
    (AbSqlTableUtil__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlTableUtil) (deref jsize_AbSqlTableUtil))
    (AbSqlTableUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbSqlTableUtil__s_getInstance_0 -> i64
fn AbSqlTableUtil__s_getInstance_0 ()
    returning i64
    (AbSqlTableUtil__clinit)
    return (AbSqlTableUtil__sget_instance)
# jsig AbSqlTableUtil__m_getOutputStream_2__pSS i64 i64 i64 -> i64
fn AbSqlTableUtil__m_getOutputStream_2__pSS (this p_backupPath p_tableName)
    returning i64
    let this = (jI this)
    let p_backupPath = (jI p_backupPath)
    let p_tableName = (jI p_tableName)
    local l_backupPath : i64 = p_backupPath
    local l_tableName : i64 = p_tableName
    loop ()
        local l_fileName : i64 = (jr_concat (deref l_tableName) (AbSqlTableUtil__uget_EXTENSION this))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlTableUtil__uget_logUtil this) (jr_concat (AbSqlTableUtil__uget_SAVING this) (deref l_tableName)) this (AbSqlTableUtil__uget_METHOD_GET_OUTPUT_STREAM this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_backupFilePath : i64 = (AbPath__new_2 (deref l_backupPath) (deref l_fileName))
        if ((deref jexc) != 0:i64)
            break;
        local l_backupFile : i64 = (AbFile__s_createAbFile_1__hO__xAbPath (deref l_backupFilePath))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_exists_0 (deref l_backupFile)))
            (jm_backupFile_3__hOSS__xAbPath_String_String this (deref l_backupFilePath) (deref l_backupPath) (deref l_tableName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_0 (deref l_backupFile))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_createNewFile_0 (deref l_backupFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_outputStream : i64 = (AbFileOutputStream__new_1 (deref l_backupFile))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_outputStream)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlTableUtil__uget_logUtil this) (jr_str "Create File") this (AbSqlTableUtil__uget_METHOD_GET_OUTPUT_STREAM this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlTableUtil__m_backupFile_3__pOSS__xAbPath_String_String i64 i64 i64 i64 -> i64
fn AbSqlTableUtil__m_backupFile_3__pOSS__xAbPath_String_String (this p_path p_backupPath p_tableName)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    let p_backupPath = (jI p_backupPath)
    let p_tableName = (jI p_tableName)
    local l_path : i64 = p_path
    local l_backupPath : i64 = p_backupPath
    local l_tableName : i64 = p_tableName
    loop ()
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_timeLong : i64 = (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jm_toString_0 (deref l_timeLong))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_fileName : i64 = (jr_concat (deref l_tableName) (AbSqlTableUtil__uget_EXTENSION this))
        (jm_append_1__hS (deref l_stringBuffer) (deref l_backupPath))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        local l_backupAbPath : i64 = (AbPath__new_1 (jm_toString_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_SAVING_BACKUP_PATH this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toFileSystemString_0 (deref l_backupAbPath)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_FILE_LABEL this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (AbSqlTableUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (AbSqlTableUtil__uget_METHOD_BACKUP_FILE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (Directory__s_create_1__hO__xAbPath (deref l_backupAbPath))
        if ((deref jexc) != 0:i64)
            break;
        local l_backupFileBak : i64 = (AbFile__s_createAbFile_1__hS (jm_toFileSystemString_0 (deref l_backupAbPath)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_createNewFile_0 (deref l_backupFileBak))
        if ((deref jexc) != 0:i64)
            break;
        (jm_copy_2__hOO__xAbPath_AbPath (FileUtil__s_getInstance_0) (deref l_path) (deref l_backupAbPath))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlTableUtil__uget_logUtil this) (jgetf_EXCEPTION (AbSqlTableUtil__uget_commonStrings this)) this (AbSqlTableUtil__uget_METHOD_BACKUP_FILE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlTableUtil__m_convertNewLines_1__pS i64 i64 -> i64
fn AbSqlTableUtil__m_convertNewLines_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_lastIndex : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jm_length_0 (deref l_value)))))
            l_index = (String__m_indexOfChar_2 (deref l_value) (jr_aget (AbSqlTableUtil__uget_specialCharArray this) 0:i64) (deref l_lastIndex))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) != -1:i64)))
                local l_nextLine : i64 = (jm_substring_2__hII (deref l_value) (deref l_lastIndex) (ji ((deref l_index) - 1:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_nextLine))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_NEW_LINE this))
                if ((deref jexc) != 0:i64)
                    break;
                l_lastIndex = (ji ((deref l_index) + 1:i64))
                _;
            else
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_lastIndex) < (jm_length_0 (deref l_value)))))
        (jm_append_1__hS (deref l_stringBuffer) (jm_substring_2__hII (deref l_value) (deref l_lastIndex) (jm_length_0 (deref l_value))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig AbSqlTableUtil__m_backupTable_1__pO__xAbSqlTable i64 i64 -> i64
fn AbSqlTableUtil__m_backupTable_1__pO__xAbSqlTable (this p_abSqlTable)
    returning i64
    let this = (jI this)
    let p_abSqlTable = (jI p_abSqlTable)
    local l_abSqlTable : i64 = p_abSqlTable
    local l_tableName : i64 = (jm_getTableName_0 (deref l_abSqlTable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_count : i64 = 0:i64
        local l_sqlStatement : i64 = (jr_concat (jgetf_SELECT_ALL_FROM (AbSqlTableUtil__uget_sqlStrings this)) (deref l_tableName))
        local l_path : i64 = (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_BACKUP_PATH (PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (Directory__s_create_1__hO__xAbPath (AbPath__new_1 (deref l_path)))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AbSqlTableUtil__uget_logUtil this) (jr_concat (AbSqlTableUtil__uget_ERROR_CREATING this) (deref l_path)) this (AbSqlTableUtil__uget_METHOD_BACKUP_TABLE this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_rset : i64 = (jm_executeSQLStatement_1__hS (deref l_abSqlTable) (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        local l_rsmd : i64 = (jm_getMetaData_0 (deref l_rset))
        if ((deref jexc) != 0:i64)
            break;
        local l_colNum : i64 = (jm_getColumnCount_0 (deref l_rsmd))
        if ((deref jexc) != 0:i64)
            break;
        local l_QUERY_START : i64 = (jm_toString_0 (jm_append_1__hU (jm_append_1__hS (jm_append_1__hS (StringBuilder__new_0) (jgetf_INSERT_INTO (AbSqlTableUtil__uget_sqlStrings this))) (deref l_tableName)) (jgetf_VALUES (AbSqlTableUtil__uget_sqlStrings this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_outputStream : i64 = (jm_getOutputStream_2__hSS this (deref l_path) (deref l_tableName))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_QUERY_START))
                if ((deref jexc) != 0:i64)
                    break;
                local l_i : i64 = 1:i64
                local jfirst_N78376 : bool = true
                loop ()
                    if (not (deref jfirst_N78376))
                        l_i = (ji ((deref l_i) + 1:i64))
                        _;
                    jfirst_N78376 = false
                    if (not (jt (jb ((deref l_i) < (deref l_colNum)))))
                        break;
                    local l_value : i64 = (jm_getString_1__hI (deref l_rset) (deref l_i))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_convertNewLines_1__hS this (deref l_value))))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SINGLE_QUOTE_COMMA_SEP (AbSqlTableUtil__uget_sqlStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hU (deref l_stringBuffer) (jm_getString_1__hI (deref l_rset) (deref l_colNum)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_END this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_sqlStatementLine : i64 = (jm_toString_0 (deref l_stringBuffer))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbSqlTableUtil__uget_logUtil this) (jr_concat (AbSqlTableUtil__uget_APPENDING this) (deref l_sqlStatementLine)) this (AbSqlTableUtil__uget_METHOD_BACKUP_TABLE this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_write_1__hU (deref l_outputStream) (jm_getBytes_0 (deref l_sqlStatementLine)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_1__hO__xOutputStream (StreamUtil__s_getInstance_0) (deref l_outputStream))
        if ((deref jexc) != 0:i64)
            break;
        return (jr_concat (jr_concat (AbSqlTableUtil__uget_TABLE_LABEL this) (deref l_tableName)) (AbSqlTableUtil__uget_BACKUP_SUCCESS this))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlTableUtil__uget_logUtil this) (jr_str "Backup Table Failed\x0ASQL Statement") this (AbSqlTableUtil__uget_METHOD_BACKUP_TABLE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (AbSqlTableUtil__uget_TABLE_LABEL this) (deref l_tableName)) (jr_str " Backup Failed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlTableUtil__m_restoreTable_2__pOO__xAbSqlTable_Portion i64 i64 i64 -> i64
fn AbSqlTableUtil__m_restoreTable_2__pOO__xAbSqlTable_Portion (this p_abSqlTable p_portion)
    returning i64
    let this = (jI this)
    let p_abSqlTable = (jI p_abSqlTable)
    let p_portion = (jI p_portion)
    local l_abSqlTable : i64 = p_abSqlTable
    local l_portion : i64 = p_portion
    local l_tableName : i64 = (jm_getTableName_0 (deref l_abSqlTable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_path : i64 = (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_BACKUP_PATH (PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_current : i64 = (jm_intValue_0 (jm_getCurrent_0 (deref l_portion)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_current) == 0:i64)))
            if (jt (Directory__s_create_1__hO__xAbPath (AbPath__new_1 (deref l_path))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbSqlTableUtil__uget_logUtil this) (jr_concat (AbSqlTableUtil__uget_ERROR_CREATING this) (deref l_path)) this (AbSqlTableUtil__uget_METHOD_RESTORE_TABLE this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        local l_backupFile : i64 = (AbFile__s_createAbFile_2__hSS (deref l_path) (jr_concat (deref l_tableName) (AbSqlTableUtil__uget_EXTENSION this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedLineReader : i64 = (BufferedLineReader__new_1 (deref l_backupFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_getSize_0 (deref l_bufferedLineReader))
        if ((deref jexc) != 0:i64)
            break;
        local l_section : i64 = (jladd (jldiv (deref l_size) (jm_intValue_0 (jm_getTotal_0 (deref l_portion)))) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_start : i64 = (jlmul (deref l_section) (deref l_current))
        local l_end : i64 = (jladd (deref l_start) (deref l_section))
        if (jt (jb ((deref l_end) > (deref l_size))))
            l_end = (deref l_size)
            _;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_TOTAL_LABEL this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_stringBuffer) (jr_strOfLong (deref l_size)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_SECTION_LABEL this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_stringBuffer) (jr_strOfLong (deref l_start)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_DASH this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_stringBuffer) (jr_strOfLong (deref l_end)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlTableUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (AbSqlTableUtil__uget_METHOD_RESTORE_TABLE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_readUpToLines_1__hL (deref l_bufferedLineReader) (deref l_start))
        if ((deref jexc) != 0:i64)
            break;
        local l_line : i64 = (jgetf_EMPTY_STRING (AbSqlTableUtil__uget_stringUtil this))
        loop ()
            if (jt (jb ((jt (jb ((jm_getCurrent_0 (deref l_bufferedLineReader)) < (deref l_end)))) and (jt (jm_ready_0 (deref l_bufferedLineReader))))))
                l_line = (jm_readLine_0 (deref l_bufferedLineReader))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_length_0 (deref l_line)) > 1:i64)))
                    (jm_executeSQLStatement_1__hS (deref l_abSqlTable) (deref l_line))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (AbSqlTableUtil__uget_commonSeps this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_TABLE_LABEL this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_tableName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_PORTION_RESTORED this))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlTableUtil__uget_logUtil this) (jr_str "Restore Table Failed\x0ASQL Statement") this (AbSqlTableUtil__uget_METHOD_RESTORE_TABLE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_TABLE_LABEL this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_tableName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Restoration Failed"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

