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
# jpackage org.allbinary.game.physics.velocity
# jclass BasicVelocityProperties extends Object implements BasicVelocityInterface
# jfield BasicVelocityProperties logUtil velocityXBasicDecimal velocityYBasicDecimal velocityZBasicDecimal axisMathVectorUtil directionUtil
global BasicVelocityProperties__sinit = 0:i64
# jsig BasicVelocityProperties__clinit -> i64
fn BasicVelocityProperties__clinit ()
    returning i64
    if ((deref BasicVelocityProperties__sinit) != 0:i64)
        return 0:i64
    BasicVelocityProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicVelocityProperties__initFields i64 -> i64
fn BasicVelocityProperties__initFields (this)
    returning i64
    let this = (jI this)
    (BasicVelocityProperties__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicVelocityProperties__uset_axisMathVectorUtil this (AxisMathVectorUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicVelocityProperties__uset_directionUtil this (DirectionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__init_0 i64 -> i64
fn BasicVelocityProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicVelocityProperties__initFields this)
    (BasicVelocityProperties__uset_velocityXBasicDecimal this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicVelocityProperties__uset_velocityYBasicDecimal this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicVelocityProperties__uset_velocityZBasicDecimal this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__new_0 -> i64
fn BasicVelocityProperties__new_0 ()
    returning i64
    (BasicVelocityProperties__clinit)
    local this : i64 = (jnew (deref jcid_BasicVelocityProperties) (deref jsize_BasicVelocityProperties))
    (BasicVelocityProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicVelocityProperties__m_zero_0 i64 -> i64
fn BasicVelocityProperties__m_zero_0 (this)
    returning i64
    let this = (jI this)
    (jm_setint_1__hI (BasicVelocityProperties__uget_velocityXBasicDecimal this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (BasicVelocityProperties__uget_velocityYBasicDecimal this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setint_1__hI (BasicVelocityProperties__uget_velocityZBasicDecimal this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_getVelocityXBasicDecimalP_0 i64 -> i64
fn BasicVelocityProperties__m_getVelocityXBasicDecimalP_0 (this)
    returning i64
    let this = (jI this)
    return (BasicVelocityProperties__uget_velocityXBasicDecimal this)
# jsig BasicVelocityProperties__m_getVelocityYBasicDecimalP_0 i64 -> i64
fn BasicVelocityProperties__m_getVelocityYBasicDecimalP_0 (this)
    returning i64
    let this = (jI this)
    return (BasicVelocityProperties__uget_velocityYBasicDecimal this)
# jsig BasicVelocityProperties__m_getVelocityZBasicDecimalP_0 i64 -> i64
fn BasicVelocityProperties__m_getVelocityZBasicDecimalP_0 (this)
    returning i64
    let this = (jI this)
    return (BasicVelocityProperties__uget_velocityZBasicDecimal this)
# jsig BasicVelocityProperties__m_setVelocityWithBigDecimalAndDirection_3__pOOO__xBasicDecimal_Direction_Direction i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_setVelocityWithBigDecimalAndDirection_3__pOOO__xBasicDecimal_Direction_Direction (this p_magnitudeBasicDecimal p_direction p_otherDirection)
    returning i64
    let this = (jI this)
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_direction = (jI p_direction)
    let p_otherDirection = (jI p_otherDirection)
    local l_magnitudeBasicDecimal : i64 = p_magnitudeBasicDecimal
    local l_direction : i64 = p_direction
    local l_otherDirection : i64 = p_otherDirection
    local l_angle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_otherAngle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_otherDirection))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVelocityWithBigDecimal_3__hOOO__xBasicDecimal_Angle_Angle this (deref l_magnitudeBasicDecimal) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_setVelocityWithDirection_3__pLOO__xlong_Direction_Direction i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_setVelocityWithDirection_3__pLOO__xlong_Direction_Direction (this p_magnitude p_direction p_otherDirection)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_direction = (jI p_direction)
    let p_otherDirection = (jI p_otherDirection)
    local l_magnitude : i64 = p_magnitude
    local l_direction : i64 = p_direction
    local l_otherDirection : i64 = p_otherDirection
    local l_angle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_otherAngle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_otherDirection))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVelocity_3__hLOO__xlong_Angle_Angle this (deref l_magnitude) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_addVelocityWithBigDecimalAndDirection_3__pOOO__xBasicDecimal_Direction_Direction i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_addVelocityWithBigDecimalAndDirection_3__pOOO__xBasicDecimal_Direction_Direction (this p_magnitudeBasicDecimal p_direction p_otherDirection)
    returning i64
    let this = (jI this)
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_direction = (jI p_direction)
    let p_otherDirection = (jI p_otherDirection)
    local l_magnitudeBasicDecimal : i64 = p_magnitudeBasicDecimal
    local l_direction : i64 = p_direction
    local l_otherDirection : i64 = p_otherDirection
    local l_angle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_otherAngle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_otherDirection))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addVelocityWithBigDecimal_3__hOOO__xBasicDecimal_Angle_Angle this (deref l_magnitudeBasicDecimal) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_addVelocityWithDirection_3__pLOO__xlong_Direction_Direction i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_addVelocityWithDirection_3__pLOO__xlong_Direction_Direction (this p_magnitude p_direction p_otherDirection)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_direction = (jI p_direction)
    let p_otherDirection = (jI p_otherDirection)
    local l_magnitude : i64 = p_magnitude
    local l_direction : i64 = p_direction
    local l_otherDirection : i64 = p_otherDirection
    local l_angle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_otherAngle : i64 = (jm_getAngle_1__hO__xDirection (BasicVelocityProperties__uget_directionUtil this) (deref l_otherDirection))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addVelocity_3__hLOO__xlong_Angle_Angle this (deref l_magnitude) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_setVelocityWithBigDecimal_3__pOOO__xBasicDecimal_Angle_Angle i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_setVelocityWithBigDecimal_3__pOOO__xBasicDecimal_Angle_Angle (this p_magnitudeBasicDecimal p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitudeBasicDecimal : i64 = p_magnitudeBasicDecimal
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_magnitude : i64 = (jm_getUnscaled_0 (deref l_magnitudeBasicDecimal))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVelocity_3__hLOO__xlong_Angle_Angle this (deref l_magnitude) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_addVelocityWithBigDecimal_3__pOOO__xBasicDecimal_Angle_Angle i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_addVelocityWithBigDecimal_3__pOOO__xBasicDecimal_Angle_Angle (this p_magnitudeBasicDecimal p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitudeBasicDecimal : i64 = p_magnitudeBasicDecimal
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_magnitude : i64 = (jm_getUnscaled_0 (deref l_magnitudeBasicDecimal))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addVelocity_3__hLOO__xlong_Angle_Angle this (deref l_magnitude) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_setVelocity_3__pLOO__xlong_Angle_Angle i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_setVelocity_3__pLOO__xlong_Angle_Angle (this p_magnitude p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    (jm_setVelocityi_3__hLII this (deref l_magnitude) (jm_getValue_0 (deref l_angle)) (jm_getValue_0 (deref l_otherAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_addVelocity_3__pLOO__xlong_Angle_Angle i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_addVelocity_3__pLOO__xlong_Angle_Angle (this p_magnitude p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    (jm_addVelocityi_3__hLII this (deref l_magnitude) (jm_getValue_0 (deref l_angle)) (jm_getValue_0 (deref l_otherAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_setVelocityi_3__pLII i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_setVelocityi_3__pLII (this p_magnitude p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_xVector : i64 = (jldiv (jm_calculateX_2__hLI (BasicVelocityProperties__uget_axisMathVectorUtil this) (deref l_magnitude) (deref l_angle)) (jm_getScaledFactorValue_0 (BasicVelocityProperties__uget_velocityXBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yVector : i64 = (jldiv (jm_calculateY_2__hLI (BasicVelocityProperties__uget_axisMathVectorUtil this) (deref l_magnitude) (deref l_angle)) (jm_getScaledFactorValue_0 (BasicVelocityProperties__uget_velocityYBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_zVector : i64 = (jldiv (jm_calculateZ_2__hLI (BasicVelocityProperties__uget_axisMathVectorUtil this) (deref l_magnitude) (deref l_otherAngle)) (jm_getScaledFactorValue_0 (BasicVelocityProperties__uget_velocityZBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setlong_1__hL (BasicVelocityProperties__uget_velocityXBasicDecimal this) (deref l_xVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setlong_1__hL (BasicVelocityProperties__uget_velocityYBasicDecimal this) (deref l_yVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setlong_1__hL (BasicVelocityProperties__uget_velocityZBasicDecimal this) (deref l_zVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_addVelocityi_3__pLII i64 i64 i64 i64 -> i64
fn BasicVelocityProperties__m_addVelocityi_3__pLII (this p_magnitude p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    local l_xVector : i64 = (jldiv (jm_calculateX_2__hLI (BasicVelocityProperties__uget_axisMathVectorUtil this) (deref l_magnitude) (deref l_angle)) (jm_getScaledFactorValue_0 (BasicVelocityProperties__uget_velocityXBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yVector : i64 = (jldiv (jm_calculateY_2__hLI (BasicVelocityProperties__uget_axisMathVectorUtil this) (deref l_magnitude) (deref l_angle)) (jm_getScaledFactorValue_0 (BasicVelocityProperties__uget_velocityYBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_zVector : i64 = (jldiv (jm_calculateZ_2__hLI (BasicVelocityProperties__uget_axisMathVectorUtil this) (deref l_magnitude) (deref l_otherAngle)) (jm_getScaledFactorValue_0 (BasicVelocityProperties__uget_velocityZBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addlong_1__hL (BasicVelocityProperties__uget_velocityXBasicDecimal this) (deref l_xVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addlong_1__hL (BasicVelocityProperties__uget_velocityYBasicDecimal this) (deref l_yVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addlong_1__hL (BasicVelocityProperties__uget_velocityZBasicDecimal this) (deref l_zVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicVelocityProperties__m_toString_0 i64 -> i64
fn BasicVelocityProperties__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_positionStrings : i64 = (PositionStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Velocity "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_X_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (BasicVelocityProperties__uget_velocityXBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Y_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (BasicVelocityProperties__uget_velocityYBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Z_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (BasicVelocityProperties__uget_velocityZBasicDecimal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

