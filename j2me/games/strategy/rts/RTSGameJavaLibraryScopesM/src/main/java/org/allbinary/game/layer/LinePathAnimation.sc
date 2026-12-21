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
# jpackage org.allbinary.game.layer
# jclass LinePathAnimation extends Object
global LinePathAnimation__sinit = 0:i64
global LinePathAnimation__sv_instance = 0:i64
# jsig LinePathAnimation__sget_instance -> i64
fn LinePathAnimation__sget_instance ()
    returning i64
    (LinePathAnimation__clinit)
    return (deref LinePathAnimation__sv_instance)
# jsig LinePathAnimation__sset_instance i64 -> i64
fn LinePathAnimation__sset_instance (v)
    returning i64
    let v = (jI v)
    (LinePathAnimation__clinit)
    LinePathAnimation__sv_instance = v
    return v
# jsig LinePathAnimation__clinit -> i64
fn LinePathAnimation__clinit ()
    returning i64
    if ((deref LinePathAnimation__sinit) != 0:i64)
        return 0:i64
    LinePathAnimation__sinit = 1:i64
    (Object__clinit)
    LinePathAnimation__sv_instance = (LinePathAnimation__new_0)
    return 0:i64
# jsig LinePathAnimation__initFields i64 -> i64
fn LinePathAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LinePathAnimation__init_0 i64 -> i64
fn LinePathAnimation__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LinePathAnimation__initFields this)
# jsig LinePathAnimation__new_0 -> i64
fn LinePathAnimation__new_0 ()
    returning i64
    (LinePathAnimation__clinit)
    local this : i64 = (jnew (deref jcid_LinePathAnimation) (deref jsize_LinePathAnimation))
    (LinePathAnimation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinePathAnimation__s_getInstance_0 -> i64
fn LinePathAnimation__s_getInstance_0 ()
    returning i64
    (LinePathAnimation__clinit)
    return (LinePathAnimation__sget_instance)
# jsig LinePathAnimation__m_paint_4__pOOOO__xGraphics_GPoint_GPoint_Layer i64 i64 i64 i64 i64 -> i64
fn LinePathAnimation__m_paint_4__pOOOO__xGraphics_GPoint_GPoint_Layer (this p_graphics p_point p_nextPoint p_tiledLayer)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_point = (jI p_point)
    let p_nextPoint = (jI p_nextPoint)
    let p_tiledLayer = (jI p_tiledLayer)
    local l_graphics : i64 = p_graphics
    local l_point : i64 = p_point
    local l_nextPoint : i64 = p_nextPoint
    local l_tiledLayer : i64 = p_tiledLayer
    (jm_drawLine_4__hIIII (deref l_graphics) (jm_getX_0 (deref l_nextPoint)) (jm_getY_0 (deref l_nextPoint)) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

