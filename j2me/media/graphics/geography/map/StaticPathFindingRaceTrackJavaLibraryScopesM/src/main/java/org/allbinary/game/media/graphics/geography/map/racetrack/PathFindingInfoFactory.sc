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
# jpackage org.allbinary.game.media.graphics.geography.map.racetrack
# jclass PathFindingInfoFactory extends BasePathFindingInfoFactory
global PathFindingInfoFactory__sinit = 0:i64
global PathFindingInfoFactory__sv_instance = 0:i64
# jsig PathFindingInfoFactory__sget_instance -> i64
fn PathFindingInfoFactory__sget_instance ()
    returning i64
    (PathFindingInfoFactory__clinit)
    return (deref PathFindingInfoFactory__sv_instance)
# jsig PathFindingInfoFactory__sset_instance i64 -> i64
fn PathFindingInfoFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PathFindingInfoFactory__clinit)
    PathFindingInfoFactory__sv_instance = v
    return v
# jsig PathFindingInfoFactory__clinit -> i64
fn PathFindingInfoFactory__clinit ()
    returning i64
    if ((deref PathFindingInfoFactory__sinit) != 0:i64)
        return 0:i64
    PathFindingInfoFactory__sinit = 1:i64
    (BasePathFindingInfoFactory__clinit)
    PathFindingInfoFactory__sv_instance = (PathFindingInfoFactory__new_0)
    return 0:i64
# jsig PathFindingInfoFactory__initFields i64 -> i64
fn PathFindingInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFindingInfoFactory__s_getInstance_0 -> i64
fn PathFindingInfoFactory__s_getInstance_0 ()
    returning i64
    (PathFindingInfoFactory__clinit)
    return (PathFindingInfoFactory__sget_instance)
# jsig PathFindingInfoFactory__init_0 i64 -> i64
fn PathFindingInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (BasePathFindingInfoFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfoFactory__initFields this)
    return 0:i64
# jsig PathFindingInfoFactory__new_0 -> i64
fn PathFindingInfoFactory__new_0 ()
    returning i64
    (PathFindingInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingInfoFactory) (deref jsize_PathFindingInfoFactory))
    (PathFindingInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA__xBasicGeographicMap_intAA i64 i64 i64 -> i64
fn PathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA__xBasicGeographicMap_intAA (this p_geographicMapInterface p_graphArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_graphArray = (jI p_graphArray)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_graphArray : i64 = p_graphArray
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jgetf_START (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathFindingInfo : i64 = (PathFindingInfo__new_3 (PathFindingNodeCostInfoFactoryBase__new_0) (BasicArrayListS__new_1 1:i64) (BasicArrayListS__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_3__hOOA__xBasicGeographicMap_PathFindingInfo_intAA this (deref l_geographicMapInterface) (deref l_pathFindingInfo) (deref l_graphArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pathFindingInfo)

