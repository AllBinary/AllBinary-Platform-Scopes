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
# jpackage org.allbinary.media.graphics.geography.map.topview
# jclass BasicTopViewGeographicMapCellTypeFactory extends GeographicMapCellTypeFactory
# jfield BasicTopViewGeographicMapCellTypeFactory BLOCK_CELL_TYPE OFF_MAP_CELL_TYPE FLOOR_CELL_TYPE DOOR_CELL_TYPE STAIRS_UP_CELL_TYPE STAIRS_DOWN_CELL_TYPE OTHER_CELL_TYPE maxTileId
global BasicTopViewGeographicMapCellTypeFactory__sinit = 0:i64
# jsig BasicTopViewGeographicMapCellTypeFactory__clinit -> i64
fn BasicTopViewGeographicMapCellTypeFactory__clinit ()
    returning i64
    if ((deref BasicTopViewGeographicMapCellTypeFactory__sinit) != 0:i64)
        return 0:i64
    BasicTopViewGeographicMapCellTypeFactory__sinit = 1:i64
    (GeographicMapCellTypeFactory__clinit)
    return 0:i64
# jsig BasicTopViewGeographicMapCellTypeFactory__initFields i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicTopViewGeographicMapCellTypeFactory__init_2 i64 i64 i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__init_2 (this p_tileTypeToTileIdsMap p_maxTileId)
    returning i64
    let this = (jI this)
    let p_tileTypeToTileIdsMap = (jI p_tileTypeToTileIdsMap)
    let p_maxTileId = (jI p_maxTileId)
    local l_tileTypeToTileIdsMap : i64 = p_tileTypeToTileIdsMap
    local l_maxTileId : i64 = p_maxTileId
    (GeographicMapCellTypeFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapCellTypeFactory__initFields this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BasicTopViewGeographicMapCellTypeFactory__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapCellTypeFactory__uset_maxTileId this (deref l_maxTileId))
    local l_basicTopViewGeographicMapStrings : i64 = (BasicTopViewGeographicMapStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellTypeFactory : i64 = (GeographicMapCellTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellTypeArray : i64 = (jm_getGeographicMapCellTypeArray_0 (deref l_geographicMapCellTypeFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_type : i64 = 0:i64
    if (jt (jb ((jr_aget (deref l_geographicMapCellTypeArray) (deref l_type)) == 0:i64)))
        (RaceTrackGeographicMapCellType__new_4 (jgetf_UNKNOWN (CommonStrings__s_getInstance_0)) (deref l_type) 999:i64 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    local l_BLOCK_CELL_TYPE : i64 = (BasicTopViewGeographicMapCellType__s_createType_3__hSII (jgetf_DEFAULT (deref l_basicTopViewGeographicMapStrings)) 1:i64 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_OFF_MAP_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_FLOOR_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_DOOR_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_STAIRS_UP_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_STAIRS_DOWN_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_OTHER_CELL_TYPE : i64 = (deref l_BLOCK_CELL_TYPE)
    local l_keyArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (HashtableUtil__s_getInstance_0) (deref l_tileTypeToTileIdsMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_idsWithTypeList : i64 = 0:i64
    local l_key : i64 = 0:i64
    local l_basicPlatormGeographicMapCellType : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69353 : bool = true
    loop ()
        if (not (deref jfirst_N69353))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69353 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_key = (jr_aget (deref l_keyArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_idsWithTypeList = (jm_get_1__hS (deref l_tileTypeToTileIdsMap) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_equals_1__hS (deref l_key) (jgetf_WALL (deref l_basicTopViewGeographicMapStrings))))
            l_basicPlatormGeographicMapCellType = (BasicTopViewGeographicMapCellType__new_3 (jgetf_WALL (deref l_basicTopViewGeographicMapStrings)) (deref l_idsWithTypeList) 1000:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_BLOCK_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
            _;
        else
            if (jt (jm_equals_1__hS (deref l_key) (jgetf_OFF_MAP (deref l_basicTopViewGeographicMapStrings))))
                l_basicPlatormGeographicMapCellType = (BasicTopViewGeographicMapCellType__new_3 (jgetf_OFF_MAP (deref l_basicTopViewGeographicMapStrings)) (deref l_idsWithTypeList) 1001:i64)
                if ((deref jexc) != 0:i64)
                    break;
                l_OFF_MAP_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                _;
            else
                if (jt (jm_equals_1__hS (deref l_key) (jgetf_FLOOR (deref l_basicTopViewGeographicMapStrings))))
                    l_basicPlatormGeographicMapCellType = (BasicTopViewGeographicMapCellType__new_3 (jgetf_FLOOR (deref l_basicTopViewGeographicMapStrings)) (deref l_idsWithTypeList) 1:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    l_FLOOR_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                    _;
                else
                    if (jt (jm_equals_1__hS (deref l_key) (jgetf_DOOR (deref l_basicTopViewGeographicMapStrings))))
                        l_basicPlatormGeographicMapCellType = (BasicTopViewGeographicMapCellType__new_3 (jgetf_DOOR (deref l_basicTopViewGeographicMapStrings)) (deref l_idsWithTypeList) 1:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        l_DOOR_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                        _;
                    else
                        if (jt (jm_equals_1__hS (deref l_key) (jgetf_STAIRS_UP (deref l_basicTopViewGeographicMapStrings))))
                            l_basicPlatormGeographicMapCellType = (BasicTopViewGeographicMapCellType__new_3 (jgetf_STAIRS_UP (deref l_basicTopViewGeographicMapStrings)) (deref l_idsWithTypeList) 1:i64)
                            if ((deref jexc) != 0:i64)
                                break;
                            l_STAIRS_UP_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                            _;
                        else
                            if (jt (jm_equals_1__hS (deref l_key) (jgetf_STAIRS_DOWN (deref l_basicTopViewGeographicMapStrings))))
                                l_basicPlatormGeographicMapCellType = (BasicTopViewGeographicMapCellType__new_3 (jgetf_STAIRS_DOWN (deref l_basicTopViewGeographicMapStrings)) (deref l_idsWithTypeList) 1:i64)
                                if ((deref jexc) != 0:i64)
                                    break;
                                l_STAIRS_DOWN_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                                _;
                            else
                                if (jt (jm_equals_1__hS (deref l_key) (jgetf_OTHER (deref l_basicTopViewGeographicMapStrings))))
                                    l_basicPlatormGeographicMapCellType = (BasicTopViewGeographicMapCellType__new_3 (jgetf_OTHER (deref l_basicTopViewGeographicMapStrings)) (deref l_idsWithTypeList) 1:i64)
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    l_OTHER_CELL_TYPE = (deref l_basicPlatormGeographicMapCellType)
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapCellTypeFactory__uset_BLOCK_CELL_TYPE this (deref l_BLOCK_CELL_TYPE))
    (BasicTopViewGeographicMapCellTypeFactory__uset_OFF_MAP_CELL_TYPE this (deref l_OFF_MAP_CELL_TYPE))
    (BasicTopViewGeographicMapCellTypeFactory__uset_FLOOR_CELL_TYPE this (deref l_FLOOR_CELL_TYPE))
    (BasicTopViewGeographicMapCellTypeFactory__uset_DOOR_CELL_TYPE this (deref l_DOOR_CELL_TYPE))
    (BasicTopViewGeographicMapCellTypeFactory__uset_STAIRS_UP_CELL_TYPE this (deref l_STAIRS_UP_CELL_TYPE))
    (BasicTopViewGeographicMapCellTypeFactory__uset_STAIRS_DOWN_CELL_TYPE this (deref l_STAIRS_DOWN_CELL_TYPE))
    (BasicTopViewGeographicMapCellTypeFactory__uset_OTHER_CELL_TYPE this (deref l_OTHER_CELL_TYPE))
    l_type = (ji ((BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId this) - 1:i64))
    if (jt (jb ((jr_aget (deref l_geographicMapCellTypeArray) (deref l_type)) == 0:i64)))
        (RaceTrackGeographicMapCellType__new_4 (jgetf_START (deref l_commonStrings)) (deref l_type) 1:i64 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    l_type = (ji ((BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId this) - 2:i64))
    if (jt (jb ((jr_aget (deref l_geographicMapCellTypeArray) (deref l_type)) == 0:i64)))
        (RaceTrackGeographicMapCellType__new_4 (jgetf_START (deref l_commonStrings)) (deref l_type) 1:i64 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    return 0:i64
# jsig BasicTopViewGeographicMapCellTypeFactory__new_2 i64 i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__new_2 (p_tileTypeToTileIdsMap p_maxTileId)
    returning i64
    let p_tileTypeToTileIdsMap = (jI p_tileTypeToTileIdsMap)
    let p_maxTileId = (jI p_maxTileId)
    (BasicTopViewGeographicMapCellTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicTopViewGeographicMapCellTypeFactory) (deref jsize_BasicTopViewGeographicMapCellTypeFactory))
    (BasicTopViewGeographicMapCellTypeFactory__init_2 (deref this) p_tileTypeToTileIdsMap p_maxTileId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTopViewGeographicMapCellTypeFactory__m_getStartType_0 i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__m_getStartType_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId this) - 1:i64))
# jsig BasicTopViewGeographicMapCellTypeFactory__m_getEndType_0 i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__m_getEndType_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId this) - 2:i64))
# jsig BasicTopViewGeographicMapCellTypeFactory__m_getEmptyType_0 i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__m_getEmptyType_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (jm_getTypes_0 (BasicTopViewGeographicMapCellTypeFactory__uget_FLOOR_CELL_TYPE this)) 0:i64)
# jsig BasicTopViewGeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType i64 i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType (this p_cellType)
    returning i64
    let this = (jI this)
    let p_cellType = (jI p_cellType)
    local l_cellType : i64 = p_cellType
    if (jt (jm_isType_1__hO__xGeographicMapCellType (BasicTopViewGeographicMapCellTypeFactory__uget_FLOOR_CELL_TYPE this) (deref l_cellType)))
        return 1:i64
    return 0:i64
# jsig BasicTopViewGeographicMapCellTypeFactory__m_toString_0 i64 -> i64
fn BasicTopViewGeographicMapCellTypeFactory__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "key: WALL/BLOCK_CELL_TYPE: ")) (jm_toString_0 (BasicTopViewGeographicMapCellTypeFactory__uget_BLOCK_CELL_TYPE this))) (jr_str "key: FLOOR_CELL_TYPE: ")) (jm_toString_0 (BasicTopViewGeographicMapCellTypeFactory__uget_FLOOR_CELL_TYPE this))) (jr_str "key: OTHER_CELL_TYPE: ")) (jm_toString_0 (BasicTopViewGeographicMapCellTypeFactory__uget_OTHER_CELL_TYPE this))) (jr_str "key: OFF_MAP_CELL_TYPE: ")) (jm_toString_0 (BasicTopViewGeographicMapCellTypeFactory__uget_OFF_MAP_CELL_TYPE this))) (jr_str "key: DOOR_CELL_TYPE: ")) (jm_toString_0 (BasicTopViewGeographicMapCellTypeFactory__uget_DOOR_CELL_TYPE this))) (jr_str "key: STAIRS_DOWN_CELL_TYPE: ")) (jm_toString_0 (BasicTopViewGeographicMapCellTypeFactory__uget_STAIRS_DOWN_CELL_TYPE this))) (jr_str "key: STAIRS_UP_CELL_TYPE: ")) (jm_toString_0 (BasicTopViewGeographicMapCellTypeFactory__uget_STAIRS_UP_CELL_TYPE this))))

