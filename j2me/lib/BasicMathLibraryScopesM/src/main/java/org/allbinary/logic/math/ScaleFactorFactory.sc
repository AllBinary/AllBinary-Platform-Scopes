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
# jclass ScaleFactorFactory extends Object
# jfield ScaleFactorFactory DEFAULT_SCALE_FACTOR DEFAULT_SCALE_VALUE
global ScaleFactorFactory__sinit = 0:i64
global ScaleFactorFactory__sv_instance = 0:i64
# jsig ScaleFactorFactory__sget_instance -> i64
fn ScaleFactorFactory__sget_instance ()
    returning i64
    (ScaleFactorFactory__clinit)
    return (deref ScaleFactorFactory__sv_instance)
# jsig ScaleFactorFactory__sset_instance i64 -> i64
fn ScaleFactorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScaleFactorFactory__clinit)
    ScaleFactorFactory__sv_instance = v
    return v
# jsig ScaleFactorFactory__clinit -> i64
fn ScaleFactorFactory__clinit ()
    returning i64
    if ((deref ScaleFactorFactory__sinit) != 0:i64)
        return 0:i64
    ScaleFactorFactory__sinit = 1:i64
    (Object__clinit)
    ScaleFactorFactory__sv_instance = (ScaleFactorFactory__new_0)
    return 0:i64
# jsig ScaleFactorFactory__initFields i64 -> i64
fn ScaleFactorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ScaleFactorFactory__uset_DEFAULT_SCALE_FACTOR this 10:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScaleFactorFactory__uset_DEFAULT_SCALE_VALUE this 1024:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScaleFactorFactory__init_0 i64 -> i64
fn ScaleFactorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScaleFactorFactory__initFields this)
# jsig ScaleFactorFactory__new_0 -> i64
fn ScaleFactorFactory__new_0 ()
    returning i64
    (ScaleFactorFactory__clinit)
    local this : i64 = (jnew (deref jcid_ScaleFactorFactory) (deref jsize_ScaleFactorFactory))
    (ScaleFactorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScaleFactorFactory__s_getInstance_0 -> i64
fn ScaleFactorFactory__s_getInstance_0 ()
    returning i64
    (ScaleFactorFactory__clinit)
    return (ScaleFactorFactory__sget_instance)

