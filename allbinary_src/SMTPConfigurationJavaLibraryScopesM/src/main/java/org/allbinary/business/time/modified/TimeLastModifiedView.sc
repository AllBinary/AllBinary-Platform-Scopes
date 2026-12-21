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
# jpackage org.allbinary.business.time.modified
# jclass TimeLastModifiedView extends Object implements DomNodeInterface
# jfield TimeLastModifiedView timeLastModified
global TimeLastModifiedView__sinit = 0:i64
# jsig TimeLastModifiedView__clinit -> i64
fn TimeLastModifiedView__clinit ()
    returning i64
    if ((deref TimeLastModifiedView__sinit) != 0:i64)
        return 0:i64
    TimeLastModifiedView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TimeLastModifiedView__initFields i64 -> i64
fn TimeLastModifiedView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeLastModifiedView__init_1 i64 i64 -> i64
fn TimeLastModifiedView__init_1 (this p_timeLastModified)
    returning i64
    let this = (jI this)
    let p_timeLastModified = (jI p_timeLastModified)
    local l_timeLastModified : i64 = p_timeLastModified
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeLastModifiedView__initFields this)
    (jm_setTimeLastModified_1__hO__xTimeLastModified this (deref l_timeLastModified))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeLastModifiedView__new_1 i64 -> i64
fn TimeLastModifiedView__new_1 (p_timeLastModified)
    returning i64
    let p_timeLastModified = (jI p_timeLastModified)
    (TimeLastModifiedView__clinit)
    local this : i64 = (jnew (deref jcid_TimeLastModifiedView) (deref jsize_TimeLastModifiedView))
    (TimeLastModifiedView__init_1 (deref this) p_timeLastModified)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeLastModifiedView__init_b_1 i64 i64 -> i64
fn TimeLastModifiedView__init_b_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeLastModifiedView__initFields this)
    (jm_setTimeLastModified_1__hO__xTimeLastModified this (TimeLastModified__new_1 (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeLastModifiedView__new_b_1 i64 -> i64
fn TimeLastModifiedView__new_b_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TimeLastModifiedView__clinit)
    local this : i64 = (jnew (deref jcid_TimeLastModifiedView) (deref jsize_TimeLastModifiedView))
    (TimeLastModifiedView__init_b_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeLastModifiedView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TimeLastModifiedView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (jgetf_TIMECREATED (EntryData__s_getInstance_0)) (jm_toString_0 (jm_getTimeLastModified_0 this)))
# jsig TimeLastModifiedView__m_getTimeLastModified_0 i64 -> i64
fn TimeLastModifiedView__m_getTimeLastModified_0 (this)
    returning i64
    let this = (jI this)
    return (TimeLastModifiedView__uget_timeLastModified this)
# jsig TimeLastModifiedView__m_setTimeLastModified_1__pO__xTimeLastModified i64 i64 -> i64
fn TimeLastModifiedView__m_setTimeLastModified_1__pO__xTimeLastModified (this p_timeLastModified)
    returning i64
    let this = (jI this)
    let p_timeLastModified = (jI p_timeLastModified)
    local l_timeLastModified : i64 = p_timeLastModified
    (TimeLastModifiedView__uset_timeLastModified this (deref l_timeLastModified))
    return 0:i64

