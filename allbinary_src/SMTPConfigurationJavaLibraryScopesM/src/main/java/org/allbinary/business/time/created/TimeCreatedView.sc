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
# jpackage org.allbinary.business.time.created
# jclass TimeCreatedView extends Object implements DomNodeInterface
# jfield TimeCreatedView timeCreated
global TimeCreatedView__sinit = 0:i64
# jsig TimeCreatedView__clinit -> i64
fn TimeCreatedView__clinit ()
    returning i64
    if ((deref TimeCreatedView__sinit) != 0:i64)
        return 0:i64
    TimeCreatedView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TimeCreatedView__initFields i64 -> i64
fn TimeCreatedView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeCreatedView__init_1 i64 i64 -> i64
fn TimeCreatedView__init_1 (this p_timeCreated)
    returning i64
    let this = (jI this)
    let p_timeCreated = (jI p_timeCreated)
    local l_timeCreated : i64 = p_timeCreated
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeCreatedView__initFields this)
    (jm_setTimeCreated_1__hO__xTimeCreated this (deref l_timeCreated))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeCreatedView__new_1 i64 -> i64
fn TimeCreatedView__new_1 (p_timeCreated)
    returning i64
    let p_timeCreated = (jI p_timeCreated)
    (TimeCreatedView__clinit)
    local this : i64 = (jnew (deref jcid_TimeCreatedView) (deref jsize_TimeCreatedView))
    (TimeCreatedView__init_1 (deref this) p_timeCreated)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeCreatedView__init_b_1 i64 i64 -> i64
fn TimeCreatedView__init_b_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeCreatedView__initFields this)
    (jm_setTimeCreated_1__hO__xTimeCreated this (TimeCreated__new_1 (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeCreatedView__new_b_1 i64 -> i64
fn TimeCreatedView__new_b_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TimeCreatedView__clinit)
    local this : i64 = (jnew (deref jcid_TimeCreatedView) (deref jsize_TimeCreatedView))
    (TimeCreatedView__init_b_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeCreatedView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TimeCreatedView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (jgetf_TIMECREATED (EntryData__s_getInstance_0)) (jm_toString_0 (jm_getTimeCreated_0 this)))
# jsig TimeCreatedView__m_getTimeCreated_0 i64 -> i64
fn TimeCreatedView__m_getTimeCreated_0 (this)
    returning i64
    let this = (jI this)
    return (TimeCreatedView__uget_timeCreated this)
# jsig TimeCreatedView__m_setTimeCreated_1__pO__xTimeCreated i64 i64 -> i64
fn TimeCreatedView__m_setTimeCreated_1__pO__xTimeCreated (this p_timeCreated)
    returning i64
    let this = (jI this)
    let p_timeCreated = (jI p_timeCreated)
    local l_timeCreated : i64 = p_timeCreated
    (TimeCreatedView__uset_timeCreated this (deref l_timeCreated))
    return 0:i64

