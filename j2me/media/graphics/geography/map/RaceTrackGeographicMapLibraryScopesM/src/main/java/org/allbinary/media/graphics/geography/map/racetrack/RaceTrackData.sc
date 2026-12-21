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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass RaceTrackData extends Object
# jfield RaceTrackData tileSetImage miniTileSetImage cellWidth cellHeight miniCellWidth miniCellHeight mapArray cellTypeIdToGeographicMapCellTypeArray NO_OVER_PASSES_ARRAY overPassGeographicMapCellPositionArray id
global RaceTrackData__sinit = 0:i64
# jsig RaceTrackData__clinit -> i64
fn RaceTrackData__clinit ()
    returning i64
    if ((deref RaceTrackData__sinit) != 0:i64)
        return 0:i64
    RaceTrackData__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RaceTrackData__initFields i64 -> i64
fn RaceTrackData__initFields (this)
    returning i64
    let this = (jI this)
    (RaceTrackData__uset_tileSetImage this (NullImage__sget_NULL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_miniTileSetImage this (NullImage__sget_NULL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_cellWidth this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_cellHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_miniCellWidth this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_miniCellHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_mapArray this (jgetf_NULL_INT_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_cellTypeIdToGeographicMapCellTypeArray this (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_NO_OVER_PASSES_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__uset_overPassGeographicMapCellPositionArray this (RaceTrackData__uget_NO_OVER_PASSES_ARRAY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackData__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RaceTrackData__init_7 (this p_id p_cellWidth p_cellHeight p_miniCellWidth p_miniCellHeight p_cellTypeIdToGeographicMapCellTypeArray p_mapArray)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_cellWidth = (jI p_cellWidth)
    let p_cellHeight = (jI p_cellHeight)
    let p_miniCellWidth = (jI p_miniCellWidth)
    let p_miniCellHeight = (jI p_miniCellHeight)
    let p_cellTypeIdToGeographicMapCellTypeArray = (jI p_cellTypeIdToGeographicMapCellTypeArray)
    let p_mapArray = (jI p_mapArray)
    local l_id : i64 = p_id
    local l_cellWidth : i64 = p_cellWidth
    local l_cellHeight : i64 = p_cellHeight
    local l_miniCellWidth : i64 = p_miniCellWidth
    local l_miniCellHeight : i64 = p_miniCellHeight
    local l_cellTypeIdToGeographicMapCellTypeArray : i64 = p_cellTypeIdToGeographicMapCellTypeArray
    local l_mapArray : i64 = p_mapArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackData__initFields this)
    (RaceTrackData__uset_id this (deref l_id))
    (RaceTrackData__uset_cellWidth this (deref l_cellWidth))
    (RaceTrackData__uset_cellHeight this (deref l_cellHeight))
    (RaceTrackData__uset_miniCellWidth this (deref l_miniCellWidth))
    (RaceTrackData__uset_miniCellHeight this (deref l_miniCellHeight))
    (RaceTrackData__uset_mapArray this (deref l_mapArray))
    (RaceTrackData__uset_cellTypeIdToGeographicMapCellTypeArray this (deref l_cellTypeIdToGeographicMapCellTypeArray))
    return 0:i64
# jsig RaceTrackData__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RaceTrackData__new_7 (p_id p_cellWidth p_cellHeight p_miniCellWidth p_miniCellHeight p_cellTypeIdToGeographicMapCellTypeArray p_mapArray)
    returning i64
    let p_id = (jI p_id)
    let p_cellWidth = (jI p_cellWidth)
    let p_cellHeight = (jI p_cellHeight)
    let p_miniCellWidth = (jI p_miniCellWidth)
    let p_miniCellHeight = (jI p_miniCellHeight)
    let p_cellTypeIdToGeographicMapCellTypeArray = (jI p_cellTypeIdToGeographicMapCellTypeArray)
    let p_mapArray = (jI p_mapArray)
    (RaceTrackData__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackData) (deref jsize_RaceTrackData))
    (RaceTrackData__init_7 (deref this) p_id p_cellWidth p_cellHeight p_miniCellWidth p_miniCellHeight p_cellTypeIdToGeographicMapCellTypeArray p_mapArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackData__m_setMapArray_1__pA__xintAA i64 i64 -> i64
fn RaceTrackData__m_setMapArray_1__pA__xintAA (this p_mapArray)
    returning i64
    let this = (jI this)
    let p_mapArray = (jI p_mapArray)
    local l_mapArray : i64 = p_mapArray
    (RaceTrackData__uset_mapArray this (deref l_mapArray))
    return 0:i64
# jsig RaceTrackData__m_getMapArray_0 i64 -> i64
fn RaceTrackData__m_getMapArray_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_mapArray this)
# jsig RaceTrackData__m_setCellTypeIdToGeographicMapCellTypeArray_1__pA__xintA i64 i64 -> i64
fn RaceTrackData__m_setCellTypeIdToGeographicMapCellTypeArray_1__pA__xintA (this p_cellTypeIdToGeographicMapCellTypeArray)
    returning i64
    let this = (jI this)
    let p_cellTypeIdToGeographicMapCellTypeArray = (jI p_cellTypeIdToGeographicMapCellTypeArray)
    local l_cellTypeIdToGeographicMapCellTypeArray : i64 = p_cellTypeIdToGeographicMapCellTypeArray
    (RaceTrackData__uset_cellTypeIdToGeographicMapCellTypeArray this (deref l_cellTypeIdToGeographicMapCellTypeArray))
    return 0:i64
# jsig RaceTrackData__m_getCellTypeIdToGeographicMapCellTypeArray_0 i64 -> i64
fn RaceTrackData__m_getCellTypeIdToGeographicMapCellTypeArray_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_cellTypeIdToGeographicMapCellTypeArray this)
# jsig RaceTrackData__m_setCellWidth_1__pI i64 i64 -> i64
fn RaceTrackData__m_setCellWidth_1__pI (this p_cellWidth)
    returning i64
    let this = (jI this)
    let p_cellWidth = (jI p_cellWidth)
    local l_cellWidth : i64 = p_cellWidth
    (RaceTrackData__uset_cellWidth this (deref l_cellWidth))
    return 0:i64
# jsig RaceTrackData__m_getCellWidth_0 i64 -> i64
fn RaceTrackData__m_getCellWidth_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_cellWidth this)
# jsig RaceTrackData__m_setCellHeight_1__pI i64 i64 -> i64
fn RaceTrackData__m_setCellHeight_1__pI (this p_cellHeight)
    returning i64
    let this = (jI this)
    let p_cellHeight = (jI p_cellHeight)
    local l_cellHeight : i64 = p_cellHeight
    (RaceTrackData__uset_cellHeight this (deref l_cellHeight))
    return 0:i64
# jsig RaceTrackData__m_getCellHeight_0 i64 -> i64
fn RaceTrackData__m_getCellHeight_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_cellHeight this)
# jsig RaceTrackData__m_getOverPassGeographicMapCellPositionArray_0 i64 -> i64
fn RaceTrackData__m_getOverPassGeographicMapCellPositionArray_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_overPassGeographicMapCellPositionArray this)
# jsig RaceTrackData__m_setOverPassGeographicMapCellPositionArray_1__pA__xCellPositionA i64 i64 -> i64
fn RaceTrackData__m_setOverPassGeographicMapCellPositionArray_1__pA__xCellPositionA (this p_overPassGeographicMapCellPositionArray)
    returning i64
    let this = (jI this)
    let p_overPassGeographicMapCellPositionArray = (jI p_overPassGeographicMapCellPositionArray)
    local l_overPassGeographicMapCellPositionArray : i64 = p_overPassGeographicMapCellPositionArray
    (RaceTrackData__uset_overPassGeographicMapCellPositionArray this (deref l_overPassGeographicMapCellPositionArray))
    return 0:i64
# jsig RaceTrackData__m_getTileSetImage_0 i64 -> i64
fn RaceTrackData__m_getTileSetImage_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_tileSetImage this)
# jsig RaceTrackData__m_setTileSetImage_1__pO__xImage i64 i64 -> i64
fn RaceTrackData__m_setTileSetImage_1__pO__xImage (this p_tileSetImage)
    returning i64
    let this = (jI this)
    let p_tileSetImage = (jI p_tileSetImage)
    local l_tileSetImage : i64 = p_tileSetImage
    (RaceTrackData__uset_tileSetImage this (deref l_tileSetImage))
    return 0:i64
# jsig RaceTrackData__m_getMiniTileSetImage_0 i64 -> i64
fn RaceTrackData__m_getMiniTileSetImage_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_miniTileSetImage this)
# jsig RaceTrackData__m_setMiniTileSetImage_1__pO__xImage i64 i64 -> i64
fn RaceTrackData__m_setMiniTileSetImage_1__pO__xImage (this p_miniTileSetImage)
    returning i64
    let this = (jI this)
    let p_miniTileSetImage = (jI p_miniTileSetImage)
    local l_miniTileSetImage : i64 = p_miniTileSetImage
    (RaceTrackData__uset_miniTileSetImage this (deref l_miniTileSetImage))
    return 0:i64
# jsig RaceTrackData__m_getMiniCellWidth_0 i64 -> i64
fn RaceTrackData__m_getMiniCellWidth_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_miniCellWidth this)
# jsig RaceTrackData__m_setMiniCellWidth_1__pI i64 i64 -> i64
fn RaceTrackData__m_setMiniCellWidth_1__pI (this p_miniCellWidth)
    returning i64
    let this = (jI this)
    let p_miniCellWidth = (jI p_miniCellWidth)
    local l_miniCellWidth : i64 = p_miniCellWidth
    (RaceTrackData__uset_miniCellWidth this (deref l_miniCellWidth))
    return 0:i64
# jsig RaceTrackData__m_getMiniCellHeight_0 i64 -> i64
fn RaceTrackData__m_getMiniCellHeight_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_miniCellHeight this)
# jsig RaceTrackData__m_setMiniCellHeight_1__pI i64 i64 -> i64
fn RaceTrackData__m_setMiniCellHeight_1__pI (this p_miniCellHeight)
    returning i64
    let this = (jI this)
    let p_miniCellHeight = (jI p_miniCellHeight)
    local l_miniCellHeight : i64 = p_miniCellHeight
    (RaceTrackData__uset_miniCellHeight this (deref l_miniCellHeight))
    return 0:i64
# jsig RaceTrackData__m_setId_1__pO__xInteger i64 i64 -> i64
fn RaceTrackData__m_setId_1__pO__xInteger (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (RaceTrackData__uset_id this (deref l_id))
    return 0:i64
# jsig RaceTrackData__m_getId_0 i64 -> i64
fn RaceTrackData__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackData__uget_id this)

