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
# jpackage org.allbinary.game.layer
# jclass RTSLayerSelectedLogHelper extends RTSLayerLogHelper
# jfield RTSLayerSelectedLogHelper logUtil commonSeps positionStrings TRACKTO_TURNTO
global RTSLayerSelectedLogHelper__sinit = 0:i64
global RTSLayerSelectedLogHelper__sv_instanceC = 0:i64
# jsig RTSLayerSelectedLogHelper__sget_instanceC -> i64
fn RTSLayerSelectedLogHelper__sget_instanceC ()
    returning i64
    (RTSLayerSelectedLogHelper__clinit)
    return (deref RTSLayerSelectedLogHelper__sv_instanceC)
# jsig RTSLayerSelectedLogHelper__sset_instanceC i64 -> i64
fn RTSLayerSelectedLogHelper__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (RTSLayerSelectedLogHelper__clinit)
    RTSLayerSelectedLogHelper__sv_instanceC = v
    return v
# jsig RTSLayerSelectedLogHelper__clinit -> i64
fn RTSLayerSelectedLogHelper__clinit ()
    returning i64
    if ((deref RTSLayerSelectedLogHelper__sinit) != 0:i64)
        return 0:i64
    RTSLayerSelectedLogHelper__sinit = 1:i64
    (RTSLayerLogHelper__clinit)
    RTSLayerSelectedLogHelper__sv_instanceC = (RTSLayerSelectedLogHelper__new_0)
    return 0:i64
# jsig RTSLayerSelectedLogHelper__initFields i64 -> i64
fn RTSLayerSelectedLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerSelectedLogHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerSelectedLogHelper__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerSelectedLogHelper__uset_positionStrings this (PositionStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerSelectedLogHelper__uset_TRACKTO_TURNTO this (jr_str "trackTo:turnTo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__init_0 i64 -> i64
fn RTSLayerSelectedLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (RTSLayerLogHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSLayerSelectedLogHelper__initFields this)
# jsig RTSLayerSelectedLogHelper__new_0 -> i64
fn RTSLayerSelectedLogHelper__new_0 ()
    returning i64
    (RTSLayerSelectedLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerSelectedLogHelper) (deref jsize_RTSLayerSelectedLogHelper))
    (RTSLayerSelectedLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerSelectedLogHelper__s_getInstance_0 -> i64
fn RTSLayerSelectedLogHelper__s_getInstance_0 ()
    returning i64
    (RTSLayerSelectedLogHelper__clinit)
    return (RTSLayerSelectedLogHelper__sget_instanceC)
# jsig RTSLayerSelectedLogHelper__m_setClosestGeographicMapCellHistory_2__pOO__xPathFindingLayerInterface_BasicArrayList i64 i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_setClosestGeographicMapCellHistory_2__pOO__xPathFindingLayerInterface_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_pathsList)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_pathsList = (jI p_pathsList)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_pathsList : i64 = p_pathsList
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (RTSLayerSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_pathsList)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " -> "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xBasicArrayList (StringUtil__s_getInstance_0) (deref l_pathsList)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: setClosestGeographicMapCellHistory"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_trackTo_5__pOOIIS__xPathFindingLayerInterface_GeographicMapCellPosition_int_int_String i64 i64 i64 i64 i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_trackTo_5__pOOIIS__xPathFindingLayerInterface_GeographicMapCellPosition_int_int_String (this p_associatedAdvancedRTSGameLayer p_nextUnvisitedPathGeographicMapCellPosition p_dx p_dy p_reason)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_nextUnvisitedPathGeographicMapCellPosition = (jI p_nextUnvisitedPathGeographicMapCellPosition)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_reason = (jI p_reason)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = p_nextUnvisitedPathGeographicMapCellPosition
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_reason : i64 = p_reason
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (RTSLayerSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xGeographicMapCellPosition (StringUtil__s_getInstance_0) (deref l_nextUnvisitedPathGeographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DX_LABEL (RTSLayerSelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (RTSLayerSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DY_LABEL (RTSLayerSelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (RTSLayerSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_reason))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: trackTo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_turnTo_8__pOIIOIOZI__xPathFindingLayerInterface_int_int_AngleInfo_int_NamedAngle_boolean_int i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_turnTo_8__pOIIOIOZI__xPathFindingLayerInterface_int_int_AngleInfo_int_NamedAngle_boolean_int (this p_associatedAdvancedRTSGameLayer p_dx p_dy p_angleInfo p_angle p_movementAngle p_evading p_targetAngle)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleInfo = (jI p_angleInfo)
    let p_angle = (jI p_angle)
    let p_movementAngle = (jI p_movementAngle)
    let p_evading = (jI p_evading)
    let p_targetAngle = (jI p_targetAngle)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleInfo : i64 = p_angleInfo
    local l_angle : i64 = p_angle
    local l_movementAngle : i64 = p_movementAngle
    local l_evading : i64 = p_evading
    local l_targetAngle : i64 = p_targetAngle
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " steering - "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DX_LABEL (RTSLayerSelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (RTSLayerSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DY_LABEL (RTSLayerSelectedLogHelper__uget_positionStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " angle: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " movementAngle: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_name (deref l_movementAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FORWARD_SLASH (RTSLayerSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendshort_1__hI (deref l_stringBuffer) (jm_getValue_0 (deref l_movementAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_angleInfo) != 0:i64)))
        local l_angleIncrement : i64 = (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (deref l_angleInfo)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " angleIncrement: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendshort_1__hI (deref l_stringBuffer) (deref l_angleIncrement))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Evading: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_evading))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_doneMoving_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_doneMoving_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - done moving 0,0"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_closeEnough_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_closeEnough_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - close enough"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_movingLeft_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_movingLeft_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - allow movingLeft"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_movingRight_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_movingRight_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - allow movingRight"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_movingUp_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_movingUp_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - allow movingUp"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_movingDown_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_movingDown_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - allow movingDown"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_currentMoveEnded_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_currentMoveEnded_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - correct angle, but movement not needed for current deltas so reseting movement angle"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_evade_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_evade_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - evade"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_rotateLeft_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_rotateLeft_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - rotating left"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_rotateRight_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_rotateRight_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - rotating right"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_handle_2__pOO__xPathFindingLayerInterface_NamedAngle i64 i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_handle_2__pOO__xPathFindingLayerInterface_NamedAngle (this p_associatedAdvancedRTSGameLayer p_movementAngle)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_movementAngle = (jI p_movementAngle)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_movementAngle : i64 = p_movementAngle
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_appendshort_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - movementAngle: ")) (jgetf_name (deref l_movementAngle))) (jgetf_FORWARD_SLASH (RTSLayerSelectedLogHelper__uget_commonSeps this))) (jm_getValue_0 (deref l_movementAngle)))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_noRotation_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_noRotation_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " steering - Do not rotate"))) this (RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerSelectedLogHelper__m_notOnPath_4__pOOOO__xPathFindingLayerInterface_GeographicMapCellHistory_GeographicMapCellPosition_BasicArrayList i64 i64 i64 i64 i64 -> i64
fn RTSLayerSelectedLogHelper__m_notOnPath_4__pOOOO__xPathFindingLayerInterface_GeographicMapCellHistory_GeographicMapCellPosition_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_geographicMapCellHistory p_currentGeographicMapCellPosition p_pathList)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_currentGeographicMapCellPosition = (jI p_currentGeographicMapCellPosition)
    let p_pathList = (jI p_pathList)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_currentGeographicMapCellPosition : i64 = p_currentGeographicMapCellPosition
    local l_pathList : i64 = p_pathList
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RTSLayerSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jm_getTotalVisited_0 (deref l_geographicMapCellHistory))) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jm_toString_1__hO__xGeographicMapCellPosition (deref l_stringUtil) (deref l_currentGeographicMapCellPosition))) (jr_str " - trying to move but not on path: ")) (jm_toString_1__hO__xBasicArrayList (deref l_stringUtil) (deref l_pathList)))) this (jr_str "turnTo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

