#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.util
# jclass ABHashtable extends Hashtable
global ABHashtable__sinit = 0:i64
# jsig ABHashtable__clinit -> i64
fn ABHashtable__clinit ()
    returning i64
    if ((deref ABHashtable__sinit) != 0:i64)
        return 0:i64
    ABHashtable__sinit = 1:i64
    (Hashtable__clinit)
    return 0:i64
# jsig ABHashtable__initFields i64 -> i64
fn ABHashtable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABHashtable__init_0 i64 -> i64
fn ABHashtable__init_0 (this)
    returning i64
    let this = (jI this)
    (Hashtable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABHashtable__initFields this)
    return 0:i64
# jsig ABHashtable__new_0 -> i64
fn ABHashtable__new_0 ()
    returning i64
    (ABHashtable__clinit)
    local this : i64 = (jnew (deref jcid_ABHashtable) (deref jsize_ABHashtable))
    (ABHashtable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABHashtable__m_size_0 i64 -> i64
fn ABHashtable__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (Hashtable__m_size_0 this)
# jsig ABHashtable__m_isEmpty_0 i64 -> i64
fn ABHashtable__m_isEmpty_0 (this)
    returning i64
    let this = (jI this)
    return (Hashtable__m_isEmpty_0 this)
# jsig ABHashtable__m_elements_0 i64 -> i64
fn ABHashtable__m_elements_0 (this)
    returning i64
    let this = (jI this)
    return (Hashtable__m_elements_0 this)
# jsig ABHashtable__m_contains_1__pO__xAny i64 i64 -> i64
fn ABHashtable__m_contains_1__pO__xAny (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (Hashtable__m_contains_1__hO__xAny this (deref l_value))
# jsig ABHashtable__m_containsValue_1__pO__xAny i64 i64 -> i64
fn ABHashtable__m_containsValue_1__pO__xAny (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (Hashtable__m_containsValue_1__hO__xAny this (deref l_value))
# jsig ABHashtable__m_containsKey_1__pO__xAny i64 i64 -> i64
fn ABHashtable__m_containsKey_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (Hashtable__m_containsKey_1__hO__xAny this (deref l_key))
# jsig ABHashtable__m_get_1__pO__xAny i64 i64 -> i64
fn ABHashtable__m_get_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (Hashtable__m_get_1__hO__xAny this (deref l_key))
# jsig ABHashtable__m_clear_0 i64 -> i64
fn ABHashtable__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (Hashtable__m_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABHashtable__m_clone_0 i64 -> i64
fn ABHashtable__m_clone_0 (this)
    returning i64
    let this = (jI this)
    return (Hashtable__m_clone_0 this)
# jsig ABHashtable__m_toString_0 i64 -> i64
fn ABHashtable__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (Hashtable__m_toString_0 this)
# jsig ABHashtable__m_equals_1__pO__xAny i64 i64 -> i64
fn ABHashtable__m_equals_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Hashtable__m_equals_1__hO__xAny this (deref l_obj))
# jsig ABHashtable__m_hashCode_0 i64 -> i64
fn ABHashtable__m_hashCode_0 (this)
    returning i64
    let this = (jI this)
    return (Hashtable__m_hashCode_0 this)

