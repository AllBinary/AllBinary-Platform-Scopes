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
# jpackage org.allbinary.logic
# jclass StdUtil extends Object
# jfield StdUtil EMPTY_VECTOR NULL_TABLE NULL_MAP
global StdUtil__sinit = 0:i64
global StdUtil__sv_instance = 0:i64
# jsig StdUtil__sget_instance -> i64
fn StdUtil__sget_instance ()
    returning i64
    (StdUtil__clinit)
    return (deref StdUtil__sv_instance)
# jsig StdUtil__sset_instance i64 -> i64
fn StdUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (StdUtil__clinit)
    StdUtil__sv_instance = v
    return v
# jsig StdUtil__clinit -> i64
fn StdUtil__clinit ()
    returning i64
    if ((deref StdUtil__sinit) != 0:i64)
        return 0:i64
    StdUtil__sinit = 1:i64
    (Object__clinit)
    StdUtil__sv_instance = (StdUtil__new_0)
    return 0:i64
# jsig StdUtil__initFields i64 -> i64
fn StdUtil__initFields (this)
    returning i64
    let this = (jI this)
    (StdUtil__uset_EMPTY_VECTOR this (jm_createVector_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StdUtil__uset_NULL_TABLE this (jm_createHashtable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StdUtil__uset_NULL_MAP this (jm_createHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StdUtil__init_0 i64 -> i64
fn StdUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StdUtil__initFields this)
# jsig StdUtil__new_0 -> i64
fn StdUtil__new_0 ()
    returning i64
    (StdUtil__clinit)
    local this : i64 = (jnew (deref jcid_StdUtil) (deref jsize_StdUtil))
    (StdUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StdUtil__s_getInstance_0 -> i64
fn StdUtil__s_getInstance_0 ()
    returning i64
    (StdUtil__clinit)
    return (StdUtil__sget_instance)
# jsig StdUtil__m_createStack_0 i64 -> i64
fn StdUtil__m_createStack_0 (this)
    returning i64
    let this = (jI this)
    return (ABStack__new_0)
# jsig StdUtil__m_createVector_0 i64 -> i64
fn StdUtil__m_createVector_0 (this)
    returning i64
    let this = (jI this)
    return (ABVector__new_0)
# jsig StdUtil__m_createHashtable_0 i64 -> i64
fn StdUtil__m_createHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (ABHashtable__new_0)
# jsig StdUtil__m_createHashMap_0 i64 -> i64
fn StdUtil__m_createHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (ABHashMap__new_0)

