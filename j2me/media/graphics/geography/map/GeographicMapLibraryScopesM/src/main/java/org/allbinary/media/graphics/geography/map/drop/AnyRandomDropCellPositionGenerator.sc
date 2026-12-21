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
# jclass AnyRandomDropCellPositionGenerator extends BaseDropCellPositionGenerator
# jfield AnyRandomDropCellPositionGenerator list geographicMapInterface
global AnyRandomDropCellPositionGenerator__sinit = 0:i64
# jsig AnyRandomDropCellPositionGenerator__clinit -> i64
fn AnyRandomDropCellPositionGenerator__clinit ()
    returning i64
    if ((deref AnyRandomDropCellPositionGenerator__sinit) != 0:i64)
        return 0:i64
    AnyRandomDropCellPositionGenerator__sinit = 1:i64
    (BaseDropCellPositionGenerator__clinit)
    return 0:i64
# jsig AnyRandomDropCellPositionGenerator__initFields i64 -> i64
fn AnyRandomDropCellPositionGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (AnyRandomDropCellPositionGenerator__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnyRandomDropCellPositionGenerator__uset_geographicMapInterface this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnyRandomDropCellPositionGenerator__init_0 i64 -> i64
fn AnyRandomDropCellPositionGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseDropCellPositionGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnyRandomDropCellPositionGenerator__initFields this)
# jsig AnyRandomDropCellPositionGenerator__new_0 -> i64
fn AnyRandomDropCellPositionGenerator__new_0 ()
    returning i64
    (AnyRandomDropCellPositionGenerator__clinit)
    local this : i64 = (jnew (deref jcid_AnyRandomDropCellPositionGenerator) (deref jsize_AnyRandomDropCellPositionGenerator))
    (AnyRandomDropCellPositionGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnyRandomDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap i64 i64 i64 -> i64
fn AnyRandomDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap (this p_allBinaryGameLayerManager p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (AnyRandomDropCellPositionGenerator__uset_geographicMapInterface this (deref l_geographicMapInterface))
    local l_basicGeographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_randomFactory : i64 = (MyRandomFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = (ji ((jm_getColumns_0 (deref l_tiledLayer)) * (jm_getRows_0 (deref l_tiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_randomColumn : i64 = 0:i64
    local l_randomRow : i64 = 0:i64
    local l_geographicMapCellPosition : i64 = 0:i64
    local l_index : i64 = (deref l_total)
    local jfirst_N71238 : bool = true
    loop ()
        jfirst_N71238 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_randomColumn = (jm_getAbsoluteNextInt_1__hI (deref l_randomFactory) (jm_getColumns_0 (deref l_tiledLayer)))
        if ((deref jexc) != 0:i64)
            break;
        l_randomRow = (jm_getAbsoluteNextInt_1__hI (deref l_randomFactory) (jm_getRows_0 (deref l_tiledLayer)))
        if ((deref jexc) != 0:i64)
            break;
        l_geographicMapCellPosition = (jm_getAt_2__hII (deref l_basicGeographicMapCellPositionFactory) (deref l_randomColumn) (deref l_randomRow))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isDropAllowedAt_1__hO__xGeographicMapCellPosition this (deref l_geographicMapCellPosition)))
            (jm_add_1__hO__xGeographicMapCellPosition (AnyRandomDropCellPositionGenerator__uget_list this) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnyRandomDropCellPositionGenerator__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn AnyRandomDropCellPositionGenerator__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    return 0:i64

