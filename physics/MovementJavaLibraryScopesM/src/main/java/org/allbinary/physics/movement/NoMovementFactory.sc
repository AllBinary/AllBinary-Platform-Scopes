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
# jpackage org.allbinary.physics.movement
# jclass NoMovementFactory extends Object
# jfield NoMovementFactory movement
global NoMovementFactory__sinit = 0:i64
global NoMovementFactory__sv_instance = 0:i64
# jsig NoMovementFactory__sget_instance -> i64
fn NoMovementFactory__sget_instance ()
    returning i64
    (NoMovementFactory__clinit)
    return (deref NoMovementFactory__sv_instance)
# jsig NoMovementFactory__sset_instance i64 -> i64
fn NoMovementFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoMovementFactory__clinit)
    NoMovementFactory__sv_instance = v
    return v
# jsig NoMovementFactory__clinit -> i64
fn NoMovementFactory__clinit ()
    returning i64
    if ((deref NoMovementFactory__sinit) != 0:i64)
        return 0:i64
    NoMovementFactory__sinit = 1:i64
    (Object__clinit)
    NoMovementFactory__sv_instance = (NoMovementFactory__new_0)
    return 0:i64
# jsig NoMovementFactory__initFields i64 -> i64
fn NoMovementFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NoMovementFactory__uset_movement this (Movement__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoMovementFactory__init_0 i64 -> i64
fn NoMovementFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoMovementFactory__initFields this)
# jsig NoMovementFactory__new_0 -> i64
fn NoMovementFactory__new_0 ()
    returning i64
    (NoMovementFactory__clinit)
    local this : i64 = (jnew (deref jcid_NoMovementFactory) (deref jsize_NoMovementFactory))
    (NoMovementFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoMovementFactory__s_getInstance_0 -> i64
fn NoMovementFactory__s_getInstance_0 ()
    returning i64
    (NoMovementFactory__clinit)
    return (NoMovementFactory__sget_instance)
# jsig NoMovementFactory__m_getMovmentInstance_0 i64 -> i64
fn NoMovementFactory__m_getMovmentInstance_0 (this)
    returning i64
    let this = (jI this)
    return (NoMovementFactory__uget_movement this)

