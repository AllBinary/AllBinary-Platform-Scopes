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
# jpackage org.allbinary.business.user.username
# jclass UserName extends Object
# jfield UserName logUtil userName
global UserName__sinit = 0:i64
global UserName__sv_instance = 0:i64
# jsig UserName__sget_instance -> i64
fn UserName__sget_instance ()
    returning i64
    (UserName__clinit)
    return (deref UserName__sv_instance)
# jsig UserName__sset_instance i64 -> i64
fn UserName__sset_instance (v)
    returning i64
    let v = (jI v)
    (UserName__clinit)
    UserName__sv_instance = v
    return v
# jsig UserName__clinit -> i64
fn UserName__clinit ()
    returning i64
    if ((deref UserName__sinit) != 0:i64)
        return 0:i64
    UserName__sinit = 1:i64
    (Object__clinit)
    UserName__sv_instance = (UserName__new_0)
    return 0:i64
# jsig UserName__initFields i64 -> i64
fn UserName__initFields (this)
    returning i64
    let this = (jI this)
    (UserName__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserName__s_getInstance_0 -> i64
fn UserName__s_getInstance_0 ()
    returning i64
    (UserName__clinit)
    return (UserName__sget_instance)
# jsig UserName__init_0 i64 -> i64
fn UserName__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserName__initFields this)
    return 0:i64
# jsig UserName__new_0 -> i64
fn UserName__new_0 ()
    returning i64
    (UserName__clinit)
    local this : i64 = (jnew (deref jcid_UserName) (deref jsize_UserName))
    (UserName__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserName__init_1 i64 i64 -> i64
fn UserName__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserName__initFields this)
    (UserName__uset_userName this (jm_get_1__hS (deref l_hashMap) (UserData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserName__new_1 i64 -> i64
fn UserName__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (UserName__clinit)
    local this : i64 = (jnew (deref jcid_UserName) (deref jsize_UserName))
    (UserName__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserName__m_isValid_0 i64 -> i64
fn UserName__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_isValid_1__hS this (UserName__uget_userName this))
# jsig UserName__m_get_0 i64 -> i64
fn UserName__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (UserName__uget_userName this)
# jsig UserName__m_isValid_1__pS i64 i64 -> i64
fn UserName__m_isValid_1__pS (this p_aUserName)
    returning i64
    let this = (jI this)
    let p_aUserName = (jI p_aUserName)
    local l_aUserName : i64 = p_aUserName
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_booleanFactory : i64 = (BooleanFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_valid : i64 = (jgetf_TRUE (deref l_booleanFactory))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VALIDATION (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserName__uget_logUtil this) (jr_concat (jr_str "UserName: ") (deref l_aUserName)) this (jgetf_IS_VALID (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (deref l_aUserName) 5:i64 (UserData__sget_MAXLEN))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VALIDATION (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (UserName__uget_logUtil this) (jr_str "UserName is invalid") this (jgetf_IS_VALID (deref l_commonStrings)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_valid = (jgetf_FALSE (deref l_booleanFactory))
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserName__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserName__s_getValidationInfo_1__pS i64 -> i64
fn UserName__s_getValidationInfo_1__pS (p_aUserName)
    returning i64
    let p_aUserName = (jI p_aUserName)
    (UserName__clinit)
    local l_aUserName : i64 = p_aUserName
    if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (deref l_aUserName) 5:i64 (UserData__sget_MAXLEN))))
        return (jr_str "Please enter a User Name with more than 5 characters.<br/>")
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

