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
# jclass NullUtil extends Object
# jfield NullUtil NULL_OBJECT NULL_CLASS NULL_OBJECT_ARRAY NULL_CHAR_ARRAY NULL_BYTE_ARRAY NULL_SHORT_ARRAY_ARRAY NULL_INT_ARRAY NULL_INT_ARRAY_ARRAY NULL_INT_ARRAY_ARRAY_ARRAY NULL_FLOAT_ARRAY
global NullUtil__sinit = 0:i64
global NullUtil__sv_instance = 0:i64
# jsig NullUtil__sget_instance -> i64
fn NullUtil__sget_instance ()
    returning i64
    (NullUtil__clinit)
    return (deref NullUtil__sv_instance)
# jsig NullUtil__sset_instance i64 -> i64
fn NullUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullUtil__clinit)
    NullUtil__sv_instance = v
    return v
# jsig NullUtil__clinit -> i64
fn NullUtil__clinit ()
    returning i64
    if ((deref NullUtil__sinit) != 0:i64)
        return 0:i64
    NullUtil__sinit = 1:i64
    (Object__clinit)
    NullUtil__sv_instance = (NullUtil__new_0)
    return 0:i64
# jsig NullUtil__initFields i64 -> i64
fn NullUtil__initFields (this)
    returning i64
    let this = (jI this)
    (NullUtil__uset_NULL_OBJECT this (Object__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_CLASS this (jr_classNameOf (NullUtil__uget_NULL_OBJECT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_OBJECT_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_CHAR_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_BYTE_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_SHORT_ARRAY_ARRAY this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_INT_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_INT_ARRAY_ARRAY this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_INT_ARRAY_ARRAY_ARRAY this (jr_newArray3 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullUtil__uset_NULL_FLOAT_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullUtil__init_0 i64 -> i64
fn NullUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullUtil__initFields this)
# jsig NullUtil__new_0 -> i64
fn NullUtil__new_0 ()
    returning i64
    (NullUtil__clinit)
    local this : i64 = (jnew (deref jcid_NullUtil) (deref jsize_NullUtil))
    (NullUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullUtil__s_getInstance_0 -> i64
fn NullUtil__s_getInstance_0 ()
    returning i64
    (NullUtil__clinit)
    return (NullUtil__sget_instance)

