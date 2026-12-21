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
# jpackage org.allbinary.game.ag.ai.tactical
# jclass HorizontalManeuverAI extends BasicAI
# jfield HorizontalManeuverAI currentRelativeAngle currentSpeed
global HorizontalManeuverAI__sinit = 0:i64
# jsig HorizontalManeuverAI__clinit -> i64
fn HorizontalManeuverAI__clinit ()
    returning i64
    if ((deref HorizontalManeuverAI__sinit) != 0:i64)
        return 0:i64
    HorizontalManeuverAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig HorizontalManeuverAI__initFields i64 -> i64
fn HorizontalManeuverAI__initFields (this)
    returning i64
    let this = (jI this)
    (HorizontalManeuverAI__uset_currentRelativeAngle this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HorizontalManeuverAI__init_2 i64 i64 i64 -> i64
fn HorizontalManeuverAI__init_2 (this p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalManeuverAI__initFields this)
    (HorizontalManeuverAI__uset_currentSpeed this 5:i64)
    return 0:i64
# jsig HorizontalManeuverAI__new_2 i64 i64 -> i64
fn HorizontalManeuverAI__new_2 (p_ownerLayerInterface p_gameInput)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (HorizontalManeuverAI__clinit)
    local this : i64 = (jnew (deref jcid_HorizontalManeuverAI) (deref jsize_HorizontalManeuverAI))
    (HorizontalManeuverAI__init_2 (deref this) p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HorizontalManeuverAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn HorizontalManeuverAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (jm_getXP_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((jm_getXP_0 (deref l_ownerLayerInterface)) - (HorizontalManeuverAI__uget_currentSpeed this))) <= 0:i64)))
        (jm_reverse_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drop_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((ji ((jm_getX2_0 (deref l_ownerLayerInterface)) + (HorizontalManeuverAI__uget_currentSpeed this))) > (jm_getLastWidth_0 (DisplayInfoSingleton__s_getInstance_0)))))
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
    if (jt (jb ((HorizontalManeuverAI__uget_currentRelativeAngle this) == 0:i64)))
        l_x = (ji ((deref l_x) + (HorizontalManeuverAI__uget_currentSpeed this)))
        _;
    else
        if (jt (jb ((HorizontalManeuverAI__uget_currentRelativeAngle this) == 180:i64)))
            l_x = (ji ((deref l_x) - (HorizontalManeuverAI__uget_currentSpeed this)))
            _;
        _;
    (jm_setPosition_3__hIII (deref l_ownerLayerInterface) (deref l_x) (jm_getYP_0 (deref l_ownerLayerInterface)) (jm_getZP_0 (deref l_ownerLayerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((HorizontalManeuverAI__uget_currentRelativeAngle this) == 0:i64)))
        (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((HorizontalManeuverAI__uget_currentRelativeAngle this) == 180:i64)))
            (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_POUND))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig HorizontalManeuverAI__m_reverse_0 i64 -> i64
fn HorizontalManeuverAI__m_reverse_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((HorizontalManeuverAI__uget_currentRelativeAngle this) == 180:i64)))
        (HorizontalManeuverAI__uset_currentRelativeAngle this 0:i64)
        _;
    else
        if (jt (jb ((HorizontalManeuverAI__uget_currentRelativeAngle this) == 0:i64)))
            (HorizontalManeuverAI__uset_currentRelativeAngle this 180:i64)
            _;
        _;
    return 0:i64
# jsig HorizontalManeuverAI__m_accelerate_0 i64 -> i64
fn HorizontalManeuverAI__m_accelerate_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((HorizontalManeuverAI__uget_currentSpeed this) < 20:i64)))
        (HorizontalManeuverAI__uset_currentSpeed this (ji ((HorizontalManeuverAI__uget_currentSpeed this) + 1:i64)))
        _;
    return 0:i64
# jsig HorizontalManeuverAI__m_drop_0 i64 -> i64
fn HorizontalManeuverAI__m_drop_0 (this)
    returning i64
    let this = (jI this)
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getYP_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((jm_getY2_0 (deref l_ownerLayerInterface)) + (jm_getHeight_0 (deref l_ownerLayerInterface)))) > (jm_getLastHeight_0 (DisplayInfoSingleton__s_getInstance_0)))))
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

