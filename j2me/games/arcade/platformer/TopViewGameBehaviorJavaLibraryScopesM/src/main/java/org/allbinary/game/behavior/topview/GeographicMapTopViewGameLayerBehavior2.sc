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
# jpackage org.allbinary.game.behavior.topview
# jclass GeographicMapTopViewGameLayerBehavior2 extends GeographicMapTopViewLayerBehavior
# jfield GeographicMapTopViewGameLayerBehavior2 gravityUtil geographicMapBehavior autoStepBlocks offsetY previousGeographicMapCellPosition
global GeographicMapTopViewGameLayerBehavior2__sinit = 0:i64
# jsig GeographicMapTopViewGameLayerBehavior2__clinit -> i64
fn GeographicMapTopViewGameLayerBehavior2__clinit ()
    returning i64
    if ((deref GeographicMapTopViewGameLayerBehavior2__sinit) != 0:i64)
        return 0:i64
    GeographicMapTopViewGameLayerBehavior2__sinit = 1:i64
    (GeographicMapTopViewLayerBehavior__clinit)
    return 0:i64
# jsig GeographicMapTopViewGameLayerBehavior2__initFields i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapTopViewGameLayerBehavior2__uset_gravityUtil this (GravityUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapTopViewGameLayerBehavior2__uset_geographicMapBehavior this (MultiGeographicMapBehavior__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapTopViewGameLayerBehavior2__init_3 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__init_3 (this p_maxGravityActionIndex p_autoStepBlocks p_offsetY)
    returning i64
    let this = (jI this)
    let p_maxGravityActionIndex = (jI p_maxGravityActionIndex)
    let p_autoStepBlocks = (jI p_autoStepBlocks)
    let p_offsetY = (jI p_offsetY)
    local l_maxGravityActionIndex : i64 = p_maxGravityActionIndex
    local l_autoStepBlocks : i64 = p_autoStepBlocks
    local l_offsetY : i64 = p_offsetY
    (GeographicMapTopViewLayerBehavior__init_1 this (deref l_maxGravityActionIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapTopViewGameLayerBehavior2__initFields this)
    (GeographicMapTopViewGameLayerBehavior2__uset_autoStepBlocks this (deref l_autoStepBlocks))
    (GeographicMapTopViewGameLayerBehavior2__uset_offsetY this (deref l_offsetY))
    return 0:i64
# jsig GeographicMapTopViewGameLayerBehavior2__new_3 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__new_3 (p_maxGravityActionIndex p_autoStepBlocks p_offsetY)
    returning i64
    let p_maxGravityActionIndex = (jI p_maxGravityActionIndex)
    let p_autoStepBlocks = (jI p_autoStepBlocks)
    let p_offsetY = (jI p_offsetY)
    (GeographicMapTopViewGameLayerBehavior2__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapTopViewGameLayerBehavior2) (deref jsize_GeographicMapTopViewGameLayerBehavior2))
    (GeographicMapTopViewGameLayerBehavior2__init_3 (deref this) p_maxGravityActionIndex p_autoStepBlocks p_offsetY)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapTopViewGameLayerBehavior2__m_gravity_4__pOAAO__xVelocityProperties_BasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_gravity_4__pOAAO__xVelocityProperties_BasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (this p_velocityProperties p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        (jm_getCellTypeAt_3__hAAO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior this) (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_hasSolidBlock : i64 = (jm_hasSolidBlock_2__hAA__xBasicGeographicMapA_GeographicMapCellTypeA this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (deref l_hasSolidBlock)))
            (jm_process_2__hOI__xVelocityProperties_int (GeographicMapTopViewGameLayerBehavior2__uget_gravityUtil this) (deref l_velocityProperties) (jgetf_GAME_GRAVITY_VELOCITY (GeographicMapTopViewGameLayerBehavior2__uget_gravityUtil this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_limitXYToForwardAndReverseMaxVelocity_0 (deref l_velocityProperties))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_gravity_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            _;
        _;
    return 0:i64
# jsig GeographicMapTopViewGameLayerBehavior2__m_getPositionTopLeft_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getPositionTopLeft_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_layer p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_layer = (jI p_layer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_layer : i64 = p_layer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_xCellPosition : i64 = (ji ((jm_getXP_0 (deref l_layer)) + (ji (0:i64 - (deref l_x)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yCellPosition : i64 = (ji ((jm_getYP_0 (deref l_layer)) + (ji (0:i64 - (deref l_y)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCellPositionAtXYNoThrow_2__hII (jr_aget (deref l_geographicMapInterfaceArray) 0:i64) (deref l_xCellPosition) (deref l_yCellPosition))
# jsig GeographicMapTopViewGameLayerBehavior2__m_getPositionTopRight_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getPositionTopRight_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_layer p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_layer = (jI p_layer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_layer : i64 = p_layer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_xCellPosition : i64 = (ji ((ji ((jm_getXP_0 (deref l_layer)) + (ji (0:i64 - (deref l_x))))) + (jm_getWidth_0 (deref l_layer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yCellPosition : i64 = (ji ((jm_getYP_0 (deref l_layer)) + (ji (0:i64 - (deref l_y)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCellPositionAtXYNoThrow_2__hII (jr_aget (deref l_geographicMapInterfaceArray) 0:i64) (deref l_xCellPosition) (deref l_yCellPosition))
# jsig GeographicMapTopViewGameLayerBehavior2__m_getPositionBottomLeft_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getPositionBottomLeft_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_layer p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_layer = (jI p_layer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_layer : i64 = p_layer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_xCellPosition : i64 = (ji ((jm_getXP_0 (deref l_layer)) + (ji (0:i64 - (deref l_x)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yCellPosition : i64 = (ji ((ji ((jm_getYP_0 (deref l_layer)) + (ji (0:i64 - (deref l_y))))) + (jm_getHeight_0 (deref l_layer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCellPositionAtXYNoThrow_2__hII (jr_aget (deref l_geographicMapInterfaceArray) 0:i64) (deref l_xCellPosition) (deref l_yCellPosition))
# jsig GeographicMapTopViewGameLayerBehavior2__m_getPositionBottomRight_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getPositionBottomRight_4__pAOII__xBasicGeographicMapA_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_layer p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_layer = (jI p_layer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_layer : i64 = p_layer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_xCellPosition : i64 = (ji ((ji ((jm_getXP_0 (deref l_layer)) + (ji (0:i64 - (deref l_x))))) + (jm_getWidth_0 (deref l_layer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yCellPosition : i64 = (ji ((ji ((jm_getYP_0 (deref l_layer)) + (ji (0:i64 - (deref l_y))))) + (jm_getHeight_0 (deref l_layer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCellPositionAtXYNoThrow_2__hII (jr_aget (deref l_geographicMapInterfaceArray) 0:i64) (deref l_xCellPosition) (deref l_yCellPosition))
# jsig GeographicMapTopViewGameLayerBehavior2__m_getLeftPosition_2__pAO__xBasicGeographicMapA_AllBinaryLayer i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getLeftPosition_2__pAO__xBasicGeographicMapA_AllBinaryLayer (this p_geographicMapInterfaceArray p_layer)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_layer = (jI p_layer)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_layer : i64 = p_layer
    local l_xCellPosition : i64 = (jm_getXP_0 (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yCellPosition : i64 = (ji ((jm_getYP_0 (deref l_layer)) + (jm_getHeight_0 (deref l_layer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCellPositionAtXYNoThrow_2__hII (jr_aget (deref l_geographicMapInterfaceArray) 0:i64) (deref l_xCellPosition) (deref l_yCellPosition))
# jsig GeographicMapTopViewGameLayerBehavior2__m_getRightPosition_2__pAO__xBasicGeographicMapA_AllBinaryLayer i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getRightPosition_2__pAO__xBasicGeographicMapA_AllBinaryLayer (this p_geographicMapInterfaceArray p_layer)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_layer = (jI p_layer)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_layer : i64 = p_layer
    local l_xCellPosition : i64 = (ji ((jm_getXP_0 (deref l_layer)) + (jm_getWidth_0 (deref l_layer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yCellPosition : i64 = (ji ((jm_getYP_0 (deref l_layer)) + (jm_getHeight_0 (deref l_layer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCellPositionAtXYNoThrow_2__hII (jr_aget (deref l_geographicMapInterfaceArray) 0:i64) (deref l_xCellPosition) (deref l_yCellPosition))
# jsig GeographicMapTopViewGameLayerBehavior2__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_layer = (jI p_layer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_velocityProperties : i64 = p_velocityProperties
    local l_layer : i64 = p_layer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_geographicMapCellPosition : i64 = (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
    local l_topLeftGeographicMapCellPosition : i64 = (jm_getPositionTopLeft_4__hAOII__xBasicGeographicMapA_AllBinaryLayer_int_int this (deref l_geographicMapInterfaceArray) (deref l_layer) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_geographicMapCellPosition = (jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_topLeftGeographicMapCellPosition) (deref l_velocityProperties) (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) == (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
    local l_topRightGeographicMapCellPosition : i64 = (jm_getPositionTopRight_4__hAOII__xBasicGeographicMapA_AllBinaryLayer_int_int this (deref l_geographicMapInterfaceArray) (deref l_layer) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_geographicMapCellPosition = (jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_topRightGeographicMapCellPosition) (deref l_velocityProperties) (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) == (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
    local l_bottomLeftGeographicMapCellPosition : i64 = (jm_getPositionBottomLeft_4__hAOII__xBasicGeographicMapA_AllBinaryLayer_int_int this (deref l_geographicMapInterfaceArray) (deref l_layer) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_geographicMapCellPosition = (jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_bottomLeftGeographicMapCellPosition) (deref l_velocityProperties) (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) == (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
    local l_bottomRightGeographicMapCellPosition : i64 = (jm_getPositionBottomRight_4__hAOII__xBasicGeographicMapA_AllBinaryLayer_int_int this (deref l_geographicMapInterfaceArray) (deref l_layer) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_geographicMapCellPosition = (jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_bottomRightGeographicMapCellPosition) (deref l_velocityProperties) (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) == (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        _;
    else
        _;
    return (deref l_geographicMapCellPosition)
# jsig GeographicMapTopViewGameLayerBehavior2__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__pAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__pAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_layer = (jI p_layer)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_velocityProperties : i64 = p_velocityProperties
    local l_layer : i64 = p_layer
    if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        local l_possibleStepGeographicMapCellPosition : i64 = (deref l_geographicMapCellPosition)
        local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (jr_aget (deref l_geographicMapInterfaceArray) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getColumn_0 (deref l_possibleStepGeographicMapCellPosition)) > 0:i64))) and (jt (jb ((jm_getRow_0 (deref l_possibleStepGeographicMapCellPosition)) > 0:i64)))))) and (jt (jb ((jm_getColumn_0 (deref l_possibleStepGeographicMapCellPosition)) < (jm_getColumns_0 (deref l_tiledLayer)))))))) and (jt (jb ((jm_getRow_0 (deref l_possibleStepGeographicMapCellPosition)) < (jm_getRows_0 (deref l_tiledLayer))))))))
            (jm_getCellTypeAt_3__hAAO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior this) (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_possibleStepGeographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_hasSolidBlock : i64 = (jm_hasSolidBlock_2__hAA__xBasicGeographicMapA_GeographicMapCellTypeA this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_hasOffMap : i64 = (jm_isOffMap_2__hAA__xBasicGeographicMapA_GeographicMapCellTypeA this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jt (deref l_hasSolidBlock)) or (jt (deref l_hasOffMap)))))
                (GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
                return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
            else
                (GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition this (deref l_possibleStepGeographicMapCellPosition))
                return (deref l_possibleStepGeographicMapCellPosition)
        _;
    else
        _;
    (GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
# jsig GeographicMapTopViewGameLayerBehavior2__m_moveAndLand_7__pAAOOOII__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer_int_int i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_moveAndLand_7__pAAOOOII__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_layer = (jI p_layer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_velocityProperties : i64 = p_velocityProperties
    local l_layer : i64 = p_layer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        local l_topViewCharacterInterface : i64 = (deref l_layer)
        (jm_terrainMove_4__hAAII__xBasicGeographicMapA_GeographicMapCellTypeA_int_int (deref l_topViewCharacterInterface) (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    return 0:i64
# jsig GeographicMapTopViewGameLayerBehavior2__m_move_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_move_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_layer = (jI p_layer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_velocityProperties : i64 = p_velocityProperties
    local l_layer : i64 = p_layer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_geographicMapCellPosition : i64 = (jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__hAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_velocityProperties) (deref l_layer) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_moveAndLand_7__hAAOOOII__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer_int_int this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_geographicMapCellPosition) (deref l_velocityProperties) (deref l_layer) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) == (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        return 0:i64
    else
        return 1:i64
# jsig GeographicMapTopViewGameLayerBehavior2__m_left_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_left_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_layer = (jI p_layer)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_velocityProperties : i64 = p_velocityProperties
    local l_layer : i64 = p_layer
    local l_geographicMapCellPosition : i64 = (jm_getLeftPosition_2__hAO__xBasicGeographicMapA_AllBinaryLayer this (deref l_geographicMapInterfaceArray) (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        local l_possibleStepGeographicMapCellPosition : i64 = (jm_getAt_2__hII (jm_getGeographicMapCellPositionFactory_0 (jr_aget (deref l_geographicMapInterfaceArray) 0:i64)) (jm_getColumn_0 (deref l_geographicMapCellPosition)) (ji ((jm_getRow_0 (deref l_geographicMapCellPosition)) - 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_getCellTypeAt_3__hAAO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior this) (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_possibleStepGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_hasSolidBlock : i64 = (jm_hasSolidBlock_2__hAA__xBasicGeographicMapA_GeographicMapCellTypeA this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (deref l_hasSolidBlock))
            if (jt (GeographicMapTopViewGameLayerBehavior2__uget_autoStepBlocks this))
                local l_topViewCharacterInterface : i64 = (deref l_layer)
                (jm_leftp_0 (deref l_topViewCharacterInterface))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_setint_1__hI (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            local l_topViewCharacterInterface : i64 = (deref l_layer)
            (jm_leftp_0 (deref l_topViewCharacterInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig GeographicMapTopViewGameLayerBehavior2__m_right_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewGameLayerBehavior2__m_right_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_layer = (jI p_layer)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_velocityProperties : i64 = p_velocityProperties
    local l_layer : i64 = p_layer
    local l_geographicMapCellPosition : i64 = (jm_getRightPosition_2__hAO__xBasicGeographicMapA_AllBinaryLayer this (deref l_geographicMapInterfaceArray) (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        local l_possibleStepGeographicMapCellPosition : i64 = (jm_getAt_2__hII (jm_getGeographicMapCellPositionFactory_0 (jr_aget (deref l_geographicMapInterfaceArray) 0:i64)) (jm_getColumn_0 (deref l_geographicMapCellPosition)) (ji ((jm_getRow_0 (deref l_geographicMapCellPosition)) - 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_getCellTypeAt_3__hAAO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior this) (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_possibleStepGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_hasSolidBlock : i64 = (jm_hasSolidBlock_2__hAA__xBasicGeographicMapA_GeographicMapCellTypeA this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (deref l_hasSolidBlock))
            if (jt (GeographicMapTopViewGameLayerBehavior2__uget_autoStepBlocks this))
                local l_topViewCharacterInterface : i64 = (deref l_layer)
                (jm_rightp_0 (deref l_topViewCharacterInterface))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_setint_1__hI (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties)) 0:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            local l_topViewCharacterInterface : i64 = (deref l_layer)
            (jm_rightp_0 (deref l_topViewCharacterInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

