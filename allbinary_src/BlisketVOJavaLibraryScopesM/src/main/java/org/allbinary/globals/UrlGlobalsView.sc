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
# jclass UrlGlobalsView extends Object implements DomNodeInterface
global UrlGlobalsView__sinit = 0:i64
# jsig UrlGlobalsView__clinit -> i64
fn UrlGlobalsView__clinit ()
    returning i64
    if ((deref UrlGlobalsView__sinit) != 0:i64)
        return 0:i64
    UrlGlobalsView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UrlGlobalsView__initFields i64 -> i64
fn UrlGlobalsView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UrlGlobalsView__init_0 i64 -> i64
fn UrlGlobalsView__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UrlGlobalsView__initFields this)
    return 0:i64
# jsig UrlGlobalsView__new_0 -> i64
fn UrlGlobalsView__new_0 ()
    returning i64
    (UrlGlobalsView__clinit)
    local this : i64 = (jnew (deref jcid_UrlGlobalsView) (deref jsize_UrlGlobalsView))
    (UrlGlobalsView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UrlGlobalsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UrlGlobalsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (UrlGlobalsData__sget_WEBAPPPATH) (URLGLOBALS__s_getWebappPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (UrlGlobalsData__sget_NAME) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

