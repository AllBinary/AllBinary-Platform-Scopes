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
# jclass GeographicMapCellHistoryProgress extends GeographicMapCellHistoryProgressBase
# jfield GeographicMapCellHistoryProgress totalVisitedArray geographicMapCellHistoryArray
global GeographicMapCellHistoryProgress__sinit = 0:i64
# jsig GeographicMapCellHistoryProgress__clinit -> i64
fn GeographicMapCellHistoryProgress__clinit ()
    returning i64
    if ((deref GeographicMapCellHistoryProgress__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellHistoryProgress__sinit = 1:i64
    (GeographicMapCellHistoryProgressBase__clinit)
    return 0:i64
# jsig GeographicMapCellHistoryProgress__initFields i64 -> i64
fn GeographicMapCellHistoryProgress__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellHistoryProgress__uset_totalVisitedArray this (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistoryProgress__uset_geographicMapCellHistoryArray this (GeographicMapCellHistory__sget_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistoryProgress__init_1 i64 i64 -> i64
fn GeographicMapCellHistoryProgress__init_1 (this p_geographicMapCellHistoryArray)
    returning i64
    let this = (jI this)
    let p_geographicMapCellHistoryArray = (jI p_geographicMapCellHistoryArray)
    local l_geographicMapCellHistoryArray : i64 = p_geographicMapCellHistoryArray
    (GeographicMapCellHistoryProgressBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellHistoryProgress__initFields this)
    (GeographicMapCellHistoryProgress__uset_geographicMapCellHistoryArray this (deref l_geographicMapCellHistoryArray))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistoryProgress__new_1 i64 -> i64
fn GeographicMapCellHistoryProgress__new_1 (p_geographicMapCellHistoryArray)
    returning i64
    let p_geographicMapCellHistoryArray = (jI p_geographicMapCellHistoryArray)
    (GeographicMapCellHistoryProgress__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellHistoryProgress) (deref jsize_GeographicMapCellHistoryProgress))
    (GeographicMapCellHistoryProgress__init_1 (deref this) p_geographicMapCellHistoryArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellHistoryProgress__m_init_0 i64 -> i64
fn GeographicMapCellHistoryProgress__m_init_0 (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellHistoryProgress__uset_totalVisitedArray this (jr_newArray (jr_alen (GeographicMapCellHistoryProgress__uget_geographicMapCellHistoryArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellHistoryProgress__m_isAnyProgress_0 i64 -> i64
fn GeographicMapCellHistoryProgress__m_isAnyProgress_0 (this)
    returning i64
    let this = (jI this)
    local l_isProgressing : i64 = 0:i64
    local l_size : i64 = (jr_alen (GeographicMapCellHistoryProgress__uget_geographicMapCellHistoryArray this))
    local l_currentTotalVisited : i64 = 0:i64
    local l_totalVisited : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67496 : bool = true
    loop ()
        if (not (deref jfirst_N67496))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67496 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_totalVisited = (jm_getTotalVisited_0 (jr_aget (GeographicMapCellHistoryProgress__uget_geographicMapCellHistoryArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        l_currentTotalVisited = (jr_aget (GeographicMapCellHistoryProgress__uget_totalVisitedArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_currentTotalVisited) < (deref l_totalVisited))))
            l_isProgressing = 1:i64
            (jr_aset (GeographicMapCellHistoryProgress__uget_totalVisitedArray this) (deref l_index) (deref l_totalVisited))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_isProgressing)

