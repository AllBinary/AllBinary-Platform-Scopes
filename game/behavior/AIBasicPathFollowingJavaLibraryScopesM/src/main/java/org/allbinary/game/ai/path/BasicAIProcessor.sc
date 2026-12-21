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
# jpackage org.allbinary.game.ai.path
# jclass BasicAIProcessor extends Object
# jfield BasicAIProcessor name geographicMapCellHistory geographicMapCellPositionBasicArrayList geographicMapCellPathHistoryInfo basicAI geographicMapDirectionUtil
global BasicAIProcessor__sinit = 0:i64
# jsig BasicAIProcessor__clinit -> i64
fn BasicAIProcessor__clinit ()
    returning i64
    if ((deref BasicAIProcessor__sinit) != 0:i64)
        return 0:i64
    BasicAIProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicAIProcessor__initFields i64 -> i64
fn BasicAIProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (BasicAIProcessor__uset_geographicMapDirectionUtil this (GeographicMapDirectionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAIProcessor__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BasicAIProcessor__init_6 (this p_name p_geographicMapCellHistory p_geographicMapCellPathHistoryInfo p_chosenPathList p_angleInfo p_seed)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_geographicMapCellPathHistoryInfo = (jI p_geographicMapCellPathHistoryInfo)
    let p_chosenPathList = (jI p_chosenPathList)
    let p_angleInfo = (jI p_angleInfo)
    let p_seed = (jI p_seed)
    local l_name : i64 = p_name
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_geographicMapCellPathHistoryInfo : i64 = p_geographicMapCellPathHistoryInfo
    local l_chosenPathList : i64 = p_chosenPathList
    local l_angleInfo : i64 = p_angleInfo
    local l_seed : i64 = p_seed
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAIProcessor__initFields this)
    (BasicAIProcessor__uset_name this (deref l_name))
    (BasicAIProcessor__uset_geographicMapCellHistory this (deref l_geographicMapCellHistory))
    (BasicAIProcessor__uset_geographicMapCellPositionBasicArrayList this (deref l_chosenPathList))
    (BasicAIProcessor__uset_geographicMapCellPathHistoryInfo this (deref l_geographicMapCellPathHistoryInfo))
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setNewPath_2__hOO__xGeographicMapCellHistory_BasicArrayList this (deref l_geographicMapCellHistory) (deref l_chosenPathList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAIProcessor__uset_basicAI this (BasicDirectionAIHelper__new_2 (jm_getName_0 this) (deref l_angleInfo)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAIProcessor__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn BasicAIProcessor__new_6 (p_name p_geographicMapCellHistory p_geographicMapCellPathHistoryInfo p_chosenPathList p_angleInfo p_seed)
    returning i64
    let p_name = (jI p_name)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_geographicMapCellPathHistoryInfo = (jI p_geographicMapCellPathHistoryInfo)
    let p_chosenPathList = (jI p_chosenPathList)
    let p_angleInfo = (jI p_angleInfo)
    let p_seed = (jI p_seed)
    (BasicAIProcessor__clinit)
    local this : i64 = (jnew (deref jcid_BasicAIProcessor) (deref jsize_BasicAIProcessor))
    (BasicAIProcessor__init_6 (deref this) p_name p_geographicMapCellHistory p_geographicMapCellPathHistoryInfo p_chosenPathList p_angleInfo p_seed)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicAIProcessor__m_setNewPath_2__pOO__xGeographicMapCellHistory_BasicArrayList i64 i64 i64 -> i64
fn BasicAIProcessor__m_setNewPath_2__pOO__xGeographicMapCellHistory_BasicArrayList (this p_geographicMapCellHistory p_chosenPathList)
    returning i64
    let this = (jI this)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_chosenPathList = (jI p_chosenPathList)
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_chosenPathList : i64 = p_chosenPathList
    (jm_setGeographicMapCellHistory_1__hO__xGeographicMapCellHistory this (deref l_geographicMapCellHistory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAIProcessor__uset_geographicMapCellPositionBasicArrayList this (deref l_chosenPathList))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAIProcessor__m_init_0 i64 -> i64
fn BasicAIProcessor__m_init_0 (this)
    returning i64
    let this = (jI this)
    (BasicAIProcessor__uset_geographicMapCellPathHistoryInfo this (GeographicMapCellPathHistoryInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreviousOnPathGeographicMapCellPosition_1__hO__xGeographicMapCellPosition (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this) (jm_get_1__hI (BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList this) (ji ((jm_size_0 (BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList this)) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setNextOnPathGeographicMapCellPosition_1__hO__xGeographicMapCellPosition (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this) (jm_get_1__hI (BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList this) (ji ((jm_size_0 (BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList this)) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAIProcessor__m_goTowardNextChosenOnPathPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn BasicAIProcessor__m_goTowardNextChosenOnPathPosition_1__pO__xGeographicMapCellPosition (this p_currentGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_currentGeographicMapCellPosition = (jI p_currentGeographicMapCellPosition)
    local l_currentGeographicMapCellPosition : i64 = p_currentGeographicMapCellPosition
    local l_keyDirection : i64 = -1:i64
    local l_goToGeographicMapCellPosition : i64 = (jm_getNextChosenOnPathGeographicMapCellPosition_0 (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapDirectionData : i64 = (jm_getDirectionFromCellPositionToAdjacentCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (BasicAIProcessor__uget_geographicMapDirectionUtil this) (deref l_currentGeographicMapCellPosition) (deref l_goToGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapDirectionData) == (jgetf_NOT_BORDERED_WITH (DirectionFactory__s_getInstance_0)))))
        l_geographicMapDirectionData = (jm_getDirectionFromCellPositionToCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (BasicAIProcessor__uget_geographicMapDirectionUtil this) (deref l_currentGeographicMapCellPosition) (deref l_goToGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_keyDirection = (jm_getAIKeyPressedFromDirection_1__hO__xDirection (BasicAIProcessor__uget_basicAI this) (deref l_geographicMapDirectionData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_keyDirection)
# jsig BasicAIProcessor__m_update_0 i64 -> i64
fn BasicAIProcessor__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_setNextUnvisitedOnPathGeographicMapCellPosition_1__hU (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this) (jm_getFirstUnvisited_0 (jm_getGeographicMapCellHistory_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setNextChosenOnPathGeographicMapCellPosition_1__hU (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this) (jm_getNextUnvisitedOnPathGeographicMapCellPosition_0 (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAIProcessor__m_processAI_2__pOO__xAllBinaryLayerManager_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasicAIProcessor__m_processAI_2__pOO__xAllBinaryLayerManager_GeographicMapCellPosition (this p_myManager p_currentGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_myManager = (jI p_myManager)
    let p_currentGeographicMapCellPosition = (jI p_currentGeographicMapCellPosition)
    local l_myManager : i64 = p_myManager
    local l_currentGeographicMapCellPosition : i64 = p_currentGeographicMapCellPosition
    local l_keyDirection : i64 = -1:i64
    if (jt (jm_contains_1__hO__xGeographicMapCellPosition (BasicAIProcessor__uget_geographicMapCellPositionBasicArrayList this) (deref l_currentGeographicMapCellPosition)))
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_keyDirection = (jm_goTowardNextChosenOnPathPosition_1__hO__xGeographicMapCellPosition this (deref l_currentGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPreviousOnPathGeographicMapCellPosition_1__hO__xGeographicMapCellPosition (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this) (deref l_currentGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_keyDirection = (jm_goTowardNextChosenOnPathPosition_1__hO__xGeographicMapCellPosition this (deref l_currentGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_keyDirection)
# jsig BasicAIProcessor__m_getName_0 i64 -> i64
fn BasicAIProcessor__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAIProcessor__uget_name this)
# jsig BasicAIProcessor__m_setName_1__pS i64 i64 -> i64
fn BasicAIProcessor__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (BasicAIProcessor__uset_name this (deref l_name))
    return 0:i64
# jsig BasicAIProcessor__m_getGeographicMapCellPathHistoryInfo_0 i64 -> i64
fn BasicAIProcessor__m_getGeographicMapCellPathHistoryInfo_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAIProcessor__uget_geographicMapCellPathHistoryInfo this)
# jsig BasicAIProcessor__m_setGeographicMapCellPathHistoryInfo_1__pO__xGeographicMapCellPathHistoryInfo i64 i64 -> i64
fn BasicAIProcessor__m_setGeographicMapCellPathHistoryInfo_1__pO__xGeographicMapCellPathHistoryInfo (this p_geographicMapCellPathHistoryInfo)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPathHistoryInfo = (jI p_geographicMapCellPathHistoryInfo)
    local l_geographicMapCellPathHistoryInfo : i64 = p_geographicMapCellPathHistoryInfo
    (BasicAIProcessor__uset_geographicMapCellPathHistoryInfo this (deref l_geographicMapCellPathHistoryInfo))
    return 0:i64
# jsig BasicAIProcessor__m_getGeographicMapCellHistory_0 i64 -> i64
fn BasicAIProcessor__m_getGeographicMapCellHistory_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAIProcessor__uget_geographicMapCellHistory this)
# jsig BasicAIProcessor__m_setGeographicMapCellHistory_1__pO__xGeographicMapCellHistory i64 i64 -> i64
fn BasicAIProcessor__m_setGeographicMapCellHistory_1__pO__xGeographicMapCellHistory (this p_geographicMapCellHistory)
    returning i64
    let this = (jI this)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    (BasicAIProcessor__uset_geographicMapCellHistory this (deref l_geographicMapCellHistory))
    return 0:i64

