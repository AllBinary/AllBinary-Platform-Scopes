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
# jpackage org.allbinary.business.user.modules.configuration
# jclass UserConfigurationDomDocumentMapping extends Object implements DomDocumentMappingInterface
# jfield UserConfigurationDomDocumentMapping userConfigurationInterface
global UserConfigurationDomDocumentMapping__sinit = 0:i64
# jsig UserConfigurationDomDocumentMapping__clinit -> i64
fn UserConfigurationDomDocumentMapping__clinit ()
    returning i64
    if ((deref UserConfigurationDomDocumentMapping__sinit) != 0:i64)
        return 0:i64
    UserConfigurationDomDocumentMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserConfigurationDomDocumentMapping__initFields i64 -> i64
fn UserConfigurationDomDocumentMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserConfigurationDomDocumentMapping__init_1 i64 i64 -> i64
fn UserConfigurationDomDocumentMapping__init_1 (this p_userConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userConfigurationInterface = (jI p_userConfigurationInterface)
    local l_userConfigurationInterface : i64 = p_userConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfigurationDomDocumentMapping__initFields this)
    (UserConfigurationDomDocumentMapping__uset_userConfigurationInterface this (deref l_userConfigurationInterface))
    return 0:i64
# jsig UserConfigurationDomDocumentMapping__new_1 i64 -> i64
fn UserConfigurationDomDocumentMapping__new_1 (p_userConfigurationInterface)
    returning i64
    let p_userConfigurationInterface = (jI p_userConfigurationInterface)
    (UserConfigurationDomDocumentMapping__clinit)
    local this : i64 = (jnew (deref jcid_UserConfigurationDomDocumentMapping) (deref jsize_UserConfigurationDomDocumentMapping))
    (UserConfigurationDomDocumentMapping__init_1 (deref this) p_userConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserConfigurationDomDocumentMapping__m_toXmlDoc_0 i64 -> i64
fn UserConfigurationDomDocumentMapping__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (DomDocumentHelper__s_create_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_toXmlNode_1__hO__xDocument (UserConfigurationView__new_1 (UserConfigurationDomDocumentMapping__uget_userConfigurationInterface this)) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_document) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig UserConfigurationDomDocumentMapping__m_toDomDocumentString_0 i64 -> i64
fn UserConfigurationDomDocumentMapping__m_toDomDocumentString_0 (this)
    returning i64
    let this = (jI this)
    return (XmlDocumentHelper__s_toString_1__hO (jm_toXmlDoc_0 this))

