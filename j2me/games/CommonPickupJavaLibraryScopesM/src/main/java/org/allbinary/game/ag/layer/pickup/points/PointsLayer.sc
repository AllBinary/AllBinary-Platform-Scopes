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
# jclass PointsLayer extends AllBinaryLayer
# jfield PointsLayer points
global PointsLayer__sinit = 0:i64
# jsig PointsLayer__clinit -> i64
fn PointsLayer__clinit ()
    returning i64
    if ((deref PointsLayer__sinit) != 0:i64)
        return 0:i64
    PointsLayer__sinit = 1:i64
    (AllBinaryLayer__clinit)
    return 0:i64
# jsig PointsLayer__initFields i64 -> i64
fn PointsLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PointsLayer__init_1 i64 i64 -> i64
fn PointsLayer__init_1 (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (AllBinaryLayer__init_3 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 0:i64 0:i64) (ViewPosition__s_getInstanceD_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointsLayer__initFields this)
    (PointsLayer__uset_points this (deref l_points))
    return 0:i64
# jsig PointsLayer__new_1 i64 -> i64
fn PointsLayer__new_1 (p_points)
    returning i64
    let p_points = (jI p_points)
    (PointsLayer__clinit)
    local this : i64 = (jnew (deref jcid_PointsLayer) (deref jsize_PointsLayer))
    (PointsLayer__init_1 (deref this) p_points)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointsLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PointsLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig PointsLayer__m_visit_1__pO__xScoreableInterface i64 i64 -> i64
fn PointsLayer__m_visit_1__pO__xScoreableInterface (this p_scoreableInterface)
    returning i64
    let this = (jI this)
    let p_scoreableInterface = (jI p_scoreableInterface)
    local l_scoreableInterface : i64 = p_scoreableInterface
    (jm_addPoints_1__hI (deref l_scoreableInterface) (PointsLayer__uget_points this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

