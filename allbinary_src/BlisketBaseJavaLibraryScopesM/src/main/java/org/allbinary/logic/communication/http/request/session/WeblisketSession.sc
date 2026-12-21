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
# jclass WeblisketSession extends Object implements WeblisketSessionInterface
# jfield WeblisketSession session
global WeblisketSession__sinit = 0:i64
# jsig WeblisketSession__clinit -> i64
fn WeblisketSession__clinit ()
    returning i64
    if ((deref WeblisketSession__sinit) != 0:i64)
        return 0:i64
    WeblisketSession__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig WeblisketSession__initFields i64 -> i64
fn WeblisketSession__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WeblisketSession__init_2 i64 i64 i64 -> i64
fn WeblisketSession__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (WeblisketSession__init_b_2 this (deref l_hashMap) (jm_getRequest_0 (deref l_pageContext)))
    return 0:i64
# jsig WeblisketSession__new_2 i64 i64 -> i64
fn WeblisketSession__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (WeblisketSession__clinit)
    local this : i64 = (jnew (deref jcid_WeblisketSession) (deref jsize_WeblisketSession))
    (WeblisketSession__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeblisketSession__init_b_2 i64 i64 i64 -> i64
fn WeblisketSession__init_b_2 (this p_hashMap p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_hashMap : i64 = p_hashMap
    local l_httpServletRequest : i64 = p_httpServletRequest
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeblisketSession__initFields this)
    local l_propertiesHashMap : i64 = (deref l_hashMap)
    local l_request : i64 = (deref l_httpServletRequest)
    (WeblisketSession__uset_session this (jm_getSession_1__hZ (deref l_request) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getStoreName_0 this) == 0:i64)))
        (jm_setStoreName_1__hO__xString this (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WeblisketSession__new_b_2 i64 i64 -> i64
fn WeblisketSession__new_b_2 (p_hashMap p_httpServletRequest)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    (WeblisketSession__clinit)
    local this : i64 = (jnew (deref jcid_WeblisketSession) (deref jsize_WeblisketSession))
    (WeblisketSession__init_b_2 (deref this) p_hashMap p_httpServletRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeblisketSession__m_getId_0 i64 -> i64
fn WeblisketSession__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getId_0 (WeblisketSession__uget_session this))
# jsig WeblisketSession__m_setPassword_1__pS i64 i64 -> i64
fn WeblisketSession__m_setPassword_1__pS (this p_password)
    returning i64
    let this = (jI this)
    let p_password = (jI p_password)
    local l_password : i64 = p_password
    (jm_setAttribute_2__hSS (WeblisketSession__uget_session this) (UserData__sget_PASSWORD) (deref l_password))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_setUserName_1__pS i64 i64 -> i64
fn WeblisketSession__m_setUserName_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (jm_setAttribute_2__hSS (WeblisketSession__uget_session this) (UserData__sget_USERNAME) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_setPaymentMethod_1__pS i64 i64 -> i64
fn WeblisketSession__m_setPaymentMethod_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSS (WeblisketSession__uget_session this) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_setAuthenticated_0 i64 -> i64
fn WeblisketSession__m_setAuthenticated_0 (this)
    returning i64
    let this = (jI this)
    (jm_setAttribute_2__hSS (WeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED) (jgetf_TRUE_STRING (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_setRole_1__pO__xUserRole i64 i64 -> i64
fn WeblisketSession__m_setRole_1__pO__xUserRole (this p_aRole)
    returning i64
    let this = (jI this)
    let p_aRole = (jI p_aRole)
    local l_aRole : i64 = p_aRole
    (jm_setAttribute_2__hSO__xString_UserRole (WeblisketSession__uget_session this) (jm_toString_0 (UserRoleData__sget_NAME)) (deref l_aRole))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_setAttempts_1__pO__xInteger i64 i64 -> i64
fn WeblisketSession__m_setAttempts_1__pO__xInteger (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSO__xString_Integer (WeblisketSession__uget_session this) (WeblisketSessionData__sget_ATTEMPTS) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_setTimeout_1__pS i64 i64 -> i64
fn WeblisketSession__m_setTimeout_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hUS (WeblisketSession__uget_session this) (WeblisketSessionData__sget_TIMEOUT) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_setStoreName_1__pS i64 i64 -> i64
fn WeblisketSession__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSS (WeblisketSession__uget_session this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_getWebAppPath_0 i64 -> i64
fn WeblisketSession__m_getWebAppPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (GLOBALS2__sget_WEBAPPPATH))
# jsig WeblisketSession__m_getUserName_0 i64 -> i64
fn WeblisketSession__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (UserData__sget_USERNAME))
# jsig WeblisketSession__m_getPassword_0 i64 -> i64
fn WeblisketSession__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (UserData__sget_PASSWORD))
# jsig WeblisketSession__m_getPaymentMethod_0 i64 -> i64
fn WeblisketSession__m_getPaymentMethod_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (jm_toString_0 (PaymentGatewayData__sget_NAME)))
# jsig WeblisketSession__m_getAuthentication_0 i64 -> i64
fn WeblisketSession__m_getAuthentication_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED))
# jsig WeblisketSession__m_getAttempts_0 i64 -> i64
fn WeblisketSession__m_getAttempts_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (WeblisketSessionData__sget_ATTEMPTS))
# jsig WeblisketSession__m_getTimeout_0 i64 -> i64
fn WeblisketSession__m_getTimeout_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hU (WeblisketSession__uget_session this) (WeblisketSessionData__sget_TIMEOUT))
# jsig WeblisketSession__m_getStoreName_0 i64 -> i64
fn WeblisketSession__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
# jsig WeblisketSession__m_getRole_0 i64 -> i64
fn WeblisketSession__m_getRole_0 (this)
    returning i64
    let this = (jI this)
    local l_userRole : i64 = (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (jm_toString_0 (UserRoleData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_userRole) != 0:i64)))
        return (UserRoleB__s_getRole_1__hU (jm_getRole_0 (jm_getBasicUserRole_0 (deref l_userRole))))
    else
        return 0:i64
# jsig WeblisketSession__m_getOrder_0 i64 -> i64
fn WeblisketSession__m_getOrder_0 (this)
    returning i64
    let this = (jI this)
    local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hO (jm_getStoreName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basketName : i64 = (jm_getBasketName_0 (deref l_storeFrontInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_basketName))))
        local l_orderInterface : i64 = (jm_getAttribute_1__hS (WeblisketSession__uget_session this) (deref l_basketName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_orderInterface) == 0:i64)))
            l_orderInterface = (Order__new_1 (Basket__new_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_setAttribute_2__hSO__xString_OrderInterface (WeblisketSession__uget_session this) (deref l_basketName) (deref l_orderInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_orderInterface)
    else
        (jthrow (Exception__new_1 (jr_str "Basket Name Not Found")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WeblisketSession__m_setAuthenticated_1__pZ i64 i64 -> i64
fn WeblisketSession__m_setAuthenticated_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setAttribute_2__hSS (WeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED) (jgetf_FALSE_STRING (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_clear_0 i64 -> i64
fn WeblisketSession__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeAttribute_1__hS (WeblisketSession__uget_session this) (WeblisketSessionData__sget_AUTHENTICATED))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hU (WeblisketSession__uget_session this) (WeblisketSessionData__sget_TIMEOUT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hS (WeblisketSession__uget_session this) (jm_toString_0 (UserRoleData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAttribute_1__hS (WeblisketSession__uget_session this) (UserData__sget_USERNAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeblisketSession__m_getCreationTime_0 i64 -> i64
fn WeblisketSession__m_getCreationTime_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCreationTime_0 (WeblisketSession__uget_session this))
# jsig WeblisketSession__m_getLastAccessedTime_0 i64 -> i64
fn WeblisketSession__m_getLastAccessedTime_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getLastAccessedTime_0 (WeblisketSession__uget_session this))
# jsig WeblisketSession__m_removeBasket_0 i64 -> i64
fn WeblisketSession__m_removeBasket_0 (this)
    returning i64
    let this = (jI this)
    local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hO (jm_getStoreName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basketName : i64 = (jm_getBasketName_0 (deref l_storeFrontInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_basketName))))
        (jm_removeAttribute_1__hS (WeblisketSession__uget_session this) (deref l_basketName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

