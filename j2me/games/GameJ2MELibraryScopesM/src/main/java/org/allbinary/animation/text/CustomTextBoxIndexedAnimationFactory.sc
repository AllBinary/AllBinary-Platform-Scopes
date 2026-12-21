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
# jclass CustomTextBoxIndexedAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield CustomTextBoxIndexedAnimationFactory logUtil scaleProperties maxLength
global CustomTextBoxIndexedAnimationFactory__sinit = 0:i64
# jsig CustomTextBoxIndexedAnimationFactory__clinit -> i64
fn CustomTextBoxIndexedAnimationFactory__clinit ()
    returning i64
    if ((deref CustomTextBoxIndexedAnimationFactory__sinit) != 0:i64)
        return 0:i64
    CustomTextBoxIndexedAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CustomTextBoxIndexedAnimationFactory__initFields i64 -> i64
fn CustomTextBoxIndexedAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CustomTextBoxIndexedAnimationFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomTextBoxIndexedAnimationFactory__init_2 i64 i64 i64 -> i64
fn CustomTextBoxIndexedAnimationFactory__init_2 (this p_fontSize p_maxLength)
    returning i64
    let this = (jI this)
    let p_fontSize = (jI p_fontSize)
    let p_maxLength = (jI p_maxLength)
    local l_fontSize : i64 = p_fontSize
    local l_maxLength : i64 = p_maxLength
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBoxIndexedAnimationFactory__initFields this)
    (CustomTextBoxIndexedAnimationFactory__uset_scaleProperties this (ScaleProperties__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_scaleHeight (CustomTextBoxIndexedAnimationFactory__uget_scaleProperties this) (deref l_fontSize))
    (CustomTextBoxIndexedAnimationFactory__uset_maxLength this (deref l_maxLength))
    return 0:i64
# jsig CustomTextBoxIndexedAnimationFactory__new_2 i64 i64 -> i64
fn CustomTextBoxIndexedAnimationFactory__new_2 (p_fontSize p_maxLength)
    returning i64
    let p_fontSize = (jI p_fontSize)
    let p_maxLength = (jI p_maxLength)
    (CustomTextBoxIndexedAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_CustomTextBoxIndexedAnimationFactory) (deref jsize_CustomTextBoxIndexedAnimationFactory))
    (CustomTextBoxIndexedAnimationFactory__init_2 (deref this) p_fontSize p_maxLength)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomTextBoxIndexedAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn CustomTextBoxIndexedAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_abToGBUtil : i64 = (ABToGBUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abCanvas : i64 = (jgetf_abCanvas (deref l_abToGBUtil))
    local l_font : i64 = (Font__s_getFont_3__hIII (Font__sget_FACE_SYSTEM) (Font__sget_STYLE_PLAIN) (jgetf_scaleHeight (CustomTextBoxIndexedAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_customTextBox : i64 = (CustomTextBox2__new_8 (jm_getCustomCommandListener_0 (deref l_abCanvas)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (CustomTextBoxIndexedAnimationFactory__uget_maxLength this) (TextField__sget_ANY) (deref l_font) (jm_getBackgroundBasicColor_0 (jm_getLayerManager_0 (deref l_abCanvas))) (jm_getForegroundBasicColor_0 (jm_getLayerManager_0 (deref l_abCanvas))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomTextBoxIndexedAnimation__new_1 (deref l_customTextBox))
# jsig CustomTextBoxIndexedAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn CustomTextBoxIndexedAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    local l_fontSize : i64 = (jgetf_scaleHeight (CustomTextBoxIndexedAnimationFactory__uget_scaleProperties this))
    (CustomTextBoxIndexedAnimationFactory__uset_scaleProperties this (deref l_scaleProperties))
    if (jt (jb ((jgetf_scaleHeight (CustomTextBoxIndexedAnimationFactory__uget_scaleProperties this)) < 6:i64)))
        (jsetf_scaleHeight (CustomTextBoxIndexedAnimationFactory__uget_scaleProperties this) (deref l_fontSize))
        _;
    return 0:i64

