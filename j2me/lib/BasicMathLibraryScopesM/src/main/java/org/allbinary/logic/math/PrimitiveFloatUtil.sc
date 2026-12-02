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
# jpackage org.allbinary.logic.math
# jclass PrimitiveFloatUtil extends Object
global PrimitiveFloatUtil__sinit = 0:i64
# jsig PrimitiveFloatUtil__clinit -> i64
fn PrimitiveFloatUtil__clinit ()
    returning i64
    if ((deref PrimitiveFloatUtil__sinit) != 0:i64)
        return 0:i64
    PrimitiveFloatUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PrimitiveFloatUtil__initFields i64 -> i64
fn PrimitiveFloatUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PrimitiveFloatUtil__init_0 i64 -> i64
fn PrimitiveFloatUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveFloatUtil__initFields this)
    return 0:i64
# jsig PrimitiveFloatUtil__new_0 -> i64
fn PrimitiveFloatUtil__new_0 ()
    returning i64
    (PrimitiveFloatUtil__clinit)
    local this : i64 = (jnew (deref jcid_PrimitiveFloatUtil) (deref jsize_PrimitiveFloatUtil))
    (PrimitiveFloatUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimitiveFloatUtil__s_getArrayInstance_0 -> i64
fn PrimitiveFloatUtil__s_getArrayInstance_0 ()
    returning i64
    (PrimitiveFloatUtil__clinit)
    return (jr_newArray 0:i64)

