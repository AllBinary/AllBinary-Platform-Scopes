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
# jpackage org.allbinary.logic.communication.smtp.configuration.server
# jclass EmailServerConfiguration extends Object implements EmailServerConfigurationInterface
# jfield EmailServerConfiguration logUtil accountName password smtpServer
global EmailServerConfiguration__sinit = 0:i64
# jsig EmailServerConfiguration__clinit -> i64
fn EmailServerConfiguration__clinit ()
    returning i64
    if ((deref EmailServerConfiguration__sinit) != 0:i64)
        return 0:i64
    EmailServerConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EmailServerConfiguration__initFields i64 -> i64
fn EmailServerConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (EmailServerConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailServerConfiguration__init_0 i64 -> i64
fn EmailServerConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfiguration__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (EmailServerConfiguration__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setSmtpServer_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailServerConfiguration__new_0 -> i64
fn EmailServerConfiguration__new_0 ()
    returning i64
    (EmailServerConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_EmailServerConfiguration) (deref jsize_EmailServerConfiguration))
    (EmailServerConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailServerConfiguration__init_1 i64 i64 -> i64
fn EmailServerConfiguration__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfiguration__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (EmailServerConfiguration__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jr_str "EmailServerConfiguration(HashMap)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setAccountName_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (EmailServerConfigurationData__sget_ACCOUNT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (EmailServerConfigurationData__sget_PASSWORD)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSmtpServer_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (EmailServerConfigurationData__sget_SERVER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailServerConfiguration__new_1 i64 -> i64
fn EmailServerConfiguration__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (EmailServerConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_EmailServerConfiguration) (deref jsize_EmailServerConfiguration))
    (EmailServerConfiguration__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailServerConfiguration__init_3 i64 i64 i64 i64 -> i64
fn EmailServerConfiguration__init_3 (this p_account p_password p_server)
    returning i64
    let this = (jI this)
    let p_account = (jI p_account)
    let p_password = (jI p_password)
    let p_server = (jI p_server)
    local l_account : i64 = p_account
    local l_password : i64 = p_password
    local l_server : i64 = p_server
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfiguration__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (EmailServerConfiguration__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jr_str "EmailServerConfiguration(HashMap)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setAccountName_1__hS this (deref l_account))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hS this (deref l_password))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSmtpServer_1__hS this (deref l_server))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailServerConfiguration__new_3 i64 i64 i64 -> i64
fn EmailServerConfiguration__new_3 (p_account p_password p_server)
    returning i64
    let p_account = (jI p_account)
    let p_password = (jI p_password)
    let p_server = (jI p_server)
    (EmailServerConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_EmailServerConfiguration) (deref jsize_EmailServerConfiguration))
    (EmailServerConfiguration__init_3 (deref this) p_account p_password p_server)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailServerConfiguration__m_setSmtpServer_1__pS i64 i64 -> i64
fn EmailServerConfiguration__m_setSmtpServer_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (EmailServerConfiguration__uset_smtpServer this (deref l_value))
    return 0:i64
# jsig EmailServerConfiguration__m_getSmtpServer_0 i64 -> i64
fn EmailServerConfiguration__m_getSmtpServer_0 (this)
    returning i64
    let this = (jI this)
    return (EmailServerConfiguration__uget_smtpServer this)
# jsig EmailServerConfiguration__m_getAccountName_0 i64 -> i64
fn EmailServerConfiguration__m_getAccountName_0 (this)
    returning i64
    let this = (jI this)
    return (EmailServerConfiguration__uget_accountName this)
# jsig EmailServerConfiguration__m_setAccountName_1__pS i64 i64 -> i64
fn EmailServerConfiguration__m_setAccountName_1__pS (this p_accountName)
    returning i64
    let this = (jI this)
    let p_accountName = (jI p_accountName)
    local l_accountName : i64 = p_accountName
    (EmailServerConfiguration__uset_accountName this (deref l_accountName))
    return 0:i64
# jsig EmailServerConfiguration__m_getPassword_0 i64 -> i64
fn EmailServerConfiguration__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    return (EmailServerConfiguration__uget_password this)
# jsig EmailServerConfiguration__m_setPassword_1__pS i64 i64 -> i64
fn EmailServerConfiguration__m_setPassword_1__pS (this p_password)
    returning i64
    let this = (jI this)
    let p_password = (jI p_password)
    local l_password : i64 = p_password
    (EmailServerConfiguration__uset_password this (deref l_password))
    return 0:i64
# jsig EmailServerConfiguration__m_log_0 i64 -> i64
fn EmailServerConfiguration__m_log_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (EmailServerConfiguration__uget_logUtil this) (jm_toString_0 this) this (jr_str "EmailServerConfiguration"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig EmailServerConfiguration__m_toString_0 i64 -> i64
fn EmailServerConfiguration__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Email Server Configuration:\x0A") (jr_str "Smtp Server: \x0A")) (jr_strOf (jm_getSmtpServer_0 this))) (jr_str "\x0AAccount Name: ")) (jr_strOf (jm_getAccountName_0 this))) (jr_str "\x0APassword: ")) (jr_strOf (jm_getPassword_0 this)))

