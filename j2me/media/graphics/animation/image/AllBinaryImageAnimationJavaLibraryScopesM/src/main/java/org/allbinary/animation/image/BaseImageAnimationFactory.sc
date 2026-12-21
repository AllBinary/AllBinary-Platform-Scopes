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
# jpackage org.allbinary.animation.image
# jclass BaseImageAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield BaseImageAnimationFactory animationFactoryImageScaleUtil image animationBehaviorFactory sequenceArray animationFactoryInitializationVisitor scaleProperties
global BaseImageAnimationFactory__sinit = 0:i64
# jsig BaseImageAnimationFactory__clinit -> i64
fn BaseImageAnimationFactory__clinit ()
    returning i64
    if ((deref BaseImageAnimationFactory__sinit) != 0:i64)
        return 0:i64
    BaseImageAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseImageAnimationFactory__initFields i64 -> i64
fn BaseImageAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BaseImageAnimationFactory__uset_animationFactoryImageScaleUtil this (AnimationFactoryImageScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseImageAnimationFactory__uset_scaleProperties this (ScaleProperties__sget_instance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseImageAnimationFactory__s_createFactoryBase_5__pOAIIO i64 i64 i64 i64 i64 -> i64
fn BaseImageAnimationFactory__s_createFactoryBase_5__pOAIIO (p_image p_sequenceArray p_width p_height p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (BaseImageAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (BaseImageAnimationFactory__new_7 (deref l_image) (deref l_sequenceArray) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
# jsig BaseImageAnimationFactory__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BaseImageAnimationFactory__init_7 (this p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseImageAnimationFactory__initFields this)
    (BaseImageAnimationFactory__uset_animationFactoryInitializationVisitor this (AnimationFactoryInitializationVisitor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseImageAnimationFactory__uset_image this (deref l_image))
    (jsetf_width (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_width))
    (jsetf_height (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_height))
    (BaseImageAnimationFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    (BaseImageAnimationFactory__uset_sequenceArray this (deref l_sequenceArray))
    (jsetf_dx (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_dy (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    return 0:i64
# jsig BaseImageAnimationFactory__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BaseImageAnimationFactory__new_7 (p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (BaseImageAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_BaseImageAnimationFactory) (deref jsize_BaseImageAnimationFactory))
    (BaseImageAnimationFactory__init_7 (deref this) p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseImageAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn BaseImageAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) (deref l_instanceId))
# jsig BaseImageAnimationFactory__m_getImage_0 i64 -> i64
fn BaseImageAnimationFactory__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (BaseImageAnimationFactory__uget_image this)
# jsig BaseImageAnimationFactory__m_getSequenceArray_0 i64 -> i64
fn BaseImageAnimationFactory__m_getSequenceArray_0 (this)
    returning i64
    let this = (jI this)
    return (BaseImageAnimationFactory__uget_sequenceArray this)
# jsig BaseImageAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn BaseImageAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    (BaseImageAnimationFactory__uset_scaleProperties this (deref l_scaleProperties))
    if (jt (jgetf_shouldScale (BaseImageAnimationFactory__uget_scaleProperties this)))
        (jsetf_scaleWidth (BaseImageAnimationFactory__uget_scaleProperties this) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jgetf_width (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this))))) * (jf (jgetf_scaleX (BaseImageAnimationFactory__uget_scaleProperties this))))))))
        (jsetf_scaleHeight (BaseImageAnimationFactory__uget_scaleProperties this) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jgetf_height (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this))))) * (jf (jgetf_scaleY (BaseImageAnimationFactory__uget_scaleProperties this))))))))
        _;
    else
        _;
    return 0:i64
# jsig BaseImageAnimationFactory__m_getAnimationFactoryInitializationVisitorP_0 i64 -> i64
fn BaseImageAnimationFactory__m_getAnimationFactoryInitializationVisitorP_0 (this)
    returning i64
    let this = (jI this)
    return (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this)
# jsig BaseImageAnimationFactory__m_getScalePropertiesP_0 i64 -> i64
fn BaseImageAnimationFactory__m_getScalePropertiesP_0 (this)
    returning i64
    let this = (jI this)
    return (BaseImageAnimationFactory__uget_scaleProperties this)
# jsig BaseImageAnimationFactory__m_toString_0 i64 -> i64
fn BaseImageAnimationFactory__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Object__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getHeight_0 (BaseImageAnimationFactory__uget_image this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

