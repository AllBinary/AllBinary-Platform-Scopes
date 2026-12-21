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
# jclass AuthenticationHelperFactory extends Object implements TagHelperFactoryInterface
global AuthenticationHelperFactory__sinit = 0:i64
global AuthenticationHelperFactory__sv_CLASSNAME = 0:i64
# jsig AuthenticationHelperFactory__sget_CLASSNAME -> i64
fn AuthenticationHelperFactory__sget_CLASSNAME ()
    returning i64
    (AuthenticationHelperFactory__clinit)
    return (deref AuthenticationHelperFactory__sv_CLASSNAME)
# jsig AuthenticationHelperFactory__sset_CLASSNAME i64 -> i64
fn AuthenticationHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (AuthenticationHelperFactory__clinit)
    AuthenticationHelperFactory__sv_CLASSNAME = v
    return v
global AuthenticationHelperFactory__sv_FACTORYNAME = 0:i64
# jsig AuthenticationHelperFactory__sget_FACTORYNAME -> i64
fn AuthenticationHelperFactory__sget_FACTORYNAME ()
    returning i64
    (AuthenticationHelperFactory__clinit)
    return (deref AuthenticationHelperFactory__sv_FACTORYNAME)
# jsig AuthenticationHelperFactory__sset_FACTORYNAME i64 -> i64
fn AuthenticationHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (AuthenticationHelperFactory__clinit)
    AuthenticationHelperFactory__sv_FACTORYNAME = v
    return v
# jsig AuthenticationHelperFactory__clinit -> i64
fn AuthenticationHelperFactory__clinit ()
    returning i64
    if ((deref AuthenticationHelperFactory__sinit) != 0:i64)
        return 0:i64
    AuthenticationHelperFactory__sinit = 1:i64
    (Object__clinit)
    AuthenticationHelperFactory__sv_CLASSNAME = (jr_str "admin.taghelpers.AuthenticationHelper")
    AuthenticationHelperFactory__sv_FACTORYNAME = (jr_str "AuthenticationHelperFactory")
    return 0:i64
# jsig AuthenticationHelperFactory__initFields i64 -> i64
fn AuthenticationHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AuthenticationHelperFactory__init_0 i64 -> i64
fn AuthenticationHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AuthenticationHelperFactory__initFields this)
    return 0:i64
# jsig AuthenticationHelperFactory__new_0 -> i64
fn AuthenticationHelperFactory__new_0 ()
    returning i64
    (AuthenticationHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_AuthenticationHelperFactory) (deref jsize_AuthenticationHelperFactory))
    (AuthenticationHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AuthenticationHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn AuthenticationHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_PageContext (AuthenticationHelperFactory__uget_FACTORYNAME this) (AuthenticationHelperFactory__uget_CLASSNAME this) (deref l_hashMap) (deref l_pageContext))
# jsig AuthenticationHelperFactory__m_getInstance_2__pOO__xHashMap_HttpServletRequest i64 i64 i64 -> i64
fn AuthenticationHelperFactory__m_getInstance_2__pOO__xHashMap_HttpServletRequest (this p_hashMap p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_hashMap : i64 = p_hashMap
    local l_httpServletRequest : i64 = p_httpServletRequest
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_HttpServletRequest (AuthenticationHelperFactory__uget_FACTORYNAME this) (AuthenticationHelperFactory__uget_CLASSNAME this) (deref l_hashMap) (deref l_httpServletRequest))

