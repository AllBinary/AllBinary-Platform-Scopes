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
# jpackage org.allbinary.media.graphics.geography.map.racetrack.drop
# jclass RaceTrackRandomDropCellPositionGenerator extends RaceTrackDropCellPositionGenerator
# jfield RaceTrackRandomDropCellPositionGenerator myRandomFactory cellsPerRowOrColumn totalCells rowArray columnArray cellWidth cellHeight
global RaceTrackRandomDropCellPositionGenerator__sinit = 0:i64
global RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON = 0:i64
# jsig RaceTrackRandomDropCellPositionGenerator__sget_SINGLETON -> i64
fn RaceTrackRandomDropCellPositionGenerator__sget_SINGLETON ()
    returning i64
    (RaceTrackRandomDropCellPositionGenerator__clinit)
    return (deref RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON)
# jsig RaceTrackRandomDropCellPositionGenerator__sset_SINGLETON i64 -> i64
fn RaceTrackRandomDropCellPositionGenerator__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RaceTrackRandomDropCellPositionGenerator__clinit)
    RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON = v
    return v
# jsig RaceTrackRandomDropCellPositionGenerator__clinit -> i64
fn RaceTrackRandomDropCellPositionGenerator__clinit ()
    returning i64
    if ((deref RaceTrackRandomDropCellPositionGenerator__sinit) != 0:i64)
        return 0:i64
    RaceTrackRandomDropCellPositionGenerator__sinit = 1:i64
    (RaceTrackDropCellPositionGenerator__clinit)
    RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON = (RaceTrackRandomDropCellPositionGenerator__new_0)
    return 0:i64
# jsig RaceTrackRandomDropCellPositionGenerator__initFields i64 -> i64
fn RaceTrackRandomDropCellPositionGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (RaceTrackRandomDropCellPositionGenerator__uset_myRandomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRandomDropCellPositionGenerator__uset_cellsPerRowOrColumn this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRandomDropCellPositionGenerator__uset_totalCells this (ji ((RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn this) * (RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRandomDropCellPositionGenerator__uset_rowArray this (do (let ja1 = (jr_newArray 9:i64)) (jr_aput ja1 0:i64 0:i64) (jr_aput ja1 1:i64 1:i64) (jr_aput ja1 2:i64 2:i64) (jr_aput ja1 3:i64 0:i64) (jr_aput ja1 4:i64 1:i64) (jr_aput ja1 5:i64 2:i64) (jr_aput ja1 6:i64 0:i64) (jr_aput ja1 7:i64 1:i64) (jr_aput ja1 8:i64 2:i64) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRandomDropCellPositionGenerator__uset_columnArray this (do (let ja2 = (jr_newArray 9:i64)) (jr_aput ja2 0:i64 0:i64) (jr_aput ja2 1:i64 0:i64) (jr_aput ja2 2:i64 0:i64) (jr_aput ja2 3:i64 1:i64) (jr_aput ja2 4:i64 1:i64) (jr_aput ja2 5:i64 1:i64) (jr_aput ja2 6:i64 2:i64) (jr_aput ja2 7:i64 2:i64) (jr_aput ja2 8:i64 2:i64) ja2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackRandomDropCellPositionGenerator__s_getInstance_0 -> i64
fn RaceTrackRandomDropCellPositionGenerator__s_getInstance_0 ()
    returning i64
    (RaceTrackRandomDropCellPositionGenerator__clinit)
    return (RaceTrackRandomDropCellPositionGenerator__sget_SINGLETON)
# jsig RaceTrackRandomDropCellPositionGenerator__init_0 i64 -> i64
fn RaceTrackRandomDropCellPositionGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (RaceTrackDropCellPositionGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRandomDropCellPositionGenerator__initFields this)
    return 0:i64
# jsig RaceTrackRandomDropCellPositionGenerator__new_0 -> i64
fn RaceTrackRandomDropCellPositionGenerator__new_0 ()
    returning i64
    (RaceTrackRandomDropCellPositionGenerator__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackRandomDropCellPositionGenerator) (deref jsize_RaceTrackRandomDropCellPositionGenerator))
    (RaceTrackRandomDropCellPositionGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackRandomDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap i64 i64 i64 -> i64
fn RaceTrackRandomDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap (this p_allBinaryGameLayerManager p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (RaceTrackDropCellPositionGenerator__m_update_2__hOO__xAllBinaryGameLayerManager_BasicGeographicMap this (deref l_allBinaryGameLayerManager) (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRandomDropCellPositionGenerator__uset_cellWidth this (jidiv (jm_getCellWidth_0 (deref l_tiledLayer)) (RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRandomDropCellPositionGenerator__uset_cellHeight this (jidiv (jm_getCellHeight_0 (deref l_tiledLayer)) (RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackRandomDropCellPositionGenerator__m_drop_2__pOI__xAllBinaryLayerManager_int i64 i64 i64 -> i64
fn RaceTrackRandomDropCellPositionGenerator__m_drop_2__pOI__xAllBinaryLayerManager_int (this p_allBinaryLayerManager p_index)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    let p_index = (jI p_index)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_index : i64 = p_index
    local l_geographicMapCellPosition : i64 = (jm_get_1__hI (RaceTrackRandomDropCellPositionGenerator__uget_list this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_randomCell : i64 = (jm_getAbsoluteNextInt_1__hI (RaceTrackRandomDropCellPositionGenerator__uget_myRandomFactory this) (RaceTrackRandomDropCellPositionGenerator__uget_totalCells this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_row : i64 = (jr_aget (RaceTrackRandomDropCellPositionGenerator__uget_rowArray this) (deref l_randomCell))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = (jr_aget (RaceTrackRandomDropCellPositionGenerator__uget_columnArray this) (deref l_randomCell))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (ji ((jm_getX_0 (deref l_point)) + (ji ((deref l_row) * (RaceTrackRandomDropCellPositionGenerator__uget_cellWidth this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (ji ((jm_getY_0 (deref l_point)) + (ji ((deref l_column) * (RaceTrackRandomDropCellPositionGenerator__uget_cellHeight this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pickedUpLayerInterfaceFactory : i64 = (jm_getRandomInstance_0 (DropLayerFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (RaceTrackRandomDropCellPositionGenerator__uget_raceTrackGeographicMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pickupLayer : i64 = (jm_getInstanceXYZ_4__hOIII__xPickedUpLayerInterfaceFactoryInterface_int_int_int (PickupLayerCircularStaticPool__s_getInstance_0) (deref l_pickedUpLayerInterfaceFactory) (deref l_x) (deref l_y) (ji ((jm_getZP_0 (deref l_tiledLayer)) + 3:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTiledLayer_1__hO__xAllBinaryTiledLayer (deref l_pickupLayer) (deref l_tiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_allBinaryLayerManager) (jr_strOf (deref l_pickupLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

