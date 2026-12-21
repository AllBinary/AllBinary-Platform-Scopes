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
# jclass PointsLayerCircularStaticPool extends AllBinaryLayerCircularPool
global PointsLayerCircularStaticPool__sinit = 0:i64
# jsig PointsLayerCircularStaticPool__clinit -> i64
fn PointsLayerCircularStaticPool__clinit ()
    returning i64
    if ((deref PointsLayerCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    PointsLayerCircularStaticPool__sinit = 1:i64
    (AllBinaryLayerCircularPool__clinit)
    return 0:i64
# jsig PointsLayerCircularStaticPool__initFields i64 -> i64
fn PointsLayerCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PointsLayerCircularStaticPool__init_2 i64 i64 i64 -> i64
fn PointsLayerCircularStaticPool__init_2 (this p_allbinaryLayerFactoryInterface p_total)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerFactoryInterface = (jI p_allbinaryLayerFactoryInterface)
    let p_total = (jI p_total)
    local l_allbinaryLayerFactoryInterface : i64 = p_allbinaryLayerFactoryInterface
    local l_total : i64 = p_total
    (AllBinaryLayerCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsLayerCircularStaticPool__initFields this)
    (AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__hOI__xAllBinaryLayerFactoryInterface_int this (deref l_allbinaryLayerFactoryInterface) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PointsLayerCircularStaticPool__new_2 i64 i64 -> i64
fn PointsLayerCircularStaticPool__new_2 (p_allbinaryLayerFactoryInterface p_total)
    returning i64
    let p_allbinaryLayerFactoryInterface = (jI p_allbinaryLayerFactoryInterface)
    let p_total = (jI p_total)
    (PointsLayerCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_PointsLayerCircularStaticPool) (deref jsize_PointsLayerCircularStaticPool))
    (PointsLayerCircularStaticPool__init_2 (deref this) p_allbinaryLayerFactoryInterface p_total)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointsLayerCircularStaticPool__m_visit_1__pO__xAllBinaryLayer i64 i64 -> i64
fn PointsLayerCircularStaticPool__m_visit_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    local l_pointsLayer : i64 = (jm_getNextInstance_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scoreableInterface : i64 = (deref l_sourceLayerInterface)
    (jm_visit_1__hO__xScoreableInterface (deref l_pointsLayer) (deref l_scoreableInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

