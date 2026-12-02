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
# jpackage org.allbinary.canvas
# jclass GameGlobalsFactory extends Object
# jfield GameGlobalsFactory newCanvas newDisplaybleTime point
global GameGlobalsFactory__sinit = 0:i64
global GameGlobalsFactory__sv_instance = 0:i64
# jsig GameGlobalsFactory__sget_instance -> i64
fn GameGlobalsFactory__sget_instance ()
    returning i64
    (GameGlobalsFactory__clinit)
    return (deref GameGlobalsFactory__sv_instance)
# jsig GameGlobalsFactory__sset_instance i64 -> i64
fn GameGlobalsFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameGlobalsFactory__clinit)
    GameGlobalsFactory__sv_instance = v
    return v
# jsig GameGlobalsFactory__clinit -> i64
fn GameGlobalsFactory__clinit ()
    returning i64
    if ((deref GameGlobalsFactory__sinit) != 0:i64)
        return 0:i64
    GameGlobalsFactory__sinit = 1:i64
    (Object__clinit)
    GameGlobalsFactory__sv_instance = (GameGlobalsFactory__new_0)
    return 0:i64
# jsig GameGlobalsFactory__initFields i64 -> i64
fn GameGlobalsFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameGlobalsFactory__uset_newCanvas this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameGlobalsFactory__uset_newDisplaybleTime this (Integer__sget_MIN_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameGlobalsFactory__uset_point this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameGlobalsFactory__init_0 i64 -> i64
fn GameGlobalsFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameGlobalsFactory__initFields this)
# jsig GameGlobalsFactory__new_0 -> i64
fn GameGlobalsFactory__new_0 ()
    returning i64
    (GameGlobalsFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameGlobalsFactory) (deref jsize_GameGlobalsFactory))
    (GameGlobalsFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameGlobalsFactory__s_getInstance_0 -> i64
fn GameGlobalsFactory__s_getInstance_0 ()
    returning i64
    (GameGlobalsFactory__clinit)
    return (GameGlobalsFactory__sget_instance)

