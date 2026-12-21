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
# jclass DragVelocityBehavior extends VelocityBehaviorBase
global DragVelocityBehavior__sinit = 0:i64
global DragVelocityBehavior__sv_instance = 0:i64
# jsig DragVelocityBehavior__sget_instance -> i64
fn DragVelocityBehavior__sget_instance ()
    returning i64
    (DragVelocityBehavior__clinit)
    return (deref DragVelocityBehavior__sv_instance)
# jsig DragVelocityBehavior__sset_instance i64 -> i64
fn DragVelocityBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (DragVelocityBehavior__clinit)
    DragVelocityBehavior__sv_instance = v
    return v
# jsig DragVelocityBehavior__clinit -> i64
fn DragVelocityBehavior__clinit ()
    returning i64
    if ((deref DragVelocityBehavior__sinit) != 0:i64)
        return 0:i64
    DragVelocityBehavior__sinit = 1:i64
    (VelocityBehaviorBase__clinit)
    DragVelocityBehavior__sv_instance = (DragVelocityBehavior__new_0)
    return 0:i64
# jsig DragVelocityBehavior__initFields i64 -> i64
fn DragVelocityBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DragVelocityBehavior__init_0 i64 -> i64
fn DragVelocityBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (VelocityBehaviorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DragVelocityBehavior__initFields this)
# jsig DragVelocityBehavior__new_0 -> i64
fn DragVelocityBehavior__new_0 ()
    returning i64
    (DragVelocityBehavior__clinit)
    local this : i64 = (jnew (deref jcid_DragVelocityBehavior) (deref jsize_DragVelocityBehavior))
    (DragVelocityBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DragVelocityBehavior__m_reduce_3__pOII__xBasicVelocityProperties_int_int i64 i64 i64 i64 -> i64
fn DragVelocityBehavior__m_reduce_3__pOII__xBasicVelocityProperties_int_int (this p_velocityProperties p_nominator p_denominator)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_nominator = (jI p_nominator)
    let p_denominator = (jI p_denominator)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_nominator : i64 = p_nominator
    local l_denominator : i64 = p_denominator
    if (jt (jb ((jm_getUnscaled_0 (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties))) != 0:i64)))
        local l_basicDecimal : i64 = (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_multiplyint_1__hI (deref l_basicDecimal) (deref l_nominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_divideint_1__hI (deref l_basicDecimal) (deref l_denominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))) != 0:i64)))
        local l_basicDecimal : i64 = (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_multiplyint_1__hI (deref l_basicDecimal) (deref l_nominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_divideint_1__hI (deref l_basicDecimal) (deref l_denominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DragVelocityBehavior__m_reduceX_3__pOII__xBasicVelocityProperties_int_int i64 i64 i64 i64 -> i64
fn DragVelocityBehavior__m_reduceX_3__pOII__xBasicVelocityProperties_int_int (this p_velocityProperties p_nominator p_denominator)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_nominator = (jI p_nominator)
    let p_denominator = (jI p_denominator)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_nominator : i64 = p_nominator
    local l_denominator : i64 = p_denominator
    local l_basicDecimal : i64 = (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getUnscaled_0 (deref l_basicDecimal)) != 0:i64)))
        (jm_multiplyint_1__hI (deref l_basicDecimal) (deref l_nominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_divideint_1__hI (deref l_basicDecimal) (deref l_denominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DragVelocityBehavior__m_reduceY_3__pOII__xBasicVelocityProperties_int_int i64 i64 i64 i64 -> i64
fn DragVelocityBehavior__m_reduceY_3__pOII__xBasicVelocityProperties_int_int (this p_velocityProperties p_nominator p_denominator)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_nominator = (jI p_nominator)
    let p_denominator = (jI p_denominator)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_nominator : i64 = p_nominator
    local l_denominator : i64 = p_denominator
    if (jt (jb ((jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))) != 0:i64)))
        local l_basicDecimal : i64 = (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_multiplyint_1__hI (deref l_basicDecimal) (deref l_nominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_divideint_1__hI (deref l_basicDecimal) (deref l_denominator))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

