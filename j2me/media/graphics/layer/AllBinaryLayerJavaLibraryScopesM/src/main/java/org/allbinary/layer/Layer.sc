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
# jpackage org.allbinary.layer
# jclass Layer extends Object
# jfield Layer logUtil x y z width height visible
global Layer__sinit = 0:i64
global Layer__sv_ID = 0:i64
# jsig Layer__sget_ID -> i64
fn Layer__sget_ID ()
    returning i64
    (Layer__clinit)
    return (deref Layer__sv_ID)
# jsig Layer__sset_ID i64 -> i64
fn Layer__sset_ID (v)
    returning i64
    let v = (jI v)
    (Layer__clinit)
    Layer__sv_ID = v
    return v
# jsig Layer__clinit -> i64
fn Layer__clinit ()
    returning i64
    if ((deref Layer__sinit) != 0:i64)
        return 0:i64
    Layer__sinit = 1:i64
    (Object__clinit)
    Layer__sv_ID = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64)
    return 0:i64
# jsig Layer__initFields i64 -> i64
fn Layer__initFields (this)
    returning i64
    let this = (jI this)
    (Layer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Layer__uset_z this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Layer__uset_visible this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Layer__init_2 i64 i64 i64 -> i64
fn Layer__init_2 (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Layer__initFields this)
    (jm_setLayerWidth_1__hI this (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerHeight_1__hI this (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Layer__new_2 i64 i64 -> i64
fn Layer__new_2 (p_width p_height)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (Layer__clinit)
    local this : i64 = (jnew (deref jcid_Layer) (deref jsize_Layer))
    (Layer__init_2 (deref this) p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Layer__m_setPosition_3__pIII i64 i64 i64 i64 -> i64
fn Layer__m_setPosition_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (Layer__uset_x this (deref l_x))
    (Layer__uset_y this (deref l_y))
    (Layer__uset_z this (deref l_z))
    return 0:i64
# jsig Layer__m_moveDXY_2__pII i64 i64 i64 -> i64
fn Layer__m_moveDXY_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (Layer__uset_x this (ji ((Layer__uget_x this) + (deref l_dx))))
    (Layer__uset_y this (ji ((Layer__uget_y this) + (deref l_dy))))
    return 0:i64
# jsig Layer__m_moveDXYZ_3__pIII i64 i64 i64 i64 -> i64
fn Layer__m_moveDXYZ_3__pIII (this p_dx p_dy p_dz)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_dz = (jI p_dz)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_dz : i64 = p_dz
    (Layer__uset_x this (ji ((Layer__uget_x this) + (deref l_dx))))
    (Layer__uset_y this (ji ((Layer__uget_y this) + (deref l_dy))))
    (Layer__uset_z this (ji ((Layer__uget_z this) + (deref l_dz))))
    return 0:i64
# jsig Layer__m_getXP_0 i64 -> i64
fn Layer__m_getXP_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__uget_x this)
# jsig Layer__m_getYP_0 i64 -> i64
fn Layer__m_getYP_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__uget_y this)
# jsig Layer__m_getZP_0 i64 -> i64
fn Layer__m_getZP_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__uget_z this)
# jsig Layer__m_getWidth_0 i64 -> i64
fn Layer__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__uget_width this)
# jsig Layer__m_getHeight_0 i64 -> i64
fn Layer__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__uget_height this)
# jsig Layer__m_getDepth_0 i64 -> i64
fn Layer__m_getDepth_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Layer__m_setVisible_1__pZ i64 i64 -> i64
fn Layer__m_setVisible_1__pZ (this p_visible)
    returning i64
    let this = (jI this)
    let p_visible = (jI p_visible)
    local l_visible : i64 = p_visible
    (Layer__uset_visible this (deref l_visible))
    return 0:i64
# jsig Layer__m_isVisible_0 i64 -> i64
fn Layer__m_isVisible_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__uget_visible this)
# jsig Layer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn Layer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvasStrings : i64 = (CanvasStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Layer__uget_logUtil this) (jgetf_NOT_IMPLEMENTED (deref l_commonStrings)) this (jgetf_PAINT (deref l_canvasStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Layer__m_setLayerWidth_1__pI i64 i64 -> i64
fn Layer__m_setLayerWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    if (jt (jb ((deref l_width) < 0:i64)))
        (jthrow (IllegalArgumentException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Layer__uset_width this (deref l_width))
    return 0:i64
# jsig Layer__m_setLayerHeight_1__pI i64 i64 -> i64
fn Layer__m_setLayerHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    if (jt (jb ((deref l_height) < 0:i64)))
        (jthrow (IllegalArgumentException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Layer__uset_height this (deref l_height))
    return 0:i64
# jsig Layer__m_toStringAppend_1__pO__xStringMaker i64 i64 -> i64
fn Layer__m_toStringAppend_1__pO__xStringMaker (this p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_stringBuffer : i64 = p_stringBuffer
    return 0:i64

