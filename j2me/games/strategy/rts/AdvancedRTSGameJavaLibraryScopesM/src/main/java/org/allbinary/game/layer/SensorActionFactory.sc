#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass SensorActionFactory extends Object
# jfield SensorActionFactory ATTACK EVADE
global SensorActionFactory__sinit = 0:i64
global SensorActionFactory__sv_instance = 0:i64
# jsig SensorActionFactory__sget_instance -> i64
fn SensorActionFactory__sget_instance ()
    returning i64
    (SensorActionFactory__clinit)
    return (deref SensorActionFactory__sv_instance)
# jsig SensorActionFactory__sset_instance i64 -> i64
fn SensorActionFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SensorActionFactory__clinit)
    SensorActionFactory__sv_instance = v
    return v
# jsig SensorActionFactory__clinit -> i64
fn SensorActionFactory__clinit ()
    returning i64
    if ((deref SensorActionFactory__sinit) != 0:i64)
        return 0:i64
    SensorActionFactory__sinit = 1:i64
    (Object__clinit)
    SensorActionFactory__sv_instance = (SensorActionFactory__new_0)
    return 0:i64
# jsig SensorActionFactory__initFields i64 -> i64
fn SensorActionFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SensorActionFactory__uset_ATTACK this (SensorAction__new_1 (jr_str "Attack")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorActionFactory__uset_EVADE this (SensorAction__new_1 (jr_str "Evade")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SensorActionFactory__s_getInstance_0 -> i64
fn SensorActionFactory__s_getInstance_0 ()
    returning i64
    (SensorActionFactory__clinit)
    return (SensorActionFactory__sget_instance)
# jsig SensorActionFactory__init_0 i64 -> i64
fn SensorActionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorActionFactory__initFields this)
    return 0:i64
# jsig SensorActionFactory__new_0 -> i64
fn SensorActionFactory__new_0 ()
    returning i64
    (SensorActionFactory__clinit)
    local this : i64 = (jnew (deref jcid_SensorActionFactory) (deref jsize_SensorActionFactory))
    (SensorActionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

