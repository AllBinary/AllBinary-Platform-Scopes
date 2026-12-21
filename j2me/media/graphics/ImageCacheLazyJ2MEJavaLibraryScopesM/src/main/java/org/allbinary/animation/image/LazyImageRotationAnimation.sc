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
# jpackage org.allbinary.animation.image
# jclass LazyImageRotationAnimation extends RotationAnimation
# jfield LazyImageRotationAnimation logUtil layoutIndex instanceId animationInterfaceFactoryInterface NULL_INDEX_ANIMATION animation scaleProperties
global LazyImageRotationAnimation__sinit = 0:i64
global LazyImageRotationAnimation__sv_SET_REAL_ANIMATION = 0:i64
# jsig LazyImageRotationAnimation__sget_SET_REAL_ANIMATION -> i64
fn LazyImageRotationAnimation__sget_SET_REAL_ANIMATION ()
    returning i64
    (LazyImageRotationAnimation__clinit)
    return (deref LazyImageRotationAnimation__sv_SET_REAL_ANIMATION)
# jsig LazyImageRotationAnimation__sset_SET_REAL_ANIMATION i64 -> i64
fn LazyImageRotationAnimation__sset_SET_REAL_ANIMATION (v)
    returning i64
    let v = (jI v)
    (LazyImageRotationAnimation__clinit)
    LazyImageRotationAnimation__sv_SET_REAL_ANIMATION = v
    return v
# jsig LazyImageRotationAnimation__clinit -> i64
fn LazyImageRotationAnimation__clinit ()
    returning i64
    if ((deref LazyImageRotationAnimation__sinit) != 0:i64)
        return 0:i64
    LazyImageRotationAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    LazyImageRotationAnimation__sv_SET_REAL_ANIMATION = (jr_str "setRealAnimation")
    return 0:i64
# jsig LazyImageRotationAnimation__initFields i64 -> i64
fn LazyImageRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (LazyImageRotationAnimation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyImageRotationAnimation__uset_scaleProperties this (ScaleProperties__sget_instance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn LazyImageRotationAnimation__init_5 (this p_layoutIndex p_instanceId p_scaleProperties p_animationInterfaceFactoryInterface p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_layoutIndex = (jI p_layoutIndex)
    let p_instanceId = (jI p_instanceId)
    let p_scaleProperties = (jI p_scaleProperties)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_layoutIndex : i64 = p_layoutIndex
    local l_instanceId : i64 = p_instanceId
    local l_scaleProperties : i64 = p_scaleProperties
    local l_animationInterfaceFactoryInterface : i64 = p_animationInterfaceFactoryInterface
    local l_animationBehavior : i64 = p_animationBehavior
    (RotationAnimation__init_3 this (AngleInfo__s_getInstance_1__hI (jgetf_QUARTER_TOTAL_ANGLE (AngleFactory__s_getInstance_0))) (CircularIndexUtil__s_createInstance_1__hI 4:i64) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyImageRotationAnimation__initFields this)
    (LazyImageRotationAnimation__uset_layoutIndex this (deref l_layoutIndex))
    (LazyImageRotationAnimation__uset_instanceId this (deref l_instanceId))
    (LazyImageRotationAnimation__uset_animationInterfaceFactoryInterface this (deref l_animationInterfaceFactoryInterface))
    local l_imageCache : i64 = (ImageCacheFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_imageCache) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyImageRotationAnimation__uset_scaleProperties this (deref l_scaleProperties))
    (LazyImageRotationAnimation__uset_NULL_INDEX_ANIMATION this (jm_getInstance_1__hI (NullRotationAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyImageRotationAnimation__uset_animation this (ActualRotationAnimation__initCaptured (ActualRotationAnimation__new_1 this) (deref l_animationBehavior)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn LazyImageRotationAnimation__new_5 (p_layoutIndex p_instanceId p_scaleProperties p_animationInterfaceFactoryInterface p_animationBehavior)
    returning i64
    let p_layoutIndex = (jI p_layoutIndex)
    let p_instanceId = (jI p_instanceId)
    let p_scaleProperties = (jI p_scaleProperties)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_animationBehavior = (jI p_animationBehavior)
    (LazyImageRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_LazyImageRotationAnimation) (deref jsize_LazyImageRotationAnimation))
    (LazyImageRotationAnimation__init_5 (deref this) p_layoutIndex p_instanceId p_scaleProperties p_animationInterfaceFactoryInterface p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LazyImageRotationAnimation__m_setRealAnimation_0 i64 -> i64
fn LazyImageRotationAnimation__m_setRealAnimation_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_animation : i64 = (LazyImageRotationAnimation__uget_animation this)
        (jm_setInitialScale_1__hO (LazyImageRotationAnimation__uget_animationInterfaceFactoryInterface this) (LazyImageRotationAnimation__uget_scaleProperties this))
        if ((deref jexc) != 0:i64)
            break;
        (LazyImageRotationAnimation__uset_animation this (jm_getInstance_1__hI (LazyImageRotationAnimation__uget_animationInterfaceFactoryInterface this) (LazyImageRotationAnimation__uget_instanceId this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setState_1__hO__xIndexedAnimation (LazyImageRotationAnimation__uget_animation this) (deref l_animation))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LazyImageRotationAnimation__uget_logUtil this) (jgetf_EXCEPTION (LazyImageRotationAnimation__uget_commonStrings this)) this (LazyImageRotationAnimation__sget_SET_REAL_ANIMATION) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_setScale_2__pDD i64 i64 i64 -> i64
fn LazyImageRotationAnimation__m_setScale_2__pDD (this p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    (jm_setScale_2__hDD (LazyImageRotationAnimation__uget_animation this) (deref l_scaleX) (deref l_scaleY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_getAnimationBehavior_0 i64 -> i64
fn LazyImageRotationAnimation__m_getAnimationBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAnimationBehavior_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_set_1__pO__xGL i64 i64 -> i64
fn LazyImageRotationAnimation__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (jm_set_1__hO__xGL (LazyImageRotationAnimation__uget_animation this) (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_setAlpha_1__pI i64 i64 -> i64
fn LazyImageRotationAnimation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    (jm_setAlpha_1__hI (LazyImageRotationAnimation__uget_animation this) (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_setDx_1__pI i64 i64 -> i64
fn LazyImageRotationAnimation__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (jm_setDx_1__hI (LazyImageRotationAnimation__uget_animation this) (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_setDy_1__pI i64 i64 -> i64
fn LazyImageRotationAnimation__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (jm_setDy_1__hI (LazyImageRotationAnimation__uget_animation this) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_setMaxScale_2__pDD i64 i64 i64 -> i64
fn LazyImageRotationAnimation__m_setMaxScale_2__pDD (this p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    (jm_setMaxScale_2__hDD (LazyImageRotationAnimation__uget_animation this) (deref l_maxScaleX) (deref l_maxScaleY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_nextRotation_0 i64 -> i64
fn LazyImageRotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimation : i64 = (LazyImageRotationAnimation__uget_animation this)
    (jm_nextRotation_0 (deref l_rotationAnimation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_previousRotation_0 i64 -> i64
fn LazyImageRotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimation : i64 = (LazyImageRotationAnimation__uget_animation this)
    (jm_previousRotation_0 (deref l_rotationAnimation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_nextRotationX_0 i64 -> i64
fn LazyImageRotationAnimation__m_nextRotationX_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimation : i64 = (LazyImageRotationAnimation__uget_animation this)
    (jm_nextRotationX_0 (deref l_rotationAnimation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_previousRotationX_0 i64 -> i64
fn LazyImageRotationAnimation__m_previousRotationX_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimation : i64 = (LazyImageRotationAnimation__uget_animation this)
    (jm_previousRotationX_0 (deref l_rotationAnimation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_nextRotationZ_0 i64 -> i64
fn LazyImageRotationAnimation__m_nextRotationZ_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimation : i64 = (LazyImageRotationAnimation__uget_animation this)
    (jm_nextRotationZ_0 (deref l_rotationAnimation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_previousRotationZ_0 i64 -> i64
fn LazyImageRotationAnimation__m_previousRotationZ_0 (this)
    returning i64
    let this = (jI this)
    local l_rotationAnimation : i64 = (LazyImageRotationAnimation__uget_animation this)
    (jm_previousRotationZ_0 (deref l_rotationAnimation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn LazyImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (jm_changeBasicColor_1__hO__xBasicColor (LazyImageRotationAnimation__uget_animation this) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_getBasicColorP_0 i64 -> i64
fn LazyImageRotationAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getBasicColorP_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getChangeBasicColor_0 i64 -> i64
fn LazyImageRotationAnimation__m_getChangeBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getChangeBasicColor_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getChangeColor_0 i64 -> i64
fn LazyImageRotationAnimation__m_getChangeColor_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getChangeColor_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getColor_0 i64 -> i64
fn LazyImageRotationAnimation__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getColor_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getDx_0 i64 -> i64
fn LazyImageRotationAnimation__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDx_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getDy_0 i64 -> i64
fn LazyImageRotationAnimation__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDy_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_isThreed_0 i64 -> i64
fn LazyImageRotationAnimation__m_isThreed_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isThreed_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_nextFrame_0 i64 -> i64
fn LazyImageRotationAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_nextFrame_0 (LazyImageRotationAnimation__uget_animation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_reset_0 i64 -> i64
fn LazyImageRotationAnimation__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jm_reset_0 (LazyImageRotationAnimation__uget_animation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn LazyImageRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setFrame_1__hI (LazyImageRotationAnimation__uget_animation this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_getFrame_0 i64 -> i64
fn LazyImageRotationAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFrame_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getAnimationSize_0 i64 -> i64
fn LazyImageRotationAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAnimationSize_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getSize_0 i64 -> i64
fn LazyImageRotationAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_previousFrame_0 i64 -> i64
fn LazyImageRotationAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previousFrame_0 (LazyImageRotationAnimation__uget_animation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_isLastFrame_0 i64 -> i64
fn LazyImageRotationAnimation__m_isLastFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isLastFrame_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn LazyImageRotationAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    (jm_setSequence_1__hA__xintA (LazyImageRotationAnimation__uget_animation this) (deref l_sequence))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_getSequence_0 i64 -> i64
fn LazyImageRotationAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSequence_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_getWidth_0 i64 -> i64
fn LazyImageRotationAnimation__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWidth_0 (LazyImageRotationAnimation__uget_animation this))
# jsig LazyImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn LazyImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    loop ()
        (jm_paintXY_3__hOII__xGraphics_int_int (LazyImageRotationAnimation__uget_animation this) (deref l_graphics) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LazyImageRotationAnimation__uget_logUtil this) (jgetf_EXCEPTION (LazyImageRotationAnimation__uget_commonStrings this)) this (jgetf_PROCESS (LazyImageRotationAnimation__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn LazyImageRotationAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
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
    loop ()
        (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (LazyImageRotationAnimation__uget_animation this) (deref l_graphics) (deref l_x) (deref l_y) (deref l_z))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LazyImageRotationAnimation__uget_logUtil this) (jgetf_EXCEPTION (LazyImageRotationAnimation__uget_commonStrings this)) this (jgetf_PROCESS (LazyImageRotationAnimation__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimation__m_toString_0 i64 -> i64
fn LazyImageRotationAnimation__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_getImage_0 (LazyImageRotationAnimation__uget_animationInterfaceFactoryInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hU (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (RotationAnimation__m_toString_0 this)) (jgetf_SPACE (deref l_commonSeps))) (jm_getName_0 (deref l_image))) (jgetf_SPACE (deref l_commonSeps))) (ji (jm_getWidth_0 (deref l_image)))) (jgetf_SPACE (deref l_commonSeps))) (jm_getHeight_0 (deref l_image))))
# jclass ActualRotationAnimation extends RotationAnimation
# jfield ActualRotationAnimation lazyImageRotationAnimation index c_animationBehavior
# jsig ActualRotationAnimation__initCaptured i64 i64 -> i64
fn ActualRotationAnimation__initCaptured (this p_c_animationBehavior)
    returning i64
    let this = (jI this)
    let p_c_animationBehavior = (jI p_c_animationBehavior)
    if (this == 0:i64)
        return 0:i64
    (ActualRotationAnimation__uset_c_animationBehavior this p_c_animationBehavior)
    return this
# jouter ActualRotationAnimation LazyImageRotationAnimation
global ActualRotationAnimation__sinit = 0:i64
# jsig ActualRotationAnimation__clinit -> i64
fn ActualRotationAnimation__clinit ()
    returning i64
    if ((deref ActualRotationAnimation__sinit) != 0:i64)
        return 0:i64
    ActualRotationAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    return 0:i64
# jsig ActualRotationAnimation__initFields i64 -> i64
fn ActualRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ActualRotationAnimation__init_1 i64 i64 -> i64
fn ActualRotationAnimation__init_1 (this p_lazyImageRotationAnimation)
    returning i64
    let this = (jI this)
    let p_lazyImageRotationAnimation = (jI p_lazyImageRotationAnimation)
    local l_lazyImageRotationAnimation : i64 = p_lazyImageRotationAnimation
    (RotationAnimation__init_3 this (AngleInfo__s_getInstance_1__hI (jgetf_QUARTER_TOTAL_ANGLE (AngleFactory__s_getInstance_0))) (CircularIndexUtil__s_createInstance_1__hI 4:i64) (ActualRotationAnimation__uget_c_animationBehavior this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ActualRotationAnimation__initFields this)
    (ActualRotationAnimation__uset_lazyImageRotationAnimation this (deref l_lazyImageRotationAnimation))
    return 0:i64
# jsig ActualRotationAnimation__new_1 i64 -> i64
fn ActualRotationAnimation__new_1 (p_lazyImageRotationAnimation)
    returning i64
    let p_lazyImageRotationAnimation = (jI p_lazyImageRotationAnimation)
    (ActualRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ActualRotationAnimation) (deref jsize_ActualRotationAnimation))
    (ActualRotationAnimation__init_1 (deref this) p_lazyImageRotationAnimation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ActualRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn ActualRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (ActualRotationAnimation__uset_index this (deref l_index))
    return 0:i64
# jsig ActualRotationAnimation__m_getFrame_0 i64 -> i64
fn ActualRotationAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (ActualRotationAnimation__uget_index this)
# jsig ActualRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ActualRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    loop ()
        (jm_insertFirst_1__hO (ImageCacheFactory__s_getInstance_0) (ActualRotationAnimation__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        (jsetf_animation (ActualRotationAnimation__uget_lazyImageRotationAnimation this) (jgetf_NULL_INDEX_ANIMATION (ActualRotationAnimation__uget_lazyImageRotationAnimation this)))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (ActualRotationAnimation__uget_commonStrings this)) this (jgetf_PROCESS (ActualRotationAnimation__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ActualRotationAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn ActualRotationAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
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
    loop ()
        (jm_insertFirst_1__hO (ImageCacheFactory__s_getInstance_0) (ActualRotationAnimation__uget_jouter this))
        if ((deref jexc) != 0:i64)
            break;
        (jsetf_animation (ActualRotationAnimation__uget_lazyImageRotationAnimation this) (jgetf_NULL_INDEX_ANIMATION (ActualRotationAnimation__uget_lazyImageRotationAnimation this)))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (ActualRotationAnimation__uget_commonStrings this)) this (jgetf_PROCESS (ActualRotationAnimation__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

