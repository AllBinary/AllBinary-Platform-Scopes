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
# jpackage org.allbinary.media.graphics.geography.map
# jclass CachingGeographicMapCellPositionFactory extends BasicGeographicMapCellPositionFactory
global CachingGeographicMapCellPositionFactory__sinit = 0:i64
# jsig CachingGeographicMapCellPositionFactory__clinit -> i64
fn CachingGeographicMapCellPositionFactory__clinit ()
    returning i64
    if ((deref CachingGeographicMapCellPositionFactory__sinit) != 0:i64)
        return 0:i64
    CachingGeographicMapCellPositionFactory__sinit = 1:i64
    (BasicGeographicMapCellPositionFactory__clinit)
    return 0:i64
# jsig CachingGeographicMapCellPositionFactory__initFields i64 -> i64
fn CachingGeographicMapCellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CachingGeographicMapCellPositionFactory__init_1 i64 i64 -> i64
fn CachingGeographicMapCellPositionFactory__init_1 (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (BasicGeographicMapCellPositionFactory__init_1 this (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachingGeographicMapCellPositionFactory__initFields this)
    return 0:i64
# jsig CachingGeographicMapCellPositionFactory__new_1 i64 -> i64
fn CachingGeographicMapCellPositionFactory__new_1 (p_geographicMapInterface)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    (CachingGeographicMapCellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_CachingGeographicMapCellPositionFactory) (deref jsize_CachingGeographicMapCellPositionFactory))
    (CachingGeographicMapCellPositionFactory__init_1 (deref this) p_geographicMapInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CachingGeographicMapCellPositionFactory__m_createInstance_4__pIIII i64 i64 i64 i64 i64 -> i64
fn CachingGeographicMapCellPositionFactory__m_createInstance_4__pIIII (this p_i_column p_i_row p_width p_height)
    returning i64
    let this = (jI this)
    let p_i_column = (jI p_i_column)
    let p_i_row = (jI p_i_row)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_i_column : i64 = p_i_column
    local l_i_row : i64 = p_i_row
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_hashtable : i64 = (GeographicMapCellPositionFactory__s_getHashtable_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellPositionKey : i64 = (CellPosition__s_toStringColRow_2__hII (deref l_i_column) (deref l_i_row))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellPositionCanBeNull : i64 = (jm_get_1__hS (deref l_hashtable) (deref l_cellPositionKey))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cellPositionCanBeNull) == 0:i64)))
        l_cellPositionCanBeNull = (jm_getInstance_7__hUIIIIII (CachingGeographicMapCellPositionFactory__uget_geographicMapCellPositionFactoryInterface this) (CachingGeographicMapCellPositionFactory__uget_geographicMapInterface this) (deref l_i_column) (deref l_i_row) (jm_getColumns_0 this) (jm_getRows_0 this) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (jr_aget (CachingGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray this) (deref l_i_row)) (deref l_i_column) (deref l_cellPositionCanBeNull))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSO__xString_Any (deref l_hashtable) (deref l_cellPositionKey) (deref l_cellPositionCanBeNull))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_cellPositionCanBeNull)

