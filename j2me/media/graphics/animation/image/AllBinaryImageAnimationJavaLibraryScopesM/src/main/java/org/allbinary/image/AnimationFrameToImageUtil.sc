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
# jpackage org.allbinary.image
# jclass AnimationFrameToImageUtil extends Object
global AnimationFrameToImageUtil__sinit = 0:i64
global AnimationFrameToImageUtil__sv_instance = 0:i64
# jsig AnimationFrameToImageUtil__sget_instance -> i64
fn AnimationFrameToImageUtil__sget_instance ()
    returning i64
    (AnimationFrameToImageUtil__clinit)
    return (deref AnimationFrameToImageUtil__sv_instance)
# jsig AnimationFrameToImageUtil__sset_instance i64 -> i64
fn AnimationFrameToImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnimationFrameToImageUtil__clinit)
    AnimationFrameToImageUtil__sv_instance = v
    return v
# jsig AnimationFrameToImageUtil__clinit -> i64
fn AnimationFrameToImageUtil__clinit ()
    returning i64
    if ((deref AnimationFrameToImageUtil__sinit) != 0:i64)
        return 0:i64
    AnimationFrameToImageUtil__sinit = 1:i64
    (Object__clinit)
    AnimationFrameToImageUtil__sv_instance = (AnimationFrameToImageUtil__new_0)
    return 0:i64
# jsig AnimationFrameToImageUtil__initFields i64 -> i64
fn AnimationFrameToImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationFrameToImageUtil__init_0 i64 -> i64
fn AnimationFrameToImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnimationFrameToImageUtil__initFields this)
# jsig AnimationFrameToImageUtil__new_0 -> i64
fn AnimationFrameToImageUtil__new_0 ()
    returning i64
    (AnimationFrameToImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_AnimationFrameToImageUtil) (deref jsize_AnimationFrameToImageUtil))
    (AnimationFrameToImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationFrameToImageUtil__s_getInstance_0 -> i64
fn AnimationFrameToImageUtil__s_getInstance_0 ()
    returning i64
    (AnimationFrameToImageUtil__clinit)
    return (AnimationFrameToImageUtil__sget_instance)
# jsig AnimationFrameToImageUtil__m_getInstanceTranslate_3__pIIO__xint_int_Animation i64 i64 i64 i64 -> i64
fn AnimationFrameToImageUtil__m_getInstanceTranslate_3__pIIO__xint_int_Animation (this p_width p_height p_animationInterface)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationInterface = (jI p_animationInterface)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationInterface : i64 = p_animationInterface
    local l_image : i64 = (jm_get_3__hSII (GameFeatureImageCacheFactory__s_getInstance_0) (jr_classNameOf (AnimationFrameToImageUtil__sget_instance)) (jishr (ji ((deref l_width) * 3:i64)) 1:i64) (jishr (ji ((deref l_height) * 3:i64)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphics : i64 = (jm_getGraphics_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tranlateX : i64 = (jishr (deref l_width) 2:i64)
    local l_tranlateY : i64 = (jishr (deref l_height) 2:i64)
    (jm_translate_2__hII (deref l_graphics) (deref l_tranlateX) (deref l_tranlateY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (deref l_animationInterface) (deref l_graphics) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hII (deref l_graphics) (ji (0:i64 - (deref l_tranlateX))) (ji (0:i64 - (deref l_tranlateY))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig AnimationFrameToImageUtil__m_getInstanceWH_3__pIIO__xint_int_Animation i64 i64 i64 i64 -> i64
fn AnimationFrameToImageUtil__m_getInstanceWH_3__pIIO__xint_int_Animation (this p_width p_height p_animationInterface)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationInterface = (jI p_animationInterface)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationInterface : i64 = p_animationInterface
    local l_image : i64 = (jm_get_3__hSII (GameFeatureImageCacheFactory__s_getInstance_0) (jr_classNameOf (AnimationFrameToImageUtil__sget_instance)) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphics : i64 = (jm_getGraphics_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (deref l_animationInterface) (deref l_graphics) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)

