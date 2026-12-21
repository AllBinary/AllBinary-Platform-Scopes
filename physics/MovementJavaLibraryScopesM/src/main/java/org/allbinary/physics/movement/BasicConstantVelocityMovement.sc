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
# jclass BasicConstantVelocityMovement extends Movement implements VelocityInterfaceCompositeInterface
# jfield BasicConstantVelocityMovement velocityProperties speedBasicDecimal axisMathVectorUtil
global BasicConstantVelocityMovement__sinit = 0:i64
# jsig BasicConstantVelocityMovement__clinit -> i64
fn BasicConstantVelocityMovement__clinit ()
    returning i64
    if ((deref BasicConstantVelocityMovement__sinit) != 0:i64)
        return 0:i64
    BasicConstantVelocityMovement__sinit = 1:i64
    (Movement__clinit)
    return 0:i64
# jsig BasicConstantVelocityMovement__initFields i64 -> i64
fn BasicConstantVelocityMovement__initFields (this)
    returning i64
    let this = (jI this)
    (BasicConstantVelocityMovement__uset_speedBasicDecimal this (BasicDecimal__sget_ZERO_BIGDECIMAL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicConstantVelocityMovement__uset_axisMathVectorUtil this (AxisMathVectorUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicConstantVelocityMovement__init_2 i64 i64 i64 -> i64
fn BasicConstantVelocityMovement__init_2 (this p_basicDecimal p_velocityProperties)
    returning i64
    let this = (jI this)
    let p_basicDecimal = (jI p_basicDecimal)
    let p_velocityProperties = (jI p_velocityProperties)
    local l_basicDecimal : i64 = p_basicDecimal
    local l_velocityProperties : i64 = p_velocityProperties
    (Movement__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicConstantVelocityMovement__initFields this)
    (jm_setSpeedBasicDecimal_1__hO__xBasicDecimal this (deref l_basicDecimal))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicConstantVelocityMovement__uset_velocityProperties this (deref l_velocityProperties))
    return 0:i64
# jsig BasicConstantVelocityMovement__new_2 i64 i64 -> i64
fn BasicConstantVelocityMovement__new_2 (p_basicDecimal p_velocityProperties)
    returning i64
    let p_basicDecimal = (jI p_basicDecimal)
    let p_velocityProperties = (jI p_velocityProperties)
    (BasicConstantVelocityMovement__clinit)
    local this : i64 = (jnew (deref jcid_BasicConstantVelocityMovement) (deref jsize_BasicConstantVelocityMovement))
    (BasicConstantVelocityMovement__init_2 (deref this) p_basicDecimal p_velocityProperties)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicConstantVelocityMovement__m_init_3__pOII__xBasicDecimal_int_int i64 i64 i64 i64 -> i64
fn BasicConstantVelocityMovement__m_init_3__pOII__xBasicDecimal_int_int (this p_speedBasicDecimal p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    (BasicConstantVelocityMovement__uset_speedBasicDecimal this (deref l_speedBasicDecimal))
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVelocityWithBigDecimal_3__hOUU (BasicConstantVelocityMovement__uget_velocityProperties this) (deref l_speedBasicDecimal) (jm_getAt_1__hI (deref l_angleFactory) (deref l_angle)) (jm_getAt_1__hI (deref l_angleFactory) (deref l_otherAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicConstantVelocityMovement__m_moveOutsideRadius_4__pOLII__xAllBinaryLayer_long_int_int i64 i64 i64 i64 i64 -> i64
fn BasicConstantVelocityMovement__m_moveOutsideRadius_4__pOLII__xAllBinaryLayer_long_int_int (this p_layer p_radius p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_radius = (jI p_radius)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_layer : i64 = p_layer
    local l_radius : i64 = p_radius
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_scaleFactorValue : i64 = (jm_getScaledFactorValue_0 (BasicConstantVelocityMovement__uget_speedBasicDecimal this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xVector : i64 = (ji (jldiv (jm_calculateX_2__hLI (BasicConstantVelocityMovement__uget_axisMathVectorUtil this) (deref l_radius) (deref l_angle)) (deref l_scaleFactorValue)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yVector : i64 = (ji (jldiv (jm_calculateY_2__hLI (BasicConstantVelocityMovement__uget_axisMathVectorUtil this) (deref l_radius) (deref l_angle)) (deref l_scaleFactorValue)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_zVector : i64 = (ji (jldiv (jm_calculateZ_2__hLI (BasicConstantVelocityMovement__uget_axisMathVectorUtil this) (deref l_radius) (deref l_otherAngle)) (deref l_scaleFactorValue)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_moveDXYZ_3__hIII (deref l_layer) (deref l_xVector) (deref l_yVector) (deref l_zVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn BasicConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    (jm_moveDXYZ_3__hIII (deref l_layer) (jm_getScaled_0 (jm_getVelocityXBasicDecimalP_0 (BasicConstantVelocityMovement__uget_velocityProperties this))) (jm_getScaled_0 (jm_getVelocityYBasicDecimalP_0 (BasicConstantVelocityMovement__uget_velocityProperties this))) (jm_getScaled_0 (jm_getVelocityZBasicDecimalP_0 (BasicConstantVelocityMovement__uget_velocityProperties this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicConstantVelocityMovement__m_toString_0 i64 -> i64
fn BasicConstantVelocityMovement__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (BasicConstantVelocityMovement__uget_velocityProperties this))
# jsig BasicConstantVelocityMovement__m_stop_0 i64 -> i64
fn BasicConstantVelocityMovement__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (jm_zero_0 (BasicConstantVelocityMovement__uget_velocityProperties this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicConstantVelocityMovement__m_getVelocityProperties_0 i64 -> i64
fn BasicConstantVelocityMovement__m_getVelocityProperties_0 (this)
    returning i64
    let this = (jI this)
    return (BasicConstantVelocityMovement__uget_velocityProperties this)
# jsig BasicConstantVelocityMovement__m_setVelocityProperties_1__pO__xBasicVelocityProperties i64 i64 -> i64
fn BasicConstantVelocityMovement__m_setVelocityProperties_1__pO__xBasicVelocityProperties (this p_velocityProperties)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    local l_velocityProperties : i64 = p_velocityProperties
    (BasicConstantVelocityMovement__uset_velocityProperties this (deref l_velocityProperties))
    return 0:i64
# jsig BasicConstantVelocityMovement__m_setSpeedBasicDecimal_1__pO__xBasicDecimal i64 i64 -> i64
fn BasicConstantVelocityMovement__m_setSpeedBasicDecimal_1__pO__xBasicDecimal (this p_speedBasicDecimal)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    (BasicConstantVelocityMovement__uset_speedBasicDecimal this (deref l_speedBasicDecimal))
    return 0:i64
# jsig BasicConstantVelocityMovement__m_getSpeedBasicDecimal_0 i64 -> i64
fn BasicConstantVelocityMovement__m_getSpeedBasicDecimal_0 (this)
    returning i64
    let this = (jI this)
    return (BasicConstantVelocityMovement__uget_speedBasicDecimal this)

