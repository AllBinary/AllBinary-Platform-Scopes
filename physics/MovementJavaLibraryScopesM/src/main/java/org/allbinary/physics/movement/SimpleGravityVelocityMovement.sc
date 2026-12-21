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
# jclass SimpleGravityVelocityMovement extends BasicConstantVelocityMovement
# jfield SimpleGravityVelocityMovement gravityUtil
global SimpleGravityVelocityMovement__sinit = 0:i64
# jsig SimpleGravityVelocityMovement__clinit -> i64
fn SimpleGravityVelocityMovement__clinit ()
    returning i64
    if ((deref SimpleGravityVelocityMovement__sinit) != 0:i64)
        return 0:i64
    SimpleGravityVelocityMovement__sinit = 1:i64
    (BasicConstantVelocityMovement__clinit)
    return 0:i64
# jsig SimpleGravityVelocityMovement__initFields i64 -> i64
fn SimpleGravityVelocityMovement__initFields (this)
    returning i64
    let this = (jI this)
    (SimpleGravityVelocityMovement__uset_gravityUtil this (GravityUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleGravityVelocityMovement__init_1 i64 i64 -> i64
fn SimpleGravityVelocityMovement__init_1 (this p_speedBasicDecimal)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    (BasicConstantVelocityMovement__init_2 this (deref l_speedBasicDecimal) (VelocityProperties__new_2 (ji (jm_getUnscaled_0 (deref l_speedBasicDecimal))) (ji (jm_getUnscaled_0 (deref l_speedBasicDecimal)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleGravityVelocityMovement__initFields this)
    return 0:i64
# jsig SimpleGravityVelocityMovement__new_1 i64 -> i64
fn SimpleGravityVelocityMovement__new_1 (p_speedBasicDecimal)
    returning i64
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    (SimpleGravityVelocityMovement__clinit)
    local this : i64 = (jnew (deref jcid_SimpleGravityVelocityMovement) (deref jsize_SimpleGravityVelocityMovement))
    (SimpleGravityVelocityMovement__init_1 (deref this) p_speedBasicDecimal)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleGravityVelocityMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn SimpleGravityVelocityMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    (jm_process_2__hUI (SimpleGravityVelocityMovement__uget_gravityUtil this) (jm_getVelocityProperties_0 this) (jgetf_GAME_GRAVITY_VELOCITY (SimpleGravityVelocityMovement__uget_gravityUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer this (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

