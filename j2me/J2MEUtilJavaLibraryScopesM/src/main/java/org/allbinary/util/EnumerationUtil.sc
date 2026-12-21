#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass EnumerationUtil extends Object
global EnumerationUtil__sinit = 0:i64
global EnumerationUtil__sv_instance = 0:i64
# jsig EnumerationUtil__sget_instance -> i64
fn EnumerationUtil__sget_instance ()
    returning i64
    (EnumerationUtil__clinit)
    return (deref EnumerationUtil__sv_instance)
# jsig EnumerationUtil__sset_instance i64 -> i64
fn EnumerationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (EnumerationUtil__clinit)
    EnumerationUtil__sv_instance = v
    return v
# jsig EnumerationUtil__clinit -> i64
fn EnumerationUtil__clinit ()
    returning i64
    if ((deref EnumerationUtil__sinit) != 0:i64)
        return 0:i64
    EnumerationUtil__sinit = 1:i64
    (Object__clinit)
    EnumerationUtil__sv_instance = (EnumerationUtil__new_0)
    return 0:i64
# jsig EnumerationUtil__initFields i64 -> i64
fn EnumerationUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EnumerationUtil__init_0 i64 -> i64
fn EnumerationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (EnumerationUtil__initFields this)
# jsig EnumerationUtil__new_0 -> i64
fn EnumerationUtil__new_0 ()
    returning i64
    (EnumerationUtil__clinit)
    local this : i64 = (jnew (deref jcid_EnumerationUtil) (deref jsize_EnumerationUtil))
    (EnumerationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EnumerationUtil__s_getInstance_0 -> i64
fn EnumerationUtil__s_getInstance_0 ()
    returning i64
    (EnumerationUtil__clinit)
    return (EnumerationUtil__sget_instance)
# jsig EnumerationUtil__m_hasMoreElements_1__pO__xEnumeration i64 i64 -> i64
fn EnumerationUtil__m_hasMoreElements_1__pO__xEnumeration (this p_enumeration)
    returning i64
    let this = (jI this)
    let p_enumeration = (jI p_enumeration)
    local l_enumeration : i64 = p_enumeration
    return (jm_hasMoreElements_0 (deref l_enumeration))
# jsig EnumerationUtil__m_nextElement_1__pO__xEnumeration i64 i64 -> i64
fn EnumerationUtil__m_nextElement_1__pO__xEnumeration (this p_enumeration)
    returning i64
    let this = (jI this)
    let p_enumeration = (jI p_enumeration)
    local l_enumeration : i64 = p_enumeration
    return (jm_nextElement_0 (deref l_enumeration))
# jsig EnumerationUtil__m_getAsArray_1__pO__xEnumeration i64 i64 -> i64
fn EnumerationUtil__m_getAsArray_1__pO__xEnumeration (this p_enumeration)
    returning i64
    let this = (jI this)
    let p_enumeration = (jI p_enumeration)
    local l_enumeration : i64 = p_enumeration
    local l_basicArrayList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration this (deref l_enumeration)))
            (jm_add_1__hO (deref l_basicArrayList) (jm_nextElement_1__hO__xEnumeration this (deref l_enumeration)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toArray_0 (deref l_basicArrayList))

