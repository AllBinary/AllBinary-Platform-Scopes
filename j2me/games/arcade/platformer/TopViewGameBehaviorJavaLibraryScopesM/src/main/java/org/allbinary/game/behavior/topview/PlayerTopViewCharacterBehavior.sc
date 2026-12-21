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
# jclass PlayerTopViewCharacterBehavior extends TopViewCharacterBehavior
# jfield PlayerTopViewCharacterBehavior logUtil
global PlayerTopViewCharacterBehavior__sinit = 0:i64
# jsig PlayerTopViewCharacterBehavior__clinit -> i64
fn PlayerTopViewCharacterBehavior__clinit ()
    returning i64
    if ((deref PlayerTopViewCharacterBehavior__sinit) != 0:i64)
        return 0:i64
    PlayerTopViewCharacterBehavior__sinit = 1:i64
    (TopViewCharacterBehavior__clinit)
    return 0:i64
# jsig PlayerTopViewCharacterBehavior__initFields i64 -> i64
fn PlayerTopViewCharacterBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerTopViewCharacterBehavior__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerTopViewCharacterBehavior__init_0 i64 -> i64
fn PlayerTopViewCharacterBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (TopViewCharacterBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlayerTopViewCharacterBehavior__initFields this)
# jsig PlayerTopViewCharacterBehavior__new_0 -> i64
fn PlayerTopViewCharacterBehavior__new_0 ()
    returning i64
    (PlayerTopViewCharacterBehavior__clinit)
    local this : i64 = (jnew (deref jcid_PlayerTopViewCharacterBehavior) (deref jsize_PlayerTopViewCharacterBehavior))
    (PlayerTopViewCharacterBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerTopViewCharacterBehavior__m_terrainEvent_6__pOOIIAO__xAllBinaryLayer_Direction_int_int_BasicGeographicMapA_GeographicMapCellPosition i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlayerTopViewCharacterBehavior__m_terrainEvent_6__pOOIIAO__xAllBinaryLayer_Direction_int_int_BasicGeographicMapA_GeographicMapCellPosition (this p_layer p_direction p_x p_y p_geographicMapInterfaceArray p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_direction = (jI p_direction)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_layer : i64 = p_layer
    local l_direction : i64 = p_direction
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jm_fireEvent_1__hU (TrackingEventHandler__s_getInstance_0) (jm_getNextInstance_1__hO__xAllBinaryLayer (TrackingEventCircularStaticPool__s_getInstance_0) (deref l_layer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerTopViewCharacterBehavior__m_terrainMove_4__pOAII__xAllBinaryLayer_BasicGeographicMapA_int_int i64 i64 i64 i64 i64 -> i64
fn PlayerTopViewCharacterBehavior__m_terrainMove_4__pOAII__xAllBinaryLayer_BasicGeographicMapA_int_int (this p_layer p_geographicMapInterfaceArray p_x p_y)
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
    local l_basicGeographicMapUtil : i64 = (BasicGeographicMapUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPosition_3__hAII__xBasicGeographicMapA_int_int (deref l_basicGeographicMapUtil) (deref l_geographicMapInterfaceArray) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerTopViewCharacterBehavior__m_moveIfOnScreen_3__pOII__xAllBinaryLayer_int_int i64 i64 i64 i64 -> i64
fn PlayerTopViewCharacterBehavior__m_moveIfOnScreen_3__pOII__xAllBinaryLayer_int_int (this p_layer p_ax p_ay)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_ax = (jI p_ax)
    let p_ay = (jI p_ay)
    local l_layer : i64 = p_layer
    local l_ax : i64 = p_ax
    local l_ay : i64 = p_ay
    return 0:i64
# jsig PlayerTopViewCharacterBehavior__m_isTiledLayerMoveable_3__pOII__xAllBinaryTiledLayer_int_int i64 i64 i64 i64 -> i64
fn PlayerTopViewCharacterBehavior__m_isTiledLayerMoveable_3__pOII__xAllBinaryTiledLayer_int_int (this p_terrainTiledLayer p_x p_y)
    returning i64
    let this = (jI this)
    let p_terrainTiledLayer = (jI p_terrainTiledLayer)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_terrainTiledLayer : i64 = p_terrainTiledLayer
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return (jb ((jt (jb ((jt (jb ((ji ((jm_getXP_0 (deref l_terrainTiledLayer)) + (jm_getLastWidth_0 (DisplayInfoSingleton__s_getInstance_0)))) < (jm_getWidth_0 (deref l_terrainTiledLayer))))) or (jt (jb ((deref l_x) < 0:i64)))))) and (jt (jb ((jt (jb ((jm_getXP_0 (deref l_terrainTiledLayer)) > 0:i64))) or (jt (jb ((deref l_x) > 0:i64))))))))

