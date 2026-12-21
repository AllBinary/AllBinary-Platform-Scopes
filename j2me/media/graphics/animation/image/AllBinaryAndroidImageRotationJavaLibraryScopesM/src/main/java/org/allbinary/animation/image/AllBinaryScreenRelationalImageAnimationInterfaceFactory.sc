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
# jclass AllBinaryScreenRelationalImageAnimationInterfaceFactory extends BaseImageAnimationFactory
# jfield AllBinaryScreenRelationalImageAnimationInterfaceFactory lastImage
global AllBinaryScreenRelationalImageAnimationInterfaceFactory__sinit = 0:i64
# jsig AllBinaryScreenRelationalImageAnimationInterfaceFactory__clinit -> i64
fn AllBinaryScreenRelationalImageAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref AllBinaryScreenRelationalImageAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryScreenRelationalImageAnimationInterfaceFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig AllBinaryScreenRelationalImageAnimationInterfaceFactory__initFields i64 -> i64
fn AllBinaryScreenRelationalImageAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryScreenRelationalImageAnimationInterfaceFactory__uset_lastImage this (NullImage__sget_NULL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryScreenRelationalImageAnimationInterfaceFactory__init_2 i64 i64 i64 -> i64
fn AllBinaryScreenRelationalImageAnimationInterfaceFactory__init_2 (this p_image p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) 0:i64 0:i64 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryScreenRelationalImageAnimationInterfaceFactory__initFields this)
    if (jt (jb ((AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_lastImage this) != (NullImage__sget_NULL_IMAGE))))
        local l_androidImageInterface : i64 = (AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_lastImage this)
        (jm_recycle_0 (jm_getBitmap_0 (deref l_androidImageInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_scale : i64 = (jm_getScaleImage_1__hO__xImage (ScreenRelationalUtil__s_getInstance_0) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryScreenRelationalImageAnimationInterfaceFactory__uset_lastImage this (jm_createImage_5__hUUDDZ (ImageScaleUtil__s_getInstance_0) (GameFeatureImageCacheFactory__s_getInstance_0) (jm_getImage_0 this) (deref l_scale) (deref l_scale) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryScreenRelationalImageAnimationInterfaceFactory__new_2 i64 i64 -> i64
fn AllBinaryScreenRelationalImageAnimationInterfaceFactory__new_2 (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryScreenRelationalImageAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryScreenRelationalImageAnimationInterfaceFactory) (deref jsize_AllBinaryScreenRelationalImageAnimationInterfaceFactory))
    (AllBinaryScreenRelationalImageAnimationInterfaceFactory__init_2 (deref this) p_image p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryScreenRelationalImageAnimationInterfaceFactory__m_getInstance_1__pI i64 i64 -> i64
fn AllBinaryScreenRelationalImageAnimationInterfaceFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (ImageAnimation__new_2 (AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_lastImage this) (jm_getOrCreateInstance_0 (AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_animationBehaviorFactory this)))

