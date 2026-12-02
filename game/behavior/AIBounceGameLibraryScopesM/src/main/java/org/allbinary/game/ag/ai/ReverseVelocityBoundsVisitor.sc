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
# jpackage org.allbinary.game.ag.ai
# jclass ReverseVelocityBoundsVisitor extends Object implements BoundsVisitorInterface
# jfield ReverseVelocityBoundsVisitor logUtil velocityInterface layerInterface
global ReverseVelocityBoundsVisitor__sinit = 0:i64
# jsig ReverseVelocityBoundsVisitor__clinit -> i64
fn ReverseVelocityBoundsVisitor__clinit ()
    returning i64
    if ((deref ReverseVelocityBoundsVisitor__sinit) != 0:i64)
        return 0:i64
    ReverseVelocityBoundsVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ReverseVelocityBoundsVisitor__initFields i64 -> i64
fn ReverseVelocityBoundsVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (ReverseVelocityBoundsVisitor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReverseVelocityBoundsVisitor__init_1 i64 i64 -> i64
fn ReverseVelocityBoundsVisitor__init_1 (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReverseVelocityBoundsVisitor__initFields this)
    (ReverseVelocityBoundsVisitor__uset_layerInterface this (deref l_layerInterface))
    local l_velocityInterfaceCompositeInterface : i64 = (deref l_layerInterface)
    (ReverseVelocityBoundsVisitor__uset_velocityInterface this (jm_getVelocityProperties_0 (deref l_velocityInterfaceCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReverseVelocityBoundsVisitor__new_1 i64 -> i64
fn ReverseVelocityBoundsVisitor__new_1 (p_layerInterface)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    (ReverseVelocityBoundsVisitor__clinit)
    local this : i64 = (jnew (deref jcid_ReverseVelocityBoundsVisitor) (deref jsize_ReverseVelocityBoundsVisitor))
    (ReverseVelocityBoundsVisitor__init_1 (deref this) p_layerInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ReverseVelocityBoundsVisitor__m_getX_0 i64 -> i64
fn ReverseVelocityBoundsVisitor__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getXP_0 (ReverseVelocityBoundsVisitor__uget_layerInterface this))
# jsig ReverseVelocityBoundsVisitor__m_getY_0 i64 -> i64
fn ReverseVelocityBoundsVisitor__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getYP_0 (ReverseVelocityBoundsVisitor__uget_layerInterface this))
# jsig ReverseVelocityBoundsVisitor__m_minX_0 i64 -> i64
fn ReverseVelocityBoundsVisitor__m_minX_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getUnscaled_0 (jm_getVelocityXBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this))) < 0:i64)))
        (jm_multiplyint_1__hI (jm_getVelocityXBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this)) -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ReverseVelocityBoundsVisitor__m_maxX_0 i64 -> i64
fn ReverseVelocityBoundsVisitor__m_maxX_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getUnscaled_0 (jm_getVelocityXBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this))) > 0:i64)))
        (jm_multiplyint_1__hI (jm_getVelocityXBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this)) -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ReverseVelocityBoundsVisitor__m_minY_0 i64 -> i64
fn ReverseVelocityBoundsVisitor__m_minY_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this))) < 0:i64)))
        (jm_multiplyint_1__hI (jm_getVelocityYBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this)) -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ReverseVelocityBoundsVisitor__m_maxY_0 i64 -> i64
fn ReverseVelocityBoundsVisitor__m_maxY_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this))) > 0:i64)))
        (jm_multiplyint_1__hI (jm_getVelocityYBasicDecimalP_0 (ReverseVelocityBoundsVisitor__uget_velocityInterface this)) -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

