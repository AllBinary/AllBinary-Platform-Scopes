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
# jclass ItemColorFactory extends Object
# jfield ItemColorFactory INVERT_PAINT PAINT TEXT_FIELD_NO_FOCUS
global ItemColorFactory__sinit = 0:i64
global ItemColorFactory__sv_instance = 0:i64
# jsig ItemColorFactory__sget_instance -> i64
fn ItemColorFactory__sget_instance ()
    returning i64
    (ItemColorFactory__clinit)
    return (deref ItemColorFactory__sv_instance)
# jsig ItemColorFactory__sset_instance i64 -> i64
fn ItemColorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ItemColorFactory__clinit)
    ItemColorFactory__sv_instance = v
    return v
# jsig ItemColorFactory__clinit -> i64
fn ItemColorFactory__clinit ()
    returning i64
    if ((deref ItemColorFactory__sinit) != 0:i64)
        return 0:i64
    ItemColorFactory__sinit = 1:i64
    (Object__clinit)
    ItemColorFactory__sv_instance = (ItemColorFactory__new_0)
    return 0:i64
# jsig ItemColorFactory__initFields i64 -> i64
fn ItemColorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ItemColorFactory__uset_INVERT_PAINT this (ji 4278190080:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ItemColorFactory__uset_PAINT this (ji 4292900632:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ItemColorFactory__uset_TEXT_FIELD_NO_FOCUS this 8355711:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ItemColorFactory__init_0 i64 -> i64
fn ItemColorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ItemColorFactory__initFields this)
# jsig ItemColorFactory__new_0 -> i64
fn ItemColorFactory__new_0 ()
    returning i64
    (ItemColorFactory__clinit)
    local this : i64 = (jnew (deref jcid_ItemColorFactory) (deref jsize_ItemColorFactory))
    (ItemColorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ItemColorFactory__s_getInstance_0 -> i64
fn ItemColorFactory__s_getInstance_0 ()
    returning i64
    (ItemColorFactory__clinit)
    return (ItemColorFactory__sget_instance)

