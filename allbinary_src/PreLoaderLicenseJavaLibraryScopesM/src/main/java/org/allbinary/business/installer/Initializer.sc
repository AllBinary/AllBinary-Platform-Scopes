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
# jclass Initializer extends Object
# jfield Initializer logUtil userJdbcDriver userName userUserName userPassword userSchema userServer userPort historyJdbcDriver historyName historyUserName historyPassword historySchema historyServer historyPort logJdbcDriver logName logUserName logPassword logSchema logServer logPort inventoryJdbcDriver inventoryName inventoryUserName inventoryPassword inventorySchema inventoryServer inventoryPort staticPagesJdbcDriver staticPagesName staticPagesUserName staticPagesPassword staticPagesSchema staticPagesServer staticPagesPort
global Initializer__sinit = 0:i64
global Initializer__sv_MAXDB = 0:i64
# jsig Initializer__sget_MAXDB -> i64
fn Initializer__sget_MAXDB ()
    returning i64
    (Initializer__clinit)
    return (deref Initializer__sv_MAXDB)
# jsig Initializer__sset_MAXDB i64 -> i64
fn Initializer__sset_MAXDB (v)
    returning i64
    let v = (jI v)
    (Initializer__clinit)
    Initializer__sv_MAXDB = v
    return v
global Initializer__sv_MAX = 0:i64
# jsig Initializer__sget_MAX -> i64
fn Initializer__sget_MAX ()
    returning i64
    (Initializer__clinit)
    return (deref Initializer__sv_MAX)
# jsig Initializer__sset_MAX i64 -> i64
fn Initializer__sset_MAX (v)
    returning i64
    let v = (jI v)
    (Initializer__clinit)
    Initializer__sv_MAX = v
    return v
global Initializer__sv_MIN = 0:i64
# jsig Initializer__sget_MIN -> i64
fn Initializer__sget_MIN ()
    returning i64
    (Initializer__clinit)
    return (deref Initializer__sv_MIN)
# jsig Initializer__sset_MIN i64 -> i64
fn Initializer__sset_MIN (v)
    returning i64
    let v = (jI v)
    (Initializer__clinit)
    Initializer__sv_MIN = v
    return v
global Initializer__sv_MINPASSWORD = 0:i64
# jsig Initializer__sget_MINPASSWORD -> i64
fn Initializer__sget_MINPASSWORD ()
    returning i64
    (Initializer__clinit)
    return (deref Initializer__sv_MINPASSWORD)
# jsig Initializer__sset_MINPASSWORD i64 -> i64
fn Initializer__sset_MINPASSWORD (v)
    returning i64
    let v = (jI v)
    (Initializer__clinit)
    Initializer__sv_MINPASSWORD = v
    return v
# jsig Initializer__clinit -> i64
fn Initializer__clinit ()
    returning i64
    if ((deref Initializer__sinit) != 0:i64)
        return 0:i64
    Initializer__sinit = 1:i64
    (Object__clinit)
    Initializer__sv_MAXDB = 30:i64
    Initializer__sv_MAX = 16:i64
    Initializer__sv_MIN = 4:i64
    Initializer__sv_MINPASSWORD = 0:i64
    return 0:i64
# jsig Initializer__initFields i64 -> i64
fn Initializer__initFields (this)
    returning i64
    let this = (jI this)
    (Initializer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Initializer__init_1 i64 i64 -> i64
fn Initializer__init_1 (this p_map)
    returning i64
    let this = (jI this)
    let p_map = (jI p_map)
    local l_map : i64 = p_map
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Initializer__initFields this)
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
    local jfirst_N72888 : bool = true
    loop ()
        if (not (deref jfirst_N72888))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72888 = false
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
        (jm_putF_3__hSOS (Initializer__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getFormData()"))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Initializer__new_1 i64 -> i64
fn Initializer__new_1 (p_map)
    returning i64
    let p_map = (jI p_map)
    (Initializer__clinit)
    local this : i64 = (jnew (deref jcid_Initializer) (deref jsize_Initializer))
    (Initializer__init_1 (deref this) p_map)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Initializer__init_b_1 i64 i64 -> i64
fn Initializer__init_b_1 (this p_initHashMap)
    returning i64
    let this = (jI this)
    let p_initHashMap = (jI p_initHashMap)
    local l_initHashMap : i64 = p_initHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Initializer__initFields this)
    (jm_getFormData_1__hO__xHashMap this (deref l_initHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Initializer__new_b_1 i64 -> i64
fn Initializer__new_b_1 (p_initHashMap)
    returning i64
    let p_initHashMap = (jI p_initHashMap)
    (Initializer__clinit)
    local this : i64 = (jnew (deref jcid_Initializer) (deref jsize_Initializer))
    (Initializer__init_b_1 (deref this) p_initHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Initializer__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn Initializer__m_getFormData_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    loop ()
        local l_initializerData : i64 = (InitializerData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_userJdbcDriver this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMERJDBCDRIVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_userName this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMERNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_userUserName this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMERUSERNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_userPassword this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMERPASSWORD (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_userSchema this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMERSCHEMA (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_userServer this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMERSERVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_userPort this (jm_get_1__hS (deref l_hashMap) (jgetf_CUSTOMERPORT (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_historyJdbcDriver this (jm_get_1__hS (deref l_hashMap) (jgetf_HISTORYJDBCDRIVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_historyName this (jm_get_1__hS (deref l_hashMap) (jgetf_HISTORYNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_historyUserName this (jm_get_1__hS (deref l_hashMap) (jgetf_HISTORYUSERNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_historyPassword this (jm_get_1__hS (deref l_hashMap) (jgetf_HISTORYPASSWORD (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_historySchema this (jm_get_1__hS (deref l_hashMap) (jgetf_HISTORYSCHEMA (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_historyServer this (jm_get_1__hS (deref l_hashMap) (jgetf_HISTORYSERVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_historyPort this (jm_get_1__hS (deref l_hashMap) (jgetf_HISTORYPORT (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_logJdbcDriver this (jm_get_1__hS (deref l_hashMap) (jgetf_LOGJDBCDRIVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_logName this (jm_get_1__hS (deref l_hashMap) (jgetf_LOGNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_logUserName this (jm_get_1__hS (deref l_hashMap) (jgetf_LOGUSERNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_logPassword this (jm_get_1__hS (deref l_hashMap) (jgetf_LOGPASSWORD (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_logSchema this (jm_get_1__hS (deref l_hashMap) (jgetf_LOGSCHEMA (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_logServer this (jm_get_1__hS (deref l_hashMap) (jgetf_LOGSERVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_logPort this (jm_get_1__hS (deref l_hashMap) (jgetf_LOGPORT (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_inventoryJdbcDriver this (jm_get_1__hS (deref l_hashMap) (jgetf_INVENTORYJDBCDRIVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_inventoryName this (jm_get_1__hS (deref l_hashMap) (jgetf_INVENTORYNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_inventoryUserName this (jm_get_1__hS (deref l_hashMap) (jgetf_INVENTORYUSERNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_inventoryPassword this (jm_get_1__hS (deref l_hashMap) (jgetf_INVENTORYPASSWORD (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_inventorySchema this (jm_get_1__hS (deref l_hashMap) (jgetf_INVENTORYSCHEMA (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_inventoryServer this (jm_get_1__hS (deref l_hashMap) (jgetf_INVENTORYSERVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_inventoryPort this (jm_get_1__hS (deref l_hashMap) (jgetf_INVENTORYPORT (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_staticPagesJdbcDriver this (jm_get_1__hS (deref l_hashMap) (jgetf_STATICPAGESJDBCDRIVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_staticPagesName this (jm_get_1__hS (deref l_hashMap) (jgetf_STATICPAGESNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_staticPagesUserName this (jm_get_1__hS (deref l_hashMap) (jgetf_STATICPAGESUSERNAME (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_staticPagesPassword this (jm_get_1__hS (deref l_hashMap) (jgetf_STATICPAGESPASSWORD (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_staticPagesSchema this (jm_get_1__hS (deref l_hashMap) (jgetf_STATICPAGESSCHEMA (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_staticPagesServer this (jm_get_1__hS (deref l_hashMap) (jgetf_STATICPAGESSERVER (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        (Initializer__uset_staticPagesPort this (jm_get_1__hS (deref l_hashMap) (jgetf_STATICPAGESPORT (deref l_initializerData))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (Initializer__uget_logUtil this) (jr_str "Unable to get form data") this (jr_str "getFormData()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Initializer__m_isJdbcDriverValid_1__pS i64 i64 -> i64
fn Initializer__m_isJdbcDriverValid_1__pS (this p_jdbcDriverClassPathString)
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
            (jm_put_4__hSOSU (Initializer__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_IS_VALID (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Initializer__m_isValid_0 i64 -> i64
fn Initializer__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_isValid : i64 = 1:i64
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_userJdbcDriver this))))
        l_isValid = 0:i64
        _;
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_userName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_userUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_userPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_historyJdbcDriver this))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_historyName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_historyUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_historyPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_logJdbcDriver this))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_logName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_logUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_logPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_inventoryJdbcDriver this))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_inventoryName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_inventoryUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_inventoryPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_staticPagesJdbcDriver this))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_staticPagesName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_staticPagesUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_staticPagesPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        l_isValid = 0:i64
        _;
    return (deref l_isValid)
# jsig Initializer__m_getJdbcDriverValidationInfo_1__pS i64 i64 -> i64
fn Initializer__m_getJdbcDriverValidationInfo_1__pS (this p_jdbcDriver)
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
# jsig Initializer__m_getJdbcDriverSolutionInfo_0 i64 -> i64
fn Initializer__m_getJdbcDriverSolutionInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "The following describes the possible problems and solutions regarding the Jdbc Driver error(s):<p/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "1. A JDBC driver you specified is not in your classpath.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution 1: Move the JDBC driver into any directory specified in the existing classpath. <br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution 2: Add the directory that contains the JDBC driver to the classpath.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution 3: Add the JDBC driver to the WEB-INF/lib directory where you installed this webapp.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "2. The JDBC driver you specified does not exit.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution: Get a JDBC driver. <br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "3. The JDBC driver you specified is not valid.<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Solution: Use a valid JDBC driver.<p/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig Initializer__m_getInvalidInfo_0 i64 -> i64
fn Initializer__m_getInvalidInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_isJdbcDriversValid : i64 = 1:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_userJdbcDriver this))))
        l_isJdbcDriversValid = 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getJdbcDriverValidationInfo_1__hS this (Initializer__uget_userJdbcDriver this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_userName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "User db name should be < ") (jr_strOfLong (Initializer__sget_MAXDB))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_userUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "User db username should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_userPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "User DB password should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MINPASSWORD))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_historyJdbcDriver this))))
        l_isJdbcDriversValid = 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getJdbcDriverValidationInfo_1__hS this (Initializer__uget_historyJdbcDriver this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_historyName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "History db should be < ") (jr_strOfLong (Initializer__sget_MAXDB))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_historyUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "History db username should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_historyPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "History db password should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MINPASSWORD))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_logJdbcDriver this))))
        l_isJdbcDriversValid = 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getJdbcDriverValidationInfo_1__hS this (Initializer__uget_logJdbcDriver this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_logName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Log db should be < ") (jr_strOfLong (Initializer__sget_MAXDB))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_logUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Log db username should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_logPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Log db password should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MINPASSWORD))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_inventoryJdbcDriver this))))
        l_isJdbcDriversValid = 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getJdbcDriverValidationInfo_1__hS this (Initializer__uget_inventoryJdbcDriver this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_inventoryName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Inventory db should be < ") (jr_strOfLong (Initializer__sget_MAXDB))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_inventoryUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Inventory db username should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_inventoryPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Inventory DB password should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MINPASSWORD))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isJdbcDriverValid_1__hS this (Initializer__uget_staticPagesJdbcDriver this))))
        l_isJdbcDriversValid = 0:i64
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getJdbcDriverValidationInfo_1__hS this (Initializer__uget_staticPagesJdbcDriver this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_staticPagesName this) (Initializer__sget_MIN) (Initializer__sget_MAXDB))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Static Pages db should be < ") (jr_strOfLong (Initializer__sget_MAXDB))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_staticPagesUserName this) (Initializer__sget_MIN) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Static Pages db username should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MIN))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_isValidNotRequired_3__hSII (deref l_stringValidationUtil) (Initializer__uget_staticPagesPassword this) (Initializer__sget_MINPASSWORD) (Initializer__sget_MAX))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Static Pages DB password should be < ") (jr_strOfLong (Initializer__sget_MAX))) (jr_str " and > ")) (jr_strOfLong (Initializer__sget_MINPASSWORD))) (jr_str " characters in length.<br />")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (deref l_isJdbcDriversValid)))
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (Initializer__u_getJdbcDriverSolutionInfo_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig Initializer__m_set_0 i64 -> i64
fn Initializer__m_set_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (Initializer__uget_logUtil this) (jr_str "Creating DB connection files") this (jr_str "set()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userDbInitInfo : i64 = (UserDbInitInfo__new_1 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setJdbcDriver_1__hS (deref l_userDbInitInfo) (Initializer__uget_userJdbcDriver this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (deref l_userDbInitInfo) (Initializer__uget_userName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS (deref l_userDbInitInfo) (Initializer__uget_userUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hS (deref l_userDbInitInfo) (Initializer__uget_userPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSchema_1__hS (deref l_userDbInitInfo) (Initializer__uget_userSchema this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setServer_1__hS (deref l_userDbInitInfo) (Initializer__uget_userServer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPort_1__hS (deref l_userDbInitInfo) (Initializer__uget_userPort this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHasRead_1__hZ (deref l_userDbInitInfo) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_0 (deref l_userDbInitInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_historyDbInitInfo : i64 = (HistoryDbInitInfo__new_1 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setJdbcDriver_1__hS (deref l_historyDbInitInfo) (Initializer__uget_historyJdbcDriver this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (deref l_historyDbInitInfo) (Initializer__uget_historyName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS (deref l_historyDbInitInfo) (Initializer__uget_historyUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hS (deref l_historyDbInitInfo) (Initializer__uget_historyPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSchema_1__hS (deref l_historyDbInitInfo) (Initializer__uget_historySchema this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setServer_1__hS (deref l_historyDbInitInfo) (Initializer__uget_historyServer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPort_1__hS (deref l_historyDbInitInfo) (Initializer__uget_historyPort this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHasRead_1__hZ (deref l_historyDbInitInfo) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_0 (deref l_historyDbInitInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logDbInitInfo : i64 = (LogDbInitInfo__new_1 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setJdbcDriver_1__hS (deref l_logDbInitInfo) (Initializer__uget_logJdbcDriver this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (deref l_logDbInitInfo) (Initializer__uget_logName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS (deref l_logDbInitInfo) (Initializer__uget_logUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hS (deref l_logDbInitInfo) (Initializer__uget_logPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSchema_1__hS (deref l_logDbInitInfo) (Initializer__uget_logSchema this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setServer_1__hS (deref l_logDbInitInfo) (Initializer__uget_logServer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPort_1__hS (deref l_logDbInitInfo) (Initializer__uget_logPort this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHasRead_1__hZ (deref l_logDbInitInfo) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_0 (deref l_logDbInitInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_staticPagesDbInitInfo : i64 = (StaticPagesDbInitInfo__new_1 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setJdbcDriver_1__hS (deref l_staticPagesDbInitInfo) (Initializer__uget_staticPagesJdbcDriver this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (deref l_staticPagesDbInitInfo) (Initializer__uget_staticPagesName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS (deref l_staticPagesDbInitInfo) (Initializer__uget_staticPagesUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hS (deref l_staticPagesDbInitInfo) (Initializer__uget_staticPagesPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSchema_1__hS (deref l_staticPagesDbInitInfo) (Initializer__uget_staticPagesSchema this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setServer_1__hS (deref l_staticPagesDbInitInfo) (Initializer__uget_staticPagesServer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPort_1__hS (deref l_staticPagesDbInitInfo) (Initializer__uget_staticPagesPort this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHasRead_1__hZ (deref l_staticPagesDbInitInfo) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_0 (deref l_staticPagesDbInitInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inventoryDbInitInfo : i64 = (InventoryDbInitInfo__new_1 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setJdbcDriver_1__hS (deref l_inventoryDbInitInfo) (Initializer__uget_inventoryJdbcDriver this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (deref l_inventoryDbInitInfo) (Initializer__uget_inventoryName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS (deref l_inventoryDbInitInfo) (Initializer__uget_inventoryUserName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hS (deref l_inventoryDbInitInfo) (Initializer__uget_inventoryPassword this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSchema_1__hS (deref l_inventoryDbInitInfo) (Initializer__uget_inventorySchema this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setServer_1__hS (deref l_inventoryDbInitInfo) (Initializer__uget_inventoryServer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPort_1__hS (deref l_inventoryDbInitInfo) (Initializer__uget_inventoryPort this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHasRead_1__hZ (deref l_inventoryDbInitInfo) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_0 (deref l_inventoryDbInitInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Initializer__uget_logUtil this) (jr_str "Created DB connection files") this (jr_str "set()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

