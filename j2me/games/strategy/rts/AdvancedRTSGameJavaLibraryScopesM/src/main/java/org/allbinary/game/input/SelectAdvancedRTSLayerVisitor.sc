#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.input
# jclass SelectAdvancedRTSLayerVisitor extends Visitor
# jfield SelectAdvancedRTSLayerVisitor selectedRTSLayersPlayerGameInput
global SelectAdvancedRTSLayerVisitor__sinit = 0:i64
# jsig SelectAdvancedRTSLayerVisitor__clinit -> i64
fn SelectAdvancedRTSLayerVisitor__clinit ()
    returning i64
    if ((deref SelectAdvancedRTSLayerVisitor__sinit) != 0:i64)
        return 0:i64
    SelectAdvancedRTSLayerVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig SelectAdvancedRTSLayerVisitor__initFields i64 -> i64
fn SelectAdvancedRTSLayerVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectAdvancedRTSLayerVisitor__init_1 i64 i64 -> i64
fn SelectAdvancedRTSLayerVisitor__init_1 (this p_selectedRTSLayersPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    local l_selectedRTSLayersPlayerGameInput : i64 = p_selectedRTSLayersPlayerGameInput
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectAdvancedRTSLayerVisitor__initFields this)
    (SelectAdvancedRTSLayerVisitor__uset_selectedRTSLayersPlayerGameInput this (deref l_selectedRTSLayersPlayerGameInput))
    return 0:i64
# jsig SelectAdvancedRTSLayerVisitor__new_1 i64 -> i64
fn SelectAdvancedRTSLayerVisitor__new_1 (p_selectedRTSLayersPlayerGameInput)
    returning i64
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    (SelectAdvancedRTSLayerVisitor__clinit)
    local this : i64 = (jnew (deref jcid_SelectAdvancedRTSLayerVisitor) (deref jsize_SelectAdvancedRTSLayerVisitor))
    (SelectAdvancedRTSLayerVisitor__init_1 (deref this) p_selectedRTSLayersPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectAdvancedRTSLayerVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn SelectAdvancedRTSLayerVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_selectedLayer : i64 = (deref l_anyType)
    if (jt (jb ((jt (jb ((deref l_selectedLayer) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))) and (jt (jb ((jm_getType_0 (deref l_selectedLayer)) == (BuildingLayer__s_getStaticType_0)))))))
        local l_rtsGameLayer : i64 = (deref l_selectedLayer)
        local l_assignWaypointsUtil : i64 = (AssignWaypointsUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_list : i64 = (jm_getSelectedBasicArrayList_0 (SelectAdvancedRTSLayerVisitor__uget_selectedRTSLayersPlayerGameInput this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_currentRTSLayer : i64 = 0:i64
        local l_unitLayer : i64 = 0:i64
        local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
        local jfirst_N78943 : bool = true
        loop ()
            if (not (deref jfirst_N78943))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N78943 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            l_currentRTSLayer = (jm_get_1__hI (deref l_list) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getType_0 (deref l_currentRTSLayer)) == (UnitLayer__s_getStaticType_0))))
                l_unitLayer = (deref l_currentRTSLayer)
                (jm_setParentLayer_1__hO__xAdvancedRTSGameLayer (deref l_unitLayer) (deref l_rtsGameLayer))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_set_2__hOO__xUnitLayer_AdvancedRTSGameLayer (deref l_assignWaypointsUtil) (deref l_unitLayer) (deref l_rtsGameLayer))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))

