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
# jpackage org.allbinary.business.user.password
# jclass Password extends Object
# jfield Password logUtil password
global Password__sinit = 0:i64
# jsig Password__clinit -> i64
fn Password__clinit ()
    returning i64
    if ((deref Password__sinit) != 0:i64)
        return 0:i64
    Password__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Password__initFields i64 -> i64
fn Password__initFields (this)
    returning i64
    let this = (jI this)
    (Password__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Password__init_1 i64 i64 -> i64
fn Password__init_1 (this p_password)
    returning i64
    let this = (jI this)
    let p_password = (jI p_password)
    local l_password : i64 = p_password
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Password__initFields this)
    (Password__uset_password this (deref l_password))
    return 0:i64
# jsig Password__new_1 i64 -> i64
fn Password__new_1 (p_password)
    returning i64
    let p_password = (jI p_password)
    (Password__clinit)
    local this : i64 = (jnew (deref jcid_Password) (deref jsize_Password))
    (Password__init_1 (deref this) p_password)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Password__m_set_1__pS i64 i64 -> i64
fn Password__m_set_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Password__uset_password this (deref l_value))
    return 0:i64
# jsig Password__m_get_0 i64 -> i64
fn Password__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (Password__uget_password this)
# jsig Password__m_isValid_0 i64 -> i64
fn Password__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_valid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VALIDATION (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (Password__uget_logUtil this) (jr_concat (jr_str "Password: ") (Password__uget_password this)) this (jgetf_IS_VALID (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (Password__uget_password this) 6:i64 (UserData__sget_MAXLEN))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VALIDATION (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (Password__uget_logUtil this) (jr_str "Password is invalid") this (jgetf_IS_VALID (deref l_commonStrings)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_valid = 0:i64
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VALIDATIONERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSU (Password__uget_logUtil this) (jr_str "Failed to validate form") (jr_str "Password") (jgetf_IS_VALID (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Password__m_getValidationInfo_0 i64 -> i64
fn Password__m_getValidationInfo_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (Password__uget_password this) 6:i64 (UserData__sget_MAXLEN))))
        return (jr_str "Please enter a Password with more than 6 characters.<br />")
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_EMPTY_STRING (deref l_stringUtil))
# jsig Password__m_toVector_1__pS i64 i64 -> i64
fn Password__m_toVector_1__pS (this p_secret)
    returning i64
    let this = (jI this)
    let p_secret = (jI p_secret)
    local l_secret : i64 = p_secret
    (Password__uset_password this (jm_getNonNull_1__hS (StringUtil__s_getInstance_0) (Password__uget_password this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_random : i64 = (jm_nextInt_1__hI (Random__new_0) (SuperCrypt__sget_KEYMAX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_toString_0 (Integer__new_1 (deref l_random))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (deref l_secret))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_vector) (jm_encrypt_1__hS (SuperCrypt__new_1 (deref l_random)) (Password__uget_password this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)
# jsig Password__m_toHashMap_1__pS i64 i64 -> i64
fn Password__m_toHashMap_1__pS (this p_secret)
    returning i64
    let this = (jI this)
    let p_secret = (jI p_secret)
    local l_secret : i64 = p_secret
    (Password__uset_password this (jm_getNonNull_1__hS (StringUtil__s_getInstance_0) (Password__uget_password this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_random : i64 = (jm_nextInt_1__hI (Random__new_0) (SuperCrypt__sget_KEYMAX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ENCRYPTION (EntryData__s_getInstance_0)) (jm_toString_0 (Integer__new_1 (deref l_random))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (UserData__sget_SECRET) (deref l_secret))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (UserData__sget_PASSWORD) (jm_encrypt_1__hS (SuperCrypt__new_1 (deref l_random)) (Password__uget_password this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)

