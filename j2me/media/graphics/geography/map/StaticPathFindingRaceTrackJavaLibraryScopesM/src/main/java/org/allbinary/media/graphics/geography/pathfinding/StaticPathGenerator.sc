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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass StaticPathGenerator extends Object implements PathGeneratorInterface
# jfield StaticPathGenerator logUtil basicArrayListUtil
global StaticPathGenerator__sinit = 0:i64
# jsig StaticPathGenerator__clinit -> i64
fn StaticPathGenerator__clinit ()
    returning i64
    if ((deref StaticPathGenerator__sinit) != 0:i64)
        return 0:i64
    StaticPathGenerator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StaticPathGenerator__initFields i64 -> i64
fn StaticPathGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (StaticPathGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPathGenerator__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPathGenerator__init_0 i64 -> i64
fn StaticPathGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPathGenerator__initFields this)
    (PreLogUtil__s_put_3__hSOS (jr_str "Using Static Path Finding") this (jgetf_CONSTRUCTOR (CommonStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPathGenerator__new_0 -> i64
fn StaticPathGenerator__new_0 ()
    returning i64
    (StaticPathGenerator__clinit)
    local this : i64 = (jnew (deref jcid_StaticPathGenerator) (deref jsize_StaticPathGenerator))
    (StaticPathGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticPathGenerator__m_init_2__pOI__xAny_int i64 i64 i64 -> i64
fn StaticPathGenerator__m_init_2__pOI__xAny_int (this p_geographicMapInterface p_totalPaths)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_totalPaths = (jI p_totalPaths)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_totalPaths : i64 = p_totalPaths
    return 0:i64
# jsig StaticPathGenerator__m_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2__pOO__xBasicGeographicMapCellPositionFactory_BasicArrayList i64 i64 i64 -> i64
fn StaticPathGenerator__m_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2__pOO__xBasicGeographicMapCellPositionFactory_BasicArrayList (this p_geographicMapCellPositionFactory p_pathList)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPositionFactory = (jI p_geographicMapCellPositionFactory)
    let p_pathList = (jI p_pathList)
    local l_geographicMapCellPositionFactory : i64 = p_geographicMapCellPositionFactory
    local l_pathList : i64 = p_pathList
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_pathList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicGeographicMapCellPosition : i64 = 0:i64
    local l_geographicMapCellPosition : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71604 : bool = true
    loop ()
        if (not (deref jfirst_N71604))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71604 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_basicGeographicMapCellPosition = (jm_get_1__hI (deref l_pathList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_geographicMapCellPosition = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (jm_getColumn_0 (deref l_basicGeographicMapCellPosition)) (jm_getRow_0 (deref l_basicGeographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_list) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)
# jsig StaticPathGenerator__m_createList_4__pOOOI__xBasicGeographicMap_GeographicMapCellHistory_PathFindingInfo_int i64 i64 i64 i64 i64 -> i64
fn StaticPathGenerator__m_createList_4__pOOOI__xBasicGeographicMap_GeographicMapCellHistory_PathFindingInfo_int (this p_geographicMapInterface p_geographicMapCellHistory p_pathFindingInfo p_totalPaths)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_totalPaths = (jI p_totalPaths)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_totalPaths : i64 = p_totalPaths
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_pathCacheFactory : i64 = (PathCacheFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_mapIdInteger : i64 = (jm_getDataId_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getOrCreate_1__hO__xInteger (deref l_pathCacheFactory) (deref l_mapIdInteger))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_list) == (jm_getImmutableInstance_0 (StaticPathGenerator__uget_basicArrayListUtil this)))))
            l_list = (BasicArrayListD__new_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
            if ((deref jexc) != 0:i64)
                break;
            local l_id : i64 = (ji ((jgetf_OFFSET (PathData__s_getInstance_0)) + (jm_intValue_0 (deref l_mapIdInteger))))
            if ((deref jexc) != 0:i64)
                break;
            local l_basicList : i64 = (jm_getOrCreate_1__hU (deref l_pathCacheFactory) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (deref l_id)))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_basicList))
            if ((deref jexc) != 0:i64)
                break;
            local l_pathList : i64 = 0:i64
            local l_index : i64 = 0:i64
            local jfirst_N72558 : bool = true
            loop ()
                if (not (deref jfirst_N72558))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N72558 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                l_pathList = (jm_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2__hOO__xBasicGeographicMapCellPositionFactory_BasicArrayList this (deref l_geographicMapCellPositionFactory) (jm_get_1__hI (deref l_basicList) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xBasicArrayList (deref l_list) (deref l_pathList))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_2__hOO__xInteger_BasicArrayList (deref l_pathCacheFactory) (deref l_mapIdInteger) (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            (jm_remove_1__hU (deref l_pathCacheFactory) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (deref l_id)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_putF_3__hSOS (StaticPathGenerator__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Using Cached Path(s): ")) (jm_toString_1__hO__xBasicArrayList (StringUtil__s_getInstance_0) (deref l_list)))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_list)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (StaticPathGenerator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

