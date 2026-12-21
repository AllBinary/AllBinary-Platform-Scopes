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
# jpackage org.allbinary.game.behavior.topview.placement
# jclass TileMapPlacementVisitor extends Object
global TileMapPlacementVisitor__sinit = 0:i64
# jsig TileMapPlacementVisitor__clinit -> i64
fn TileMapPlacementVisitor__clinit ()
    returning i64
    if ((deref TileMapPlacementVisitor__sinit) != 0:i64)
        return 0:i64
    TileMapPlacementVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TileMapPlacementVisitor__initFields i64 -> i64
fn TileMapPlacementVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TileMapPlacementVisitor__init_0 i64 -> i64
fn TileMapPlacementVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TileMapPlacementVisitor__initFields this)
# jsig TileMapPlacementVisitor__new_0 -> i64
fn TileMapPlacementVisitor__new_0 ()
    returning i64
    (TileMapPlacementVisitor__clinit)
    local this : i64 = (jnew (deref jcid_TileMapPlacementVisitor) (deref jsize_TileMapPlacementVisitor))
    (TileMapPlacementVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TileMapPlacementVisitor__m_visit_2__pOA__xTiledMap_intAA i64 i64 i64 -> i64
fn TileMapPlacementVisitor__m_visit_2__pOA__xTiledMap_intAA (this p_lastMap p_mapData)
    returning i64
    let this = (jI this)
    let p_lastMap = (jI p_lastMap)
    let p_mapData = (jI p_mapData)
    local l_lastMap : i64 = p_lastMap
    local l_mapData : i64 = p_mapData
    return 0:i64

