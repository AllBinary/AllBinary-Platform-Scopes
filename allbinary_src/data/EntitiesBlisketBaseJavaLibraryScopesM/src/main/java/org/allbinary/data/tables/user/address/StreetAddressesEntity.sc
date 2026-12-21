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
# jpackage org.allbinary.data.tables.user.address
# jclass StreetAddressesEntity extends AbSqlBean implements StreetAddressesEntityInterface
# jfield StreetAddressesEntity logUtil userName
global StreetAddressesEntity__sinit = 0:i64
# jsig StreetAddressesEntity__clinit -> i64
fn StreetAddressesEntity__clinit ()
    returning i64
    if ((deref StreetAddressesEntity__sinit) != 0:i64)
        return 0:i64
    StreetAddressesEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig StreetAddressesEntity__initFields i64 -> i64
fn StreetAddressesEntity__initFields (this)
    returning i64
    let this = (jI this)
    (StreetAddressesEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__init_0 i64 -> i64
fn StreetAddressesEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddressesEntity__initFields this)
    return 0:i64
# jsig StreetAddressesEntity__new_0 -> i64
fn StreetAddressesEntity__new_0 ()
    returning i64
    (StreetAddressesEntity__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddressesEntity) (deref jsize_StreetAddressesEntity))
    (StreetAddressesEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddressesEntity__init_1 i64 i64 -> i64
fn StreetAddressesEntity__init_1 (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StreetAddressesEntity__initFields this)
    (StreetAddressesEntity__uset_userName this (deref l_userName))
    return 0:i64
# jsig StreetAddressesEntity__new_1 i64 -> i64
fn StreetAddressesEntity__new_1 (p_userName)
    returning i64
    let p_userName = (jI p_userName)
    (StreetAddressesEntity__clinit)
    local this : i64 = (jnew (deref jcid_StreetAddressesEntity) (deref jsize_StreetAddressesEntity))
    (StreetAddressesEntity__init_1 (deref this) p_userName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StreetAddressesEntity__m_remove_1__pO__xInteger i64 i64 -> i64
fn StreetAddressesEntity__m_remove_1__pO__xInteger (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    loop ()
        local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (UserData__sget_USERNAME) (StreetAddressesEntity__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSO__xString_String (deref l_whereHashMap) (StreetAddressData__sget_ID) (jm_toString_0 (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_deleteWhere_1__hO__xHashMap this (deref l_whereHashMap))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StreetAddressesEntity__uget_logUtil this) (jgetf_SUCCESS (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "remove"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StreetAddressesEntity__uget_logUtil this) (jgetf_FAILURE (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "remove") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_add_1__pO__xStreetAddress i64 i64 -> i64
fn StreetAddressesEntity__m_add_1__pO__xStreetAddress (this p_address)
    returning i64
    let this = (jI this)
    let p_address = (jI p_address)
    local l_address : i64 = p_address
    (jm_add_2__hOS__xStreetAddress_String this (deref l_address) (jgetf_INTEGER_MAX_VALUE_STRING (TableDataFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_add_2__pOS__xStreetAddress_String i64 i64 i64 -> i64
fn StreetAddressesEntity__m_add_2__pOS__xStreetAddress_String (this p_address p_index)
    returning i64
    let this = (jI this)
    let p_address = (jI p_address)
    let p_index = (jI p_index)
    local l_address : i64 = p_address
    local l_index : i64 = p_index
    loop ()
        local l_values : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (StreetAddressesEntity__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getName_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getStreet_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getCity_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getState_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getCode_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getCountry_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDefault_1__hO this (StreetAddressesEntity__u_getLastId_0 this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StreetAddressesEntity__uget_logUtil this) (jgetf_SUCCESS (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "add"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StreetAddressesEntity__uget_logUtil this) (jgetf_FAILURE (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "add") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_update_1__pO__xStreetAddress i64 i64 -> i64
fn StreetAddressesEntity__m_update_1__pO__xStreetAddress (this p_address)
    returning i64
    let this = (jI this)
    let p_address = (jI p_address)
    local l_address : i64 = p_address
    loop ()
        local l_addressHashMap : i64 = (jm_toHashMap_0 (deref l_address))
        if ((deref jexc) != 0:i64)
            break;
        local l_whereKeyValuePairs : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyValuePairs) (StreetAddressData__sget_ID) (jm_getId_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyValuePairs) (UserData__sget_USERNAME) (StreetAddressesEntity__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereKeyValuePairs) (deref l_addressHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDefault_1__hS this (jm_getId_0 (deref l_address)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StreetAddressesEntity__uget_logUtil this) (jgetf_SUCCESS (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "update"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StreetAddressesEntity__uget_logUtil this) (jgetf_FAILURE (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "add") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_getLastId_0 i64 -> i64
fn StreetAddressesEntity__m_getLastId_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_getLargestIntegerInColumnWhere_3__hSSS this (StreetAddressData__sget_ID) (UserData__sget_USERNAME) (StreetAddressesEntity__uget_userName this))
# jsig StreetAddressesEntity__m_get_0 i64 -> i64
fn StreetAddressesEntity__m_get_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_streetAddressVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keyAndValue) (UserData__sget_USERNAME) (StreetAddressesEntity__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressList : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_addressList))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N76894 : bool = true
        loop ()
            if (not (deref jfirst_N76894))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76894 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_addressHashMap : i64 = (jm_get_1__hI (deref l_addressList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_streetAddress : i64 = (StreetAddress__new_1 (deref l_addressHashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_streetAddress) != 0:i64)))
                (jm_add_1__hO__xStreetAddress (deref l_streetAddressVector) (deref l_streetAddress))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_streetAddressVector)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StreetAddressesEntity__uget_logUtil this) (jgetf_FAILURE (StreetAddressesEntity__uget_commonStrings this)) this (jgetf_GET (StreetAddressesEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_get_1__pO__xInteger i64 i64 -> i64
fn StreetAddressesEntity__m_get_1__pO__xInteger (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    loop ()
        local l_keyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keyAndValue) (UserData__sget_USERNAME) (StreetAddressesEntity__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keyAndValue) (StreetAddressData__sget_ID) (jm_toString_0 (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_addressHashMap) != 0:i64)))
            return (StreetAddress__new_1 (deref l_addressHashMap))
        else
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StreetAddressesEntity__uget_logUtil this) (jgetf_FAILURE (StreetAddressesEntity__uget_commonStrings this)) this (jgetf_GET (StreetAddressesEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_getDefault_0 i64 -> i64
fn StreetAddressesEntity__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_addressHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_updateKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateKeyAndValue) (StreetAddressData__sget_DEFAULT) (StreetAddressData__sget_DEFAULT))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateKeyAndValue) (UserData__sget_USERNAME) (StreetAddressesEntity__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        l_addressHashMap = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_updateKeyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_addressHashMap) != 0:i64)))
            local l_streetAddress : i64 = (StreetAddress__new_1 (deref l_addressHashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (StreetAddressesEntity__uget_logUtil this) (jgetf_SUCCESS (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "getDefault"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_streetAddress)
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (StreetAddressesEntity__uget_logUtil this) (jr_str "No Default Address Found") this (jr_str "getDefault"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StreetAddressesEntity__uget_logUtil this) (jgetf_FAILURE (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "getDefault") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_setDefault_1__pS i64 i64 -> i64
fn StreetAddressesEntity__m_setDefault_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        local l_updateKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_whereKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyAndValue) (UserData__sget_USERNAME) (StreetAddressesEntity__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_streetAddress : i64 = (jm_getDefault_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_streetAddress) != 0:i64)))
            (jm_put_2__hSS (deref l_updateKeyAndValue) (StreetAddressData__sget_DEFAULT) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSS (deref l_whereKeyAndValue) (StreetAddressData__sget_ID) (jm_getId_0 (deref l_streetAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereKeyAndValue) (deref l_updateKeyAndValue))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_put_2__hSS (deref l_whereKeyAndValue) (StreetAddressData__sget_ID) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateKeyAndValue) (StreetAddressData__sget_DEFAULT) (StreetAddressData__sget_DEFAULT))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereKeyAndValue) (deref l_updateKeyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StreetAddressesEntity__uget_logUtil this) (jgetf_SUCCESS (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "setDefault"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StreetAddressesEntity__uget_logUtil this) (jgetf_FAILURE (StreetAddressesEntity__uget_commonStrings this)) this (jr_str "setShippingAddress") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StreetAddressesEntity__m_getUserName_0 i64 -> i64
fn StreetAddressesEntity__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (StreetAddressesEntity__uget_userName this)
# jsig StreetAddressesEntity__m_createTableStatement_0 i64 -> i64
fn StreetAddressesEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hU (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (StreetAddressesEntity__uget_sqlStrings this))) (jm_getTableName_0 this)) (jgetf_START (StreetAddressesEntity__uget_sqlStrings this))) (StreetAddressData__sget_ID)) (jgetf_MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL (StreetAddressesEntity__uget_sqlTypeStrings this))) (UserData__sget_USERNAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StreetAddressesEntity__uget_sqlTypeStrings this))) (StreetAddressData__sget_DEFAULT)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StreetAddressesEntity__uget_sqlTypeStrings this))) (StreetAddressData__sget_NAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StreetAddressesEntity__uget_sqlTypeStrings this))) (StreetAddressData__sget_STREET)) (jgetf_MAX_CHAR_COLUMN (StreetAddressesEntity__uget_sqlTypeStrings this))) (StreetAddressData__sget_CITY)) (jgetf_MAX_CHAR_COLUMN (StreetAddressesEntity__uget_sqlTypeStrings this))) (StreetAddressData__sget_STATE)) (jgetf_MAX_CHAR_COLUMN (StreetAddressesEntity__uget_sqlTypeStrings this))) (StreetAddressData__sget_CODE)) (jgetf_MAX_CHAR_COLUMN (StreetAddressesEntity__uget_sqlTypeStrings this))) (StreetAddressData__sget_COUNTRY)) (jgetf_MAX_CHAR_COLUMN (StreetAddressesEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (StreetAddressesEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (StreetAddressesEntity__uget_sqlStrings this))) (StreetAddressData__sget_ID)) (jgetf_END (StreetAddressesEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig StreetAddressesEntity__m_createTable_0 i64 -> i64
fn StreetAddressesEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig StreetAddressesEntity__m_drop_0 i64 -> i64
fn StreetAddressesEntity__m_drop_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig StreetAddressesEntity__m_dropTable_0 i64 -> i64
fn StreetAddressesEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

