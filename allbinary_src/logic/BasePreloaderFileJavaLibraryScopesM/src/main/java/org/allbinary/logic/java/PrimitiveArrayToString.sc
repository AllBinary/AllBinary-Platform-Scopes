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
# jpackage org.allbinary.logic.java
# jclass PrimitiveArrayToString extends Object
global PrimitiveArrayToString__sinit = 0:i64
# jsig PrimitiveArrayToString__clinit -> i64
fn PrimitiveArrayToString__clinit ()
    returning i64
    if ((deref PrimitiveArrayToString__sinit) != 0:i64)
        return 0:i64
    PrimitiveArrayToString__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PrimitiveArrayToString__initFields i64 -> i64
fn PrimitiveArrayToString__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PrimitiveArrayToString__init_0 i64 -> i64
fn PrimitiveArrayToString__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PrimitiveArrayToString__initFields this)
# jsig PrimitiveArrayToString__new_0 -> i64
fn PrimitiveArrayToString__new_0 ()
    returning i64
    (PrimitiveArrayToString__clinit)
    local this : i64 = (jnew (deref jcid_PrimitiveArrayToString) (deref jsize_PrimitiveArrayToString))
    (PrimitiveArrayToString__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimitiveArrayToString__s_toString_1__pA i64 -> i64
fn PrimitiveArrayToString__s_toString_1__pA (p_floats)
    returning i64
    let p_floats = (jI p_floats)
    (PrimitiveArrayToString__clinit)
    local l_floats : i64 = p_floats
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66068 : bool = true
    loop ()
        if (not (deref jfirst_N66068))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66068 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_floats))))))
            break;
        (jm_appendfloat_1__hD (deref l_stringBuffer) (jr_aget (deref l_floats) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

