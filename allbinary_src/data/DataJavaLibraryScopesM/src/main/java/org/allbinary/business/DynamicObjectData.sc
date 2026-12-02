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
# jpackage org.allbinary.business
# jclass DynamicObjectData extends Object
global DynamicObjectData__sinit = 0:i64
global DynamicObjectData__sv_NAME = 0:i64
# jsig DynamicObjectData__sget_NAME -> i64
fn DynamicObjectData__sget_NAME ()
    returning i64
    (DynamicObjectData__clinit)
    return (deref DynamicObjectData__sv_NAME)
# jsig DynamicObjectData__sset_NAME i64 -> i64
fn DynamicObjectData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (DynamicObjectData__clinit)
    DynamicObjectData__sv_NAME = v
    return v
# jsig DynamicObjectData__clinit -> i64
fn DynamicObjectData__clinit ()
    returning i64
    if ((deref DynamicObjectData__sinit) != 0:i64)
        return 0:i64
    DynamicObjectData__sinit = 1:i64
    (Object__clinit)
    DynamicObjectData__sv_NAME = (jr_str "DYNAMICCOMPONENT_NAME")
    return 0:i64
# jsig DynamicObjectData__initFields i64 -> i64
fn DynamicObjectData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DynamicObjectData__init_0 i64 -> i64
fn DynamicObjectData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DynamicObjectData__initFields this)
    return 0:i64
# jsig DynamicObjectData__new_0 -> i64
fn DynamicObjectData__new_0 ()
    returning i64
    (DynamicObjectData__clinit)
    local this : i64 = (jnew (deref jcid_DynamicObjectData) (deref jsize_DynamicObjectData))
    (DynamicObjectData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

