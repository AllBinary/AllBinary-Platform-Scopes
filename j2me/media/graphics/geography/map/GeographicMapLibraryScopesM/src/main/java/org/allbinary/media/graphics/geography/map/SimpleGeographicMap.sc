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
# jclass SimpleGeographicMap extends Object
# jfield SimpleGeographicMap commonStrings id name cellTypeIdToGeographicMapCellType tiledLayer foregroundBasicColor backgroundBasicColor geographicMapCellTypeFactory
global SimpleGeographicMap__sinit = 0:i64
# jsig SimpleGeographicMap__clinit -> i64
fn SimpleGeographicMap__clinit ()
    returning i64
    if ((deref SimpleGeographicMap__sinit) != 0:i64)
        return 0:i64
    SimpleGeographicMap__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SimpleGeographicMap__initFields i64 -> i64
fn SimpleGeographicMap__initFields (this)
    returning i64
    let this = (jI this)
    (SimpleGeographicMap__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleGeographicMap__uset_foregroundBasicColor this (jgetf_NULL_COLOR (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleGeographicMap__uset_backgroundBasicColor this (jgetf_NULL_COLOR (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleGeographicMap__uset_geographicMapCellTypeFactory this (GeographicMapCellTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleGeographicMap__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SimpleGeographicMap__init_6 (this p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_cellTypeIdToGeographicMapCellType = (jI p_cellTypeIdToGeographicMapCellType)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    local l_id : i64 = p_id
    local l_name : i64 = p_name
    local l_cellTypeIdToGeographicMapCellType : i64 = p_cellTypeIdToGeographicMapCellType
    local l_tiledLayer : i64 = p_tiledLayer
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleGeographicMap__initFields this)
    (SimpleGeographicMap__uset_id this (deref l_id))
    (SimpleGeographicMap__uset_name this (deref l_name))
    (SimpleGeographicMap__uset_cellTypeIdToGeographicMapCellType this (deref l_cellTypeIdToGeographicMapCellType))
    (SimpleGeographicMap__uset_tiledLayer this (deref l_tiledLayer))
    (jm_setBackgroundBasicColor_1__hO__xBasicColor this (deref l_backgroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setForegroundBasicColor_1__hO__xBasicColor this (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleGeographicMap__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn SimpleGeographicMap__new_6 (p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor)
    returning i64
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_cellTypeIdToGeographicMapCellType = (jI p_cellTypeIdToGeographicMapCellType)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    (SimpleGeographicMap__clinit)
    local this : i64 = (jnew (deref jcid_SimpleGeographicMap) (deref jsize_SimpleGeographicMap))
    (SimpleGeographicMap__init_6 (deref this) p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleGeographicMap__m_getId_0 i64 -> i64
fn SimpleGeographicMap__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__uget_id this)
# jsig SimpleGeographicMap__m_getName_0 i64 -> i64
fn SimpleGeographicMap__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__uget_name this)
# jsig SimpleGeographicMap__m_reset_0 i64 -> i64
fn SimpleGeographicMap__m_reset_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleGeographicMap__m_getAllBinaryTiledLayer_0 i64 -> i64
fn SimpleGeographicMap__m_getAllBinaryTiledLayer_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__uget_tiledLayer this)
# jsig SimpleGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn SimpleGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition (this p_cellPosition)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    local l_cellPosition : i64 = p_cellPosition
    local l_i_column : i64 = (jm_getColumn_0 (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_row : i64 = (jm_getRow_0 (deref l_cellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellTypeId : i64 = (jm_getCell_2__hII (SimpleGeographicMap__uget_tiledLayer this) (deref l_i_column) (deref l_i_row))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cellTypeId) < 0:i64)))
        l_cellTypeId = (jm_getAnimatedTile_1__hI (SimpleGeographicMap__uget_tiledLayer this) (deref l_cellTypeId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_get_1__hI (SimpleGeographicMap__uget_geographicMapCellTypeFactory this) (jr_aget (SimpleGeographicMap__uget_cellTypeIdToGeographicMapCellType this) (deref l_cellTypeId)))
# jsig SimpleGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI i64 i64 -> i64
fn SimpleGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI (this p_cellTypeId)
    returning i64
    let this = (jI this)
    let p_cellTypeId = (jI p_cellTypeId)
    local l_cellTypeId : i64 = p_cellTypeId
    return (jr_aget (SimpleGeographicMap__uget_cellTypeIdToGeographicMapCellType this) (deref l_cellTypeId))
# jsig SimpleGeographicMap__m_getForegroundBasicColor_0 i64 -> i64
fn SimpleGeographicMap__m_getForegroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__uget_foregroundBasicColor this)
# jsig SimpleGeographicMap__m_setForegroundBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn SimpleGeographicMap__m_setForegroundBasicColor_1__pO__xBasicColor (this p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (SimpleGeographicMap__uset_foregroundBasicColor this (deref l_foregroundBasicColor))
    return 0:i64
# jsig SimpleGeographicMap__m_getBackgroundBasicColor_0 i64 -> i64
fn SimpleGeographicMap__m_getBackgroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__uget_backgroundBasicColor this)
# jsig SimpleGeographicMap__m_setBackgroundBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn SimpleGeographicMap__m_setBackgroundBasicColor_1__pO__xBasicColor (this p_backgroundBasicColor)
    returning i64
    let this = (jI this)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    (SimpleGeographicMap__uset_backgroundBasicColor this (deref l_backgroundBasicColor))
    return 0:i64

