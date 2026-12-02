#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.health
# jclass NullHealthListener extends Object implements HealthListenerInterface
global NullHealthListener__sinit = 0:i64
global NullHealthListener__sv_NULL_HEALTH_LISTENER = 0:i64
# jsig NullHealthListener__sget_NULL_HEALTH_LISTENER -> i64
fn NullHealthListener__sget_NULL_HEALTH_LISTENER ()
    returning i64
    (NullHealthListener__clinit)
    return (deref NullHealthListener__sv_NULL_HEALTH_LISTENER)
# jsig NullHealthListener__sset_NULL_HEALTH_LISTENER i64 -> i64
fn NullHealthListener__sset_NULL_HEALTH_LISTENER (v)
    returning i64
    let v = (jI v)
    (NullHealthListener__clinit)
    NullHealthListener__sv_NULL_HEALTH_LISTENER = v
    return v
# jsig NullHealthListener__clinit -> i64
fn NullHealthListener__clinit ()
    returning i64
    if ((deref NullHealthListener__sinit) != 0:i64)
        return 0:i64
    NullHealthListener__sinit = 1:i64
    (Object__clinit)
    NullHealthListener__sv_NULL_HEALTH_LISTENER = (NullHealthListener__new_0)
    return 0:i64
# jsig NullHealthListener__initFields i64 -> i64
fn NullHealthListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullHealthListener__init_0 i64 -> i64
fn NullHealthListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullHealthListener__initFields this)
# jsig NullHealthListener__new_0 -> i64
fn NullHealthListener__new_0 ()
    returning i64
    (NullHealthListener__clinit)
    local this : i64 = (jnew (deref jcid_NullHealthListener) (deref jsize_NullHealthListener))
    (NullHealthListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullHealthListener__m_onHealthChange_0 i64 -> i64
fn NullHealthListener__m_onHealthChange_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

