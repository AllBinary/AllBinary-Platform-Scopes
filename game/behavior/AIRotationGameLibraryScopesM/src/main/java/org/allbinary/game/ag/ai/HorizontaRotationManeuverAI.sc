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
# jclass HorizontaRotationManeuverAI extends BasicAI implements ArtificialIntelligenceTransitionInterface
# jfield HorizontaRotationManeuverAI circularIndexUtil currentSpeedDivisor rotationAnimationInterface baseVelocityInterface velocityInterface
global HorizontaRotationManeuverAI__sinit = 0:i64
# jsig HorizontaRotationManeuverAI__clinit -> i64
fn HorizontaRotationManeuverAI__clinit ()
    returning i64
    if ((deref HorizontaRotationManeuverAI__sinit) != 0:i64)
        return 0:i64
    HorizontaRotationManeuverAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig HorizontaRotationManeuverAI__initFields i64 -> i64
fn HorizontaRotationManeuverAI__initFields (this)
    returning i64
    let this = (jI this)
    (HorizontaRotationManeuverAI__uset_circularIndexUtil this (CircularIndexUtil__s_createInstanceAt_2__hII 10:i64 (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontaRotationManeuverAI__uset_currentSpeedDivisor this 5:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HorizontaRotationManeuverAI__init_2 i64 i64 i64 -> i64
fn HorizontaRotationManeuverAI__init_2 (this p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontaRotationManeuverAI__initFields this)
    local l_rotationAnimationInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontaRotationManeuverAI__uset_rotationAnimationInterface this (jm_getRotationAnimationInterface_0 (deref l_rotationAnimationInterfaceCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_velocityInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontaRotationManeuverAI__uset_baseVelocityInterface this (jm_getVelocityProperties_0 (deref l_velocityInterfaceCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontaRotationManeuverAI__uset_velocityInterface this (HorizontaRotationManeuverAI__uget_baseVelocityInterface this))
    local l_rotationAnimationInterface : i64 = (HorizontaRotationManeuverAI__uget_rotationAnimationInterface this)
    local l_angleIncrementInfo : i64 = (jm_getAngleIncrementInfo_0 (jm_getAngleInfoP_0 (deref l_rotationAnimationInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrame_1__hI (deref l_rotationAnimationInterfaceCompositeInterface) (jm_intValue_0 (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HorizontaRotationManeuverAI__new_2 i64 i64 -> i64
fn HorizontaRotationManeuverAI__new_2 (p_ownerLayerInterface p_gameInput)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (HorizontaRotationManeuverAI__clinit)
    local this : i64 = (jnew (deref jcid_HorizontaRotationManeuverAI) (deref jsize_HorizontaRotationManeuverAI))
    (HorizontaRotationManeuverAI__init_2 (deref this) p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HorizontaRotationManeuverAI__m_transition_0 i64 -> i64
fn HorizontaRotationManeuverAI__m_transition_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimationInterface : i64 = (HorizontaRotationManeuverAI__uget_rotationAnimationInterface this)
    local l_angleIncrementInfo : i64 = (jm_getAngleIncrementInfo_0 (jm_getAngleInfoP_0 (deref l_rotationAnimationInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rotationAnimationInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrame_1__hI (deref l_rotationAnimationInterfaceCompositeInterface) (jm_intValue_0 (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allbinaryLayer : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPosition_3__hIII (deref l_allbinaryLayer) (jm_getXP_0 (deref l_allbinaryLayer)) 1:i64 (jm_getZP_0 (deref l_allbinaryLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HorizontaRotationManeuverAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn HorizontaRotationManeuverAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_rotationAnimationInterface : i64 = (HorizontaRotationManeuverAI__uget_rotationAnimationInterface this)
    local l_angleIncrementInfo : i64 = (jm_getAngleIncrementInfo_0 (jm_getAngleInfoP_0 (deref l_rotationAnimationInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_frame : i64 = (jm_getFrame_0 (HorizontaRotationManeuverAI__uget_rotationAnimationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((ji ((jm_getXP_0 (deref l_ownerLayerInterface)) - (jm_getWidth_0 (deref l_ownerLayerInterface)))) <= 0:i64))) and (jt (jb ((deref l_frame) == (jm_intValue_0 (jgetf_LEFT_FRAME (deref l_angleIncrementInfo)))))))))
        (jm_reverse_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drop_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((ji ((jm_getX2_0 (deref l_ownerLayerInterface)) + (jm_getWidth_0 (deref l_ownerLayerInterface)))) > (jm_getLastWidth_0 (deref l_displayInfo))))) and (jt (jb ((deref l_frame) == (jm_intValue_0 (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo)))))))))
        (jm_reverse_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_accelerate_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drop_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_index : i64 = (jm_getIndex_0 (HorizontaRotationManeuverAI__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jirem (deref l_index) (HorizontaRotationManeuverAI__uget_currentSpeedDivisor this)) == 0:i64))) and (jt (jb ((jirem (deref l_index) 2:i64) == 0:i64))))))
        (BasicAI__m_processKeyAI_1__hU this (Canvas__sget_UP))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_limitMaxXYVelocity_1__hI (HorizontaRotationManeuverAI__uget_velocityInterface this) (jidiv (jm_getMaxForwardVelocity_0 (HorizontaRotationManeuverAI__uget_velocityInterface this)) (HorizontaRotationManeuverAI__uget_currentSpeedDivisor this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_next_0 (HorizontaRotationManeuverAI__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_frame) == (jm_intValue_0 (jgetf_LEFT_FRAME (deref l_angleIncrementInfo))))))
        (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_frame) == (jm_intValue_0 (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo))))))
            (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_POUND))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig HorizontaRotationManeuverAI__m_reverse_0 i64 -> i64
fn HorizontaRotationManeuverAI__m_reverse_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimationInterface : i64 = (HorizontaRotationManeuverAI__uget_rotationAnimationInterface this)
    local l_angleIncrementInfo : i64 = (jm_getAngleIncrementInfo_0 (jm_getAngleInfoP_0 (deref l_rotationAnimationInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_frame : i64 = (jm_getFrame_0 (HorizontaRotationManeuverAI__uget_rotationAnimationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_frame) == (jm_intValue_0 (jgetf_LEFT_FRAME (deref l_angleIncrementInfo))))))
        local l_rotationAnimationInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setFrame_1__hI (deref l_rotationAnimationInterfaceCompositeInterface) (jm_intValue_0 (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_zero_0 (HorizontaRotationManeuverAI__uget_baseVelocityInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_frame) == (jm_intValue_0 (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo))))))
            local l_rotationAnimationInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setFrame_1__hI (deref l_rotationAnimationInterfaceCompositeInterface) (jm_intValue_0 (jgetf_LEFT_FRAME (deref l_angleIncrementInfo))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_zero_0 (HorizontaRotationManeuverAI__uget_baseVelocityInterface this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig HorizontaRotationManeuverAI__m_accelerate_0 i64 -> i64
fn HorizontaRotationManeuverAI__m_accelerate_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((HorizontaRotationManeuverAI__uget_currentSpeedDivisor this) > 1:i64)))
        (HorizontaRotationManeuverAI__uset_currentSpeedDivisor this (ji ((HorizontaRotationManeuverAI__uget_currentSpeedDivisor this) - 1:i64)))
        _;
    return 0:i64
# jsig HorizontaRotationManeuverAI__m_drop_0 i64 -> i64
fn HorizontaRotationManeuverAI__m_drop_0 (this)
    returning i64
    let this = (jI this)
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getYP_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((jm_getY2_0 (deref l_ownerLayerInterface)) + (jm_getHeight_0 (deref l_ownerLayerInterface)))) > (jm_getLastHeight_0 (deref l_displayInfo)))))
        l_y = 0:i64
        _;
    else
        l_y = (ji ((deref l_y) + (ji ((jm_getHeight_0 (deref l_ownerLayerInterface)) + 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setPosition_3__hIII (deref l_ownerLayerInterface) (jm_getXP_0 (deref l_ownerLayerInterface)) (deref l_y) (jm_getZP_0 (deref l_ownerLayerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HorizontaRotationManeuverAI__m_getId_0 i64 -> i64
fn HorizontaRotationManeuverAI__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (ArtificialIntelligence__sget_AI_ID)

