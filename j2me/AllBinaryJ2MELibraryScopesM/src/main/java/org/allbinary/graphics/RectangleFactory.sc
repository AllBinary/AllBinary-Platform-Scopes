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
# jpackage org.allbinary.graphics
# jclass RectangleFactory extends Object
global RectangleFactory__sinit = 0:i64
global RectangleFactory__sv_SINGLETON = 0:i64
# jsig RectangleFactory__sget_SINGLETON -> i64
fn RectangleFactory__sget_SINGLETON ()
    returning i64
    (RectangleFactory__clinit)
    return (deref RectangleFactory__sv_SINGLETON)
# jsig RectangleFactory__sset_SINGLETON i64 -> i64
fn RectangleFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RectangleFactory__clinit)
    RectangleFactory__sv_SINGLETON = v
    return v
global RectangleFactory__sv_ARRAY_OF_ARRAYS = 0:i64
# jsig RectangleFactory__sget_ARRAY_OF_ARRAYS -> i64
fn RectangleFactory__sget_ARRAY_OF_ARRAYS ()
    returning i64
    (RectangleFactory__clinit)
    return (deref RectangleFactory__sv_ARRAY_OF_ARRAYS)
# jsig RectangleFactory__sset_ARRAY_OF_ARRAYS i64 -> i64
fn RectangleFactory__sset_ARRAY_OF_ARRAYS (v)
    returning i64
    let v = (jI v)
    (RectangleFactory__clinit)
    RectangleFactory__sv_ARRAY_OF_ARRAYS = v
    return v
# jsig RectangleFactory__clinit -> i64
fn RectangleFactory__clinit ()
    returning i64
    if ((deref RectangleFactory__sinit) != 0:i64)
        return 0:i64
    RectangleFactory__sinit = 1:i64
    (Object__clinit)
    RectangleFactory__sv_SINGLETON = (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 0:i64 0:i64)
    RectangleFactory__sv_ARRAY_OF_ARRAYS = (jr_newArray2 0:i64 0:i64)
    return 0:i64
# jsig RectangleFactory__initFields i64 -> i64
fn RectangleFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleFactory__init_0 i64 -> i64
fn RectangleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RectangleFactory__initFields this)
# jsig RectangleFactory__new_0 -> i64
fn RectangleFactory__new_0 ()
    returning i64
    (RectangleFactory__clinit)
    local this : i64 = (jnew (deref jcid_RectangleFactory) (deref jsize_RectangleFactory))
    (RectangleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

