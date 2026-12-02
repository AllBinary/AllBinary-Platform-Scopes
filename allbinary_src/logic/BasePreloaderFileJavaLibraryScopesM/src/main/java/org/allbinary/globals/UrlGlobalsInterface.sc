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
# jclass UrlGlobalsInterface extends Object
global UrlGlobalsInterface__sinit = 0:i64
# jsig UrlGlobalsInterface__clinit -> i64
fn UrlGlobalsInterface__clinit ()
    returning i64
    if ((deref UrlGlobalsInterface__sinit) != 0:i64)
        return 0:i64
    UrlGlobalsInterface__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UrlGlobalsInterface__initFields i64 -> i64
fn UrlGlobalsInterface__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UrlGlobalsInterface__init_0 i64 -> i64
fn UrlGlobalsInterface__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UrlGlobalsInterface__initFields this)
# jsig UrlGlobalsInterface__new_0 -> i64
fn UrlGlobalsInterface__new_0 ()
    returning i64
    (UrlGlobalsInterface__clinit)
    local this : i64 = (jnew (deref jcid_UrlGlobalsInterface) (deref jsize_UrlGlobalsInterface))
    (UrlGlobalsInterface__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UrlGlobalsInterface__m_getMainPath_0 i64 -> i64
fn UrlGlobalsInterface__m_getMainPath_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig UrlGlobalsInterface__m_getTestHtmlPath_0 i64 -> i64
fn UrlGlobalsInterface__m_getTestHtmlPath_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig UrlGlobalsInterface__m_getWebappPath_0 i64 -> i64
fn UrlGlobalsInterface__m_getWebappPath_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig UrlGlobalsInterface__m_isTestingMode_0 i64 -> i64
fn UrlGlobalsInterface__m_isTestingMode_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

