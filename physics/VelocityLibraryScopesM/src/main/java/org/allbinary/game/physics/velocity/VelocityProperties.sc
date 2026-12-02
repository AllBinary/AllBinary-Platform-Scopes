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
# jclass VelocityProperties extends BasicVelocityProperties implements VelocityInterface
# jfield VelocityProperties maxForwardVelocity maxReverseVelocity
global VelocityProperties__sinit = 0:i64
global VelocityProperties__sv_NULL_VELOCITY_PROPERTIES = 0:i64
# jsig VelocityProperties__sget_NULL_VELOCITY_PROPERTIES -> i64
fn VelocityProperties__sget_NULL_VELOCITY_PROPERTIES ()
    returning i64
    (VelocityProperties__clinit)
    return (deref VelocityProperties__sv_NULL_VELOCITY_PROPERTIES)
# jsig VelocityProperties__sset_NULL_VELOCITY_PROPERTIES i64 -> i64
fn VelocityProperties__sset_NULL_VELOCITY_PROPERTIES (v)
    returning i64
    let v = (jI v)
    (VelocityProperties__clinit)
    VelocityProperties__sv_NULL_VELOCITY_PROPERTIES = v
    return v
# jsig VelocityProperties__clinit -> i64
fn VelocityProperties__clinit ()
    returning i64
    if ((deref VelocityProperties__sinit) != 0:i64)
        return 0:i64
    VelocityProperties__sinit = 1:i64
    (BasicVelocityProperties__clinit)
    VelocityProperties__sv_NULL_VELOCITY_PROPERTIES = (VelocityProperties__new_2 0:i64 0:i64)
    return 0:i64
# jsig VelocityProperties__initFields i64 -> i64
fn VelocityProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VelocityProperties__init_2 i64 i64 i64 -> i64
fn VelocityProperties__init_2 (this p_maxForwardVelocity p_maxReverseVelocity)
    returning i64
    let this = (jI this)
    let p_maxForwardVelocity = (jI p_maxForwardVelocity)
    let p_maxReverseVelocity = (jI p_maxReverseVelocity)
    local l_maxForwardVelocity : i64 = p_maxForwardVelocity
    local l_maxReverseVelocity : i64 = p_maxReverseVelocity
    (BasicVelocityProperties__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityProperties__initFields this)
    (jm_setMaxForwardVelocity_1__hI this (deref l_maxForwardVelocity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxReverseVelocity_1__hI this (deref l_maxReverseVelocity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__new_2 i64 i64 -> i64
fn VelocityProperties__new_2 (p_maxForwardVelocity p_maxReverseVelocity)
    returning i64
    let p_maxForwardVelocity = (jI p_maxForwardVelocity)
    let p_maxReverseVelocity = (jI p_maxReverseVelocity)
    (VelocityProperties__clinit)
    local this : i64 = (jnew (deref jcid_VelocityProperties) (deref jsize_VelocityProperties))
    (VelocityProperties__init_2 (deref this) p_maxForwardVelocity p_maxReverseVelocity)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VelocityProperties__m_getMaxForwardVelocity_0 i64 -> i64
fn VelocityProperties__m_getMaxForwardVelocity_0 (this)
    returning i64
    let this = (jI this)
    return (VelocityProperties__uget_maxForwardVelocity this)
# jsig VelocityProperties__m_setMaxForwardVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_setMaxForwardVelocity_1__pI (this p_maxForwardVelocity)
    returning i64
    let this = (jI this)
    let p_maxForwardVelocity = (jI p_maxForwardVelocity)
    local l_maxForwardVelocity : i64 = p_maxForwardVelocity
    (VelocityProperties__uset_maxForwardVelocity this (deref l_maxForwardVelocity))
    return 0:i64
# jsig VelocityProperties__m_getMaxReverseVelocity_0 i64 -> i64
fn VelocityProperties__m_getMaxReverseVelocity_0 (this)
    returning i64
    let this = (jI this)
    return (VelocityProperties__uget_maxReverseVelocity this)
# jsig VelocityProperties__m_setMaxReverseVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_setMaxReverseVelocity_1__pI (this p_maxReverseVelocity)
    returning i64
    let this = (jI this)
    let p_maxReverseVelocity = (jI p_maxReverseVelocity)
    local l_maxReverseVelocity : i64 = p_maxReverseVelocity
    (VelocityProperties__uset_maxReverseVelocity this (deref l_maxReverseVelocity))
    return 0:i64
# jsig VelocityProperties__m_limitMaxXYForwardVelocity_0 i64 -> i64
fn VelocityProperties__m_limitMaxXYForwardVelocity_0 (this)
    returning i64
    let this = (jI this)
    (jm_limitMaxXYVelocity_1__hI this (jm_getMaxForwardVelocity_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxXYReverseVelocity_0 i64 -> i64
fn VelocityProperties__m_limitMaxXYReverseVelocity_0 (this)
    returning i64
    let this = (jI this)
    (jm_limitMaxXYVelocity_1__hI this (jm_getMaxReverseVelocity_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxYForwardVelocity_0 i64 -> i64
fn VelocityProperties__m_limitMaxYForwardVelocity_0 (this)
    returning i64
    let this = (jI this)
    (jm_limitMaxYVelocity_1__hI this (jm_getMaxForwardVelocity_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxYReverseVelocity_0 i64 -> i64
fn VelocityProperties__m_limitMaxYReverseVelocity_0 (this)
    returning i64
    let this = (jI this)
    (jm_limitMaxYVelocity_1__hI this (jm_getMaxReverseVelocity_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxXForwardVelocity_0 i64 -> i64
fn VelocityProperties__m_limitMaxXForwardVelocity_0 (this)
    returning i64
    let this = (jI this)
    (jm_limitMaxXVelocity_1__hI this (jm_getMaxForwardVelocity_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxXReverseVelocity_0 i64 -> i64
fn VelocityProperties__m_limitMaxXReverseVelocity_0 (this)
    returning i64
    let this = (jI this)
    (jm_limitMaxXVelocity_1__hI this (jm_getMaxReverseVelocity_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_isOverXYMaxForwardVelocity_0 i64 -> i64
fn VelocityProperties__m_isOverXYMaxForwardVelocity_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isOverXYMaxVelocity_1__hI this (jm_getMaxForwardVelocity_0 this))
# jsig VelocityProperties__m_isOverXYMaxReverseVelocity_0 i64 -> i64
fn VelocityProperties__m_isOverXYMaxReverseVelocity_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isOverXYMaxVelocity_1__hI this (jm_getMaxReverseVelocity_0 this))
# jsig VelocityProperties__m_limitXYToForwardAndReverseMaxVelocity_0 i64 -> i64
fn VelocityProperties__m_limitXYToForwardAndReverseMaxVelocity_0 (this)
    returning i64
    let this = (jI this)
    (jm_limitMaxXYForwardVelocity_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_limitMaxXYReverseVelocity_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxXYVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_limitMaxXYVelocity_1__pI (this p_maxVelocity)
    returning i64
    let this = (jI this)
    let p_maxVelocity = (jI p_maxVelocity)
    local l_maxVelocity : i64 = p_maxVelocity
    (jm_limitMaxXVelocity_1__hI this (deref l_maxVelocity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_limitMaxYVelocity_1__hI this (deref l_maxVelocity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxPositiveYVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_limitMaxPositiveYVelocity_1__pI (this p_maxVelocity)
    returning i64
    let this = (jI this)
    let p_maxVelocity = (jI p_maxVelocity)
    local l_maxVelocity : i64 = p_maxVelocity
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityYBasicDecimal this)) > (deref l_maxVelocity))))
        (jm_setint_1__hI (VelocityProperties__uget_velocityYBasicDecimal this) (deref l_maxVelocity))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VelocityProperties__m_limitMaxNegativeYVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_limitMaxNegativeYVelocity_1__pI (this p_maxVelocity)
    returning i64
    let this = (jI this)
    let p_maxVelocity = (jI p_maxVelocity)
    local l_maxVelocity : i64 = p_maxVelocity
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityYBasicDecimal this)) < (ji (0:i64 - (deref l_maxVelocity))))))
        (jm_setint_1__hI (VelocityProperties__uget_velocityYBasicDecimal this) (ji (0:i64 - (deref l_maxVelocity))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VelocityProperties__m_limitMaxYVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_limitMaxYVelocity_1__pI (this p_maxVelocity)
    returning i64
    let this = (jI this)
    let p_maxVelocity = (jI p_maxVelocity)
    local l_maxVelocity : i64 = p_maxVelocity
    (jm_limitMaxPositiveYVelocity_1__hI this (deref l_maxVelocity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_limitMaxNegativeYVelocity_1__hI this (deref l_maxVelocity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_limitMaxXVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_limitMaxXVelocity_1__pI (this p_maxVelocity)
    returning i64
    let this = (jI this)
    let p_maxVelocity = (jI p_maxVelocity)
    local l_maxVelocity : i64 = p_maxVelocity
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityXBasicDecimal this)) > (deref l_maxVelocity))))
        (jm_setint_1__hI (VelocityProperties__uget_velocityXBasicDecimal this) (deref l_maxVelocity))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityXBasicDecimal this)) < (ji (0:i64 - (deref l_maxVelocity))))))
        (jm_setint_1__hI (VelocityProperties__uget_velocityXBasicDecimal this) (ji (0:i64 - (deref l_maxVelocity))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VelocityProperties__m_isOverXYMaxVelocity_1__pI i64 i64 -> i64
fn VelocityProperties__m_isOverXYMaxVelocity_1__pI (this p_maxVelocity)
    returning i64
    let this = (jI this)
    let p_maxVelocity = (jI p_maxVelocity)
    local l_maxVelocity : i64 = p_maxVelocity
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityXBasicDecimal this)) > (deref l_maxVelocity))))
        return 1:i64
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityXBasicDecimal this)) < (ji (0:i64 - (deref l_maxVelocity))))))
        return 1:i64
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityYBasicDecimal this)) > (deref l_maxVelocity))))
        return 1:i64
    if (jt (jb ((jm_getUnscaled_0 (VelocityProperties__uget_velocityYBasicDecimal this)) < (ji (0:i64 - (deref l_maxVelocity))))))
        return 1:i64
    return 0:i64
# jsig VelocityProperties__m_setVelocityi_3__pLII i64 i64 i64 i64 -> i64
fn VelocityProperties__m_setVelocityi_3__pLII (this p_magnitude p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    (BasicVelocityProperties__m_setVelocityi_3__hLII this (deref l_magnitude) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_limitXYToForwardAndReverseMaxVelocity_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityProperties__m_addVelocityi_3__pLII i64 i64 i64 i64 -> i64
fn VelocityProperties__m_addVelocityi_3__pLII (this p_magnitude p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    (BasicVelocityProperties__m_addVelocityi_3__hLII this (deref l_magnitude) (deref l_angle) (deref l_otherAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_limitXYToForwardAndReverseMaxVelocity_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

