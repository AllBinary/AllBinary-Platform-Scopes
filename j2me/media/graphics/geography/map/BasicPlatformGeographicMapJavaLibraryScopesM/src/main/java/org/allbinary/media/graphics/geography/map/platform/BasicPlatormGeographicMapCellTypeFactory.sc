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
# jpackage org.allbinary.media.graphics.geography.map.platform
# jclass BasicPlatormGeographicMapCellTypeFactory extends GeographicMapCellTypeFactory
# jfield BasicPlatormGeographicMapCellTypeFactory enumerationUtil BLOCK_CELL_TYPE JUMP_THRU_CELL_TYPE LADDER_CELL_TYPE maxTileId
global BasicPlatormGeographicMapCellTypeFactory__sinit = 0:i64
# jsig BasicPlatormGeographicMapCellTypeFactory__clinit -> i64
fn BasicPlatormGeographicMapCellTypeFactory__clinit ()
    returning i64
    if ((deref BasicPlatormGeographicMapCellTypeFactory__sinit) != 0:i64)
        return 0:i64
    BasicPlatormGeographicMapCellTypeFactory__sinit = 1:i64
    (GeographicMapCellTypeFactory__clinit)
    return 0:i64
# jsig BasicPlatormGeographicMapCellTypeFactory__initFields i64 -> i64
fn BasicPlatormGeographicMapCellTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicPlatormGeographicMapCellTypeFactory__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPlatormGeographicMapCellTypeFactory__init_2 i64 i64 i64 -> i64
fn BasicPlatormGeographicMapCellTypeFactory__init_2 (this p_tileTypeToTileIdsMap p_maxTileId)
    returning i64
    let this = (jI this)
    let p_tileTypeToTileIdsMap = (jI p_tileTypeToTileIdsMap)
    let p_maxTileId = (jI p_maxTileId)
    local l_tileTypeToTileIdsMap : i64 = p_tileTypeToTileIdsMap
    local l_maxTileId : i64 = p_maxTileId
    (GeographicMapCellTypeFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlatormGeographicMapCellTypeFactory__initFields this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BasicPlatormGeographicMapCellTypeFactory__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_INIT (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlatormGeographicMapCellTypeFactory__uset_maxTileId this (deref l_maxTileId))
    (GeographicMapCellType__new_2 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_BLOCK_CELL_TYPE : i64 = (BasicPlatormGeographicMapCellType__s_createType_1__hI 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_JUMP_THRU_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_LADDER_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_PLATFORM : i64 = (jr_str "Platform")
    local l_JUMP_TRHU : i64 = (jr_str "JumpThru")
    local l_LADDER : i64 = (jr_str "Ladder")
    local l_enumeration : i64 = (jm_keys_0 (deref l_tileTypeToTileIdsMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_idsWithTypeList : i64 = 0:i64
    local l_key : i64 = 0:i64
    local l_basicPlatormGeographicMapCellType : i64 = 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration (BasicPlatormGeographicMapCellTypeFactory__uget_enumerationUtil this) (deref l_enumeration)))
            l_key = (jm_nextElement_1__hO__xEnumeration (BasicPlatormGeographicMapCellTypeFactory__uget_enumerationUtil this) (deref l_enumeration))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (BasicPlatormGeographicMapCellTypeFactory__uget_logUtil this) (deref l_key) this (jgetf_INIT (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            l_idsWithTypeList = (jm_get_1__hS (deref l_tileTypeToTileIdsMap) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            l_basicPlatormGeographicMapCellType = (BasicPlatormGeographicMapCellType__new_1 (deref l_idsWithTypeList))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_equals_1__hS (deref l_key) (deref l_PLATFORM)))
                l_BLOCK_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                _;
            if (jt (jm_equals_1__hS (deref l_key) (deref l_JUMP_TRHU)))
                l_JUMP_THRU_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                _;
            if (jt (jm_equals_1__hS (deref l_key) (deref l_LADDER)))
                l_LADDER_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlatormGeographicMapCellTypeFactory__uset_BLOCK_CELL_TYPE this (deref l_BLOCK_CELL_TYPE))
    (BasicPlatormGeographicMapCellTypeFactory__uset_JUMP_THRU_CELL_TYPE this (deref l_JUMP_THRU_CELL_TYPE))
    (BasicPlatormGeographicMapCellTypeFactory__uset_LADDER_CELL_TYPE this (deref l_LADDER_CELL_TYPE))
    (GeographicMapCellType__new_2 (ji ((BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId this) - 1:i64)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellType__new_2 (ji ((BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId this) - 2:i64)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPlatormGeographicMapCellTypeFactory__new_2 i64 i64 -> i64
fn BasicPlatormGeographicMapCellTypeFactory__new_2 (p_tileTypeToTileIdsMap p_maxTileId)
    returning i64
    let p_tileTypeToTileIdsMap = (jI p_tileTypeToTileIdsMap)
    let p_maxTileId = (jI p_maxTileId)
    (BasicPlatormGeographicMapCellTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicPlatormGeographicMapCellTypeFactory) (deref jsize_BasicPlatormGeographicMapCellTypeFactory))
    (BasicPlatormGeographicMapCellTypeFactory__init_2 (deref this) p_tileTypeToTileIdsMap p_maxTileId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPlatormGeographicMapCellTypeFactory__m_getStartType_0 i64 -> i64
fn BasicPlatormGeographicMapCellTypeFactory__m_getStartType_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId this) - 1:i64))
# jsig BasicPlatormGeographicMapCellTypeFactory__m_getEndType_0 i64 -> i64
fn BasicPlatormGeographicMapCellTypeFactory__m_getEndType_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId this) - 2:i64))
# jsig BasicPlatormGeographicMapCellTypeFactory__m_getEmptyType_0 i64 -> i64
fn BasicPlatormGeographicMapCellTypeFactory__m_getEmptyType_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlatormGeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType i64 i64 -> i64
fn BasicPlatormGeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType (this p_cellType)
    returning i64
    let this = (jI this)
    let p_cellType = (jI p_cellType)
    local l_cellType : i64 = p_cellType
    if (jt (jb ((jm_getType_0 (deref l_cellType)) == 0:i64)))
        return 1:i64
    return 0:i64

