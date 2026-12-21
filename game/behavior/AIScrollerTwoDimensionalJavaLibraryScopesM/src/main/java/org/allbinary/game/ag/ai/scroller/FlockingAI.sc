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
# jpackage org.allbinary.game.ag.ai.scroller
# jclass FlockingAI extends BasicAI
# jfield FlockingAI allowedDistance
global FlockingAI__sinit = 0:i64
# jsig FlockingAI__clinit -> i64
fn FlockingAI__clinit ()
    returning i64
    if ((deref FlockingAI__sinit) != 0:i64)
        return 0:i64
    FlockingAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig FlockingAI__initFields i64 -> i64
fn FlockingAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FlockingAI__init_3 i64 i64 i64 i64 -> i64
fn FlockingAI__init_3 (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlockingAI__initFields this)
    local l_allowedDistance : i64 = (jm_get_1__hU (deref l_hashtable) (BasePatrolAI__sget_MAX_DISTANCE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FlockingAI__uset_allowedDistance this (jm_intValue_0 (deref l_allowedDistance)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FlockingAI__new_3 i64 i64 i64 -> i64
fn FlockingAI__new_3 (p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (FlockingAI__clinit)
    local this : i64 = (jnew (deref jcid_FlockingAI) (deref jsize_FlockingAI))
    (FlockingAI__init_3 (deref this) p_hashtable p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FlockingAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn FlockingAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_maxDistance : i64 = 0:i64
    local l_farAllbinaryLayer : i64 = (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER)
    local l_groupLayerManagerListener : i64 = (GroupLayerManagerListener__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getList_1__hU (deref l_groupLayerManagerListener) (jgetf_ENEMY (BasicGroupFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryLayer : i64 = 0:i64
    local l_ownerLayerInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N80913 : bool = true
    loop ()
        if (not (deref jfirst_N80913))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N80913 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_allBinaryLayer = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getType_0 (deref l_allBinaryLayer)) != (WeaponLayer__s_getStaticType_0))))
            local l_distance : i64 = (jm_getXYDistance_1__hO__xAllBinaryLayer this (deref l_allBinaryLayer))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_distance) > (deref l_maxDistance))))
                l_maxDistance = (deref l_distance)
                l_farAllbinaryLayer = (deref l_allBinaryLayer)
                if (jt (jb ((deref l_distance) > (FlockingAI__uget_allowedDistance this))))
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_maxDistance) > (FlockingAI__uget_allowedDistance this))))
        if (jt (jb ((deref l_farAllbinaryLayer) != (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))))
            l_ownerLayerInterface = (jm_getOwnerLayerInterface_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jm_getXP_0 (deref l_farAllbinaryLayer)) < (jm_getXP_0 (deref l_ownerLayerInterface)))))
                (jm_processKeyAI_1__hU this (Canvas__sget_LEFT))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((jm_getXP_0 (deref l_farAllbinaryLayer)) > (jm_getXP_0 (deref l_ownerLayerInterface)))))
                    (jm_processKeyAI_1__hU this (Canvas__sget_RIGHT))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    if (jt (jb ((jm_getYP_0 (deref l_farAllbinaryLayer)) > (jm_getYP_0 (deref l_ownerLayerInterface)))))
                        (jm_processKeyAI_1__hU this (Canvas__sget_UP))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        if (jt (jb ((jm_getYP_0 (deref l_farAllbinaryLayer)) < (jm_getYP_0 (deref l_ownerLayerInterface)))))
                            (jm_processKeyAI_1__hU this (Canvas__sget_DOWN))
                            if ((deref jexc) != 0:i64)
                                return 0:i64
                            _;
                        _;
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig FlockingAI__m_getXYDistance_1__pO__xAllBinaryLayer i64 i64 -> i64
fn FlockingAI__m_getXYDistance_1__pO__xAllBinaryLayer (this p_allBinaryLayer)
    returning i64
    let this = (jI this)
    let p_allBinaryLayer = (jI p_allBinaryLayer)
    local l_allBinaryLayer : i64 = p_allBinaryLayer
    local l_ownerLayerInterface : i64 = (jm_getOwnerLayerInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xTotalDistance : i64 = (ji ((ji ((jm_getXP_0 (deref l_allBinaryLayer)) + (jm_getHalfWidth_0 (deref l_allBinaryLayer)))) - (ji ((jm_getXP_0 (deref l_ownerLayerInterface)) + (jm_getHalfWidth_0 (deref l_ownerLayerInterface))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yTotalDistance : i64 = (ji ((ji ((jm_getYP_0 (deref l_allBinaryLayer)) + (jm_getHalfHeight_0 (deref l_allBinaryLayer)))) - (ji ((jm_getYP_0 (deref l_ownerLayerInterface)) + (jm_getHalfHeight_0 (deref l_ownerLayerInterface))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mathUtil : i64 = (MathUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalDistance : i64 = (ji ((jm_abs_1__hI (deref l_mathUtil) (deref l_xTotalDistance)) + (jm_abs_1__hI (deref l_mathUtil) (deref l_yTotalDistance))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_totalDistance)

