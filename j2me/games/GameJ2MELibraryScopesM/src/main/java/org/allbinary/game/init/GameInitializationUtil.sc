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
# jclass GameInitializationUtil extends Object
# jfield GameInitializationUtil EVENT
global GameInitializationUtil__sinit = 0:i64
global GameInitializationUtil__sv_instance = 0:i64
# jsig GameInitializationUtil__sget_instance -> i64
fn GameInitializationUtil__sget_instance ()
    returning i64
    (GameInitializationUtil__clinit)
    return (deref GameInitializationUtil__sv_instance)
# jsig GameInitializationUtil__sset_instance i64 -> i64
fn GameInitializationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInitializationUtil__clinit)
    GameInitializationUtil__sv_instance = v
    return v
# jsig GameInitializationUtil__clinit -> i64
fn GameInitializationUtil__clinit ()
    returning i64
    if ((deref GameInitializationUtil__sinit) != 0:i64)
        return 0:i64
    GameInitializationUtil__sinit = 1:i64
    (Object__clinit)
    GameInitializationUtil__sv_instance = (GameInitializationUtil__new_0)
    return 0:i64
# jsig GameInitializationUtil__initFields i64 -> i64
fn GameInitializationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GameInitializationUtil__uset_EVENT this (GameInitializedEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInitializationUtil__init_0 i64 -> i64
fn GameInitializationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameInitializationUtil__initFields this)
# jsig GameInitializationUtil__new_0 -> i64
fn GameInitializationUtil__new_0 ()
    returning i64
    (GameInitializationUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameInitializationUtil) (deref jsize_GameInitializationUtil))
    (GameInitializationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInitializationUtil__m_initDemo_3__pOOO__xAbeClientInformationInterface_MyCanvas_BasicBuildGameInitializerFactory i64 i64 i64 i64 -> i64
fn GameInitializationUtil__m_initDemo_3__pOOO__xAbeClientInformationInterface_MyCanvas_BasicBuildGameInitializerFactory (this p_abeClientInformation p_canvas p_gameInitializationInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_canvas = (jI p_canvas)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_canvas : i64 = p_canvas
    local l_gameInitializationInterfaceFactoryInterface : i64 = p_gameInitializationInterfaceFactoryInterface
    local l_mainFeatureFactory : i64 = (MainFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isChangedFeature_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_STATIC (deref l_mainFeatureFactory))))
        local l_gameInitializationInterface : i64 = (jm_getInstance_0 (deref l_gameInitializationInterfaceFactoryInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_LOAD_ALL (deref l_mainFeatureFactory))))
            (jm_initGame_3__hOOO__xAbeClientInformationInterface_MyCanvas_BasicBuildGameInitializerFactory this (deref l_abeClientInformation) (deref l_canvas) (deref l_gameInitializationInterfaceFactoryInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_LOAD_ONDEMAND (deref l_mainFeatureFactory))))
                local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_init_3__hOUI (deref l_gameInitializationInterface) (deref l_abeClientInformation) (jm_getCustomCommandListener_0 (deref l_canvas)) (jm_getLevel_0 (jgetf_LOAD_EARLY (deref l_resourceLoadingLevelFactory))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_setResourceLoadingLevel_1__hU (GameInitializationUtil__uget_EVENT this) (jgetf_LOAD_EARLY (deref l_resourceLoadingLevelFactory)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jthrow (Exception__new_1 (jr_str "No Loading Feature Available")))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        (jm_fireEvent_1__hO (GameInitializedEventHandler__s_getInstance_0) (GameInitializationUtil__uget_EVENT this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameInitializationUtil__m_initGame_3__pOOO__xAbeClientInformationInterface_MyCanvas_BasicBuildGameInitializerFactory i64 i64 i64 i64 -> i64
fn GameInitializationUtil__m_initGame_3__pOOO__xAbeClientInformationInterface_MyCanvas_BasicBuildGameInitializerFactory (this p_abeClientInformation p_canvas p_gameInitializationInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_canvas = (jI p_canvas)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_canvas : i64 = p_canvas
    local l_gameInitializationInterfaceFactoryInterface : i64 = p_gameInitializationInterfaceFactoryInterface
    if (jt (jm_isChangedFeature_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_STATIC (MainFeatureFactory__s_getInstance_0))))
        local l_gameInitializationInterface : i64 = (jm_getInstance_0 (deref l_gameInitializationInterfaceFactoryInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_3__hOUI (deref l_gameInitializationInterface) (deref l_abeClientInformation) (jm_getCustomCommandListener_0 (deref l_canvas)) (jm_getLevel_0 (jgetf_LOAD_ALL (deref l_resourceLoadingLevelFactory))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setResourceLoadingLevel_1__hU (GameInitializationUtil__uget_EVENT this) (jgetf_LOAD_ALL (deref l_resourceLoadingLevelFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireEvent_1__hO (GameInitializedEventHandler__s_getInstance_0) (GameInitializationUtil__uget_EVENT this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hU (ChangedGameFeatureListener__s_getInstance_0) (jgetf_STATIC (MainFeatureFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameInitializationUtil__s_getInstance_0 -> i64
fn GameInitializationUtil__s_getInstance_0 ()
    returning i64
    (GameInitializationUtil__clinit)
    return (GameInitializationUtil__sget_instance)

