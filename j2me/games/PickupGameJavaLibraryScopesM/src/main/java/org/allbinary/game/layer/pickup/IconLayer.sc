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
# jpackage org.allbinary.game.layer.pickup
# jclass IconLayer extends AllBinaryLayer
# jfield IconLayer animationInterface
global IconLayer__sinit = 0:i64
global IconLayer__sv_NULL_ICON_LAYER = 0:i64
# jsig IconLayer__sget_NULL_ICON_LAYER -> i64
fn IconLayer__sget_NULL_ICON_LAYER ()
    returning i64
    (IconLayer__clinit)
    return (deref IconLayer__sv_NULL_ICON_LAYER)
# jsig IconLayer__sset_NULL_ICON_LAYER i64 -> i64
fn IconLayer__sset_NULL_ICON_LAYER (v)
    returning i64
    let v = (jI v)
    (IconLayer__clinit)
    IconLayer__sv_NULL_ICON_LAYER = v
    return v
# jsig IconLayer__clinit -> i64
fn IconLayer__clinit ()
    returning i64
    if ((deref IconLayer__sinit) != 0:i64)
        return 0:i64
    IconLayer__sinit = 1:i64
    (AllBinaryLayer__clinit)
    IconLayer__sv_NULL_ICON_LAYER = (IconLayer__new_3 (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64) 0:i64 0:i64)
    return 0:i64
# jsig IconLayer__initFields i64 -> i64
fn IconLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IconLayer__init_3 i64 i64 i64 i64 -> i64
fn IconLayer__init_3 (this p_animationInterface p_width p_height)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_animationInterface : i64 = p_animationInterface
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (AllBinaryLayer__init_3 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) (deref l_width) (deref l_height)) (ViewPosition__s_getInstanceD_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IconLayer__initFields this)
    (IconLayer__uset_animationInterface this (deref l_animationInterface))
    return 0:i64
# jsig IconLayer__new_3 i64 i64 i64 -> i64
fn IconLayer__new_3 (p_animationInterface p_width p_height)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (IconLayer__clinit)
    local this : i64 = (jnew (deref jcid_IconLayer) (deref jsize_IconLayer))
    (IconLayer__init_3 (deref this) p_animationInterface p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IconLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn IconLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintXY_3__hOUU (IconLayer__uget_animationInterface this) (deref l_graphics) (IconLayer__uget_x this) (IconLayer__uget_y this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IconLayer__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn IconLayer__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintThreedXYZ_4__hOUUU (IconLayer__uget_animationInterface this) (deref l_graphics) (IconLayer__uget_x this) (IconLayer__uget_y this) (IconLayer__uget_z this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IconLayer__m_getAnimationInterface_0 i64 -> i64
fn IconLayer__m_getAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (IconLayer__uget_animationInterface this)

