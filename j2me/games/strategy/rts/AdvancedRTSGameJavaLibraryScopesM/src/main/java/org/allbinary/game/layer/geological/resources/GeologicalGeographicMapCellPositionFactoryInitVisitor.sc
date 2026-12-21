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
# jpackage org.allbinary.game.layer.geological.resources
# jclass GeologicalGeographicMapCellPositionFactoryInitVisitor extends Object implements GeographicMapCellPositionFactoryInitVisitorInterface
global GeologicalGeographicMapCellPositionFactoryInitVisitor__sinit = 0:i64
# jsig GeologicalGeographicMapCellPositionFactoryInitVisitor__clinit -> i64
fn GeologicalGeographicMapCellPositionFactoryInitVisitor__clinit ()
    returning i64
    if ((deref GeologicalGeographicMapCellPositionFactoryInitVisitor__sinit) != 0:i64)
        return 0:i64
    GeologicalGeographicMapCellPositionFactoryInitVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GeologicalGeographicMapCellPositionFactoryInitVisitor__initFields i64 -> i64
fn GeologicalGeographicMapCellPositionFactoryInitVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeologicalGeographicMapCellPositionFactoryInitVisitor__init_0 i64 -> i64
fn GeologicalGeographicMapCellPositionFactoryInitVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeologicalGeographicMapCellPositionFactoryInitVisitor__initFields this)
# jsig GeologicalGeographicMapCellPositionFactoryInitVisitor__new_0 -> i64
fn GeologicalGeographicMapCellPositionFactoryInitVisitor__new_0 ()
    returning i64
    (GeologicalGeographicMapCellPositionFactoryInitVisitor__clinit)
    local this : i64 = (jnew (deref jcid_GeologicalGeographicMapCellPositionFactoryInitVisitor) (deref jsize_GeologicalGeographicMapCellPositionFactoryInitVisitor))
    (GeologicalGeographicMapCellPositionFactoryInitVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeologicalGeographicMapCellPositionFactoryInitVisitor__m_visit_2__pOO__xAllBinaryTiledLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn GeologicalGeographicMapCellPositionFactoryInitVisitor__m_visit_2__pOO__xAllBinaryTiledLayer_GeographicMapCellPosition (this p_tiledLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_tiledLayer : i64 = p_tiledLayer
    local l_cellPosition : i64 = p_cellPosition
    local l_geologicalGeographicMapCellPosition : i64 = (deref l_cellPosition)
    (jm_init_0 (jm_getGeologicalResource_0 (deref l_geologicalGeographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

