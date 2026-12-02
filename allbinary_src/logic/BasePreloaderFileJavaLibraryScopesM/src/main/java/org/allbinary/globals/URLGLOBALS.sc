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
# jclass URLGLOBALS extends Object
global URLGLOBALS__sinit = 0:i64
global URLGLOBALS__sv_urlGlobalsInterface = 0:i64
# jsig URLGLOBALS__sget_urlGlobalsInterface -> i64
fn URLGLOBALS__sget_urlGlobalsInterface ()
    returning i64
    (URLGLOBALS__clinit)
    return (deref URLGLOBALS__sv_urlGlobalsInterface)
# jsig URLGLOBALS__sset_urlGlobalsInterface i64 -> i64
fn URLGLOBALS__sset_urlGlobalsInterface (v)
    returning i64
    let v = (jI v)
    (URLGLOBALS__clinit)
    URLGLOBALS__sv_urlGlobalsInterface = v
    return v
# jsig URLGLOBALS__clinit -> i64
fn URLGLOBALS__clinit ()
    returning i64
    if ((deref URLGLOBALS__sinit) != 0:i64)
        return 0:i64
    URLGLOBALS__sinit = 1:i64
    (Object__clinit)
    URLGLOBALS__sv_urlGlobalsInterface = (AppUrlGlobals__sget_NULL_APP_URL_GLOBALS)
    return 0:i64
# jsig URLGLOBALS__initFields i64 -> i64
fn URLGLOBALS__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig URLGLOBALS__init_0 i64 -> i64
fn URLGLOBALS__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (URLGLOBALS__initFields this)
# jsig URLGLOBALS__new_0 -> i64
fn URLGLOBALS__new_0 ()
    returning i64
    (URLGLOBALS__clinit)
    local this : i64 = (jnew (deref jcid_URLGLOBALS) (deref jsize_URLGLOBALS))
    (URLGLOBALS__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig URLGLOBALS__s_init_1__pO i64 -> i64
fn URLGLOBALS__s_init_1__pO (p_urlGlobalsInterface)
    returning i64
    let p_urlGlobalsInterface = (jI p_urlGlobalsInterface)
    (URLGLOBALS__clinit)
    local l_urlGlobalsInterface : i64 = p_urlGlobalsInterface
    (URLGLOBALS__sset_urlGlobalsInterface (deref l_urlGlobalsInterface))
    return 0:i64
# jsig URLGLOBALS__s_isTestingMode_0 -> i64
fn URLGLOBALS__s_isTestingMode_0 ()
    returning i64
    (URLGLOBALS__clinit)
    return (jm_isTestingMode_0 (URLGLOBALS__sget_urlGlobalsInterface))
# jsig URLGLOBALS__s_getWebappPath_0 -> i64
fn URLGLOBALS__s_getWebappPath_0 ()
    returning i64
    (URLGLOBALS__clinit)
    return (jm_getWebappPath_0 (URLGLOBALS__sget_urlGlobalsInterface))
# jsig URLGLOBALS__s_getTestHtmlPath_0 -> i64
fn URLGLOBALS__s_getTestHtmlPath_0 ()
    returning i64
    (URLGLOBALS__clinit)
    return (jm_getTestHtmlPath_0 (URLGLOBALS__sget_urlGlobalsInterface))
# jsig URLGLOBALS__s_getMainPath_0 -> i64
fn URLGLOBALS__s_getMainPath_0 ()
    returning i64
    (URLGLOBALS__clinit)
    return (jm_getMainPath_0 (URLGLOBALS__sget_urlGlobalsInterface))

