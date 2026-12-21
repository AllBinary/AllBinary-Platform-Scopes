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
# jpackage org.allbinary.servlet
# jclass BlisketServletUtil extends Object
global BlisketServletUtil__sinit = 0:i64
global BlisketServletUtil__sv_instance = 0:i64
# jsig BlisketServletUtil__sget_instance -> i64
fn BlisketServletUtil__sget_instance ()
    returning i64
    (BlisketServletUtil__clinit)
    return (deref BlisketServletUtil__sv_instance)
# jsig BlisketServletUtil__sset_instance i64 -> i64
fn BlisketServletUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BlisketServletUtil__clinit)
    BlisketServletUtil__sv_instance = v
    return v
# jsig BlisketServletUtil__clinit -> i64
fn BlisketServletUtil__clinit ()
    returning i64
    if ((deref BlisketServletUtil__sinit) != 0:i64)
        return 0:i64
    BlisketServletUtil__sinit = 1:i64
    (Object__clinit)
    BlisketServletUtil__sv_instance = (BlisketServletUtil__new_0)
    return 0:i64
# jsig BlisketServletUtil__initFields i64 -> i64
fn BlisketServletUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BlisketServletUtil__init_0 i64 -> i64
fn BlisketServletUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BlisketServletUtil__initFields this)
# jsig BlisketServletUtil__new_0 -> i64
fn BlisketServletUtil__new_0 ()
    returning i64
    (BlisketServletUtil__clinit)
    local this : i64 = (jnew (deref jcid_BlisketServletUtil) (deref jsize_BlisketServletUtil))
    (BlisketServletUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BlisketServletUtil__s_getInstance_0 -> i64
fn BlisketServletUtil__s_getInstance_0 ()
    returning i64
    (BlisketServletUtil__clinit)
    return (BlisketServletUtil__sget_instance)
# jsig BlisketServletUtil__m_init_1__pO__xHttpServletRequest i64 i64 -> i64
fn BlisketServletUtil__m_init_1__pO__xHttpServletRequest (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    local l_urlGlobals : i64 = (AppUrlGlobals__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWebappPath_1__hU (deref l_urlGlobals) (jm_getRealPath_1__hS (jm_getServletContext_0 (deref l_request)) (jgetf_SEPARATOR (AbPathData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URLGLOBALS__s_init_1__hO__xAppUrlGlobals (deref l_urlGlobals))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebappClassLoaderInfo__s_setLoader_1__hU (jm_getClassLoader_0 (BlisketServletUtil__u_getClass_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

