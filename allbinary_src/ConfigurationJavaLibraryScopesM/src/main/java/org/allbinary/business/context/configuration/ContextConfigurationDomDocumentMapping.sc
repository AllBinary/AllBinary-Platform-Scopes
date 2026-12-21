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
# jpackage org.allbinary.business.context.configuration
# jclass ContextConfigurationDomDocumentMapping extends Object implements DomDocumentMappingInterface
# jfield ContextConfigurationDomDocumentMapping contextConfigurationInterface
global ContextConfigurationDomDocumentMapping__sinit = 0:i64
# jsig ContextConfigurationDomDocumentMapping__clinit -> i64
fn ContextConfigurationDomDocumentMapping__clinit ()
    returning i64
    if ((deref ContextConfigurationDomDocumentMapping__sinit) != 0:i64)
        return 0:i64
    ContextConfigurationDomDocumentMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ContextConfigurationDomDocumentMapping__initFields i64 -> i64
fn ContextConfigurationDomDocumentMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ContextConfigurationDomDocumentMapping__init_1 i64 i64 -> i64
fn ContextConfigurationDomDocumentMapping__init_1 (this p_contextConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    local l_contextConfigurationInterface : i64 = p_contextConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationDomDocumentMapping__initFields this)
    (ContextConfigurationDomDocumentMapping__uset_contextConfigurationInterface this (deref l_contextConfigurationInterface))
    return 0:i64
# jsig ContextConfigurationDomDocumentMapping__new_1 i64 -> i64
fn ContextConfigurationDomDocumentMapping__new_1 (p_contextConfigurationInterface)
    returning i64
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    (ContextConfigurationDomDocumentMapping__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfigurationDomDocumentMapping) (deref jsize_ContextConfigurationDomDocumentMapping))
    (ContextConfigurationDomDocumentMapping__init_1 (deref this) p_contextConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfigurationDomDocumentMapping__m_toXmlDoc_0 i64 -> i64
fn ContextConfigurationDomDocumentMapping__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (DomDocumentHelper__s_create_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_toXmlNode_1__hO__xDocument (ContextConfigurationView__new_1 (ContextConfigurationDomDocumentMapping__uget_contextConfigurationInterface this)) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_document) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig ContextConfigurationDomDocumentMapping__m_toDomDocumentString_0 i64 -> i64
fn ContextConfigurationDomDocumentMapping__m_toDomDocumentString_0 (this)
    returning i64
    let this = (jI this)
    return (XmlDocumentHelper__s_toString_1__hO (jm_toXmlDoc_0 this))

