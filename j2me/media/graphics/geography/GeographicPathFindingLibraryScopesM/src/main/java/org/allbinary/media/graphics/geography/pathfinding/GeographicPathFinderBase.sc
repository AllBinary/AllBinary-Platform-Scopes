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
# jclass GeographicPathFinderBase extends Object
# jfield GeographicPathFinderBase commonStrings
global GeographicPathFinderBase__sinit = 0:i64
global GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE = 0:i64
# jsig GeographicPathFinderBase__sget_NULL_GEOGRAPHIC_PATH_FINDER_BASE -> i64
fn GeographicPathFinderBase__sget_NULL_GEOGRAPHIC_PATH_FINDER_BASE ()
    returning i64
    (GeographicPathFinderBase__clinit)
    return (deref GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE)
# jsig GeographicPathFinderBase__sset_NULL_GEOGRAPHIC_PATH_FINDER_BASE i64 -> i64
fn GeographicPathFinderBase__sset_NULL_GEOGRAPHIC_PATH_FINDER_BASE (v)
    returning i64
    let v = (jI v)
    (GeographicPathFinderBase__clinit)
    GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE = v
    return v
# jsig GeographicPathFinderBase__clinit -> i64
fn GeographicPathFinderBase__clinit ()
    returning i64
    if ((deref GeographicPathFinderBase__sinit) != 0:i64)
        return 0:i64
    GeographicPathFinderBase__sinit = 1:i64
    (Object__clinit)
    GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE = (GeographicPathFinderBase__new_0)
    return 0:i64
# jsig GeographicPathFinderBase__initFields i64 -> i64
fn GeographicPathFinderBase__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicPathFinderBase__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicPathFinderBase__init_0 i64 -> i64
fn GeographicPathFinderBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeographicPathFinderBase__initFields this)
# jsig GeographicPathFinderBase__new_0 -> i64
fn GeographicPathFinderBase__new_0 ()
    returning i64
    (GeographicPathFinderBase__clinit)
    local this : i64 = (jnew (deref jcid_GeographicPathFinderBase) (deref jsize_GeographicPathFinderBase))
    (GeographicPathFinderBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicPathFinderBase__m_searchTotalPath_3__pOOI__xBasicArrayList_BasicArrayList_int i64 i64 i64 i64 -> i64
fn GeographicPathFinderBase__m_searchTotalPath_3__pOOI__xBasicArrayList_BasicArrayList_int (this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths)
    returning i64
    let this = (jI this)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    let p_totalPaths = (jI p_totalPaths)
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_totalPaths : i64 = p_totalPaths
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicPathFinderBase__m_searchTotalPathN_4__pOOIO__xBasicArrayList_BasicArrayList_int_MultipassState i64 i64 i64 i64 i64 -> i64
fn GeographicPathFinderBase__m_searchTotalPathN_4__pOOIO__xBasicArrayList_BasicArrayList_int_MultipassState (this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths p_multipassState)
    returning i64
    let this = (jI this)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    let p_totalPaths = (jI p_totalPaths)
    let p_multipassState = (jI p_multipassState)
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_totalPaths : i64 = p_totalPaths
    local l_multipassState : i64 = p_multipassState
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

