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
# jclass PointsLayerFactory extends Object implements AllBinaryLayerFactoryInterface
# jfield PointsLayerFactory points
global PointsLayerFactory__sinit = 0:i64
# jsig PointsLayerFactory__clinit -> i64
fn PointsLayerFactory__clinit ()
    returning i64
    if ((deref PointsLayerFactory__sinit) != 0:i64)
        return 0:i64
    PointsLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PointsLayerFactory__initFields i64 -> i64
fn PointsLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PointsLayerFactory__init_1 i64 i64 -> i64
fn PointsLayerFactory__init_1 (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsLayerFactory__initFields this)
    (PointsLayerFactory__uset_points this (deref l_points))
    return 0:i64
# jsig PointsLayerFactory__new_1 i64 -> i64
fn PointsLayerFactory__new_1 (p_points)
    returning i64
    let p_points = (jI p_points)
    (PointsLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_PointsLayerFactory) (deref jsize_PointsLayerFactory))
    (PointsLayerFactory__init_1 (deref this) p_points)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointsLayerFactory__m_getInstance_0 i64 -> i64
fn PointsLayerFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (PointsLayer__new_1 (PointsLayerFactory__uget_points this))

