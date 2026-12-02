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
# jclass WebAppUrlGlobals extends UrlGlobalsInterface
# jfield WebAppUrlGlobals path isWebappPathSet
global WebAppUrlGlobals__sinit = 0:i64
# jsig WebAppUrlGlobals__clinit -> i64
fn WebAppUrlGlobals__clinit ()
    returning i64
    if ((deref WebAppUrlGlobals__sinit) != 0:i64)
        return 0:i64
    WebAppUrlGlobals__sinit = 1:i64
    (UrlGlobalsInterface__clinit)
    return 0:i64
# jsig WebAppUrlGlobals__initFields i64 -> i64
fn WebAppUrlGlobals__initFields (this)
    returning i64
    let this = (jI this)
    (WebAppUrlGlobals__uset_isWebappPathSet this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WebAppUrlGlobals__init_0 i64 -> i64
fn WebAppUrlGlobals__init_0 (this)
    returning i64
    let this = (jI this)
    (UrlGlobalsInterface__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WebAppUrlGlobals__initFields this)
# jsig WebAppUrlGlobals__new_0 -> i64
fn WebAppUrlGlobals__new_0 ()
    returning i64
    (WebAppUrlGlobals__clinit)
    local this : i64 = (jnew (deref jcid_WebAppUrlGlobals) (deref jsize_WebAppUrlGlobals))
    (WebAppUrlGlobals__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WebAppUrlGlobals__m_isTestingMode_0 i64 -> i64
fn WebAppUrlGlobals__m_isTestingMode_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isTesting_0 (InitInfo__s_getInstance_0))
# jsig WebAppUrlGlobals__m_getWebappPath_0 i64 -> i64
fn WebAppUrlGlobals__m_getWebappPath_0 (this)
    returning i64
    let this = (jI this)
    return (WebAppUrlGlobals__uget_path this)
# jsig WebAppUrlGlobals__m_setWebappPath_1__pS i64 i64 -> i64
fn WebAppUrlGlobals__m_setWebappPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    l_path = (deref l_path)
    (WebAppUrlGlobals__uset_isWebappPathSet this 1:i64)
    return 0:i64
# jsig WebAppUrlGlobals__m_getTestHtmlPath_0 i64 -> i64
fn WebAppUrlGlobals__m_getTestHtmlPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getTestHtmlPath_0 (InitInfo__s_getInstance_0))
# jsig WebAppUrlGlobals__m_getMainPath_0 i64 -> i64
fn WebAppUrlGlobals__m_getMainPath_0 (this)
    returning i64
    let this = (jI this)
    local l_mainPath : i64 = (jm_getMainPath_0 (InitInfo__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_mainPath))))
        return (deref l_mainPath)
    else
        if (jt (WebAppUrlGlobals__uget_isWebappPathSet this))
            return (jm_getWebappPath_0 this)
        else
            (jthrow (Exception__new_1 (jr_str "Webapp Path is not set")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

