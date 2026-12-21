#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.game.behavior.topview
# jclass TopViewGameLayerBehavior extends GameLayerBehavior
# jfield TopViewGameLayerBehavior maxGravityActionIndex isJumpAction isJumpOver isFallingWithoutJumpAttempt gravityActionIndex
global TopViewGameLayerBehavior__sinit = 0:i64
# jsig TopViewGameLayerBehavior__clinit -> i64
fn TopViewGameLayerBehavior__clinit ()
    returning i64
    if ((deref TopViewGameLayerBehavior__sinit) != 0:i64)
        return 0:i64
    TopViewGameLayerBehavior__sinit = 1:i64
    (GameLayerBehavior__clinit)
    return 0:i64
# jsig TopViewGameLayerBehavior__initFields i64 -> i64
fn TopViewGameLayerBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (TopViewGameLayerBehavior__uset_isJumpAction this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TopViewGameLayerBehavior__uset_isJumpOver this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TopViewGameLayerBehavior__uset_isFallingWithoutJumpAttempt this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TopViewGameLayerBehavior__uset_gravityActionIndex this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TopViewGameLayerBehavior__init_1 i64 i64 -> i64
fn TopViewGameLayerBehavior__init_1 (this p_maxGravityActionIndex)
    returning i64
    let this = (jI this)
    let p_maxGravityActionIndex = (jI p_maxGravityActionIndex)
    local l_maxGravityActionIndex : i64 = p_maxGravityActionIndex
    (GameLayerBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TopViewGameLayerBehavior__initFields this)
    (TopViewGameLayerBehavior__uset_maxGravityActionIndex this (deref l_maxGravityActionIndex))
    return 0:i64
# jsig TopViewGameLayerBehavior__new_1 i64 -> i64
fn TopViewGameLayerBehavior__new_1 (p_maxGravityActionIndex)
    returning i64
    let p_maxGravityActionIndex = (jI p_maxGravityActionIndex)
    (TopViewGameLayerBehavior__clinit)
    local this : i64 = (jnew (deref jcid_TopViewGameLayerBehavior) (deref jsize_TopViewGameLayerBehavior))
    (TopViewGameLayerBehavior__init_1 (deref this) p_maxGravityActionIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TopViewGameLayerBehavior__m_gravity_0 i64 -> i64
fn TopViewGameLayerBehavior__m_gravity_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((TopViewGameLayerBehavior__uget_gravityActionIndex this) == 0:i64)))
        (TopViewGameLayerBehavior__uset_gravityActionIndex this (ji ((TopViewGameLayerBehavior__uget_gravityActionIndex this) + 1:i64)))
        (TopViewGameLayerBehavior__uset_isFallingWithoutJumpAttempt this 1:i64)
        _;
    return 0:i64
# jsig TopViewGameLayerBehavior__m_land_1__pO__xVelocityProperties i64 i64 -> i64
fn TopViewGameLayerBehavior__m_land_1__pO__xVelocityProperties (this p_velocityProperties)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    local l_velocityProperties : i64 = p_velocityProperties
    (jm_setint_1__hI (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_landReset_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TopViewGameLayerBehavior__m_landReset_0 i64 -> i64
fn TopViewGameLayerBehavior__m_landReset_0 (this)
    returning i64
    let this = (jI this)
    (TopViewGameLayerBehavior__uset_gravityActionIndex this 0:i64)
    (TopViewGameLayerBehavior__uset_isFallingWithoutJumpAttempt this 0:i64)
    (TopViewGameLayerBehavior__uset_isJumpAction this 1:i64)
    (TopViewGameLayerBehavior__uset_isJumpOver this 0:i64)
    return 0:i64
# jsig TopViewGameLayerBehavior__m_up_4__pOOOI__xVelocityProperties_BasicAccelerationProperties_InitialJumpBehavior_int i64 i64 i64 i64 i64 -> i64
fn TopViewGameLayerBehavior__m_up_4__pOOOI__xVelocityProperties_BasicAccelerationProperties_InitialJumpBehavior_int (this p_velocityProperties p_acceleration p_jumpBehavior p_accelerationMultiplier)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_acceleration = (jI p_acceleration)
    let p_jumpBehavior = (jI p_jumpBehavior)
    let p_accelerationMultiplier = (jI p_accelerationMultiplier)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_acceleration : i64 = p_acceleration
    local l_jumpBehavior : i64 = p_jumpBehavior
    local l_accelerationMultiplier : i64 = p_accelerationMultiplier
    if (jt (jnot (TopViewGameLayerBehavior__uget_isJumpOver this)))
        if (jt (jb ((TopViewGameLayerBehavior__uget_gravityActionIndex this) < (TopViewGameLayerBehavior__uget_maxGravityActionIndex this))))
            local l_acceleration2 : i64 = (ji ((ji (0:i64 - (jm_getForward_0 (deref l_acceleration)))) * (deref l_accelerationMultiplier)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_addint_1__hI (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties)) (deref l_acceleration2))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_limitXYToForwardAndReverseMaxVelocity_0 (deref l_velocityProperties))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (TopViewGameLayerBehavior__uset_gravityActionIndex this (ji ((TopViewGameLayerBehavior__uget_gravityActionIndex this) + 1:i64)))
            _;
        else
            _;
        _;
    else
        _;
    if (jt (TopViewGameLayerBehavior__uget_isJumpAction this))
        (jm_process_0 (deref l_jumpBehavior))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TopViewGameLayerBehavior__uset_isJumpAction this 0:i64)
        _;
    return 0:i64
# jsig TopViewGameLayerBehavior__m_inputFrames_1__pO__xVelocityProperties i64 i64 -> i64
fn TopViewGameLayerBehavior__m_inputFrames_1__pO__xVelocityProperties (this p_velocityProperties)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    local l_velocityProperties : i64 = p_velocityProperties
    if (jt (jb ((jt (jb ((TopViewGameLayerBehavior__uget_gravityActionIndex this) > 0:i64))) and (jt (jb ((jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))) > 0:i64))))))
        (TopViewGameLayerBehavior__uset_isJumpOver this 1:i64)
        _;
    return 0:i64

