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
# jpackage org.allbinary
# jclass J2SEUtil extends Object
global J2SEUtil__sinit = 0:i64
global J2SEUtil__sv_instance = 0:i64
# jsig J2SEUtil__sget_instance -> i64
fn J2SEUtil__sget_instance ()
    returning i64
    (J2SEUtil__clinit)
    return (deref J2SEUtil__sv_instance)
# jsig J2SEUtil__sset_instance i64 -> i64
fn J2SEUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (J2SEUtil__clinit)
    J2SEUtil__sv_instance = v
    return v
# jsig J2SEUtil__clinit -> i64
fn J2SEUtil__clinit ()
    returning i64
    if ((deref J2SEUtil__sinit) != 0:i64)
        return 0:i64
    J2SEUtil__sinit = 1:i64
    (Object__clinit)
    J2SEUtil__sv_instance = (J2SEUtil__new_0)
    return 0:i64
# jsig J2SEUtil__initFields i64 -> i64
fn J2SEUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig J2SEUtil__init_0 i64 -> i64
fn J2SEUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (J2SEUtil__initFields this)
# jsig J2SEUtil__new_0 -> i64
fn J2SEUtil__new_0 ()
    returning i64
    (J2SEUtil__clinit)
    local this : i64 = (jnew (deref jcid_J2SEUtil) (deref jsize_J2SEUtil))
    (J2SEUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig J2SEUtil__s_getInstance_0 -> i64
fn J2SEUtil__s_getInstance_0 ()
    returning i64
    (J2SEUtil__clinit)
    return (J2SEUtil__sget_instance)
# jsig J2SEUtil__m_getHashMapAsArray_1__pO__xHashMap i64 i64 -> i64
fn J2SEUtil__m_getHashMapAsArray_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    local l_objectArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_objectArray)
# jsig J2SEUtil__m_getMapAsArray_1__pO__xMap i64 i64 -> i64
fn J2SEUtil__m_getMapAsArray_1__pO__xMap (this p_map)
    returning i64
    let this = (jI this)
    let p_map = (jI p_map)
    local l_map : i64 = p_map
    local l_objectArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_map)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_objectArray)
# jsig J2SEUtil__m_getSetAsArray_1__pO__xSet i64 i64 -> i64
fn J2SEUtil__m_getSetAsArray_1__pO__xSet (this p_set)
    returning i64
    let this = (jI this)
    let p_set = (jI p_set)
    local l_set : i64 = p_set
    local l_objectArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_objectArray)

