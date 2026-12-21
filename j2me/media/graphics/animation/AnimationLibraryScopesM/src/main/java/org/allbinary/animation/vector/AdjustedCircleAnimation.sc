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
# jpackage org.allbinary.animation.vector
# jclass AdjustedCircleAnimation extends CircleAnimation
# jfield AdjustedCircleAnimation xAdjustment yAdjustment
global AdjustedCircleAnimation__sinit = 0:i64
# jsig AdjustedCircleAnimation__clinit -> i64
fn AdjustedCircleAnimation__clinit ()
    returning i64
    if ((deref AdjustedCircleAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedCircleAnimation__sinit = 1:i64
    (CircleAnimation__clinit)
    return 0:i64
# jsig AdjustedCircleAnimation__initFields i64 -> i64
fn AdjustedCircleAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedCircleAnimation__s_createAnimation_5__pIIIIO i64 i64 i64 i64 i64 -> i64
fn AdjustedCircleAnimation__s_createAnimation_5__pIIIIO (p_width p_height p_xAdjustment p_yAdjustment p_basicColor)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_xAdjustment = (jI p_xAdjustment)
    let p_yAdjustment = (jI p_yAdjustment)
    let p_basicColor = (jI p_basicColor)
    (AdjustedCircleAnimation__clinit)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_xAdjustment : i64 = p_xAdjustment
    local l_yAdjustment : i64 = p_yAdjustment
    local l_basicColor : i64 = p_basicColor
    local l_adjustedCircleAnimation : i64 = (AdjustedCircleAnimation__new_3 (deref l_width) (deref l_height) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initXY_2__hII (deref l_adjustedCircleAnimation) (deref l_xAdjustment) (deref l_yAdjustment))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_adjustedCircleAnimation)
# jsig AdjustedCircleAnimation__s_createW_4__pIIIO i64 i64 i64 i64 -> i64
fn AdjustedCircleAnimation__s_createW_4__pIIIO (p_width p_height p_innerWidth p_basicColor)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_innerWidth = (jI p_innerWidth)
    let p_basicColor = (jI p_basicColor)
    (AdjustedCircleAnimation__clinit)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_innerWidth : i64 = p_innerWidth
    local l_basicColor : i64 = p_basicColor
    local l_adjustedCircleAnimation : i64 = (AdjustedCircleAnimation__new_3 (deref l_width) (deref l_height) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hI (deref l_adjustedCircleAnimation) (deref l_innerWidth))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_adjustedCircleAnimation)
# jsig AdjustedCircleAnimation__init_3 i64 i64 i64 i64 -> i64
fn AdjustedCircleAnimation__init_3 (this p_width p_height p_basicColor)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_basicColor = (jI p_basicColor)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_basicColor : i64 = p_basicColor
    (CircleAnimation__init_3 this (deref l_width) (deref l_height) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedCircleAnimation__initFields this)
    return 0:i64
# jsig AdjustedCircleAnimation__new_3 i64 i64 i64 -> i64
fn AdjustedCircleAnimation__new_3 (p_width p_height p_basicColor)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_basicColor = (jI p_basicColor)
    (AdjustedCircleAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedCircleAnimation) (deref jsize_AdjustedCircleAnimation))
    (AdjustedCircleAnimation__init_3 (deref this) p_width p_height p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedCircleAnimation__m_initXY_2__pII i64 i64 i64 -> i64
fn AdjustedCircleAnimation__m_initXY_2__pII (this p_xAdjustment p_yAdjustment)
    returning i64
    let this = (jI this)
    let p_xAdjustment = (jI p_xAdjustment)
    let p_yAdjustment = (jI p_yAdjustment)
    local l_xAdjustment : i64 = p_xAdjustment
    local l_yAdjustment : i64 = p_yAdjustment
    (AdjustedCircleAnimation__uset_xAdjustment this (deref l_xAdjustment))
    (AdjustedCircleAnimation__uset_yAdjustment this (deref l_yAdjustment))
    return 0:i64
# jsig AdjustedCircleAnimation__m_init_1__pI i64 i64 -> i64
fn AdjustedCircleAnimation__m_init_1__pI (this p_innerWidth)
    returning i64
    let this = (jI this)
    let p_innerWidth = (jI p_innerWidth)
    local l_innerWidth : i64 = p_innerWidth
    if (jt (AndroidUtil__s_isAndroid_0))
        local l_widthPortion : i64 = (jidiv (ji ((jidiv (deref l_innerWidth) 3:i64) * 10:i64)) 7:i64)
        (AdjustedCircleAnimation__uset_xAdjustment this (ji (0:i64 - (ji ((jishr (AdjustedCircleAnimation__uget_width this) 1:i64) - (deref l_widthPortion))))))
        (AdjustedCircleAnimation__uset_yAdjustment this (AdjustedCircleAnimation__uget_xAdjustment this))
        _;
    else
        (AdjustedCircleAnimation__uset_xAdjustment this (ji (0:i64 - (ji ((jishr (AdjustedCircleAnimation__uget_width this) 1:i64) - (deref l_innerWidth))))))
        (AdjustedCircleAnimation__uset_yAdjustment this (AdjustedCircleAnimation__uget_xAdjustment this))
        _;
    return 0:i64
# jsig AdjustedCircleAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedCircleAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP3_3__hOUI (AdjustedCircleAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawArc_6__hIIUUIU (deref l_graphics) (ji ((deref l_x) + (AdjustedCircleAnimation__uget_xAdjustment this))) (ji ((deref l_y) + (AdjustedCircleAnimation__uget_yAdjustment this))) (AdjustedCircleAnimation__uget_width this) (AdjustedCircleAnimation__uget_height this) 0:i64 (AdjustedCircleAnimation__uget_TOTAL_ANGLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

