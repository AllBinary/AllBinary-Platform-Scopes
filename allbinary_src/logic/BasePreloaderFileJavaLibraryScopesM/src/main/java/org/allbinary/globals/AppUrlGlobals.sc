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
# jpackage org.allbinary.globals
# jclass AppUrlGlobals extends UrlGlobalsInterface
# jfield AppUrlGlobals lockObject path
global AppUrlGlobals__sinit = 0:i64
global AppUrlGlobals__sv_NULL_APP_URL_GLOBALS = 0:i64
# jsig AppUrlGlobals__sget_NULL_APP_URL_GLOBALS -> i64
fn AppUrlGlobals__sget_NULL_APP_URL_GLOBALS ()
    returning i64
    (AppUrlGlobals__clinit)
    return (deref AppUrlGlobals__sv_NULL_APP_URL_GLOBALS)
# jsig AppUrlGlobals__sset_NULL_APP_URL_GLOBALS i64 -> i64
fn AppUrlGlobals__sset_NULL_APP_URL_GLOBALS (v)
    returning i64
    let v = (jI v)
    (AppUrlGlobals__clinit)
    AppUrlGlobals__sv_NULL_APP_URL_GLOBALS = v
    return v
# jsig AppUrlGlobals__clinit -> i64
fn AppUrlGlobals__clinit ()
    returning i64
    if ((deref AppUrlGlobals__sinit) != 0:i64)
        return 0:i64
    AppUrlGlobals__sinit = 1:i64
    (UrlGlobalsInterface__clinit)
    AppUrlGlobals__sv_NULL_APP_URL_GLOBALS = (AppUrlGlobals__new_0)
    return 0:i64
# jsig AppUrlGlobals__initFields i64 -> i64
fn AppUrlGlobals__initFields (this)
    returning i64
    let this = (jI this)
    (AppUrlGlobals__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AppUrlGlobals__uset_path this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AppUrlGlobals__init_0 i64 -> i64
fn AppUrlGlobals__init_0 (this)
    returning i64
    let this = (jI this)
    (UrlGlobalsInterface__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AppUrlGlobals__initFields this)
# jsig AppUrlGlobals__new_0 -> i64
fn AppUrlGlobals__new_0 ()
    returning i64
    (AppUrlGlobals__clinit)
    local this : i64 = (jnew (deref jcid_AppUrlGlobals) (deref jsize_AppUrlGlobals))
    (AppUrlGlobals__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AppUrlGlobals__m_isTestingMode_0 i64 -> i64
fn AppUrlGlobals__m_isTestingMode_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AppUrlGlobals__m_getWebappPath_0 i64 -> i64
fn AppUrlGlobals__m_getWebappPath_0 (this)
    returning i64
    let this = (jI this)
    return (AppUrlGlobals__uget_path this)
# jsig AppUrlGlobals__m_setWebappPath_1__pS i64 i64 -> i64
fn AppUrlGlobals__m_setWebappPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    (AppUrlGlobals__uset_path this (deref l_path))
    if (jt (jnot (jb ((jt (jm_endsWith_1__hS (AppUrlGlobals__uget_path this) (jr_str "\\"))) or (jt (jm_endsWith_1__hS (AppUrlGlobals__uget_path this) (jr_str "/")))))))
        (AppUrlGlobals__uset_path this (jr_concat (AppUrlGlobals__uget_path this) (jr_str "\\")))
        _;
    return 0:i64
# jsig AppUrlGlobals__m_getTestHtmlPath_0 i64 -> i64
fn AppUrlGlobals__m_getTestHtmlPath_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig AppUrlGlobals__m_getMainPath_0 i64 -> i64
fn AppUrlGlobals__m_getMainPath_0 (this)
    returning i64
    let this = (jI this)
    return (AppUrlGlobals__uget_path this)

