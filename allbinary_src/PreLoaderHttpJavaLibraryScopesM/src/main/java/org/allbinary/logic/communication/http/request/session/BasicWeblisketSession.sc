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
# jpackage org.allbinary.logic.communication.http.request.session
# jclass BasicWeblisketSession extends Object
# jfield BasicWeblisketSession session pageContext
global BasicWeblisketSession__sinit = 0:i64
# jsig BasicWeblisketSession__clinit -> i64
fn BasicWeblisketSession__clinit ()
    returning i64
    if ((deref BasicWeblisketSession__sinit) != 0:i64)
        return 0:i64
    BasicWeblisketSession__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicWeblisketSession__initFields i64 -> i64
fn BasicWeblisketSession__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicWeblisketSession__init_1 i64 i64 -> i64
fn BasicWeblisketSession__init_1 (this p_pageContext)
    returning i64
    let this = (jI this)
    let p_pageContext = (jI p_pageContext)
    local l_pageContext : i64 = p_pageContext
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeblisketSession__initFields this)
    (BasicWeblisketSession__uset_pageContext this (deref l_pageContext))
    local l_request : i64 = (jm_getRequest_0 (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeblisketSession__uset_session this (jm_getSession_1__hZ (deref l_request) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__new_1 i64 -> i64
fn BasicWeblisketSession__new_1 (p_pageContext)
    returning i64
    let p_pageContext = (jI p_pageContext)
    (BasicWeblisketSession__clinit)
    local this : i64 = (jnew (deref jcid_BasicWeblisketSession) (deref jsize_BasicWeblisketSession))
    (BasicWeblisketSession__init_1 (deref this) p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWeblisketSession__m_setRole_1__pO__xBasicUserRole i64 i64 -> i64
fn BasicWeblisketSession__m_setRole_1__pO__xBasicUserRole (this p_aRole)
    returning i64
    let this = (jI this)
    let p_aRole = (jI p_aRole)
    local l_aRole : i64 = p_aRole
    (jm_setAttribute_2__hSO__xString_BasicUserRole (BasicWeblisketSession__uget_session this) (jm_toString_0 (BasicUserRoleData__sget_NAME)) (deref l_aRole))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_getRole_0 i64 -> i64
fn BasicWeblisketSession__m_getRole_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (jm_toString_0 (BasicUserRoleData__sget_NAME)))
# jsig BasicWeblisketSession__m_setPassword_1__pS i64 i64 -> i64
fn BasicWeblisketSession__m_setPassword_1__pS (this p_password)
    returning i64
    let this = (jI this)
    let p_password = (jI p_password)
    local l_password : i64 = p_password
    (jm_setAttribute_2__hSS (BasicWeblisketSession__uget_session this) (UserData__sget_PASSWORD) (deref l_password))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_setUserName_1__pS i64 i64 -> i64
fn BasicWeblisketSession__m_setUserName_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (jm_setAttribute_2__hSS (BasicWeblisketSession__uget_session this) (UserData__sget_USERNAME) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_setPaymentMethod_1__pS i64 i64 -> i64
fn BasicWeblisketSession__m_setPaymentMethod_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSS (BasicWeblisketSession__uget_session this) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_setAuthenticated_0 i64 -> i64
fn BasicWeblisketSession__m_setAuthenticated_0 (this)
    returning i64
    let this = (jI this)
    (jm_setAttribute_2__hSS (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED) (jgetf_TRUE_STRING (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_setAttempts_1__pO__xInteger i64 i64 -> i64
fn BasicWeblisketSession__m_setAttempts_1__pO__xInteger (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSO__xString_Integer (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_ATTEMPTS) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_setTimeout_1__pS i64 i64 -> i64
fn BasicWeblisketSession__m_setTimeout_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hUS (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_TIMEOUT) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_setStoreName_1__pS i64 i64 -> i64
fn BasicWeblisketSession__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSS (BasicWeblisketSession__uget_session this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_getWebAppPath_0 i64 -> i64
fn BasicWeblisketSession__m_getWebAppPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (GLOBALS2__sget_WEBAPPPATH))
# jsig BasicWeblisketSession__m_getUserName_0 i64 -> i64
fn BasicWeblisketSession__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (UserData__sget_USERNAME))
# jsig BasicWeblisketSession__m_getPassword_0 i64 -> i64
fn BasicWeblisketSession__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (UserData__sget_PASSWORD))
# jsig BasicWeblisketSession__m_getPaymentMethod_0 i64 -> i64
fn BasicWeblisketSession__m_getPaymentMethod_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (jm_toString_0 (PaymentGatewayData__sget_NAME)))
# jsig BasicWeblisketSession__m_getAuthentication_0 i64 -> i64
fn BasicWeblisketSession__m_getAuthentication_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED))
# jsig BasicWeblisketSession__m_getAttempts_0 i64 -> i64
fn BasicWeblisketSession__m_getAttempts_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_ATTEMPTS))
# jsig BasicWeblisketSession__m_getTimeout_0 i64 -> i64
fn BasicWeblisketSession__m_getTimeout_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hU (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_TIMEOUT))
# jsig BasicWeblisketSession__m_getStoreName_0 i64 -> i64
fn BasicWeblisketSession__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (BasicWeblisketSession__uget_session this) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
# jsig BasicWeblisketSession__m_setAuthenticated_1__pZ i64 i64 -> i64
fn BasicWeblisketSession__m_setAuthenticated_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSS (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED) (jgetf_FALSE_STRING (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_clear_0 i64 -> i64
fn BasicWeblisketSession__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeAttribute_1__hS (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hU (BasicWeblisketSession__uget_session this) (WeblisketSessionData__sget_TIMEOUT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hS (BasicWeblisketSession__uget_session this) (jm_toString_0 (BasicUserRoleData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hS (BasicWeblisketSession__uget_session this) (UserData__sget_USERNAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeblisketSession__m_getCreationTime_0 i64 -> i64
fn BasicWeblisketSession__m_getCreationTime_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCreationTime_0 (BasicWeblisketSession__uget_session this))
# jsig BasicWeblisketSession__m_getLastAccessedTime_0 i64 -> i64
fn BasicWeblisketSession__m_getLastAccessedTime_0 (this)
    returning i64
    let this = (jI this)
    local l_lastAccessedTime : i64 = (jm_getLastAccessedTime_0 (BasicWeblisketSession__uget_session this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_lastAccessedTime)

