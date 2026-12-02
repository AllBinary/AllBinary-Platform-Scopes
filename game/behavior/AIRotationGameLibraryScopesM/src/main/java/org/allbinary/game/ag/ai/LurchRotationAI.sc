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
# jclass LurchRotationAI extends LurchAI
# jfield LurchRotationAI rotationAnimationInterface
global LurchRotationAI__sinit = 0:i64
# jsig LurchRotationAI__clinit -> i64
fn LurchRotationAI__clinit ()
    returning i64
    if ((deref LurchRotationAI__sinit) != 0:i64)
        return 0:i64
    LurchRotationAI__sinit = 1:i64
    (LurchAI__clinit)
    return 0:i64
# jsig LurchRotationAI__initFields i64 -> i64
fn LurchRotationAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LurchRotationAI__init_2 i64 i64 i64 -> i64
fn LurchRotationAI__init_2 (this p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (LurchAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LurchRotationAI__initFields this)
    local l_rotationAnimationInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LurchRotationAI__uset_rotationAnimationInterface this (jm_getRotationAnimationInterface_0 (deref l_rotationAnimationInterfaceCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LurchRotationAI__new_2 i64 i64 -> i64
fn LurchRotationAI__new_2 (p_ownerLayerInterface p_gameInput)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (LurchRotationAI__clinit)
    local this : i64 = (jnew (deref jcid_LurchRotationAI) (deref jsize_LurchRotationAI))
    (LurchRotationAI__init_2 (deref this) p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LurchRotationAI__m_reverse_0 i64 -> i64
fn LurchRotationAI__m_reverse_0 (this)
    returning i64
    let this = (jI this)
    (LurchAI__m_reverse_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LurchRotationAI__m_update_0 i64 -> i64
fn LurchRotationAI__m_update_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((LurchRotationAI__uget_currentRelativeAngle this) == 0:i64)))
        local l_rotationAnimationInterface : i64 = (LurchRotationAI__uget_rotationAnimationInterface this)
        local l_angleIncrementInfo : i64 = (jm_getAngleIncrementInfo_0 (jm_getAngleInfoP_0 (deref l_rotationAnimationInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rotationAnimationInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setFrame_1__hI (deref l_rotationAnimationInterfaceCompositeInterface) (jm_intValue_0 (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((LurchRotationAI__uget_currentRelativeAngle this) == 180:i64)))
            local l_rotationAnimationInterface : i64 = (LurchRotationAI__uget_rotationAnimationInterface this)
            local l_angleIncrementInfo : i64 = (jm_getAngleIncrementInfo_0 (jm_getAngleInfoP_0 (deref l_rotationAnimationInterface)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_rotationAnimationInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setFrame_1__hI (deref l_rotationAnimationInterfaceCompositeInterface) (jm_intValue_0 (jgetf_LEFT_FRAME (deref l_angleIncrementInfo))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

