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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonsPaintable extends Paintable
# jfield TouchButtonsPaintable foregroundBasicColor foregroundColor basicSetColorUtil touchButtonFactory
global TouchButtonsPaintable__sinit = 0:i64
# jsig TouchButtonsPaintable__clinit -> i64
fn TouchButtonsPaintable__clinit ()
    returning i64
    if ((deref TouchButtonsPaintable__sinit) != 0:i64)
        return 0:i64
    TouchButtonsPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig TouchButtonsPaintable__initFields i64 -> i64
fn TouchButtonsPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButtonsPaintable__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintable__uset_touchButtonFactory this (TouchButtonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsPaintable__init_1 i64 i64 -> i64
fn TouchButtonsPaintable__init_1 (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintable__initFields this)
    (TouchButtonsPaintable__uset_foregroundBasicColor this (deref l_basicColor))
    (TouchButtonsPaintable__uset_foregroundColor this (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsPaintable__new_1 i64 -> i64
fn TouchButtonsPaintable__new_1 (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (TouchButtonsPaintable__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonsPaintable) (deref jsize_TouchButtonsPaintable))
    (TouchButtonsPaintable__init_1 (deref this) p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonsPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn TouchButtonsPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_list : i64 = (jm_getList_0 (TouchButtonsPaintable__uget_touchButtonFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP3_3__hOOI (TouchButtonsPaintable__uget_basicSetColorUtil this) (deref l_graphics) (TouchButtonsPaintable__uget_foregroundBasicColor this) (TouchButtonsPaintable__uget_foregroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButton : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (deref l_list))
    local jfirst_N68982 : bool = true
    loop ()
        jfirst_N68982 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_touchButton = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_paint_1__hO__xGraphics (deref l_touchButton) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_size_0 (deref l_list))
    local jfirst_N69141 : bool = true
    loop ()
        jfirst_N69141 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_touchButton = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_paintHint_1__hO__xGraphics (deref l_touchButton) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

