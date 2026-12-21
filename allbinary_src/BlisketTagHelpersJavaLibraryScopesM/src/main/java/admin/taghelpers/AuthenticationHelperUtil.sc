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
# jpackage admin.taghelpers
# jclass AuthenticationHelperUtil extends Object
# jfield AuthenticationHelperUtil logUtil
global AuthenticationHelperUtil__sinit = 0:i64
global AuthenticationHelperUtil__sv_instance = 0:i64
# jsig AuthenticationHelperUtil__sget_instance -> i64
fn AuthenticationHelperUtil__sget_instance ()
    returning i64
    (AuthenticationHelperUtil__clinit)
    return (deref AuthenticationHelperUtil__sv_instance)
# jsig AuthenticationHelperUtil__sset_instance i64 -> i64
fn AuthenticationHelperUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AuthenticationHelperUtil__clinit)
    AuthenticationHelperUtil__sv_instance = v
    return v
# jsig AuthenticationHelperUtil__clinit -> i64
fn AuthenticationHelperUtil__clinit ()
    returning i64
    if ((deref AuthenticationHelperUtil__sinit) != 0:i64)
        return 0:i64
    AuthenticationHelperUtil__sinit = 1:i64
    (Object__clinit)
    AuthenticationHelperUtil__sv_instance = (AuthenticationHelperUtil__new_0)
    return 0:i64
# jsig AuthenticationHelperUtil__initFields i64 -> i64
fn AuthenticationHelperUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AuthenticationHelperUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AuthenticationHelperUtil__init_0 i64 -> i64
fn AuthenticationHelperUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AuthenticationHelperUtil__initFields this)
# jsig AuthenticationHelperUtil__new_0 -> i64
fn AuthenticationHelperUtil__new_0 ()
    returning i64
    (AuthenticationHelperUtil__clinit)
    local this : i64 = (jnew (deref jcid_AuthenticationHelperUtil) (deref jsize_AuthenticationHelperUtil))
    (AuthenticationHelperUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthenticationHelperUtil__s_getInstance_0 -> i64
fn AuthenticationHelperUtil__s_getInstance_0 ()
    returning i64
    (AuthenticationHelperUtil__clinit)
    return (AuthenticationHelperUtil__sget_instance)
# jsig AuthenticationHelperUtil__m_isAuthorized_2__pOS__xAuthenticationHelper_String i64 i64 i64 -> i64
fn AuthenticationHelperUtil__m_isAuthorized_2__pOS__xAuthenticationHelper_String (this p_authenticationHelper p_filePath)
    returning i64
    let this = (jI this)
    let p_authenticationHelper = (jI p_authenticationHelper)
    let p_filePath = (jI p_filePath)
    local l_authenticationHelper : i64 = p_authenticationHelper
    local l_filePath : i64 = p_filePath
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (AuthenticationHelperUtil__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (deref l_filePath)) this (jr_str "isAuthorized()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_endIndex : i64 = (jm_getLastSeparatorIndex_1__hS (HttpRequestUtil__s_getInstance_0) (deref l_filePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fullPath : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getWebappPath_0) (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_endIndex))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_downloadFilePermissions : i64 = (HttpFilePermissions__new_1 (deref l_fullPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userRoles : i64 = (jm_getUserRoles_0 (deref l_downloadFilePermissions))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userRole : i64 = (jm_getRole_0 (deref l_authenticationHelper))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicUserRole : i64 = (jm_getBasicUserRole_0 (deref l_userRole))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hO__xBasicUserRole (deref l_userRoles) (deref l_basicUserRole)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationHelperUtil__uget_logUtil this) (jr_str "Authorized") this (jr_str "isAuthorized()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 1:i64
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AuthenticationHelperUtil__uget_logUtil this) (jr_concat (jr_str "Not Authorized: ") (jm_toString_0 (deref l_basicUserRole))) this (jr_str "isAuthorized()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64

