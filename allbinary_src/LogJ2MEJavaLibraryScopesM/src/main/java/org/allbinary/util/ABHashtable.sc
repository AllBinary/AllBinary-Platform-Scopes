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
# jsig ABHashtable__init_1 i64 i64 -> i64
fn ABHashtable__init_1 (this p_initialCapacity)
    returning i64
    let this = (jI this)
    let p_initialCapacity = (jI p_initialCapacity)
    local l_initialCapacity : i64 = p_initialCapacity
    (Hashtable__init_1 this (deref l_initialCapacity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABHashtable__initFields this)
    return 0:i64
# jsig ABHashtable__new_1 i64 -> i64
fn ABHashtable__new_1 (p_initialCapacity)
    returning i64
    let p_initialCapacity = (jI p_initialCapacity)
    (ABHashtable__clinit)
    local this : i64 = (jnew (deref jcid_ABHashtable) (deref jsize_ABHashtable))
    (ABHashtable__init_1 (deref this) p_initialCapacity)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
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

