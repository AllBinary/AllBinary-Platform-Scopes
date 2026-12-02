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
# jpackage org.allbinary.input
# jclass NoAllBinarySensor extends AllBinarySensor
global NoAllBinarySensor__sinit = 0:i64
global NoAllBinarySensor__sv_instance = 0:i64
# jsig NoAllBinarySensor__sget_instance -> i64
fn NoAllBinarySensor__sget_instance ()
    returning i64
    (NoAllBinarySensor__clinit)
    return (deref NoAllBinarySensor__sv_instance)
# jsig NoAllBinarySensor__sset_instance i64 -> i64
fn NoAllBinarySensor__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoAllBinarySensor__clinit)
    NoAllBinarySensor__sv_instance = v
    return v
# jsig NoAllBinarySensor__clinit -> i64
fn NoAllBinarySensor__clinit ()
    returning i64
    if ((deref NoAllBinarySensor__sinit) != 0:i64)
        return 0:i64
    NoAllBinarySensor__sinit = 1:i64
    (AllBinarySensor__clinit)
    NoAllBinarySensor__sv_instance = (NoAllBinarySensor__new_0)
    return 0:i64
# jsig NoAllBinarySensor__initFields i64 -> i64
fn NoAllBinarySensor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoAllBinarySensor__s_getInstance_0 -> i64
fn NoAllBinarySensor__s_getInstance_0 ()
    returning i64
    (NoAllBinarySensor__clinit)
    return (NoAllBinarySensor__sget_instance)
# jsig NoAllBinarySensor__init_0 i64 -> i64
fn NoAllBinarySensor__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinarySensor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoAllBinarySensor__initFields this)
    return 0:i64
# jsig NoAllBinarySensor__new_0 -> i64
fn NoAllBinarySensor__new_0 ()
    returning i64
    (NoAllBinarySensor__clinit)
    local this : i64 = (jnew (deref jcid_NoAllBinarySensor) (deref jsize_NoAllBinarySensor))
    (NoAllBinarySensor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

