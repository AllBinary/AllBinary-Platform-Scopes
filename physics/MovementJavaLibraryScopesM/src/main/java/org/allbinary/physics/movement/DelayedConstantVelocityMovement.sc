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
# jclass DelayedConstantVelocityMovement extends BasicConstantVelocityMovement
# jfield DelayedConstantVelocityMovement timeDelayHelper
global DelayedConstantVelocityMovement__sinit = 0:i64
# jsig DelayedConstantVelocityMovement__clinit -> i64
fn DelayedConstantVelocityMovement__clinit ()
    returning i64
    if ((deref DelayedConstantVelocityMovement__sinit) != 0:i64)
        return 0:i64
    DelayedConstantVelocityMovement__sinit = 1:i64
    (BasicConstantVelocityMovement__clinit)
    return 0:i64
# jsig DelayedConstantVelocityMovement__initFields i64 -> i64
fn DelayedConstantVelocityMovement__initFields (this)
    returning i64
    let this = (jI this)
    (DelayedConstantVelocityMovement__uset_timeDelayHelper this (TimeDelayHelper__new_1 60:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DelayedConstantVelocityMovement__init_2 i64 i64 i64 -> i64
fn DelayedConstantVelocityMovement__init_2 (this p_basicDecimal p_velocityProperties)
    returning i64
    let this = (jI this)
    let p_basicDecimal = (jI p_basicDecimal)
    let p_velocityProperties = (jI p_velocityProperties)
    local l_basicDecimal : i64 = p_basicDecimal
    local l_velocityProperties : i64 = p_velocityProperties
    (BasicConstantVelocityMovement__init_2 this (deref l_basicDecimal) (deref l_velocityProperties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DelayedConstantVelocityMovement__initFields this)
    return 0:i64
# jsig DelayedConstantVelocityMovement__new_2 i64 i64 -> i64
fn DelayedConstantVelocityMovement__new_2 (p_basicDecimal p_velocityProperties)
    returning i64
    let p_basicDecimal = (jI p_basicDecimal)
    let p_velocityProperties = (jI p_velocityProperties)
    (DelayedConstantVelocityMovement__clinit)
    local this : i64 = (jnew (deref jcid_DelayedConstantVelocityMovement) (deref jsize_DelayedConstantVelocityMovement))
    (DelayedConstantVelocityMovement__init_2 (deref this) p_basicDecimal p_velocityProperties)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DelayedConstantVelocityMovement__m_init_3__pOII__xBasicDecimal_int_int i64 i64 i64 i64 -> i64
fn DelayedConstantVelocityMovement__m_init_3__pOII__xBasicDecimal_int_int (this p_speedBasicDecimal p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    return 0:i64
# jsig DelayedConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn DelayedConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    if (jt (jm_isTime_1__hL (DelayedConstantVelocityMovement__uget_timeDelayHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
        (BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer this (deref l_layer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

