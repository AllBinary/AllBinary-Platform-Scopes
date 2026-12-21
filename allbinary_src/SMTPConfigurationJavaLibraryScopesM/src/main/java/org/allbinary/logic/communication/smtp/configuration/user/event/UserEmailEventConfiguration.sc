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
# jpackage org.allbinary.logic.communication.smtp.configuration.user.event
# jclass UserEmailEventConfiguration extends Object implements UserEmailEventConfigurationInterface
# jfield UserEmailEventConfiguration logUtil name eventListenerClassPath
global UserEmailEventConfiguration__sinit = 0:i64
# jsig UserEmailEventConfiguration__clinit -> i64
fn UserEmailEventConfiguration__clinit ()
    returning i64
    if ((deref UserEmailEventConfiguration__sinit) != 0:i64)
        return 0:i64
    UserEmailEventConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventConfiguration__initFields i64 -> i64
fn UserEmailEventConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (UserEmailEventConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventConfiguration__init_0 i64 -> i64
fn UserEmailEventConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventConfiguration__initFields this)
    (jm_setName_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEventListenerClassPath_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventConfiguration__uget_logUtil this) (jr_str "New") this (jr_str " Constructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UserEmailEventConfiguration__new_0 -> i64
fn UserEmailEventConfiguration__new_0 ()
    returning i64
    (UserEmailEventConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventConfiguration) (deref jsize_UserEmailEventConfiguration))
    (UserEmailEventConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventConfiguration__init_1 i64 i64 -> i64
fn UserEmailEventConfiguration__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventConfiguration__initFields this)
    (jm_setName_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (UserEmailEventConfigurationData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEventListenerClassPath_1__hO__xString this (jm_get_1__hS (deref l_hashMap) (UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventConfiguration__uget_logUtil this) (jr_concat (jr_str "Log: ") (jr_strOf (jm_log_0 this))) this (jr_str " Constructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UserEmailEventConfiguration__new_1 i64 -> i64
fn UserEmailEventConfiguration__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (UserEmailEventConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventConfiguration) (deref jsize_UserEmailEventConfiguration))
    (UserEmailEventConfiguration__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventConfiguration__m_getName_0 i64 -> i64
fn UserEmailEventConfiguration__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailEventConfiguration__uget_name this)
# jsig UserEmailEventConfiguration__m_setName_1__pS i64 i64 -> i64
fn UserEmailEventConfiguration__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (UserEmailEventConfiguration__uset_name this (deref l_name))
    return 0:i64
# jsig UserEmailEventConfiguration__m_getEventListenerClassPath_0 i64 -> i64
fn UserEmailEventConfiguration__m_getEventListenerClassPath_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailEventConfiguration__uget_eventListenerClassPath this)
# jsig UserEmailEventConfiguration__m_setEventListenerClassPath_1__pS i64 i64 -> i64
fn UserEmailEventConfiguration__m_setEventListenerClassPath_1__pS (this p_eventListenerClassPath)
    returning i64
    let this = (jI this)
    let p_eventListenerClassPath = (jI p_eventListenerClassPath)
    local l_eventListenerClassPath : i64 = p_eventListenerClassPath
    (UserEmailEventConfiguration__uset_eventListenerClassPath this (deref l_eventListenerClassPath))
    return 0:i64
# jsig UserEmailEventConfiguration__m_log_0 i64 -> i64
fn UserEmailEventConfiguration__m_log_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "\x0AUser Email Event Log Info:") (jr_str "\x0AName: ")) (jm_getName_0 this)) (jr_str "\x0AEventListenerClassPath: ")) (jr_strOf (jm_getEventListenerClassPath_0 this)))

