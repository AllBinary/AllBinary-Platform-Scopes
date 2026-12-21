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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile
# jclass GenericProfileDataWorkerType extends Object implements GenericProfileDataWorkerTypeInterface
# jfield GenericProfileDataWorkerType name
global GenericProfileDataWorkerType__sinit = 0:i64
global GenericProfileDataWorkerType__sv_hashMap = 0:i64
# jsig GenericProfileDataWorkerType__sget_hashMap -> i64
fn GenericProfileDataWorkerType__sget_hashMap ()
    returning i64
    (GenericProfileDataWorkerType__clinit)
    return (deref GenericProfileDataWorkerType__sv_hashMap)
# jsig GenericProfileDataWorkerType__sset_hashMap i64 -> i64
fn GenericProfileDataWorkerType__sset_hashMap (v)
    returning i64
    let v = (jI v)
    (GenericProfileDataWorkerType__clinit)
    GenericProfileDataWorkerType__sv_hashMap = v
    return v
global GenericProfileDataWorkerType__sv_SAVED_CAPTURE = 0:i64
# jsig GenericProfileDataWorkerType__sget_SAVED_CAPTURE -> i64
fn GenericProfileDataWorkerType__sget_SAVED_CAPTURE ()
    returning i64
    (GenericProfileDataWorkerType__clinit)
    return (deref GenericProfileDataWorkerType__sv_SAVED_CAPTURE)
# jsig GenericProfileDataWorkerType__sset_SAVED_CAPTURE i64 -> i64
fn GenericProfileDataWorkerType__sset_SAVED_CAPTURE (v)
    returning i64
    let v = (jI v)
    (GenericProfileDataWorkerType__clinit)
    GenericProfileDataWorkerType__sv_SAVED_CAPTURE = v
    return v
global GenericProfileDataWorkerType__sv_SCREEN_CAPTURE = 0:i64
# jsig GenericProfileDataWorkerType__sget_SCREEN_CAPTURE -> i64
fn GenericProfileDataWorkerType__sget_SCREEN_CAPTURE ()
    returning i64
    (GenericProfileDataWorkerType__clinit)
    return (deref GenericProfileDataWorkerType__sv_SCREEN_CAPTURE)
# jsig GenericProfileDataWorkerType__sset_SCREEN_CAPTURE i64 -> i64
fn GenericProfileDataWorkerType__sset_SCREEN_CAPTURE (v)
    returning i64
    let v = (jI v)
    (GenericProfileDataWorkerType__clinit)
    GenericProfileDataWorkerType__sv_SCREEN_CAPTURE = v
    return v
global GenericProfileDataWorkerType__sv_COMPARISON = 0:i64
# jsig GenericProfileDataWorkerType__sget_COMPARISON -> i64
fn GenericProfileDataWorkerType__sget_COMPARISON ()
    returning i64
    (GenericProfileDataWorkerType__clinit)
    return (deref GenericProfileDataWorkerType__sv_COMPARISON)
# jsig GenericProfileDataWorkerType__sset_COMPARISON i64 -> i64
fn GenericProfileDataWorkerType__sset_COMPARISON (v)
    returning i64
    let v = (jI v)
    (GenericProfileDataWorkerType__clinit)
    GenericProfileDataWorkerType__sv_COMPARISON = v
    return v
global GenericProfileDataWorkerType__sv_MOTION = 0:i64
# jsig GenericProfileDataWorkerType__sget_MOTION -> i64
fn GenericProfileDataWorkerType__sget_MOTION ()
    returning i64
    (GenericProfileDataWorkerType__clinit)
    return (deref GenericProfileDataWorkerType__sv_MOTION)
# jsig GenericProfileDataWorkerType__sset_MOTION i64 -> i64
fn GenericProfileDataWorkerType__sset_MOTION (v)
    returning i64
    let v = (jI v)
    (GenericProfileDataWorkerType__clinit)
    GenericProfileDataWorkerType__sv_MOTION = v
    return v
# jsig GenericProfileDataWorkerType__clinit -> i64
fn GenericProfileDataWorkerType__clinit ()
    returning i64
    if ((deref GenericProfileDataWorkerType__sinit) != 0:i64)
        return 0:i64
    GenericProfileDataWorkerType__sinit = 1:i64
    (Object__clinit)
    GenericProfileDataWorkerType__sv_hashMap = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    GenericProfileDataWorkerType__sv_SAVED_CAPTURE = (SavedCaptureGenericProfileDataWorkerType__sget_SAVED_CAPTURE)
    GenericProfileDataWorkerType__sv_SCREEN_CAPTURE = (GenericProfileDataWorkerType__new_1 (jr_concat (jr_str "Screen ") (jm_getName_0 (InputImageType__sget_CAPTURE))))
    GenericProfileDataWorkerType__sv_COMPARISON = (GenericProfileDataWorkerType__new_1 (jm_getName_0 (InputImageType__sget_COMPARISON)))
    GenericProfileDataWorkerType__sv_MOTION = (GenericProfileDataWorkerType__new_1 (jm_getName_0 (InputImageType__sget_MOTION)))
    return 0:i64
# jsig GenericProfileDataWorkerType__initFields i64 -> i64
fn GenericProfileDataWorkerType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileDataWorkerType__init_1 i64 i64 -> i64
fn GenericProfileDataWorkerType__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileDataWorkerType__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (GenericProfileDataWorkerType__sget_hashMap) (jm_getName_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericProfileDataWorkerType__new_1 i64 -> i64
fn GenericProfileDataWorkerType__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (GenericProfileDataWorkerType__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileDataWorkerType) (deref jsize_GenericProfileDataWorkerType))
    (GenericProfileDataWorkerType__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileDataWorkerType__m_getName_0 i64 -> i64
fn GenericProfileDataWorkerType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GenericProfileDataWorkerType__uget_name this)
# jsig GenericProfileDataWorkerType__m_setName_1__pS i64 i64 -> i64
fn GenericProfileDataWorkerType__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GenericProfileDataWorkerType__uset_name this (deref l_name))
    return 0:i64
# jsig GenericProfileDataWorkerType__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericProfileDataWorkerType__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createTextNode_3__hOSS__xDocument_String_String (deref l_document) (GenericProfileDataWorkerData__sget_NAME) (GenericProfileDataWorkerType__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig GenericProfileDataWorkerType__m_toString_0 i64 -> i64
fn GenericProfileDataWorkerType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_str "GenericProfileDataWorkerType: ") (jm_getName_0 this))
# jsig GenericProfileDataWorkerType__s_getInstance_1__pO i64 -> i64
fn GenericProfileDataWorkerType__s_getInstance_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (GenericProfileDataWorkerType__clinit)
    local l_node : i64 = p_node
    local l_name : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_get_1__hS (GenericProfileDataWorkerType__sget_hashMap) (deref l_name))

