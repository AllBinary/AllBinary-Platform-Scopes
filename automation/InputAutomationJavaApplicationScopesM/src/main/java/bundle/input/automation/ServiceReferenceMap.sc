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
# jpackage bundle.input.automation
# jclass ServiceReferenceMap extends Object implements Map
# jfield ServiceReferenceMap serviceReference
global ServiceReferenceMap__sinit = 0:i64
# jsig ServiceReferenceMap__clinit -> i64
fn ServiceReferenceMap__clinit ()
    returning i64
    if ((deref ServiceReferenceMap__sinit) != 0:i64)
        return 0:i64
    ServiceReferenceMap__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ServiceReferenceMap__initFields i64 -> i64
fn ServiceReferenceMap__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ServiceReferenceMap__init_1 i64 i64 -> i64
fn ServiceReferenceMap__init_1 (this p_serviceReference)
    returning i64
    let this = (jI this)
    let p_serviceReference = (jI p_serviceReference)
    local l_serviceReference : i64 = p_serviceReference
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ServiceReferenceMap__initFields this)
    (ServiceReferenceMap__uset_serviceReference this (deref l_serviceReference))
    return 0:i64
# jsig ServiceReferenceMap__new_1 i64 -> i64
fn ServiceReferenceMap__new_1 (p_serviceReference)
    returning i64
    let p_serviceReference = (jI p_serviceReference)
    (ServiceReferenceMap__clinit)
    local this : i64 = (jnew (deref jcid_ServiceReferenceMap) (deref jsize_ServiceReferenceMap))
    (ServiceReferenceMap__init_1 (deref this) p_serviceReference)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ServiceReferenceMap__m_size_0 i64 -> i64
fn ServiceReferenceMap__m_size_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig ServiceReferenceMap__m_isEmpty_0 i64 -> i64
fn ServiceReferenceMap__m_isEmpty_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ServiceReferenceMap__m_containsKey_1__pO__xAny i64 i64 -> i64
fn ServiceReferenceMap__m_containsKey_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return 0:i64
# jsig ServiceReferenceMap__m_containsValue_1__pO__xAny i64 i64 -> i64
fn ServiceReferenceMap__m_containsValue_1__pO__xAny (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig ServiceReferenceMap__m_get_1__pO__xAny i64 i64 -> i64
fn ServiceReferenceMap__m_get_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (jm_getProperty_1__hO__xString (ServiceReferenceMap__uget_serviceReference this) (deref l_key))
# jsig ServiceReferenceMap__m_put_2__pOO__xAny_Any i64 i64 i64 -> i64
fn ServiceReferenceMap__m_put_2__pOO__xAny_Any (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    return 0:i64
# jsig ServiceReferenceMap__m_remove_1__pO__xAny i64 i64 -> i64
fn ServiceReferenceMap__m_remove_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return 0:i64
# jsig ServiceReferenceMap__m_putAll_1__pO__xMap i64 i64 -> i64
fn ServiceReferenceMap__m_putAll_1__pO__xMap (this p_m)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    local l_m : i64 = p_m
    return 0:i64
# jsig ServiceReferenceMap__m_clear_0 i64 -> i64
fn ServiceReferenceMap__m_clear_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ServiceReferenceMap__m_keySet_0 i64 -> i64
fn ServiceReferenceMap__m_keySet_0 (this)
    returning i64
    let this = (jI this)
    local l_keyStringArray : i64 = (jm_getPropertyKeys_0 (ServiceReferenceMap__uget_serviceReference this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ServiceReferenceMap__m_values_0 i64 -> i64
fn ServiceReferenceMap__m_values_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ServiceReferenceMap__m_entrySet_0 i64 -> i64
fn ServiceReferenceMap__m_entrySet_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ServiceReferenceMap__s_toString_1__pO i64 -> i64
fn ServiceReferenceMap__s_toString_1__pO (p_map)
    returning i64
    let p_map = (jI p_map)
    (ServiceReferenceMap__clinit)
    local l_map : i64 = p_map
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

