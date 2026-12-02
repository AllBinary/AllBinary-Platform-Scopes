#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.game.canvas
# jclass ABToGBUtil extends Object
# jfield ABToGBUtil abCanvas allBinaryGameLayerManager
global ABToGBUtil__sinit = 0:i64
global ABToGBUtil__sv_instance = 0:i64
# jsig ABToGBUtil__sget_instance -> i64
fn ABToGBUtil__sget_instance ()
    returning i64
    (ABToGBUtil__clinit)
    return (deref ABToGBUtil__sv_instance)
# jsig ABToGBUtil__sset_instance i64 -> i64
fn ABToGBUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ABToGBUtil__clinit)
    ABToGBUtil__sv_instance = v
    return v
# jsig ABToGBUtil__clinit -> i64
fn ABToGBUtil__clinit ()
    returning i64
    if ((deref ABToGBUtil__sinit) != 0:i64)
        return 0:i64
    ABToGBUtil__sinit = 1:i64
    (Object__clinit)
    ABToGBUtil__sv_instance = (ABToGBUtil__new_0)
    return 0:i64
# jsig ABToGBUtil__initFields i64 -> i64
fn ABToGBUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ABToGBUtil__uset_abCanvas this (NullCanvas__sget_NULL_CANVAS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABToGBUtil__uset_allBinaryGameLayerManager this (AllBinaryGameLayerManager__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABToGBUtil__init_0 i64 -> i64
fn ABToGBUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABToGBUtil__initFields this)
# jsig ABToGBUtil__new_0 -> i64
fn ABToGBUtil__new_0 ()
    returning i64
    (ABToGBUtil__clinit)
    local this : i64 = (jnew (deref jcid_ABToGBUtil) (deref jsize_ABToGBUtil))
    (ABToGBUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABToGBUtil__s_getInstance_0 -> i64
fn ABToGBUtil__s_getInstance_0 ()
    returning i64
    (ABToGBUtil__clinit)
    return (ABToGBUtil__sget_instance)

