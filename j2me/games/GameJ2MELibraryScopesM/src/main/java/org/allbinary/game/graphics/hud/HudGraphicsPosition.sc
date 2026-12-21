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
# jpackage org.allbinary.game.graphics.hud
# jclass HudGraphicsPosition extends Object
# jfield HudGraphicsPosition anchor point
global HudGraphicsPosition__sinit = 0:i64
global HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION = 0:i64
# jsig HudGraphicsPosition__sget_NULL_HUD_GRAPHICS_POSITION -> i64
fn HudGraphicsPosition__sget_NULL_HUD_GRAPHICS_POSITION ()
    returning i64
    (HudGraphicsPosition__clinit)
    return (deref HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION)
# jsig HudGraphicsPosition__sset_NULL_HUD_GRAPHICS_POSITION i64 -> i64
fn HudGraphicsPosition__sset_NULL_HUD_GRAPHICS_POSITION (v)
    returning i64
    let v = (jI v)
    (HudGraphicsPosition__clinit)
    HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION = v
    return v
# jsig HudGraphicsPosition__clinit -> i64
fn HudGraphicsPosition__clinit ()
    returning i64
    if ((deref HudGraphicsPosition__sinit) != 0:i64)
        return 0:i64
    HudGraphicsPosition__sinit = 1:i64
    (Object__clinit)
    HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION = (HudGraphicsPosition__new_2 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 9:i64)
    return 0:i64
# jsig HudGraphicsPosition__initFields i64 -> i64
fn HudGraphicsPosition__initFields (this)
    returning i64
    let this = (jI this)
    (HudGraphicsPosition__uset_point this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HudGraphicsPosition__init_2 i64 i64 i64 -> i64
fn HudGraphicsPosition__init_2 (this p_point p_anchor)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    let p_anchor = (jI p_anchor)
    local l_point : i64 = p_point
    local l_anchor : i64 = p_anchor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudGraphicsPosition__initFields this)
    (jm_setAnchor_1__hI this (deref l_anchor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPoint_1__hO__xGPoint this (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HudGraphicsPosition__new_2 i64 i64 -> i64
fn HudGraphicsPosition__new_2 (p_point p_anchor)
    returning i64
    let p_point = (jI p_point)
    let p_anchor = (jI p_anchor)
    (HudGraphicsPosition__clinit)
    local this : i64 = (jnew (deref jcid_HudGraphicsPosition) (deref jsize_HudGraphicsPosition))
    (HudGraphicsPosition__init_2 (deref this) p_point p_anchor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HudGraphicsPosition__m_getAnchor_0 i64 -> i64
fn HudGraphicsPosition__m_getAnchor_0 (this)
    returning i64
    let this = (jI this)
    return (HudGraphicsPosition__uget_anchor this)
# jsig HudGraphicsPosition__m_setAnchor_1__pI i64 i64 -> i64
fn HudGraphicsPosition__m_setAnchor_1__pI (this p_anchor)
    returning i64
    let this = (jI this)
    let p_anchor = (jI p_anchor)
    local l_anchor : i64 = p_anchor
    (HudGraphicsPosition__uset_anchor this (deref l_anchor))
    return 0:i64
# jsig HudGraphicsPosition__m_getPoint_0 i64 -> i64
fn HudGraphicsPosition__m_getPoint_0 (this)
    returning i64
    let this = (jI this)
    return (HudGraphicsPosition__uget_point this)
# jsig HudGraphicsPosition__m_setPoint_1__pO__xGPoint i64 i64 -> i64
fn HudGraphicsPosition__m_setPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (HudGraphicsPosition__uset_point this (deref l_point))
    return 0:i64

