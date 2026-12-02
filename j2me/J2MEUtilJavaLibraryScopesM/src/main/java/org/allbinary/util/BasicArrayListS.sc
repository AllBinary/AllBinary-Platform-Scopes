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
# jclass BasicArrayListS extends BasicArrayList
global BasicArrayListS__sinit = 0:i64
# jsig BasicArrayListS__clinit -> i64
fn BasicArrayListS__clinit ()
    returning i64
    if ((deref BasicArrayListS__sinit) != 0:i64)
        return 0:i64
    BasicArrayListS__sinit = 1:i64
    (BasicArrayList__clinit)
    return 0:i64
# jsig BasicArrayListS__initFields i64 -> i64
fn BasicArrayListS__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicArrayListS__init_1 i64 i64 -> i64
fn BasicArrayListS__init_1 (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    (BasicArrayList__init_1 this (jgetf_NULL_OBJECT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayListS__initFields this)
    if (jt (jb ((deref l_size) < 0:i64)))
        (jthrow (IllegalArgumentException__new_1 (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Init Size Exception: ")) (deref l_size)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasicArrayListS__uset_objectArray this (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicArrayListS__new_1 i64 -> i64
fn BasicArrayListS__new_1 (p_size)
    returning i64
    let p_size = (jI p_size)
    (BasicArrayListS__clinit)
    local this : i64 = (jnew (deref jcid_BasicArrayListS) (deref jsize_BasicArrayListS))
    (BasicArrayListS__init_1 (deref this) p_size)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

