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
# jclass LinePathRelativeAnimation extends LinePathAnimation
global LinePathRelativeAnimation__sinit = 0:i64
global LinePathRelativeAnimation__sv_instanceC = 0:i64
# jsig LinePathRelativeAnimation__sget_instanceC -> i64
fn LinePathRelativeAnimation__sget_instanceC ()
    returning i64
    (LinePathRelativeAnimation__clinit)
    return (deref LinePathRelativeAnimation__sv_instanceC)
# jsig LinePathRelativeAnimation__sset_instanceC i64 -> i64
fn LinePathRelativeAnimation__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (LinePathRelativeAnimation__clinit)
    LinePathRelativeAnimation__sv_instanceC = v
    return v
# jsig LinePathRelativeAnimation__clinit -> i64
fn LinePathRelativeAnimation__clinit ()
    returning i64
    if ((deref LinePathRelativeAnimation__sinit) != 0:i64)
        return 0:i64
    LinePathRelativeAnimation__sinit = 1:i64
    (LinePathAnimation__clinit)
    LinePathRelativeAnimation__sv_instanceC = (LinePathRelativeAnimation__new_0)
    return 0:i64
# jsig LinePathRelativeAnimation__initFields i64 -> i64
fn LinePathRelativeAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LinePathRelativeAnimation__init_0 i64 -> i64
fn LinePathRelativeAnimation__init_0 (this)
    returning i64
    let this = (jI this)
    (LinePathAnimation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LinePathRelativeAnimation__initFields this)
# jsig LinePathRelativeAnimation__new_0 -> i64
fn LinePathRelativeAnimation__new_0 ()
    returning i64
    (LinePathRelativeAnimation__clinit)
    local this : i64 = (jnew (deref jcid_LinePathRelativeAnimation) (deref jsize_LinePathRelativeAnimation))
    (LinePathRelativeAnimation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinePathRelativeAnimation__s_getInstance_0 -> i64
fn LinePathRelativeAnimation__s_getInstance_0 ()
    returning i64
    (LinePathRelativeAnimation__clinit)
    return (LinePathRelativeAnimation__sget_instanceC)
# jsig LinePathRelativeAnimation__m_paint_4__pOOOO__xGraphics_GPoint_GPoint_Layer i64 i64 i64 i64 i64 -> i64
fn LinePathRelativeAnimation__m_paint_4__pOOOO__xGraphics_GPoint_GPoint_Layer (this p_graphics p_point p_nextPoint p_tiledLayer)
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
    (jm_drawLine_4__hIIII (deref l_graphics) (ji ((jm_getX_0 (deref l_nextPoint)) - (jm_getXP_0 (deref l_tiledLayer)))) (ji ((jm_getY_0 (deref l_nextPoint)) - (jm_getYP_0 (deref l_tiledLayer)))) (ji ((jm_getX_0 (deref l_point)) - (jm_getXP_0 (deref l_tiledLayer)))) (ji ((jm_getY_0 (deref l_point)) - (jm_getYP_0 (deref l_tiledLayer)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

