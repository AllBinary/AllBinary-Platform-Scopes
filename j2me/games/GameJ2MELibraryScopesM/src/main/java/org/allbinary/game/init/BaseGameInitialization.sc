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
# jpackage org.allbinary.game.init
# jclass BaseGameInitialization extends Object implements GameInitializationInterface
# jfield BaseGameInitialization resourceInitializationArray portion initialized EARLY_RESOURCES GAME_RESOURCES EARLY_CHANGABLE_RESOURCES GAME_CHANGABLE_RESOURCES gameInitialized allLoaded
global BaseGameInitialization__sinit = 0:i64
global BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION = 0:i64
# jsig BaseGameInitialization__sget_NULL_BASE_GAME_INITIALIZATION -> i64
fn BaseGameInitialization__sget_NULL_BASE_GAME_INITIALIZATION ()
    returning i64
    (BaseGameInitialization__clinit)
    return (deref BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION)
# jsig BaseGameInitialization__sset_NULL_BASE_GAME_INITIALIZATION i64 -> i64
fn BaseGameInitialization__sset_NULL_BASE_GAME_INITIALIZATION (v)
    returning i64
    let v = (jI v)
    (BaseGameInitialization__clinit)
    BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION = v
    return v
# jsig BaseGameInitialization__clinit -> i64
fn BaseGameInitialization__clinit ()
    returning i64
    if ((deref BaseGameInitialization__sinit) != 0:i64)
        return 0:i64
    BaseGameInitialization__sinit = 1:i64
    (Object__clinit)
    BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION = (BaseGameInitialization__new_2 (jr_newArray 0:i64) 0:i64)
    return 0:i64
# jsig BaseGameInitialization__initFields i64 -> i64
fn BaseGameInitialization__initFields (this)
    returning i64
    let this = (jI this)
    (BaseGameInitialization__uset_EARLY_RESOURCES this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameInitialization__uset_GAME_RESOURCES this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameInitialization__uset_EARLY_CHANGABLE_RESOURCES this 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameInitialization__uset_GAME_CHANGABLE_RESOURCES this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameInitialization__init_2 i64 i64 i64 -> i64
fn BaseGameInitialization__init_2 (this p_resourceInitializationArray p_portion)
    returning i64
    let this = (jI this)
    let p_resourceInitializationArray = (jI p_resourceInitializationArray)
    let p_portion = (jI p_portion)
    local l_resourceInitializationArray : i64 = p_resourceInitializationArray
    local l_portion : i64 = p_portion
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameInitialization__initFields this)
    (BaseGameInitialization__uset_resourceInitializationArray this (deref l_resourceInitializationArray))
    (BaseGameInitialization__uset_portion this (deref l_portion))
    return 0:i64
# jsig BaseGameInitialization__new_2 i64 i64 -> i64
fn BaseGameInitialization__new_2 (p_resourceInitializationArray p_portion)
    returning i64
    let p_resourceInitializationArray = (jI p_resourceInitializationArray)
    let p_portion = (jI p_portion)
    (BaseGameInitialization__clinit)
    local this : i64 = (jnew (deref jcid_BaseGameInitialization) (deref jsize_BaseGameInitialization))
    (BaseGameInitialization__init_2 (deref this) p_resourceInitializationArray p_portion)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseGameInitialization__m_initKey_1__pI i64 i64 -> i64
fn BaseGameInitialization__m_initKey_1__pI (this p_portion)
    returning i64
    let this = (jI this)
    let p_portion = (jI p_portion)
    local l_portion : i64 = p_portion
    return 0:i64
# jsig BaseGameInitialization__m_initKeyMapping_2__pOI__xAbeClientInformationInterface_int i64 i64 i64 -> i64
fn BaseGameInitialization__m_initKeyMapping_2__pOI__xAbeClientInformationInterface_int (this p_abeClientInformation p_portion)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_portion = (jI p_portion)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_portion : i64 = p_portion
    if (jt (jm_isChangedFeature_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_INPUT_MAPPING (InputFeatureFactory__s_getInstance_0))))
        (jm_init_1__hO__xAbeClientInformationInterface (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0)) (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (ProgressCanvasFactory__s_getInstance_0) 50:i64 (jr_str "Game Keys"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_INPUT_MAPPING (InputFeatureFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseGameInitialization__m_init_3__pOOI__xAbeClientInformationInterface_CommandListener_int i64 i64 i64 i64 -> i64
fn BaseGameInitialization__m_init_3__pOOI__xAbeClientInformationInterface_CommandListener_int (this p_abeClientInformation p_commandListener p_level)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_commandListener = (jI p_commandListener)
    let p_level = (jI p_level)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_commandListener : i64 = p_commandListener
    local l_level : i64 = p_level
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isInitialized_0 this))) and (jt (jb ((jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_ALL (deref l_resourceLoadingLevelFactory)))))) or (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_EARLY (deref l_resourceLoadingLevelFactory))))))))))))
        local l_localPortion : i64 = 40:i64
        if (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_EARLY (deref l_resourceLoadingLevelFactory))))))
            l_localPortion = 8:i64
            _;
        (jm_setInitialized_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_initKey_1__hI this (jm_getPortion_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_initKeyMapping_2__hOI__xAbeClientInformationInterface_int this (deref l_abeClientInformation) (jm_getPortion_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_0 (GameKeyEventFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_localPortion) (jr_str "Game Key Events"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_1__hU (BasicTouchInputFactory__s_getInstance_0) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (CancelTouchButtonInputFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_localPortion) (jr_str "Touch Input"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_0 (CompleteMotionGestureInputToGameMotionGestureInput__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_localPortion) (jr_str "Motion Input"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (GameFeatureImageCacheFactory__s_init_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addNormalPortion_2__hIS (deref l_progressCanvas) (deref l_localPortion) (jr_str "Image Cache"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_0 (jr_aget (BaseGameInitialization__uget_resourceInitializationArray this) (BaseGameInitialization__uget_EARLY_RESOURCES this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseGameInitialization__m_resourceInitialization_1__pI i64 i64 -> i64
fn BaseGameInitialization__m_resourceInitialization_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_resourceAnimationChange_0 this)) and (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_EARLY (deref l_resourceLoadingLevelFactory)))))))))
        (jm_clearResources_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_0 (jr_aget (BaseGameInitialization__uget_resourceInitializationArray this) (BaseGameInitialization__uget_EARLY_CHANGABLE_RESOURCES this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jm_resourceAnimationChange_0 this)) and (jt (jb ((deref l_level) == (jm_getLevel_0 (jgetf_LOAD_ALL (deref l_resourceLoadingLevelFactory)))))))))
        if (jt (BaseGameInitialization__uget_allLoaded this))
            (jm_clearResources_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jb ((jm_size_0 (jm_getList_0 (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0))) == 0:i64)))
            (jm_init_0 (jr_aget (BaseGameInitialization__uget_resourceInitializationArray this) (BaseGameInitialization__uget_EARLY_CHANGABLE_RESOURCES this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_init_0 (jr_aget (BaseGameInitialization__uget_resourceInitializationArray this) (BaseGameInitialization__uget_GAME_CHANGABLE_RESOURCES this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BaseGameInitialization__uset_allLoaded this 1:i64)
        _;
    return 0:i64
# jsig BaseGameInitialization__m_resourceAnimationChange_0 i64 -> i64
fn BaseGameInitialization__m_resourceAnimationChange_0 (this)
    returning i64
    let this = (jI this)
    local l_changedGameFeatureListener : i64 = (ChangedGameFeatureListener__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfigurationCentral : i64 = (GameConfigurationCentral__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isChangedGameConfiguration_1__hU (deref l_changedGameFeatureListener) (jgetf_SCALE (deref l_gameConfigurationCentral))))
        return 1:i64
    if (jt (jm_isChangedFeature_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_STATIC (MainFeatureFactory__s_getInstance_0))))
        return 1:i64
    return 0:i64
# jsig BaseGameInitialization__m_clearResources_0 i64 -> i64
fn BaseGameInitialization__m_clearResources_0 (this)
    returning i64
    let this = (jI this)
    (BaseGameInitialization__uset_allLoaded this 0:i64)
    (GameFeatureImageCacheFactory__s_releaseAll_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_featuredAnimationInterfaceFactoryInterfaceFactory : i64 = (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_featuredAnimationInterfaceFactoryInterfaceFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (FeaturedResourceRelativeRelationshipFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameInitialization__m_setGameInitialized_1__pZ i64 i64 -> i64
fn BaseGameInitialization__m_setGameInitialized_1__pZ (this p_gameInitialized)
    returning i64
    let this = (jI this)
    let p_gameInitialized = (jI p_gameInitialized)
    local l_gameInitialized : i64 = p_gameInitialized
    (BaseGameInitialization__uset_gameInitialized this (deref l_gameInitialized))
    return 0:i64
# jsig BaseGameInitialization__m_isGameInitialized_0 i64 -> i64
fn BaseGameInitialization__m_isGameInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (BaseGameInitialization__uget_gameInitialized this)
# jsig BaseGameInitialization__m_getPortion_0 i64 -> i64
fn BaseGameInitialization__m_getPortion_0 (this)
    returning i64
    let this = (jI this)
    return (BaseGameInitialization__uget_portion this)
# jsig BaseGameInitialization__m_setInitialized_1__pZ i64 i64 -> i64
fn BaseGameInitialization__m_setInitialized_1__pZ (this p_initialized)
    returning i64
    let this = (jI this)
    let p_initialized = (jI p_initialized)
    local l_initialized : i64 = p_initialized
    (BaseGameInitialization__uset_initialized this (deref l_initialized))
    return 0:i64
# jsig BaseGameInitialization__m_isInitialized_0 i64 -> i64
fn BaseGameInitialization__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (BaseGameInitialization__uget_initialized this)

