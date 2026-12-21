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
# jclass GeographicMapTopViewLayerBehavior extends TopViewGameLayerBehavior
global GeographicMapTopViewLayerBehavior__sinit = 0:i64
# jsig GeographicMapTopViewLayerBehavior__clinit -> i64
fn GeographicMapTopViewLayerBehavior__clinit ()
    returning i64
    if ((deref GeographicMapTopViewLayerBehavior__sinit) != 0:i64)
        return 0:i64
    GeographicMapTopViewLayerBehavior__sinit = 1:i64
    (TopViewGameLayerBehavior__clinit)
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__initFields i64 -> i64
fn GeographicMapTopViewLayerBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__init_1 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__init_1 (this p_maxGravityActionIndex)
    returning i64
    let this = (jI this)
    let p_maxGravityActionIndex = (jI p_maxGravityActionIndex)
    local l_maxGravityActionIndex : i64 = p_maxGravityActionIndex
    (TopViewGameLayerBehavior__init_1 this (deref l_maxGravityActionIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapTopViewLayerBehavior__initFields this)
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__new_1 i64 -> i64
fn GeographicMapTopViewLayerBehavior__new_1 (p_maxGravityActionIndex)
    returning i64
    let p_maxGravityActionIndex = (jI p_maxGravityActionIndex)
    (GeographicMapTopViewLayerBehavior__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapTopViewLayerBehavior) (deref jsize_GeographicMapTopViewLayerBehavior))
    (GeographicMapTopViewLayerBehavior__init_1 (deref this) p_maxGravityActionIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y)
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
    return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
# jsig GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__pAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__pAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer)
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
    return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
# jsig GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionFromListIfNotSolidBlockOrOffMap_5__pAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_BasicArrayList_VelocityProperties_AllBinaryLayer i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionFromListIfNotSolidBlockOrOffMap_5__pAAOOO__xBasicGeographicMapA_GeographicMapCellTypeA_BasicArrayList_VelocityProperties_AllBinaryLayer (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPositionList p_velocityProperties p_layer)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_geographicMapCellPositionList = (jI p_geographicMapCellPositionList)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_layer = (jI p_layer)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_geographicMapCellPositionList : i64 = p_geographicMapCellPositionList
    local l_velocityProperties : i64 = p_velocityProperties
    local l_layer : i64 = p_layer
    return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
# jsig GeographicMapTopViewLayerBehavior__m_gravity_4__pOAAO__xVelocityProperties_BasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_gravity_4__pOAAO__xVelocityProperties_BasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (this p_velocityProperties p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition)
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
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__m_left_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_left_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer)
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
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__m_move_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_move_6__pAAOOII__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y)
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
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__m_moveAndLand_7__pAAOOOII__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer_int_int i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_moveAndLand_7__pAAOOOII__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition_VelocityProperties_AllBinaryLayer_int_int (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer p_x p_y)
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
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__m_right_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer i64 i64 i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_right_4__pAAOO__xBasicGeographicMapA_GeographicMapCellTypeA_VelocityProperties_AllBinaryLayer (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer)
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
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__m_hasSolidBlock_2__pAA__xBasicGeographicMapA_GeographicMapCellTypeA i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_hasSolidBlock_2__pAA__xBasicGeographicMapA_GeographicMapCellTypeA (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_size : i64 = (jr_alen (deref l_geographicMapInterfaceArray))
    local l_basicTopViewGeographicMapCellTypeFactory : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72578 : bool = true
    loop ()
        if (not (deref jfirst_N72578))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72578 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_basicTopViewGeographicMapCellTypeFactory = (jm_getGeographicMapCellTypeFactory_0 (jr_aget (deref l_geographicMapInterfaceArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isType_1__hO (jgetf_BLOCK_CELL_TYPE (deref l_basicTopViewGeographicMapCellTypeFactory)) (jr_aget (deref l_geographicMapCellTypeArray) (deref l_index))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapTopViewLayerBehavior__m_isOffMap_2__pAA__xBasicGeographicMapA_GeographicMapCellTypeA i64 i64 i64 -> i64
fn GeographicMapTopViewLayerBehavior__m_isOffMap_2__pAA__xBasicGeographicMapA_GeographicMapCellTypeA (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_size : i64 = (jr_alen (deref l_geographicMapInterfaceArray))
    local l_basicTopViewGeographicMapCellTypeFactory : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72943 : bool = true
    loop ()
        if (not (deref jfirst_N72943))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72943 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_basicTopViewGeographicMapCellTypeFactory = (jm_getGeographicMapCellTypeFactory_0 (jr_aget (deref l_geographicMapInterfaceArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isType_1__hO (jgetf_OFF_MAP_CELL_TYPE (deref l_basicTopViewGeographicMapCellTypeFactory)) (jr_aget (deref l_geographicMapCellTypeArray) (deref l_index))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

