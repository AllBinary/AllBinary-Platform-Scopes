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
# jclass DiveAndDirectionalTrackingAI extends BasicAI implements TrackingEventListenerInterface DestroyedEventListenerInterface
# jfield DiveAndDirectionalTrackingAI mathUtil directionFactory gameTickTimeDelayHelper timeDelayHelper list directionalInterface velocityInterface directionToKeyMap initialDropped diveP directionOfTarget MIN_DISTANCE lastTrackingLayerInterface artificialIntelligenceInterface aiVistor lastDirection
global DiveAndDirectionalTrackingAI__sinit = 0:i64
# jsig DiveAndDirectionalTrackingAI__clinit -> i64
fn DiveAndDirectionalTrackingAI__clinit ()
    returning i64
    if ((deref DiveAndDirectionalTrackingAI__sinit) != 0:i64)
        return 0:i64
    DiveAndDirectionalTrackingAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__initFields i64 -> i64
fn DiveAndDirectionalTrackingAI__initFields (this)
    returning i64
    let this = (jI this)
    (DiveAndDirectionalTrackingAI__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_directionFactory this (DirectionFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_timeDelayHelper this (TimeDelayHelper__new_1 500:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_directionToKeyMap this (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (Canvas__sget_LEFT)) (jr_aput ja1 1:i64 (Canvas__sget_DOWN)) (jr_aput ja1 2:i64 (Canvas__sget_UP)) (jr_aput ja1 3:i64 (Canvas__sget_RIGHT)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_directionOfTarget this (Direction__s_getInstance_1__hI 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_MIN_DISTANCE this 40:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_lastTrackingLayerInterface this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_lastDirection this (jgetf_NO_DIRECTION (DirectionFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__init_4 i64 i64 i64 i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__init_4 (this p_ownerLayerInterface p_artificialIntelligenceInterface p_gameInput p_visitor)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_gameInput = (jI p_gameInput)
    let p_visitor = (jI p_visitor)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_artificialIntelligenceInterface : i64 = p_artificialIntelligenceInterface
    local l_gameInput : i64 = p_gameInput
    local l_visitor : i64 = p_visitor
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__initFields this)
    (DiveAndDirectionalTrackingAI__uset_aiVistor this (deref l_visitor))
    (DiveAndDirectionalTrackingAI__uset_artificialIntelligenceInterface this (deref l_artificialIntelligenceInterface))
    local l_directionalCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_directionalInterface this (jm_getDirectionalInterface_0 (deref l_directionalCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_velocityInterfaceCompositeInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_velocityInterface this (jm_getVelocityProperties_0 (deref l_velocityInterfaceCompositeInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (DestroyedEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__new_4 i64 i64 i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__new_4 (p_ownerLayerInterface p_artificialIntelligenceInterface p_gameInput p_visitor)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_gameInput = (jI p_gameInput)
    let p_visitor = (jI p_visitor)
    (DiveAndDirectionalTrackingAI__clinit)
    local this : i64 = (jnew (deref jcid_DiveAndDirectionalTrackingAI) (deref jsize_DiveAndDirectionalTrackingAI))
    (DiveAndDirectionalTrackingAI__init_4 (deref this) p_ownerLayerInterface p_artificialIntelligenceInterface p_gameInput p_visitor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DiveAndDirectionalTrackingAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jm_isBeyondTarget_0 this))
        (jm_init_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_zero_0 (DiveAndDirectionalTrackingAI__uget_velocityInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (DiveAndDirectionalTrackingAI__uget_diveP this)))
        (jm_target_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_dive_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_attack_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_clear_0 (DiveAndDirectionalTrackingAI__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_init_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_init_0 (this)
    returning i64
    let this = (jI this)
    (DiveAndDirectionalTrackingAI__uset_diveP this 0:i64)
    (DiveAndDirectionalTrackingAI__uset_directionOfTarget this (jgetf_NOT_BORDERED_WITH (DirectionFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (TrackingEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_target_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_target_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jb ((jm_size_0 (DiveAndDirectionalTrackingAI__uget_list this)) == 0:i64)))
        return 0:i64
    local l_lastTrackingEvent : i64 = (jm_removeAt_1__hI (DiveAndDirectionalTrackingAI__uget_list this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DiveAndDirectionalTrackingAI__uset_lastTrackingLayerInterface this (jm_getLayerInterface_0 (deref l_lastTrackingEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerInterface : i64 = (DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface this)
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_groupArray : i64 = (jm_getGroupInterface_0 (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ownerGroupArray : i64 = (jm_getGroupInterface_0 (deref l_ownerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_groupArray) == (deref l_ownerGroupArray))))
        return 0:i64
    local l_x : i64 = (jm_getXP_0 (DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getYP_0 (DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yDistance : i64 = (ji ((ji ((jm_getYP_0 (deref l_ownerLayerInterface)) - (deref l_y))) - (jm_getHeight_0 (deref l_ownerLayerInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xDistance : i64 = (ji ((ji ((jm_getXP_0 (deref l_ownerLayerInterface)) - (deref l_x))) - (jm_getWidth_0 (deref l_ownerLayerInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_abs_1__hI (DiveAndDirectionalTrackingAI__uget_mathUtil this) (deref l_yDistance)) > (jm_abs_1__hI (DiveAndDirectionalTrackingAI__uget_mathUtil this) (deref l_xDistance)))))
        if (jt (jb ((deref l_yDistance) > (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))
            (DiveAndDirectionalTrackingAI__uset_directionOfTarget this (jgetf_UP (deref l_directionFactory)))
            _;
        else
            if (jt (jb ((deref l_yDistance) < (ji (0:i64 - (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))))
                (DiveAndDirectionalTrackingAI__uset_directionOfTarget this (jgetf_DOWN (deref l_directionFactory)))
                _;
            _;
        _;
    else
        if (jt (jb ((deref l_xDistance) > (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))
            (DiveAndDirectionalTrackingAI__uset_directionOfTarget this (jgetf_LEFT (deref l_directionFactory)))
            _;
        else
            if (jt (jb ((deref l_xDistance) < (ji (0:i64 - (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))))
                (DiveAndDirectionalTrackingAI__uset_directionOfTarget this (jgetf_RIGHT (deref l_directionFactory)))
                _;
            _;
        _;
    if (jt (jb ((jt (jnot (DiveAndDirectionalTrackingAI__uget_initialDropped this))) and (jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) != (jgetf_NOT_BORDERED_WITH (deref l_directionFactory))))))))
        (jm_drop_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (DiveAndDirectionalTrackingAI__uget_initialDropped this))
        if (jt (jb ((jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_UP (deref l_directionFactory))))) or (jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_DOWN (deref l_directionFactory))))))))
            (jm_verticalTargeting_1__hI this (deref l_x))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_LEFT (deref l_directionFactory))))) or (jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_RIGHT (deref l_directionFactory))))))))
                (jm_horizontalTargeting_1__hI this (deref l_y))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_processAI_1__hO__xAllBinaryLayerManager (DiveAndDirectionalTrackingAI__uget_artificialIntelligenceInterface this) (deref l_allBinaryLayerManager))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_verticalTargeting_1__pI i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_verticalTargeting_1__pI (this p_x)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    local l_x : i64 = p_x
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getXP_0 (deref l_ownerLayerInterface)) < (deref l_x))))
        (jm_moveRight_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getXP_0 (deref l_ownerLayerInterface)) > (deref l_x))))
        (jm_moveLeft_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((jm_getXP_0 (deref l_ownerLayerInterface)) > (ji ((deref l_x) - 3:i64))))) and (jt (jb ((jm_getXP_0 (deref l_ownerLayerInterface)) < (ji ((deref l_x) + 3:i64))))))))
        (jm_setDive_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_horizontalTargeting_1__pI i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_horizontalTargeting_1__pI (this p_y)
    returning i64
    let this = (jI this)
    let p_y = (jI p_y)
    local l_y : i64 = p_y
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getYP_0 (deref l_ownerLayerInterface)) < (deref l_y))))
        (jm_moveDown_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getYP_0 (deref l_ownerLayerInterface)) > (deref l_y))))
        (jm_moveUp_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((jm_getYP_0 (deref l_ownerLayerInterface)) > (ji ((deref l_y) - 3:i64))))) and (jt (jb ((jm_getYP_0 (deref l_ownerLayerInterface)) < (ji ((deref l_y) + 3:i64))))))))
        (jm_setDive_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_setDive_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_setDive_0 (this)
    returning i64
    let this = (jI this)
    (DiveAndDirectionalTrackingAI__uset_diveP this 1:i64)
    (jm_zero_0 (DiveAndDirectionalTrackingAI__uget_velocityInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListener_1__hO (TrackingEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_moveRight_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_moveRight_0 (this)
    returning i64
    let this = (jI this)
    (jm_setLastDirection_1__hU this (jgetf_RIGHT (DiveAndDirectionalTrackingAI__uget_directionFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrameByDirection_1__hO (DiveAndDirectionalTrackingAI__uget_directionalInterface this) (DiveAndDirectionalTrackingAI__uget_lastDirection this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO (DiveAndDirectionalTrackingAI__uget_aiVistor this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_moveLeft_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_moveLeft_0 (this)
    returning i64
    let this = (jI this)
    (jm_setLastDirection_1__hU this (jgetf_LEFT (DiveAndDirectionalTrackingAI__uget_directionFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrameByDirection_1__hO (DiveAndDirectionalTrackingAI__uget_directionalInterface this) (DiveAndDirectionalTrackingAI__uget_lastDirection this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO (DiveAndDirectionalTrackingAI__uget_aiVistor this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_moveDown_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_moveDown_0 (this)
    returning i64
    let this = (jI this)
    (jm_setLastDirection_1__hU this (jgetf_DOWN (DiveAndDirectionalTrackingAI__uget_directionFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrameByDirection_1__hO (DiveAndDirectionalTrackingAI__uget_directionalInterface this) (DiveAndDirectionalTrackingAI__uget_lastDirection this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO (DiveAndDirectionalTrackingAI__uget_aiVistor this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_moveUp_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_moveUp_0 (this)
    returning i64
    let this = (jI this)
    (jm_setLastDirection_1__hU this (jgetf_UP (DiveAndDirectionalTrackingAI__uget_directionFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrameByDirection_1__hO (DiveAndDirectionalTrackingAI__uget_directionalInterface this) (DiveAndDirectionalTrackingAI__uget_lastDirection this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO (DiveAndDirectionalTrackingAI__uget_aiVistor this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_dive_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_dive_0 (this)
    returning i64
    let this = (jI this)
    (jm_setFrameByDirection_1__hO (DiveAndDirectionalTrackingAI__uget_directionalInterface this) (DiveAndDirectionalTrackingAI__uget_directionOfTarget this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO (DiveAndDirectionalTrackingAI__uget_aiVistor this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_attack_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_attack_0 (this)
    returning i64
    let this = (jI this)
    (BasicAI__m_processKeyAI_1__hI this (Canvas__sget_KEY_NUM1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_drop_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_drop_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (DiveAndDirectionalTrackingAI__uget_timeDelayHelper this) (jgetf_startTime (DiveAndDirectionalTrackingAI__uget_gameTickTimeDelayHelper this))))
        (DiveAndDirectionalTrackingAI__uset_initialDropped this 1:i64)
        (jm_visit_1__hO (DiveAndDirectionalTrackingAI__uget_aiVistor this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_isBeyondTarget_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_isBeyondTarget_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_DOWN (DiveAndDirectionalTrackingAI__uget_directionFactory this)))))
        if (jt (jb ((jm_getYP_0 (jm_getOwnerLayerInterface_0 this)) > (ji ((jm_getYP_0 (DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface this)) + (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))))
            return 1:i64
        else
            return 0:i64
    else
        if (jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_UP (DiveAndDirectionalTrackingAI__uget_directionFactory this)))))
            if (jt (jb ((jm_getYP_0 (jm_getOwnerLayerInterface_0 this)) < (ji ((jm_getYP_0 (DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface this)) + (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))))
                return 1:i64
            else
                return 0:i64
        else
            if (jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_RIGHT (DiveAndDirectionalTrackingAI__uget_directionFactory this)))))
                if (jt (jb ((jm_getXP_0 (jm_getOwnerLayerInterface_0 this)) > (ji ((jm_getXP_0 (DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface this)) + (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))))
                    return 1:i64
                else
                    return 0:i64
            else
                if (jt (jb ((DiveAndDirectionalTrackingAI__uget_directionOfTarget this) == (jgetf_LEFT (DiveAndDirectionalTrackingAI__uget_directionFactory this)))))
                    if (jt (jb ((jm_getXP_0 (jm_getOwnerLayerInterface_0 this)) < (ji ((jm_getXP_0 (DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface this)) + (DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE this))))))
                        return 1:i64
                    else
                        return 0:i64
                else
                    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_onMovement_1__pO__xTrackingEvent i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_onMovement_1__pO__xTrackingEvent (this p_trackingEvent)
    returning i64
    let this = (jI this)
    let p_trackingEvent = (jI p_trackingEvent)
    local l_trackingEvent : i64 = p_trackingEvent
    (jm_add_1__hO__xTrackingEvent (DiveAndDirectionalTrackingAI__uget_list this) (deref l_trackingEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_onDestroyed_1__pO__xDestroyedEvent i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_onDestroyed_1__pO__xDestroyedEvent (this p_destroyedEvent)
    returning i64
    let this = (jI this)
    let p_destroyedEvent = (jI p_destroyedEvent)
    local l_destroyedEvent : i64 = p_destroyedEvent
    if (jt (jb ((jm_getOwnerLayerInterface_0 this) == (jm_getLayerInterface_0 (deref l_destroyedEvent)))))
        (jm_removeListener_1__hO (TrackingEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeListener_1__hO (DestroyedEventHandler__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_clear_0 (DiveAndDirectionalTrackingAI__uget_list this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_setLastDirection_1__pO__xDirection i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_setLastDirection_1__pO__xDirection (this p_lastDirection)
    returning i64
    let this = (jI this)
    let p_lastDirection = (jI p_lastDirection)
    local l_lastDirection : i64 = p_lastDirection
    (DiveAndDirectionalTrackingAI__uset_lastDirection this (deref l_lastDirection))
    local l_value : i64 = (jm_getValue_0 (jm_getLastDirection_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_value) < 4:i64)))
        (BasicAI__m_setLastKey_1__hI this (jr_aget (DiveAndDirectionalTrackingAI__uget_directionToKeyMap this) (deref l_value)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_setLastKey_1__pI i64 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_setLastKey_1__pI (this p_lastKey)
    returning i64
    let this = (jI this)
    let p_lastKey = (jI p_lastKey)
    local l_lastKey : i64 = p_lastKey
    (BasicAI__m_setLastKey_1__hI this (deref l_lastKey))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getLastKey_0 this) == (Canvas__sget_LEFT))))
        (DiveAndDirectionalTrackingAI__uset_lastDirection this (jgetf_LEFT (DirectionFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_getLastKey_0 this) == (Canvas__sget_DOWN))))
            (DiveAndDirectionalTrackingAI__uset_lastDirection this (jgetf_DOWN (DirectionFactory__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jm_getLastKey_0 this) == (Canvas__sget_UP))))
                (DiveAndDirectionalTrackingAI__uset_lastDirection this (jgetf_UP (DirectionFactory__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((jm_getLastKey_0 this) == (Canvas__sget_RIGHT))))
                    (DiveAndDirectionalTrackingAI__uset_lastDirection this (jgetf_RIGHT (DirectionFactory__s_getInstance_0)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig DiveAndDirectionalTrackingAI__m_getLastDirection_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_getLastDirection_0 (this)
    returning i64
    let this = (jI this)
    return (DiveAndDirectionalTrackingAI__uget_lastDirection this)
# jsig DiveAndDirectionalTrackingAI__m_toString_0 i64 -> i64
fn DiveAndDirectionalTrackingAI__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BasicAI__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " LastDirection: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getLastDirection_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

