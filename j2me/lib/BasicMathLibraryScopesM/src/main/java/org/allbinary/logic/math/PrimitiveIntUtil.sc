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
# jclass PrimitiveIntUtil extends Object
global PrimitiveIntUtil__sinit = 0:i64
# jsig PrimitiveIntUtil__clinit -> i64
fn PrimitiveIntUtil__clinit ()
    returning i64
    if ((deref PrimitiveIntUtil__sinit) != 0:i64)
        return 0:i64
    PrimitiveIntUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PrimitiveIntUtil__initFields i64 -> i64
fn PrimitiveIntUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PrimitiveIntUtil__init_0 i64 -> i64
fn PrimitiveIntUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveIntUtil__initFields this)
    return 0:i64
# jsig PrimitiveIntUtil__new_0 -> i64
fn PrimitiveIntUtil__new_0 ()
    returning i64
    (PrimitiveIntUtil__clinit)
    local this : i64 = (jnew (deref jcid_PrimitiveIntUtil) (deref jsize_PrimitiveIntUtil))
    (PrimitiveIntUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimitiveIntUtil__s_getArrayInstance_0 -> i64
fn PrimitiveIntUtil__s_getArrayInstance_0 ()
    returning i64
    (PrimitiveIntUtil__clinit)
    return (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0))
# jsig PrimitiveIntUtil__s_getTwoDimensionalArrayInstance_0 -> i64
fn PrimitiveIntUtil__s_getTwoDimensionalArrayInstance_0 ()
    returning i64
    (PrimitiveIntUtil__clinit)
    return (jgetf_NULL_INT_ARRAY_ARRAY (NullUtil__s_getInstance_0))

