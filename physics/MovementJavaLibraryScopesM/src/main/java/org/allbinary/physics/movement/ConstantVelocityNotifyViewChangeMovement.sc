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
# jclass ConstantVelocityNotifyViewChangeMovement extends Movement
# jfield ConstantVelocityNotifyViewChangeMovement basicVelocityProperties speedBasicDecimal axisMathVectorUtil
global ConstantVelocityNotifyViewChangeMovement__sinit = 0:i64
# jsig ConstantVelocityNotifyViewChangeMovement__clinit -> i64
fn ConstantVelocityNotifyViewChangeMovement__clinit ()
    returning i64
    if ((deref ConstantVelocityNotifyViewChangeMovement__sinit) != 0:i64)
        return 0:i64
    ConstantVelocityNotifyViewChangeMovement__sinit = 1:i64
    (Movement__clinit)
    return 0:i64
# jsig ConstantVelocityNotifyViewChangeMovement__initFields i64 -> i64
fn ConstantVelocityNotifyViewChangeMovement__initFields (this)
    returning i64
    let this = (jI this)
    (ConstantVelocityNotifyViewChangeMovement__uset_axisMathVectorUtil this (AxisMathVectorUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstantVelocityNotifyViewChangeMovement__init_0 i64 -> i64
fn ConstantVelocityNotifyViewChangeMovement__init_0 (this)
    returning i64
    let this = (jI this)
    (Movement__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ConstantVelocityNotifyViewChangeMovement__initFields this)
    (ConstantVelocityNotifyViewChangeMovement__uset_speedBasicDecimal this (BasicDecimal__sget_ZERO_BIGDECIMAL))
    (ConstantVelocityNotifyViewChangeMovement__uset_basicVelocityProperties this (BasicVelocityProperties__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstantVelocityNotifyViewChangeMovement__new_0 -> i64
fn ConstantVelocityNotifyViewChangeMovement__new_0 ()
    returning i64
    (ConstantVelocityNotifyViewChangeMovement__clinit)
    local this : i64 = (jnew (deref jcid_ConstantVelocityNotifyViewChangeMovement) (deref jsize_ConstantVelocityNotifyViewChangeMovement))
    (ConstantVelocityNotifyViewChangeMovement__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ConstantVelocityNotifyViewChangeMovement__m_init_3__pOII__xBasicDecimal_int_int i64 i64 i64 i64 -> i64
fn ConstantVelocityNotifyViewChangeMovement__m_init_3__pOII__xBasicDecimal_int_int (this p_speedBasicDecimal p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    (ConstantVelocityNotifyViewChangeMovement__uset_speedBasicDecimal this (deref l_speedBasicDecimal))
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVelocityWithBigDecimal_3__hOUU (ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties this) (deref l_speedBasicDecimal) (jm_getAt_1__hI (deref l_angleFactory) (deref l_angle)) (jm_getAt_1__hI (deref l_angleFactory) (deref l_otherAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstantVelocityNotifyViewChangeMovement__m_moveOutsideRadius_4__pOLII__xAllBinaryLayer_long_int_int i64 i64 i64 i64 i64 -> i64
fn ConstantVelocityNotifyViewChangeMovement__m_moveOutsideRadius_4__pOLII__xAllBinaryLayer_long_int_int (this p_layer p_radius p_angle p_otherAngle)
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
    local l_scaleFactorValue : i64 = (jm_getScaledFactorValue_0 (ConstantVelocityNotifyViewChangeMovement__uget_speedBasicDecimal this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xVector : i64 = (ji (jldiv (jm_calculateX_2__hLI (ConstantVelocityNotifyViewChangeMovement__uget_axisMathVectorUtil this) (deref l_radius) (deref l_angle)) (deref l_scaleFactorValue)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yVector : i64 = (ji (jldiv (jm_calculateY_2__hLI (ConstantVelocityNotifyViewChangeMovement__uget_axisMathVectorUtil this) (deref l_radius) (deref l_angle)) (deref l_scaleFactorValue)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_zVector : i64 = (ji (jldiv (jm_calculateZ_2__hLI (ConstantVelocityNotifyViewChangeMovement__uget_axisMathVectorUtil this) (deref l_radius) (deref l_otherAngle)) (deref l_scaleFactorValue)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_moveDXYZ_3__hIII (deref l_layer) (deref l_xVector) (deref l_yVector) (deref l_zVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstantVelocityNotifyViewChangeMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn ConstantVelocityNotifyViewChangeMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    local l_x : i64 = (jm_getScaled_0 (jm_getVelocityXBasicDecimalP_0 (ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getScaled_0 (jm_getVelocityYBasicDecimalP_0 (ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_z : i64 = (jm_getScaled_0 (jm_getVelocityZBasicDecimalP_0 (ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_moveDXYZ_3__hIII (deref l_layer) (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((deref l_x) != 0:i64))) or (jt (jb ((deref l_y) != 0:i64)))))) or (jt (jb ((deref l_z) != 0:i64))))))
        (jm_onViewPositionChangeEvent_0 (deref l_layer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ConstantVelocityNotifyViewChangeMovement__m_stop_0 i64 -> i64
fn ConstantVelocityNotifyViewChangeMovement__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (jm_zero_0 (ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

