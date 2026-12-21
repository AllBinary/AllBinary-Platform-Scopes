#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jpackage org.allbinary.media.graphics.geography.map.drop
# jclass BaseDropCellPositionGenerator extends Object implements DropCellPositionGeneratorInterface
global BaseDropCellPositionGenerator__sinit = 0:i64
# jsig BaseDropCellPositionGenerator__clinit -> i64
fn BaseDropCellPositionGenerator__clinit ()
    returning i64
    if ((deref BaseDropCellPositionGenerator__sinit) != 0:i64)
        return 0:i64
    BaseDropCellPositionGenerator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseDropCellPositionGenerator__initFields i64 -> i64
fn BaseDropCellPositionGenerator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseDropCellPositionGenerator__init_0 i64 -> i64
fn BaseDropCellPositionGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseDropCellPositionGenerator__initFields this)
# jsig BaseDropCellPositionGenerator__new_0 -> i64
fn BaseDropCellPositionGenerator__new_0 ()
    returning i64
    (BaseDropCellPositionGenerator__clinit)
    local this : i64 = (jnew (deref jcid_BaseDropCellPositionGenerator) (deref jsize_BaseDropCellPositionGenerator))
    (BaseDropCellPositionGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseDropCellPositionGenerator__m_getName_0 i64 -> i64
fn BaseDropCellPositionGenerator__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)
# jsig BaseDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap i64 i64 i64 -> i64
fn BaseDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap (this p_allBinaryGameLayerManager p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    return 0:i64
# jsig BaseDropCellPositionGenerator__m_isDropAllowedAt_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn BaseDropCellPositionGenerator__m_isDropAllowedAt_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    return 1:i64
# jsig BaseDropCellPositionGenerator__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn BaseDropCellPositionGenerator__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    return 0:i64

