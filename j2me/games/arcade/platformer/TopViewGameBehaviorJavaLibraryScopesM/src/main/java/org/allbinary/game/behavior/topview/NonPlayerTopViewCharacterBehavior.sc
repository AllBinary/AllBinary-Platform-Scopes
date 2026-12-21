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
# jclass NonPlayerTopViewCharacterBehavior extends TopViewCharacterBehavior
# jfield NonPlayerTopViewCharacterBehavior geographicMapBehavior CLIFF
global NonPlayerTopViewCharacterBehavior__sinit = 0:i64
# jsig NonPlayerTopViewCharacterBehavior__clinit -> i64
fn NonPlayerTopViewCharacterBehavior__clinit ()
    returning i64
    if ((deref NonPlayerTopViewCharacterBehavior__sinit) != 0:i64)
        return 0:i64
    NonPlayerTopViewCharacterBehavior__sinit = 1:i64
    (TopViewCharacterBehavior__clinit)
    return 0:i64
# jsig NonPlayerTopViewCharacterBehavior__initFields i64 -> i64
fn NonPlayerTopViewCharacterBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (NonPlayerTopViewCharacterBehavior__uset_geographicMapBehavior this (MultiGeographicMapBehavior__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NonPlayerTopViewCharacterBehavior__uset_CLIFF this (BasicTerrainInfo__new_1 (jgetf_DOWN (AngleFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NonPlayerTopViewCharacterBehavior__init_0 i64 -> i64
fn NonPlayerTopViewCharacterBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (TopViewCharacterBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NonPlayerTopViewCharacterBehavior__initFields this)
# jsig NonPlayerTopViewCharacterBehavior__new_0 -> i64
fn NonPlayerTopViewCharacterBehavior__new_0 ()
    returning i64
    (NonPlayerTopViewCharacterBehavior__clinit)
    local this : i64 = (jnew (deref jcid_NonPlayerTopViewCharacterBehavior) (deref jsize_NonPlayerTopViewCharacterBehavior))
    (NonPlayerTopViewCharacterBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NonPlayerTopViewCharacterBehavior__m_terrainEvent_7__pOOIIAAO__xAllBinaryLayer_Direction_int_int_BasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NonPlayerTopViewCharacterBehavior__m_terrainEvent_7__pOOIIAAO__xAllBinaryLayer_Direction_int_int_BasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (this p_layer p_direction p_x p_y p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_direction = (jI p_direction)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_layer : i64 = p_layer
    local l_direction : i64 = p_direction
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_maxColumns : i64 = (jm_getColumns_0 (jm_getAllBinaryTiledLayer_0 (jr_aget (deref l_geographicMapInterfaceArray) 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getColumn_0 (deref l_geographicMapCellPosition)) > 0:i64))) and (jt (jb ((jm_getColumn_0 (deref l_geographicMapCellPosition)) < (deref l_maxColumns)))))))
        local l_nextTerrainGeographicMapCellPosition : i64 = (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
        local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (jr_aget (deref l_geographicMapInterfaceArray) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_direction) == (jgetf_LEFT (DirectionFactory__s_getInstance_0)))))
            l_nextTerrainGeographicMapCellPosition = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (ji ((jm_getColumn_0 (deref l_geographicMapCellPosition)) - 1:i64)) (jm_getRow_0 (deref l_geographicMapCellPosition)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_direction) == (jgetf_RIGHT (DirectionFactory__s_getInstance_0)))))
                l_nextTerrainGeographicMapCellPosition = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (ji ((jm_getColumn_0 (deref l_geographicMapCellPosition)) + 1:i64)) (jm_getRow_0 (deref l_geographicMapCellPosition)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        (jm_getCellTypeAt_3__hAAO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (NonPlayerTopViewCharacterBehavior__uget_geographicMapBehavior this) (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray) (deref l_nextTerrainGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_hasSolidBlock : i64 = (jm_hasSolidBlock_2__hAA__xBasicGeographicMapA_GeographicMapCellTypeA this (deref l_geographicMapInterfaceArray) (deref l_geographicMapCellTypeArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (deref l_hasSolidBlock)))
            local l_terrainEvent : i64 = (jm_getNext_1__hO (TerrainEventCircularStaticPool__s_getInstance_0) (NonPlayerTopViewCharacterBehavior__uget_CLIFF this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_fireEvent_1__hO__xTerrainEvent (TerrainEventHandler__s_getInstance_1__hO__xAllBinaryLayer (deref l_layer)) (deref l_terrainEvent))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig NonPlayerTopViewCharacterBehavior__m_terrainMove_4__pOAII__xAllBinaryLayer_BasicGeographicMapA_int_int i64 i64 i64 i64 i64 -> i64
fn NonPlayerTopViewCharacterBehavior__m_terrainMove_4__pOAII__xAllBinaryLayer_BasicGeographicMapA_int_int (this p_layer p_geographicMapInterfaceArray p_x p_y)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_layer : i64 = p_layer
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_moveDXY_2__hII (deref l_layer) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

