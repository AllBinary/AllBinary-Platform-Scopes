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
# jpackage org.allbinary.animation.text
# jclass CustomTextAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield CustomTextAnimationFactory logUtil animationBehaviorFactory basicColor text initScaleHeight dx dy font scaleProperties
global CustomTextAnimationFactory__sinit = 0:i64
# jsig CustomTextAnimationFactory__clinit -> i64
fn CustomTextAnimationFactory__clinit ()
    returning i64
    if ((deref CustomTextAnimationFactory__sinit) != 0:i64)
        return 0:i64
    CustomTextAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CustomTextAnimationFactory__initFields i64 -> i64
fn CustomTextAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CustomTextAnimationFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimationFactory__uset_basicColor this (jgetf_BLACK (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimationFactory__uset_dx this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimationFactory__uset_dy this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextAnimationFactory__s_createDXY_5__pSIIIO i64 i64 i64 i64 i64 -> i64
fn CustomTextAnimationFactory__s_createDXY_5__pSIIIO (p_text p_fontSize p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_text = (jI p_text)
    let p_fontSize = (jI p_fontSize)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (CustomTextAnimationFactory__clinit)
    local l_text : i64 = p_text
    local l_fontSize : i64 = p_fontSize
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_customTextAnimationFactory : i64 = (CustomTextAnimationFactory__new_3 (deref l_text) (deref l_fontSize) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_dx (deref l_customTextAnimationFactory) (deref l_dx))
    (jsetf_dy (deref l_customTextAnimationFactory) (deref l_dy))
    return (deref l_customTextAnimationFactory)
# jsig CustomTextAnimationFactory__init_3 i64 i64 i64 i64 -> i64
fn CustomTextAnimationFactory__init_3 (this p_text p_fontSize p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_fontSize = (jI p_fontSize)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_text : i64 = p_text
    local l_fontSize : i64 = p_fontSize
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimationFactory__initFields this)
    (CustomTextAnimationFactory__uset_scaleProperties this (ScaleProperties__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextAnimationFactory__uset_text this (deref l_text))
    (jsetf_scaleHeight (CustomTextAnimationFactory__uget_scaleProperties this) (ji ((deref l_fontSize) - (jidiv (deref l_fontSize) 4:i64))))
    (CustomTextAnimationFactory__uset_initScaleHeight this (jgetf_scaleHeight (CustomTextAnimationFactory__uget_scaleProperties this)))
    (CustomTextAnimationFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    (CustomTextAnimationFactory__uset_font this (Font__s_getFont_3__hIII (Font__sget_FACE_SYSTEM) (Font__sget_STYLE_PLAIN) (CustomTextAnimationFactory__uget_initScaleHeight this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextAnimationFactory__new_3 i64 i64 i64 -> i64
fn CustomTextAnimationFactory__new_3 (p_text p_fontSize p_animationBehaviorFactory)
    returning i64
    let p_text = (jI p_text)
    let p_fontSize = (jI p_fontSize)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (CustomTextAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_CustomTextAnimationFactory) (deref jsize_CustomTextAnimationFactory))
    (CustomTextAnimationFactory__init_3 (deref this) p_text p_fontSize p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomTextAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn CustomTextAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_customTextAnimation : i64 = 0:i64
    if (jt (jb ((jt (jb ((CustomTextAnimationFactory__uget_dx this) != 0:i64))) or (jt (jb ((CustomTextAnimationFactory__uget_dy this) != 0:i64))))))
        l_customTextAnimation = (AdjustCustomTextAnimation__new_5 (CustomTextAnimationFactory__uget_text this) (jgetf_scaleHeight (CustomTextAnimationFactory__uget_scaleProperties this)) (CustomTextAnimationFactory__uget_dx this) (CustomTextAnimationFactory__uget_dy this) (jm_getOrCreateInstance_0 (CustomTextAnimationFactory__uget_animationBehaviorFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_customTextAnimation = (CustomTextAnimation__new_3 (CustomTextAnimationFactory__uget_text this) (jgetf_scaleHeight (CustomTextAnimationFactory__uget_scaleProperties this)) (jm_getOrCreateInstance_0 (CustomTextAnimationFactory__uget_animationBehaviorFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setBasicColorP_1__hO (deref l_customTextAnimation) (CustomTextAnimationFactory__uget_basicColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_customTextAnimation)
# jsig CustomTextAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn CustomTextAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64
# jsig CustomTextAnimationFactory__m_getWidth_0 i64 -> i64
fn CustomTextAnimationFactory__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_stringWidth_1__hS (CustomTextAnimationFactory__uget_font this) (CustomTextAnimationFactory__uget_text this))
# jsig CustomTextAnimationFactory__m_getHeight_0 i64 -> i64
fn CustomTextAnimationFactory__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getHeight_0 (CustomTextAnimationFactory__uget_font this))

