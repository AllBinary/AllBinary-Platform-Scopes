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
# jpackage org.allbinary.game.ag.layer.pickup.points
# jclass PointsResources extends Object
# jfield PointsResources RESOURCE RESOURCE_2 RESOURCE_3 RESOURCE_4
global PointsResources__sinit = 0:i64
global PointsResources__sv_SINGLETON = 0:i64
# jsig PointsResources__sget_SINGLETON -> i64
fn PointsResources__sget_SINGLETON ()
    returning i64
    (PointsResources__clinit)
    return (deref PointsResources__sv_SINGLETON)
# jsig PointsResources__sset_SINGLETON i64 -> i64
fn PointsResources__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (PointsResources__clinit)
    PointsResources__sv_SINGLETON = v
    return v
# jsig PointsResources__clinit -> i64
fn PointsResources__clinit ()
    returning i64
    if ((deref PointsResources__sinit) != 0:i64)
        return 0:i64
    PointsResources__sinit = 1:i64
    (Object__clinit)
    PointsResources__sv_SINGLETON = (PointsResources__new_0)
    return 0:i64
# jsig PointsResources__initFields i64 -> i64
fn PointsResources__initFields (this)
    returning i64
    let this = (jI this)
    (PointsResources__uset_RESOURCE this (jr_str "points_drop_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsResources__uset_RESOURCE_2 this (jr_str "points_2_drop_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsResources__uset_RESOURCE_3 this (jr_str "points_3_drop_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsResources__uset_RESOURCE_4 this (jr_str "points_4_drop_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PointsResources__init_0 i64 -> i64
fn PointsResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsResources__initFields this)
    return 0:i64
# jsig PointsResources__new_0 -> i64
fn PointsResources__new_0 ()
    returning i64
    (PointsResources__clinit)
    local this : i64 = (jnew (deref jcid_PointsResources) (deref jsize_PointsResources))
    (PointsResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointsResources__s_getInstance_0 -> i64
fn PointsResources__s_getInstance_0 ()
    returning i64
    (PointsResources__clinit)
    return (PointsResources__sget_SINGLETON)

