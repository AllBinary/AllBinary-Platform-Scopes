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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory extends BaseResourceAnimationInterfaceFactoryInterfaceFactory
global TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit ()
    returning i64
    if ((deref TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__sinit = 1:i64
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__s_createFactory_0 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__s_createFactory_0 ()
    returning i64
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    return (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1 (jr_str "TouchButton Animations"))
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1 i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__init_4 this (deref l_name) (jm_createHashtable_0 (StdUtil__s_getInstance_0)) (jm_createHashtable_0 (StdUtil__s_getInstance_0)) (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__initFields this)
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory) (deref jsize_TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory))
    (TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (jm_initImageCache_2__hUI this (ImageCacheFactory__s_getInstance_0) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI__xImageCache_int i64 i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__pOI__xImageCache_int (this p_imageCache p_level)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_level = (jI p_level)
    local l_imageCache : i64 = p_imageCache
    local l_level : i64 = p_level
    if (jt (jm_isInitialized_0 this))
        return 0:i64
    local l_portion : i64 = 140:i64
    local l_loadingString : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_toString_0 this)) (jr_str " Loading: ")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonBlankResource : i64 = (TouchButtonBlankResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonGenericActionResource : i64 = (TouchButtonGenericActionResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonStartResource : i64 = (TouchButtonStartResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonUpResource : i64 = (TouchButtonUpResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonDownResource : i64 = (TouchButtonDownResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonTurnLeftResource : i64 = (TouchButtonTurnLeftResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonTurnRightResource : i64 = (TouchButtonTurnRightResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonStrafeLeftResource : i64 = (TouchButtonStrafeLeftResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonStrafeRightResource : i64 = (TouchButtonStrafeRightResource__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonBlankResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonBlankResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonGenericActionResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonGenericActionResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonStartResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonStartResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonUpResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonUpResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonDownResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonDownResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonTurnLeftResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonTurnLeftResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonTurnRightResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonTurnRightResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonStrafeLeftResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonStrafeLeftResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonStrafeRightResourceImage : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_RESOURCE (deref l_touchButtonStrafeRightResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nullAnimationFactory : i64 = (NullAnimationFactory__s_getFactoryInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isOverScan_0 (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))))
        (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_HINT (TouchButtonStartResource__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo2 = (deref l_index)) (l_index = (ji (jo2 + 1:i64))) jo2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageCompleteUtil : i64 = (ImageCompleteUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo3 = (deref l_index)) (l_index = (ji (jo3 + 1:i64))) jo3))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonBlankResourceImage) (jgetf_RESOURCE (deref l_touchButtonBlankResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonBlankResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonBlankResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonBlankResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo4 = (deref l_index)) (l_index = (ji (jo4 + 1:i64))) jo4))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonGenericActionResourceImage) (jgetf_RESOURCE (deref l_touchButtonGenericActionResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonGenericActionResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonGenericActionResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonGenericActionResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo5 = (deref l_index)) (l_index = (ji (jo5 + 1:i64))) jo5))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonStartResourceImage) (jgetf_RESOURCE (deref l_touchButtonStartResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonStartResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonStartResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo6 = (deref l_index)) (l_index = (ji (jo6 + 1:i64))) jo6))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonUpResourceImage) (jgetf_RESOURCE (deref l_touchButtonUpResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonUpResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonUpResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonUpResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo7 = (deref l_index)) (l_index = (ji (jo7 + 1:i64))) jo7))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonDownResourceImage) (jgetf_RESOURCE (deref l_touchButtonDownResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonDownResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonDownResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonDownResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo8 = (deref l_index)) (l_index = (ji (jo8 + 1:i64))) jo8))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonTurnLeftResourceImage) (jgetf_RESOURCE (deref l_touchButtonTurnLeftResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonTurnLeftResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonTurnLeftResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonTurnLeftResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo9 = (deref l_index)) (l_index = (ji (jo9 + 1:i64))) jo9))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonTurnRightResourceImage) (jgetf_RESOURCE (deref l_touchButtonTurnRightResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonTurnRightResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonTurnRightResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonTurnRightResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo10 = (deref l_index)) (l_index = (ji (jo10 + 1:i64))) jo10))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonStrafeLeftResourceImage) (jgetf_RESOURCE (deref l_touchButtonStrafeLeftResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonStrafeLeftResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonStrafeLeftResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonStrafeLeftResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPortion_3__hISI (deref l_progressCanvas) (deref l_portion) (deref l_loadingString) (do (let jo11 = (deref l_index)) (l_index = (ji (jo11 + 1:i64))) jo11))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForImage_2__hOS__xImage_String (deref l_imageCompleteUtil) (deref l_touchButtonStrafeRightResourceImage) (jgetf_RESOURCE (deref l_touchButtonStrafeRightResource)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSU this (jgetf_RESOURCE (deref l_touchButtonStrafeRightResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonStrafeRightResourceImage) (AnimationBehaviorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonStrafeRightResource)) (deref l_nullAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isOverScan_0 (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))))
        local l_touchButtonStartHintResource : i64 = (jm_getWithKey_1__hS (deref l_imageCache) (jgetf_HINT (TouchButtonStartResource__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_2__hSU this (jgetf_HINT (deref l_touchButtonStartResource)) (OneRowSpriteIndexedAnimationFactory__s_createFactory_2__hOU (deref l_touchButtonStartHintResource) (AnimationBehaviorFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_add_2__hSO__xString_NullAnimationFactory this (jgetf_HINT (deref l_touchButtonStartResource)) (deref l_nullAnimationFactory))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_init_1__hI this (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI i64 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_TOUCH (deref l_resourceLoadingLevelFactory))))))
        return 1:i64
    else
        return (BaseResourceAnimationInterfaceFactoryInterfaceFactory__m_isLoadingLevel_1__hI this (deref l_level))
# jsig TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 i64 -> i64
fn TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_isDefault_1__hU (Features__s_getInstance_0) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))))
        return 1:i64
    else
        return 0:i64

