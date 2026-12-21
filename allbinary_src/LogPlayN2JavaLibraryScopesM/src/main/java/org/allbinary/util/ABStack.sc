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
# jclass ABStack extends Stack
global ABStack__sinit = 0:i64
# jsig ABStack__clinit -> i64
fn ABStack__clinit ()
    returning i64
    if ((deref ABStack__sinit) != 0:i64)
        return 0:i64
    ABStack__sinit = 1:i64
    (Stack__clinit)
    return 0:i64
# jsig ABStack__initFields i64 -> i64
fn ABStack__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABStack__init_0 i64 -> i64
fn ABStack__init_0 (this)
    returning i64
    let this = (jI this)
    (Stack__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABStack__initFields this)
# jsig ABStack__new_0 -> i64
fn ABStack__new_0 ()
    returning i64
    (ABStack__clinit)
    local this : i64 = (jnew (deref jcid_ABStack) (deref jsize_ABStack))
    (ABStack__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABStack__m_push_1__pO__xE i64 i64 -> i64
fn ABStack__m_push_1__pO__xE (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    return (Stack__m_push_1__hO__xE this (deref l_item))
# jsig ABStack__m_pop_0 i64 -> i64
fn ABStack__m_pop_0 (this)
    returning i64
    let this = (jI this)
    return (Stack__m_pop_0 this)
# jsig ABStack__m_peek_0 i64 -> i64
fn ABStack__m_peek_0 (this)
    returning i64
    let this = (jI this)
    return (Stack__m_peek_0 this)
# jsig ABStack__m_empty_0 i64 -> i64
fn ABStack__m_empty_0 (this)
    returning i64
    let this = (jI this)
    return (Stack__m_empty_0 this)
# jsig ABStack__m_search_1__pO__xAny i64 i64 -> i64
fn ABStack__m_search_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Stack__m_search_1__hO__xAny this (deref l_obj))
# jsig ABStack__m_removeElement_1__pO__xAny i64 i64 -> i64
fn ABStack__m_removeElement_1__pO__xAny (this p_obj)
    returning i64
    let this = (jI this)
    let p_obj = (jI p_obj)
    local l_obj : i64 = p_obj
    return (Stack__m_removeElement_1__hO__xAny this (deref l_obj))

