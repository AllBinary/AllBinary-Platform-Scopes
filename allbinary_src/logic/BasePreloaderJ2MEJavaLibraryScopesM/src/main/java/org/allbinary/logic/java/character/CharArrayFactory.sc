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
# jpackage org.allbinary.logic.java.character
# jclass CharArrayFactory extends Object
# jfield CharArrayFactory zeroCharArray
global CharArrayFactory__sinit = 0:i64
global CharArrayFactory__sv_instance = 0:i64
# jsig CharArrayFactory__sget_instance -> i64
fn CharArrayFactory__sget_instance ()
    returning i64
    (CharArrayFactory__clinit)
    return (deref CharArrayFactory__sv_instance)
# jsig CharArrayFactory__sset_instance i64 -> i64
fn CharArrayFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CharArrayFactory__clinit)
    CharArrayFactory__sv_instance = v
    return v
# jsig CharArrayFactory__clinit -> i64
fn CharArrayFactory__clinit ()
    returning i64
    if ((deref CharArrayFactory__sinit) != 0:i64)
        return 0:i64
    CharArrayFactory__sinit = 1:i64
    (Object__clinit)
    CharArrayFactory__sv_instance = (CharArrayFactory__new_0)
    return 0:i64
# jsig CharArrayFactory__initFields i64 -> i64
fn CharArrayFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CharArrayFactory__uset_zeroCharArray this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CharArrayFactory__init_0 i64 -> i64
fn CharArrayFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CharArrayFactory__initFields this)
# jsig CharArrayFactory__new_0 -> i64
fn CharArrayFactory__new_0 ()
    returning i64
    (CharArrayFactory__clinit)
    local this : i64 = (jnew (deref jcid_CharArrayFactory) (deref jsize_CharArrayFactory))
    (CharArrayFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CharArrayFactory__s_getInstance_0 -> i64
fn CharArrayFactory__s_getInstance_0 ()
    returning i64
    (CharArrayFactory__clinit)
    return (CharArrayFactory__sget_instance)
# jsig CharArrayFactory__m_getZeroCharArray_0 i64 -> i64
fn CharArrayFactory__m_getZeroCharArray_0 (this)
    returning i64
    let this = (jI this)
    return (CharArrayFactory__uget_zeroCharArray this)

