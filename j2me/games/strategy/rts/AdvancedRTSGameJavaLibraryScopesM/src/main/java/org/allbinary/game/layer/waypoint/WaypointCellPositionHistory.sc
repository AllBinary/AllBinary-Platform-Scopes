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
# jpackage org.allbinary.game.layer.waypoint
# jclass WaypointCellPositionHistory extends Object
# jfield WaypointCellPositionHistory positionList layerList
global WaypointCellPositionHistory__sinit = 0:i64
global WaypointCellPositionHistory__sv_SINGLETON = 0:i64
# jsig WaypointCellPositionHistory__sget_SINGLETON -> i64
fn WaypointCellPositionHistory__sget_SINGLETON ()
    returning i64
    (WaypointCellPositionHistory__clinit)
    return (deref WaypointCellPositionHistory__sv_SINGLETON)
# jsig WaypointCellPositionHistory__sset_SINGLETON i64 -> i64
fn WaypointCellPositionHistory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (WaypointCellPositionHistory__clinit)
    WaypointCellPositionHistory__sv_SINGLETON = v
    return v
# jsig WaypointCellPositionHistory__clinit -> i64
fn WaypointCellPositionHistory__clinit ()
    returning i64
    if ((deref WaypointCellPositionHistory__sinit) != 0:i64)
        return 0:i64
    WaypointCellPositionHistory__sinit = 1:i64
    (Object__clinit)
    WaypointCellPositionHistory__sv_SINGLETON = (WaypointCellPositionHistory__new_0)
    return 0:i64
# jsig WaypointCellPositionHistory__initFields i64 -> i64
fn WaypointCellPositionHistory__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointCellPositionHistory__uset_positionList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointCellPositionHistory__uset_layerList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointCellPositionHistory__init_0 i64 -> i64
fn WaypointCellPositionHistory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointCellPositionHistory__initFields this)
# jsig WaypointCellPositionHistory__new_0 -> i64
fn WaypointCellPositionHistory__new_0 ()
    returning i64
    (WaypointCellPositionHistory__clinit)
    local this : i64 = (jnew (deref jcid_WaypointCellPositionHistory) (deref jsize_WaypointCellPositionHistory))
    (WaypointCellPositionHistory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointCellPositionHistory__s_getInstance_0 -> i64
fn WaypointCellPositionHistory__s_getInstance_0 ()
    returning i64
    (WaypointCellPositionHistory__clinit)
    return (WaypointCellPositionHistory__sget_SINGLETON)
# jsig WaypointCellPositionHistory__m_add_2__pOO__xCellPosition_AllBinaryLayer i64 i64 i64 -> i64
fn WaypointCellPositionHistory__m_add_2__pOO__xCellPosition_AllBinaryLayer (this p_cellPosition p_layerInterface)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    let p_layerInterface = (jI p_layerInterface)
    local l_cellPosition : i64 = p_cellPosition
    local l_layerInterface : i64 = p_layerInterface
    (jm_add_1__hO__xCellPosition (WaypointCellPositionHistory__uget_positionList this) (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xAllBinaryLayer (WaypointCellPositionHistory__uget_layerList this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointCellPositionHistory__m_addList_2__pOO__xBasicArrayList_AllBinaryLayer i64 i64 i64 -> i64
fn WaypointCellPositionHistory__m_addList_2__pOO__xBasicArrayList_AllBinaryLayer (this p_list p_layerInterface)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_layerInterface = (jI p_layerInterface)
    local l_list : i64 = p_list
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N68982 : bool = true
    loop ()
        if (not (deref jfirst_N68982))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68982 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_add_2__hOO__xCellPosition_AllBinaryLayer this (jm_get_1__hI (deref l_list) (deref l_index)) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointCellPositionHistory__m_remove_1__pO__xCellPosition i64 i64 -> i64
fn WaypointCellPositionHistory__m_remove_1__pO__xCellPosition (this p_cellPosition)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    local l_cellPosition : i64 = p_cellPosition
    local l_index : i64 = (jm_indexOf_1__hO__xCellPosition (WaypointCellPositionHistory__uget_positionList this) (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) >= 0:i64)))
        (jm_removeAt_1__hI (WaypointCellPositionHistory__uget_positionList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeAt_1__hI (WaypointCellPositionHistory__uget_layerList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WaypointCellPositionHistory__m_removeLayer_1__pO__xAllBinaryLayer i64 i64 -> i64
fn WaypointCellPositionHistory__m_removeLayer_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) != -1:i64)))
            l_index = (jm_indexOf_1__hO__xAllBinaryLayer (WaypointCellPositionHistory__uget_layerList this) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) >= 0:i64)))
                (jm_removeAt_1__hI (WaypointCellPositionHistory__uget_positionList this) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_removeAt_1__hI (WaypointCellPositionHistory__uget_layerList this) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointCellPositionHistory__m_clear_0 i64 -> i64
fn WaypointCellPositionHistory__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (WaypointCellPositionHistory__uget_positionList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (WaypointCellPositionHistory__uget_layerList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointCellPositionHistory__m_isCellPositionWithDrop_1__pO__xCellPosition i64 i64 -> i64
fn WaypointCellPositionHistory__m_isCellPositionWithDrop_1__pO__xCellPosition (this p_cellPosition)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    local l_cellPosition : i64 = p_cellPosition
    return (jm_contains_1__hO__xCellPosition (WaypointCellPositionHistory__uget_positionList this) (deref l_cellPosition))
# jsig WaypointCellPositionHistory__m_anyCellPositionWithDrop_1__pO__xBasicArrayList i64 i64 -> i64
fn WaypointCellPositionHistory__m_anyCellPositionWithDrop_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N69793 : bool = true
    loop ()
        if (not (deref jfirst_N69793))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N69793 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jm_isCellPositionWithDrop_1__hO__xCellPosition this (jm_get_1__hI (deref l_list) (deref l_index))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointCellPositionHistory__m_getLayerInterface_1__pO__xCellPosition i64 i64 -> i64
fn WaypointCellPositionHistory__m_getLayerInterface_1__pO__xCellPosition (this p_cellPosition)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    local l_cellPosition : i64 = p_cellPosition
    local l_index : i64 = (jm_indexOf_1__hO__xCellPosition (WaypointCellPositionHistory__uget_positionList this) (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) >= 0:i64)))
        return (jm_get_1__hI (WaypointCellPositionHistory__uget_layerList this) (deref l_index))
    else
        return (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER)

