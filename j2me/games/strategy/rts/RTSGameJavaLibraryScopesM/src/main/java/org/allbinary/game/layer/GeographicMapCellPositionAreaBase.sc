#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass GeographicMapCellPositionAreaBase extends Object implements GeographicMapCellPositionAreaInterface
global GeographicMapCellPositionAreaBase__sinit = 0:i64
global GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE = 0:i64
# jsig GeographicMapCellPositionAreaBase__sget_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE -> i64
fn GeographicMapCellPositionAreaBase__sget_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE ()
    returning i64
    (GeographicMapCellPositionAreaBase__clinit)
    return (deref GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE)
# jsig GeographicMapCellPositionAreaBase__sset_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE i64 -> i64
fn GeographicMapCellPositionAreaBase__sset_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellPositionAreaBase__clinit)
    GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE = v
    return v
# jsig GeographicMapCellPositionAreaBase__clinit -> i64
fn GeographicMapCellPositionAreaBase__clinit ()
    returning i64
    if ((deref GeographicMapCellPositionAreaBase__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPositionAreaBase__sinit = 1:i64
    (Object__clinit)
    GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE = (GeographicMapCellPositionAreaBase__new_0)
    return 0:i64
# jsig GeographicMapCellPositionAreaBase__initFields i64 -> i64
fn GeographicMapCellPositionAreaBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeographicMapCellPositionAreaBase__init_0 i64 -> i64
fn GeographicMapCellPositionAreaBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeographicMapCellPositionAreaBase__initFields this)
# jsig GeographicMapCellPositionAreaBase__new_0 -> i64
fn GeographicMapCellPositionAreaBase__new_0 ()
    returning i64
    (GeographicMapCellPositionAreaBase__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPositionAreaBase) (deref jsize_GeographicMapCellPositionAreaBase))
    (GeographicMapCellPositionAreaBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPositionAreaBase__m_getNextSurroundingGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPositionAreaBase__m_getNextSurroundingGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionAreaBase__m_getOccupyingGeographicMapCellPositionList_0 i64 -> i64
fn GeographicMapCellPositionAreaBase__m_getOccupyingGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionAreaBase__m_getSurroundingGeographicMapCellPositionList_0 i64 -> i64
fn GeographicMapCellPositionAreaBase__m_getSurroundingGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionAreaBase__m_update_1__pO__xBasicGeographicMap i64 i64 -> i64
fn GeographicMapCellPositionAreaBase__m_update_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

