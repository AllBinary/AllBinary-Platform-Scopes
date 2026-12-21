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
# jpackage org.allbinary.business.user
# jclass UserDomNode extends Object implements DomNodeInterface
# jfield UserDomNode dataMappingInterface
global UserDomNode__sinit = 0:i64
# jsig UserDomNode__clinit -> i64
fn UserDomNode__clinit ()
    returning i64
    if ((deref UserDomNode__sinit) != 0:i64)
        return 0:i64
    UserDomNode__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserDomNode__initFields i64 -> i64
fn UserDomNode__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserDomNode__init_1 i64 i64 -> i64
fn UserDomNode__init_1 (this p_dataMappingInterface)
    returning i64
    let this = (jI this)
    let p_dataMappingInterface = (jI p_dataMappingInterface)
    local l_dataMappingInterface : i64 = p_dataMappingInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserDomNode__initFields this)
    (UserDomNode__uset_dataMappingInterface this (deref l_dataMappingInterface))
    return 0:i64
# jsig UserDomNode__new_1 i64 -> i64
fn UserDomNode__new_1 (p_dataMappingInterface)
    returning i64
    let p_dataMappingInterface = (jI p_dataMappingInterface)
    (UserDomNode__clinit)
    local this : i64 = (jnew (deref jcid_UserDomNode) (deref jsize_UserDomNode))
    (UserDomNode__init_1 (deref this) p_dataMappingInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserDomNode__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UserDomNode__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (UserDomNode__uget_dataMappingInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_EMPTY_STRING))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_ENCRYPTION (EntryData__s_getInstance_0)) (deref l_EMPTY_STRING))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (UserData__sget_PASSWORD) (deref l_EMPTY_STRING))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (UserData__sget_NAME) (deref l_hashMap))
# jsig UserDomNode__m_toXmlDoc_0 i64 -> i64
fn UserDomNode__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserDomNode__m_view_0 i64 -> i64
fn UserDomNode__m_view_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

