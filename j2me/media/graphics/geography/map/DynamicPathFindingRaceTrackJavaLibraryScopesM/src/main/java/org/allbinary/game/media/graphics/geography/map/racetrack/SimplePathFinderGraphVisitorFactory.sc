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
# jclass SimplePathFinderGraphVisitorFactory extends PathFinderGraphVisitorFactoryBase
# jfield SimplePathFinderGraphVisitorFactory edgeMinimum minPathWeight maxPathWeight
global SimplePathFinderGraphVisitorFactory__sinit = 0:i64
# jsig SimplePathFinderGraphVisitorFactory__clinit -> i64
fn SimplePathFinderGraphVisitorFactory__clinit ()
    returning i64
    if ((deref SimplePathFinderGraphVisitorFactory__sinit) != 0:i64)
        return 0:i64
    SimplePathFinderGraphVisitorFactory__sinit = 1:i64
    (PathFinderGraphVisitorFactoryBase__clinit)
    return 0:i64
# jsig SimplePathFinderGraphVisitorFactory__initFields i64 -> i64
fn SimplePathFinderGraphVisitorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimplePathFinderGraphVisitorFactory__init_3 i64 i64 i64 i64 -> i64
fn SimplePathFinderGraphVisitorFactory__init_3 (this p_edgeMinimum p_minPathWeight p_maxPathWeight)
    returning i64
    let this = (jI this)
    let p_edgeMinimum = (jI p_edgeMinimum)
    let p_minPathWeight = (jI p_minPathWeight)
    let p_maxPathWeight = (jI p_maxPathWeight)
    local l_edgeMinimum : i64 = p_edgeMinimum
    local l_minPathWeight : i64 = p_minPathWeight
    local l_maxPathWeight : i64 = p_maxPathWeight
    (PathFinderGraphVisitorFactoryBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimplePathFinderGraphVisitorFactory__initFields this)
    (SimplePathFinderGraphVisitorFactory__uset_edgeMinimum this (deref l_edgeMinimum))
    (SimplePathFinderGraphVisitorFactory__uset_minPathWeight this (deref l_minPathWeight))
    (SimplePathFinderGraphVisitorFactory__uset_maxPathWeight this (deref l_maxPathWeight))
    return 0:i64
# jsig SimplePathFinderGraphVisitorFactory__new_3 i64 i64 i64 -> i64
fn SimplePathFinderGraphVisitorFactory__new_3 (p_edgeMinimum p_minPathWeight p_maxPathWeight)
    returning i64
    let p_edgeMinimum = (jI p_edgeMinimum)
    let p_minPathWeight = (jI p_minPathWeight)
    let p_maxPathWeight = (jI p_maxPathWeight)
    (SimplePathFinderGraphVisitorFactory__clinit)
    local this : i64 = (jnew (deref jcid_SimplePathFinderGraphVisitorFactory) (deref jsize_SimplePathFinderGraphVisitorFactory))
    (SimplePathFinderGraphVisitorFactory__init_3 (deref this) p_edgeMinimum p_minPathWeight p_maxPathWeight)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimplePathFinderGraphVisitorFactory__m_getInstance_1__pO__xBasicGeographicMap i64 i64 -> i64
fn SimplePathFinderGraphVisitorFactory__m_getInstance_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    return (BasePathFinderGraphVisitor__new_4 (deref l_geographicMapInterface) (SimplePathFinderGraphVisitorFactory__uget_edgeMinimum this) (SimplePathFinderGraphVisitorFactory__uget_minPathWeight this) (SimplePathFinderGraphVisitorFactory__uget_maxPathWeight this))

