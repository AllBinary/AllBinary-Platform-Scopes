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
# jclass ABHashMap extends HashMap
global ABHashMap__sinit = 0:i64
# jsig ABHashMap__clinit -> i64
fn ABHashMap__clinit ()
    returning i64
    if ((deref ABHashMap__sinit) != 0:i64)
        return 0:i64
    ABHashMap__sinit = 1:i64
    (HashMap__clinit)
    return 0:i64
# jsig ABHashMap__initFields i64 -> i64
fn ABHashMap__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABHashMap__init_0 i64 -> i64
fn ABHashMap__init_0 (this)
    returning i64
    let this = (jI this)
    (HashMap__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABHashMap__initFields this)
# jsig ABHashMap__new_0 -> i64
fn ABHashMap__new_0 ()
    returning i64
    (ABHashMap__clinit)
    local this : i64 = (jnew (deref jcid_ABHashMap) (deref jsize_ABHashMap))
    (ABHashMap__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABHashMap__m_size_0 i64 -> i64
fn ABHashMap__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (HashMap__m_size_0 this)
# jsig ABHashMap__m_isEmpty_0 i64 -> i64
fn ABHashMap__m_isEmpty_0 (this)
    returning i64
    let this = (jI this)
    return (HashMap__m_isEmpty_0 this)
# jsig ABHashMap__m_get_1__pO__xAny i64 i64 -> i64
fn ABHashMap__m_get_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (HashMap__m_get_1__hO__xAny this (deref l_key))
# jsig ABHashMap__m_containsKey_1__pO__xAny i64 i64 -> i64
fn ABHashMap__m_containsKey_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (HashMap__m_containsKey_1__hO__xAny this (deref l_key))
# jsig ABHashMap__m_put_2__pOO__xK_V i64 i64 i64 -> i64
fn ABHashMap__m_put_2__pOO__xK_V (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    return (HashMap__m_put_2__hOO__xK_V this (deref l_key) (deref l_value))
# jsig ABHashMap__m_putAll_1__pO__xMap i64 i64 -> i64
fn ABHashMap__m_putAll_1__pO__xMap (this p_map)
    returning i64
    let this = (jI this)
    let p_map = (jI p_map)
    local l_map : i64 = p_map
    (HashMap__m_putAll_1__hO__xMap this (deref l_map))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABHashMap__m_remove_1__pO__xAny i64 i64 -> i64
fn ABHashMap__m_remove_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (HashMap__m_remove_1__hO__xAny this (deref l_key))
# jsig ABHashMap__m_clear_0 i64 -> i64
fn ABHashMap__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (HashMap__m_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABHashMap__m_containsValue_1__pO__xAny i64 i64 -> i64
fn ABHashMap__m_containsValue_1__pO__xAny (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (HashMap__m_containsValue_1__hO__xAny this (deref l_value))
# jsig ABHashMap__m_keySet_0 i64 -> i64
fn ABHashMap__m_keySet_0 (this)
    returning i64
    let this = (jI this)
    return (HashMap__m_keySet_0 this)
# jsig ABHashMap__m_entrySet_0 i64 -> i64
fn ABHashMap__m_entrySet_0 (this)
    returning i64
    let this = (jI this)
    return (HashMap__m_entrySet_0 this)
# jsig ABHashMap__m_getOrDefault_2__pOO__xAny_V i64 i64 i64 -> i64
fn ABHashMap__m_getOrDefault_2__pOO__xAny_V (this p_key p_defaultValue)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_defaultValue = (jI p_defaultValue)
    local l_key : i64 = p_key
    local l_defaultValue : i64 = p_defaultValue
    return (HashMap__m_getOrDefault_2__hOO__xAny_V this (deref l_key) (deref l_defaultValue))
# jsig ABHashMap__m_putIfAbsent_2__pOO__xK_V i64 i64 i64 -> i64
fn ABHashMap__m_putIfAbsent_2__pOO__xK_V (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    return (HashMap__m_putIfAbsent_2__hOO__xK_V this (deref l_key) (deref l_value))
# jsig ABHashMap__m_clone_0 i64 -> i64
fn ABHashMap__m_clone_0 (this)
    returning i64
    let this = (jI this)
    return (HashMap__m_clone_0 this)

