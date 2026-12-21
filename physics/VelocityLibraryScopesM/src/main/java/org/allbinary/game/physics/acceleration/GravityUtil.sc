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
# jpackage org.allbinary.game.physics.acceleration
# jclass GravityUtil extends Object
# jfield GravityUtil GAME_GRAVITY_VELOCITY MAX_GAME_VELOCITY
global GravityUtil__sinit = 0:i64
global GravityUtil__sv_instance = 0:i64
# jsig GravityUtil__sget_instance -> i64
fn GravityUtil__sget_instance ()
    returning i64
    (GravityUtil__clinit)
    return (deref GravityUtil__sv_instance)
# jsig GravityUtil__sset_instance i64 -> i64
fn GravityUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GravityUtil__clinit)
    GravityUtil__sv_instance = v
    return v
# jsig GravityUtil__clinit -> i64
fn GravityUtil__clinit ()
    returning i64
    if ((deref GravityUtil__sinit) != 0:i64)
        return 0:i64
    GravityUtil__sinit = 1:i64
    (Object__clinit)
    GravityUtil__sv_instance = (GravityUtil__new_0)
    return 0:i64
# jsig GravityUtil__initFields i64 -> i64
fn GravityUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GravityUtil__uset_GAME_GRAVITY_VELOCITY this 1800:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GravityUtil__uset_MAX_GAME_VELOCITY this 18000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GravityUtil__init_0 i64 -> i64
fn GravityUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GravityUtil__initFields this)
# jsig GravityUtil__new_0 -> i64
fn GravityUtil__new_0 ()
    returning i64
    (GravityUtil__clinit)
    local this : i64 = (jnew (deref jcid_GravityUtil) (deref jsize_GravityUtil))
    (GravityUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GravityUtil__s_getInstance_0 -> i64
fn GravityUtil__s_getInstance_0 ()
    returning i64
    (GravityUtil__clinit)
    return (GravityUtil__sget_instance)
# jsig GravityUtil__m_process_2__pOI__xBasicVelocityProperties_int i64 i64 i64 -> i64
fn GravityUtil__m_process_2__pOI__xBasicVelocityProperties_int (this p_velocityProperties p_customGravity)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_customGravity = (jI p_customGravity)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_customGravity : i64 = p_customGravity
    (jm_addint_1__hI (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties)) (deref l_customGravity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

