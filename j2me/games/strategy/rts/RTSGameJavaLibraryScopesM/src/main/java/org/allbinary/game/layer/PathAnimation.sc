#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jclass PathAnimation extends Animation
# jfield PathAnimation logUtil linePathAnimation pathFindingLayer allBinaryGameLayerManagerP startColor middleColor endColor
global PathAnimation__sinit = 0:i64
# jsig PathAnimation__clinit -> i64
fn PathAnimation__clinit ()
    returning i64
    if ((deref PathAnimation__sinit) != 0:i64)
        return 0:i64
    PathAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig PathAnimation__initFields i64 -> i64
fn PathAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (PathAnimation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathAnimation__uset_allBinaryGameLayerManagerP this (AllBinaryGameLayerManager__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathAnimation__uset_startColor this (jgetf_RED (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathAnimation__uset_middleColor this (jgetf_BLUE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathAnimation__uset_endColor this (jgetf_GREEN (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathAnimation__init_2 i64 i64 i64 -> i64
fn PathAnimation__init_2 (this p_pathFindingLayer p_linePathAnimation)
    returning i64
    let this = (jI this)
    let p_pathFindingLayer = (jI p_pathFindingLayer)
    let p_linePathAnimation = (jI p_linePathAnimation)
    local l_pathFindingLayer : i64 = p_pathFindingLayer
    local l_linePathAnimation : i64 = p_linePathAnimation
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathAnimation__initFields this)
    (PathAnimation__uset_pathFindingLayer this (deref l_pathFindingLayer))
    (PathAnimation__uset_linePathAnimation this (deref l_linePathAnimation))
    return 0:i64
# jsig PathAnimation__new_2 i64 i64 -> i64
fn PathAnimation__new_2 (p_pathFindingLayer p_linePathAnimation)
    returning i64
    let p_pathFindingLayer = (jI p_pathFindingLayer)
    let p_linePathAnimation = (jI p_linePathAnimation)
    (PathAnimation__clinit)
    local this : i64 = (jnew (deref jcid_PathAnimation) (deref jsize_PathAnimation))
    (PathAnimation__init_2 (deref this) p_pathFindingLayer p_linePathAnimation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathAnimation__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn PathAnimation__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (PathAnimation__uset_allBinaryGameLayerManagerP this (deref l_allBinaryGameLayerManager))
    return 0:i64
# jsig PathAnimation__m_nextFrame_0 i64 -> i64
fn PathAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn PathAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    loop ()
        local l_waypointBehaviorBase : i64 = (jm_getWaypointBehavior_0 (PathAnimation__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_waypointBehaviorBase) != 0:i64)))
            local l_geographicMapCellHistory : i64 = (jm_getCurrentGeographicMapCellHistory_0 (deref l_waypointBehaviorBase))
            if ((deref jexc) != 0:i64)
                break;
            local l_list : i64 = (jm_getTracked_0 (deref l_geographicMapCellHistory))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_size) > 0:i64)))
                local l_geographicMapCompositeInterface : i64 = (PathAnimation__uget_allBinaryGameLayerManagerP this)
                local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
                if ((deref jexc) != 0:i64)
                    break;
                local l_geographicMapCellPosition : i64 = (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
                local l_nextPoint : i64 = 0:i64
                local l_point : i64 = 0:i64
                local l_start : i64 = (ji ((deref l_size) - 2:i64))
                local l_index : i64 = 0:i64
                local jfirst_N76944 : bool = true
                loop ()
                    if (not (deref jfirst_N76944))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N76944 = false
                    if (not (jt (jb ((deref l_index) < (ji ((deref l_size) - 1:i64))))))
                        break;
                    if (jt (jb ((deref l_index) == (deref l_start))))
                        (jm_setBasicColorP_1__hO this (PathAnimation__uget_startColor this))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setBasicColorP3_3__hOUI (PathAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jm_isVisited_1__hO__xGeographicMapCellPosition (deref l_geographicMapCellHistory) (deref l_geographicMapCellPosition)))
                            (jm_setBasicColorP_1__hO this (PathAnimation__uget_endColor this))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setBasicColorP3_3__hOUI (PathAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            (jm_setBasicColorP_1__hO this (PathAnimation__uget_middleColor this))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setBasicColorP3_3__hOUI (PathAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    l_geographicMapCellPosition = (jm_get_1__hI (deref l_list) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_point = (jm_getMidPoint_0 (deref l_geographicMapCellPosition))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_geographicMapCellPosition = (jm_get_1__hI (deref l_list) (ji ((deref l_index) + 1:i64)))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_nextPoint = (jm_getMidPoint_0 (deref l_geographicMapCellPosition))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_paint_4__hOOOO__xGraphics_GPoint_GPoint_AllBinaryTiledLayer (PathAnimation__uget_linePathAnimation this) (deref l_graphics) (deref l_point) (deref l_nextPoint) (deref l_tiledLayer))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (PathAnimation__uget_logUtil this) (jr_str "Cleared Target") this (jgetf_PAINT (CanvasStrings__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

