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
# jpackage org.allbinary.animation
# jclass Animation extends Object implements AnimationInterface OpenGLSurfaceChangedInterface
# jfield Animation basicSetColorUtil basicColor colorP changeBasicColorP changeColorP alphaP
global Animation__sinit = 0:i64
# jsig Animation__clinit -> i64
fn Animation__clinit ()
    returning i64
    if ((deref Animation__sinit) != 0:i64)
        return 0:i64
    Animation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Animation__initFields i64 -> i64
fn Animation__initFields (this)
    returning i64
    let this = (jI this)
    (Animation__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Animation__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Animation__uset_changeBasicColorP this (jgetf_NULL_COLOR (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Animation__init_0 i64 -> i64
fn Animation__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Animation__initFields this)
    return 0:i64
# jsig Animation__new_0 -> i64
fn Animation__new_0 ()
    returning i64
    (Animation__clinit)
    local this : i64 = (jnew (deref jcid_Animation) (deref jsize_Animation))
    (Animation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Animation__m_setAlpha_1__pI i64 i64 -> i64
fn Animation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    (Animation__uset_alphaP this (deref l_alpha))
    return 0:i64
# jsig Animation__m_nextFrame_0 i64 -> i64
fn Animation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Animation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn Animation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP3_3__hOOI (Animation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Animation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn Animation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig Animation__m_isThreed_0 i64 -> i64
fn Animation__m_isThreed_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Animation__m_getBasicColorP_0 i64 -> i64
fn Animation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__uget_basicColor this)
# jsig Animation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn Animation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__uset_basicColor this (deref l_basicColor))
    (Animation__uset_colorP this (jm_intValue_0 (Animation__uget_basicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Animation__m_setBackgroundBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn Animation__m_setBackgroundBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    return 0:i64
# jsig Animation__m_getChangeBasicColor_0 i64 -> i64
fn Animation__m_getChangeBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__uget_changeBasicColorP this)
# jsig Animation__m_changeBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn Animation__m_changeBasicColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__uset_changeBasicColorP this (deref l_basicColor))
    (Animation__uset_changeColorP this (jm_intValue_0 (Animation__uget_changeBasicColorP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Animation__m_getChangeColor_0 i64 -> i64
fn Animation__m_getChangeColor_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__uget_changeColorP this)
# jsig Animation__m_getColor_0 i64 -> i64
fn Animation__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__uget_colorP this)
# jsig Animation__m_setScale_2__pDD i64 i64 i64 -> i64
fn Animation__m_setScale_2__pDD (this p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    return 0:i64
# jsig Animation__m_setMaxScale_2__pDD i64 i64 i64 -> i64
fn Animation__m_setMaxScale_2__pDD (this p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    return 0:i64
# jsig Animation__m_set_1__pO__xGL i64 i64 -> i64
fn Animation__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig Animation__m_setDx_1__pI i64 i64 -> i64
fn Animation__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    return 0:i64
# jsig Animation__m_getDx_0 i64 -> i64
fn Animation__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Animation__m_setDy_1__pI i64 i64 -> i64
fn Animation__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    return 0:i64
# jsig Animation__m_getDy_0 i64 -> i64
fn Animation__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

