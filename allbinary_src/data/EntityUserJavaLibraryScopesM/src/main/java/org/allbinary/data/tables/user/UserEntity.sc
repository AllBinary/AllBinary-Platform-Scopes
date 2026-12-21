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
# jpackage org.allbinary.data.tables.user
# jclass UserEntity extends AbSqlBean implements UserEntityInterface
# jfield UserEntity logUtil tableName COMMAND_SUCCESS_FOR_USER PASSWORD_LABEL EQUALS COMMAND_SUCCESS_BUT_LOGIN_FAILED INVALID_PASSWORD_LABEL NOT_EQUAL END_QUOTES
global UserEntity__sinit = 0:i64
# jsig UserEntity__clinit -> i64
fn UserEntity__clinit ()
    returning i64
    if ((deref UserEntity__sinit) != 0:i64)
        return 0:i64
    UserEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig UserEntity__initFields i64 -> i64
fn UserEntity__initFields (this)
    returning i64
    let this = (jI this)
    (UserEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_tableName this (jr_str "user"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_COMMAND_SUCCESS_FOR_USER this (jr_str "Command Success for user: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_PASSWORD_LABEL this (jr_str " Password: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_EQUALS this (jr_str "=="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_COMMAND_SUCCESS_BUT_LOGIN_FAILED this (jr_str "Command Success but login failed for user: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_INVALID_PASSWORD_LABEL this (jr_str " Password: \x0A\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_NOT_EQUAL this (jr_str "\"!=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__uset_END_QUOTES this (jgetf_QUOTE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEntity__init_0 i64 -> i64
fn UserEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEntity__initFields this)
    (jm_setTableName_1__hS this (UserEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEntity__new_0 -> i64
fn UserEntity__new_0 ()
    returning i64
    (UserEntity__clinit)
    local this : i64 = (jnew (deref jcid_UserEntity) (deref jsize_UserEntity))
    (UserEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn UserEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (UserEntity__uget_logUtil this) (jgetf_SUCCESS (UserEntity__uget_commonStrings this)) this (UserEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (UserEntity__uget_logUtil this) (jgetf_FAILURE (UserEntity__uget_commonStrings this)) this (UserEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEntity__m_getAdministrators_0 i64 -> i64
fn UserEntity__m_getAdministrators_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getUsersWithRole_1__hU this (jgetf_ADMINISTRATOR (UserRoleFactory__s_getInstance_0)))
# jsig UserEntity__m_getStoreManagers_1__pO__xStoreFrontInterface i64 i64 -> i64
fn UserEntity__m_getStoreManagers_1__pO__xStoreFrontInterface (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_usersVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jm_toString_0 (UserRoleData__sget_NAME)) (jm_toString_0 (jgetf_STOREMANAGER (UserRoleFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (UserData__sget_PERMISSIONS) (jm_getName_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_usersHashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_usersHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N79284 : bool = true
    loop ()
        if (not (deref jfirst_N79284))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N79284 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_userHashMap : i64 = (jm_get_1__hI (deref l_usersHashMapVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_userHashMap) != 0:i64)))
            (jm_add_1__hO__xUser (deref l_usersVector) (User__new_1 (deref l_userHashMap)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_usersVector)
# jsig UserEntity__m_getCustomers_0 i64 -> i64
fn UserEntity__m_getCustomers_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getUsersWithRole_1__hU this (jgetf_CUSTOMER (UserRoleFactory__s_getInstance_0)))
# jsig UserEntity__m_getUsersWithRole_1__pO__xUserRole i64 i64 -> i64
fn UserEntity__m_getUsersWithRole_1__pO__xUserRole (this p_userRole)
    returning i64
    let this = (jI this)
    let p_userRole = (jI p_userRole)
    local l_userRole : i64 = p_userRole
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_usersVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jm_toString_0 (UserRoleData__sget_NAME)) (jm_toString_0 (deref l_userRole)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_usersHashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_usersHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79894 : bool = true
    loop ()
        if (not (deref jfirst_N79894))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79894 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_userHashMap : i64 = (jm_get_1__hI (deref l_usersHashMapVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_userHashMap) != 0:i64)))
            (jm_add_1__hO__xUser (deref l_usersVector) (User__new_1 (deref l_userHashMap)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_usersVector)
# jsig UserEntity__m_getUsers_1__pO__xStoreFrontInterface i64 i64 -> i64
fn UserEntity__m_getUsers_1__pO__xStoreFrontInterface (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_usersVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (jm_getName_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_usersHashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_usersHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N80421 : bool = true
    loop ()
        if (not (deref jfirst_N80421))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N80421 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_userHashMap : i64 = (jm_get_1__hI (deref l_usersHashMapVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_userHashMap) != 0:i64)))
            (jm_add_1__hO__xUser (deref l_usersVector) (User__new_1 (deref l_userHashMap)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_usersVector)
# jsig UserEntity__m_getUser_1__pS i64 i64 -> i64
fn UserEntity__m_getUser_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    local l_row : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_row) (UserData__sget_USERNAME) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userHashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_row))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_userHashMap) != 0:i64)))
        return (CreateUserFactory__s_getInstance_1__hO__xHashMap (deref l_userHashMap))
    else
        return 0:i64
# jsig UserEntity__m_deleteWhere_2__pSS i64 i64 i64 -> i64
fn UserEntity__m_deleteWhere_2__pSS (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (deref l_key) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserEntity__uget_logUtil this) (jgetf_SUCCESS (UserEntity__uget_commonStrings this)) this (jr_str "deleteWhere"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserEntity__uget_logUtil this) (jgetf_FAILURE (UserEntity__uget_commonStrings this)) this (jr_str "deleteWhere") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEntity__m_login_2__pSS i64 i64 i64 -> i64
fn UserEntity__m_login_2__pSS (this p_userName p_password)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_password = (jI p_password)
    local l_userName : i64 = p_userName
    local l_password : i64 = p_password
    loop ()
        local l_isUserNameAndPasswordCorrect : i64 = 0:i64
        local l_result : i64 = (AbSqlBean__m_getField_3__hSSS this (UserData__sget_USERNAME) (deref l_userName) (UserData__sget_PASSWORD))
        if ((deref jexc) != 0:i64)
            break;
        local l_encryption : i64 = (AbSqlBean__m_getField_3__hSSS this (UserData__sget_USERNAME) (deref l_userName) (jgetf_ENCRYPTION (EntryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_encryption) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_encryption) (jgetf_EMPTY_STRING (UserEntity__uget_stringUtil this))) != 0:i64))))))
            l_isUserNameAndPasswordCorrect = (jm_compareTo_1__hU (deref l_result) (jm_encrypt_1__hS (SuperCrypt__new_1 (jm_intValue_0 (Integer__new_1 (deref l_encryption)))) (deref l_password)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (UserEntity__uget_logUtil this) (jr_concat (jr_concat (jr_str "Command Success but login failed for user: ") (deref l_userName)) (jr_str " because user did not exist")) this (jr_str "login"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (GLOBALS2__sget_LOGINFAILED)
        if (jt (jb ((deref l_isUserNameAndPasswordCorrect) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UserEntity__uget_COMMAND_SUCCESS_FOR_USER this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_userName))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UserEntity__uget_PASSWORD_LABEL this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_password))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UserEntity__uget_EQUALS this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_result))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (UserEntity__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "login"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (GLOBALS2__sget_LOGINSUCCESS)
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UserEntity__uget_COMMAND_SUCCESS_BUT_LOGIN_FAILED this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_userName))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UserEntity__uget_INVALID_PASSWORD_LABEL this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hU (deref l_stringBuffer) (jm_encrypt_1__hS (SuperCrypt__new_1 (jm_intValue_0 (Integer__new_1 (deref l_encryption)))) (deref l_password)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UserEntity__uget_NOT_EQUAL this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_result))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UserEntity__uget_END_QUOTES this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (UserEntity__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "login"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (GLOBALS2__sget_LOGINFAILED)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserEntity__uget_logUtil this) (jgetf_FAILURE (UserEntity__uget_commonStrings this)) this (jr_str "login") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEntity__m_update_2__pSO__xString_HashMap i64 i64 i64 -> i64
fn UserEntity__m_update_2__pSO__xString_HashMap (this p_userName p_updatedValues)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_updatedValues = (jI p_updatedValues)
    local l_userName : i64 = p_userName
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSSO__xString_String_HashMap this (UserData__sget_USERNAME) (deref l_userName) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEntity__m_dropTables_0 i64 -> i64
fn UserEntity__m_dropTables_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig UserEntity__m_createTableStatement_0 i64 -> i64
fn UserEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_entryData : i64 = (EntryData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (UserEntity__uget_sqlStrings this))) (UserEntity__uget_tableName this)) (jgetf_START (UserEntity__uget_sqlStrings this))) (UserData__sget_USERNAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_PREFIXNAME)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_FIRSTNAME)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_LASTNAME)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_MIDDLENAME)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_SUFFIXNAME)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_COMPANY)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_POSITIONATCOMPANY)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_MAINEMAIL)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_SECONDARYEMAIL)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_HOMEPHONE)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_CELLPHONE)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_WORKPHONE)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_OTHERCONTACT)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_ELECTRONICDEVICE)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_FAX)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (jm_toString_0 (UserRoleData__sget_NAME))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_CONFIGURATION)) (jgetf_BLOB_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_PERMISSIONS)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (jgetf_ENCRYPTION (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_SECRET)) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (UserData__sget_PASSWORD)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (jgetf_ENABLE (deref l_entryData))) (jgetf_MAX_CHAR_COLUMN (UserEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (UserEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (UserEntity__uget_sqlStrings this))) (UserData__sget_USERNAME)) (jgetf_END (UserEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig UserEntity__m_createTable_0 i64 -> i64
fn UserEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig UserEntity__m_dropTable_0 i64 -> i64
fn UserEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

