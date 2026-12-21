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
# jpackage org.allbinary.business.installer
# jclass InitializerDatabase extends Object
# jfield InitializerDatabase logUtil adminDbUserName adminDbPassword adminJdbcDriver adminSchema adminServer adminPort initDb
global InitializerDatabase__sinit = 0:i64
global InitializerDatabase__sv_MAXDB = 0:i64
# jsig InitializerDatabase__sget_MAXDB -> i64
fn InitializerDatabase__sget_MAXDB ()
    returning i64
    (InitializerDatabase__clinit)
    return (deref InitializerDatabase__sv_MAXDB)
# jsig InitializerDatabase__sset_MAXDB i64 -> i64
fn InitializerDatabase__sset_MAXDB (v)
    returning i64
    let v = (jI v)
    (InitializerDatabase__clinit)
    InitializerDatabase__sv_MAXDB = v
    return v
global InitializerDatabase__sv_MAX = 0:i64
# jsig InitializerDatabase__sget_MAX -> i64
fn InitializerDatabase__sget_MAX ()
    returning i64
    (InitializerDatabase__clinit)
    return (deref InitializerDatabase__sv_MAX)
# jsig InitializerDatabase__sset_MAX i64 -> i64
fn InitializerDatabase__sset_MAX (v)
    returning i64
    let v = (jI v)
    (InitializerDatabase__clinit)
    InitializerDatabase__sv_MAX = v
    return v
global InitializerDatabase__sv_MIN = 0:i64
# jsig InitializerDatabase__sget_MIN -> i64
fn InitializerDatabase__sget_MIN ()
    returning i64
    (InitializerDatabase__clinit)
    return (deref InitializerDatabase__sv_MIN)
# jsig InitializerDatabase__sset_MIN i64 -> i64
fn InitializerDatabase__sset_MIN (v)
    returning i64
    let v = (jI v)
    (InitializerDatabase__clinit)
    InitializerDatabase__sv_MIN = v
    return v
global InitializerDatabase__sv_MINPASSWORD = 0:i64
# jsig InitializerDatabase__sget_MINPASSWORD -> i64
fn InitializerDatabase__sget_MINPASSWORD ()
    returning i64
    (InitializerDatabase__clinit)
    return (deref InitializerDatabase__sv_MINPASSWORD)
# jsig InitializerDatabase__sset_MINPASSWORD i64 -> i64
fn InitializerDatabase__sset_MINPASSWORD (v)
    returning i64
    let v = (jI v)
    (InitializerDatabase__clinit)
    InitializerDatabase__sv_MINPASSWORD = v
    return v
# jsig InitializerDatabase__clinit -> i64
fn InitializerDatabase__clinit ()
    returning i64
    if ((deref InitializerDatabase__sinit) != 0:i64)
        return 0:i64
    InitializerDatabase__sinit = 1:i64
    (Object__clinit)
    InitializerDatabase__sv_MAXDB = 30:i64
    InitializerDatabase__sv_MAX = 16:i64
    InitializerDatabase__sv_MIN = 4:i64
    InitializerDatabase__sv_MINPASSWORD = 0:i64
    return 0:i64
# jsig InitializerDatabase__initFields i64 -> i64
fn InitializerDatabase__initFields (this)
    returning i64
    let this = (jI this)
    (InitializerDatabase__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__init_2 i64 i64 i64 -> i64
fn InitializerDatabase__init_2 (this p_abeClientInformation p_map)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_map = (jI p_map)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_map : i64 = p_map
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerDatabase__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keys : i64 = (jm_keySet_0 (deref l_map))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keys))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_index : i64 = 0:i64
    local jfirst_N71897 : bool = true
    loop ()
        if (not (deref jfirst_N71897))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71897 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_key : i64 = (jr_aget (deref l_keyArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_values : i64 = (jm_get_1__hS (deref l_map) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hOO__xString_String (deref l_hashMap) (jr_newString1 (deref l_key)) (jr_newString1 (jr_aget (deref l_values) 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "key: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Value: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_aget (deref l_values) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (InitializerDatabase__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getFormData()"))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_2__hOO__xAbeClientInformationInterface_HashMap this (deref l_abeClientInformation) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__new_2 i64 i64 -> i64
fn InitializerDatabase__new_2 (p_abeClientInformation p_map)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_map = (jI p_map)
    (InitializerDatabase__clinit)
    local this : i64 = (jnew (deref jcid_InitializerDatabase) (deref jsize_InitializerDatabase))
    (InitializerDatabase__init_2 (deref this) p_abeClientInformation p_map)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitializerDatabase__init_b_2 i64 i64 i64 -> i64
fn InitializerDatabase__init_b_2 (this p_abeClientInformation p_initHashMap)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_initHashMap = (jI p_initHashMap)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_initHashMap : i64 = p_initHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitializerDatabase__initFields this)
    (jm_getFormData_2__hOO__xAbeClientInformationInterface_HashMap this (deref l_abeClientInformation) (deref l_initHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__new_b_2 i64 i64 -> i64
fn InitializerDatabase__new_b_2 (p_abeClientInformation p_initHashMap)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_initHashMap = (jI p_initHashMap)
    (InitializerDatabase__clinit)
    local this : i64 = (jnew (deref jcid_InitializerDatabase) (deref jsize_InitializerDatabase))
    (InitializerDatabase__init_b_2 (deref this) p_abeClientInformation p_initHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitializerDatabase__m_getFormData_2__pOO__xAbeClientInformationInterface_HashMap i64 i64 i64 -> i64
fn InitializerDatabase__m_getFormData_2__pOO__xAbeClientInformationInterface_HashMap (this p_abeClientInformation p_hashMap)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_hashMap = (jI p_hashMap)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_hashMap : i64 = p_hashMap
    loop ()
        local l_initializerData : i64 = (InitializerData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAdminDbUserName_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_DBUSER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAdminDbPassword_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_DBPASSWORD (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAdminJdbcDriver_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_ADMINJDBCDRIVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAdminSchema_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_ADMINSCHEMA (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAdminServer_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_ADMINSERVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setAdminPort_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (jgetf_ADMINPORT (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        local l_dbConnectionInfo : i64 = (DbConnectionInfo__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_adminDbName : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setJdbcDriver_1__hO (deref l_dbConnectionInfo) (InitializerDatabase__u_getAdminJdbcDriver_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setName_1__hS (deref l_dbConnectionInfo) (deref l_adminDbName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setUserName_1__hO (deref l_dbConnectionInfo) (InitializerDatabase__u_getAdminDbUserName_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPassword_1__hO (deref l_dbConnectionInfo) (InitializerDatabase__u_getAdminDbPassword_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setSchema_1__hO (deref l_dbConnectionInfo) (InitializerDatabase__u_getAdminSchema_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setServer_1__hO (deref l_dbConnectionInfo) (InitializerDatabase__u_getAdminServer_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPort_1__hO (deref l_dbConnectionInfo) (InitializerDatabase__u_getAdminPort_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (InitializerDatabase__uset_initDb this (DynamicInitDb__new_2 (deref l_abeClientInformation) (deref l_dbConnectionInfo)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InitializerDatabase__uget_logUtil this) (jr_str "Unable to get form data") this (jr_str "getFormData()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__m_isJdbcDriverValid_1__pS i64 i64 -> i64
fn InitializerDatabase__m_isJdbcDriverValid_1__pS (this p_jdbcDriverClassPathString)
    returning i64
    let this = (jI this)
    let p_jdbcDriverClassPathString = (jI p_jdbcDriverClassPathString)
    local l_jdbcDriverClassPathString : i64 = p_jdbcDriverClassPathString
    loop ()
        (jm_newInstance_0 (Class__s_forName_1__hS (deref l_jdbcDriverClassPathString)))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (InitializerDatabase__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_IS_VALID (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__m_isValid_0 i64 -> i64
fn InitializerDatabase__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_isValid : i64 = 1:i64
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (InitializerDatabase__uget_adminJdbcDriver this))))
        l_isValid = 0:i64
        _;
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (InitializerDatabase__uget_adminDbUserName this) (InitializerDatabase__sget_MIN) (InitializerDatabase__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (InitializerDatabase__uget_adminDbPassword this) (InitializerDatabase__sget_MINPASSWORD) (InitializerDatabase__sget_MAX))))
        l_isValid = 0:i64
        _;
    return (deref l_isValid)
# jsig InitializerDatabase__m_getJdbcDriverValidationInfo_1__pS i64 i64 -> i64
fn InitializerDatabase__m_getJdbcDriverValidationInfo_1__pS (this p_jdbcDriver)
    returning i64
    let this = (jI this)
    let p_jdbcDriver = (jI p_jdbcDriver)
    local l_jdbcDriver : i64 = p_jdbcDriver
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "The JDBC driver ("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_jdbcDriver))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str ") you have provided is not valid.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig InitializerDatabase__m_getInvalidInfo_0 i64 -> i64
fn InitializerDatabase__m_getInvalidInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_isValid : i64 = 1:i64
    local l_isJdbcDriversValid : i64 = 1:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (InitializerDatabase__uget_adminJdbcDriver this))))
        l_isJdbcDriversValid = 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getJdbcDriverValidationInfo_1__hO this (jm_getAdminJdbcDriver_0 this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (InitializerDatabase__uget_adminDbUserName this) (InitializerDatabase__sget_MIN) (InitializerDatabase__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Admin username should be < ") (jr_strOfLong (InitializerDatabase__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (InitializerDatabase__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (InitializerDatabase__uget_adminDbPassword this) (InitializerDatabase__sget_MINPASSWORD) (InitializerDatabase__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Admin password should be < ") (jr_strOfLong (InitializerDatabase__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (InitializerDatabase__sget_MINPASSWORD))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (deref l_isJdbcDriversValid)))
        (jm_append_1__hS (deref l_stringBuffer) (jm_getJdbcDriverSolutionInfo_0 (InitializerData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig InitializerDatabase__m_createUsers_0 i64 -> i64
fn InitializerDatabase__m_createUsers_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addUsers_0 (InitializerDatabase__uget_initDb this))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InitializerDatabase__uget_logUtil this) (jr_str "Unable to Create Users") this (jr_str "createUsers()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__m_createDatabases_0 i64 -> i64
fn InitializerDatabase__m_createDatabases_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addDatabases_0 (InitializerDatabase__uget_initDb this))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InitializerDatabase__uget_logUtil this) (jr_str "Unable to Create Databases") this (jr_str "createDatabases()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__m_createTables_0 i64 -> i64
fn InitializerDatabase__m_createTables_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addTables_0 (InitializerDatabase__uget_initDb this))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InitializerDatabase__uget_logUtil this) (jr_str "Unable to Create Tables") this (jr_str "createTables()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitializerDatabase__m_getAdminDbUserName_0 i64 -> i64
fn InitializerDatabase__m_getAdminDbUserName_0 (this)
    returning i64
    let this = (jI this)
    return (InitializerDatabase__uget_adminDbUserName this)
# jsig InitializerDatabase__m_setAdminDbUserName_1__pS i64 i64 -> i64
fn InitializerDatabase__m_setAdminDbUserName_1__pS (this p_adminDbUserName)
    returning i64
    let this = (jI this)
    let p_adminDbUserName = (jI p_adminDbUserName)
    local l_adminDbUserName : i64 = p_adminDbUserName
    (InitializerDatabase__uset_adminDbUserName this (deref l_adminDbUserName))
    return 0:i64
# jsig InitializerDatabase__m_getAdminDbPassword_0 i64 -> i64
fn InitializerDatabase__m_getAdminDbPassword_0 (this)
    returning i64
    let this = (jI this)
    return (InitializerDatabase__uget_adminDbPassword this)
# jsig InitializerDatabase__m_setAdminDbPassword_1__pS i64 i64 -> i64
fn InitializerDatabase__m_setAdminDbPassword_1__pS (this p_adminDbPassword)
    returning i64
    let this = (jI this)
    let p_adminDbPassword = (jI p_adminDbPassword)
    local l_adminDbPassword : i64 = p_adminDbPassword
    (InitializerDatabase__uset_adminDbPassword this (deref l_adminDbPassword))
    return 0:i64
# jsig InitializerDatabase__m_getAdminJdbcDriver_0 i64 -> i64
fn InitializerDatabase__m_getAdminJdbcDriver_0 (this)
    returning i64
    let this = (jI this)
    return (InitializerDatabase__uget_adminJdbcDriver this)
# jsig InitializerDatabase__m_setAdminJdbcDriver_1__pS i64 i64 -> i64
fn InitializerDatabase__m_setAdminJdbcDriver_1__pS (this p_adminJdbcDriver)
    returning i64
    let this = (jI this)
    let p_adminJdbcDriver = (jI p_adminJdbcDriver)
    local l_adminJdbcDriver : i64 = p_adminJdbcDriver
    (InitializerDatabase__uset_adminJdbcDriver this (deref l_adminJdbcDriver))
    return 0:i64
# jsig InitializerDatabase__m_getAdminSchema_0 i64 -> i64
fn InitializerDatabase__m_getAdminSchema_0 (this)
    returning i64
    let this = (jI this)
    return (InitializerDatabase__uget_adminSchema this)
# jsig InitializerDatabase__m_setAdminSchema_1__pS i64 i64 -> i64
fn InitializerDatabase__m_setAdminSchema_1__pS (this p_adminSchema)
    returning i64
    let this = (jI this)
    let p_adminSchema = (jI p_adminSchema)
    local l_adminSchema : i64 = p_adminSchema
    (InitializerDatabase__uset_adminSchema this (deref l_adminSchema))
    return 0:i64
# jsig InitializerDatabase__m_getAdminServer_0 i64 -> i64
fn InitializerDatabase__m_getAdminServer_0 (this)
    returning i64
    let this = (jI this)
    return (InitializerDatabase__uget_adminServer this)
# jsig InitializerDatabase__m_setAdminServer_1__pS i64 i64 -> i64
fn InitializerDatabase__m_setAdminServer_1__pS (this p_adminServer)
    returning i64
    let this = (jI this)
    let p_adminServer = (jI p_adminServer)
    local l_adminServer : i64 = p_adminServer
    (InitializerDatabase__uset_adminServer this (deref l_adminServer))
    return 0:i64
# jsig InitializerDatabase__m_getAdminPort_0 i64 -> i64
fn InitializerDatabase__m_getAdminPort_0 (this)
    returning i64
    let this = (jI this)
    return (InitializerDatabase__uget_adminPort this)
# jsig InitializerDatabase__m_setAdminPort_1__pS i64 i64 -> i64
fn InitializerDatabase__m_setAdminPort_1__pS (this p_adminPort)
    returning i64
    let this = (jI this)
    let p_adminPort = (jI p_adminPort)
    local l_adminPort : i64 = p_adminPort
    (InitializerDatabase__uset_adminPort this (deref l_adminPort))
    return 0:i64

