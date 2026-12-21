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
# jpackage org.allbinary.game.combat.canvas
# jclass CombatGameCanvas extends AllBinaryGameCanvas
global CombatGameCanvas__sinit = 0:i64
global CombatGameCanvas__sv_basicLayerProcessor = 0:i64
# jsig CombatGameCanvas__sget_basicLayerProcessor -> i64
fn CombatGameCanvas__sget_basicLayerProcessor ()
    returning i64
    (CombatGameCanvas__clinit)
    return (deref CombatGameCanvas__sv_basicLayerProcessor)
# jsig CombatGameCanvas__sset_basicLayerProcessor i64 -> i64
fn CombatGameCanvas__sset_basicLayerProcessor (v)
    returning i64
    let v = (jI v)
    (CombatGameCanvas__clinit)
    CombatGameCanvas__sv_basicLayerProcessor = v
    return v
# jsig CombatGameCanvas__clinit -> i64
fn CombatGameCanvas__clinit ()
    returning i64
    if ((deref CombatGameCanvas__sinit) != 0:i64)
        return 0:i64
    CombatGameCanvas__sinit = 1:i64
    (AllBinaryGameCanvas__clinit)
    CombatGameCanvas__sv_basicLayerProcessor = (jr_newArray 0:i64)
    return 0:i64
# jsig CombatGameCanvas__initFields i64 -> i64
fn CombatGameCanvas__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CombatGameCanvas__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn CombatGameCanvas__init_5 (this p_cmdListener p_gameLayerManager p_highScoresFactoryInterface p_gameInitializationInterfaceFactoryInterface p_buffered)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    let p_gameLayerManager = (jI p_gameLayerManager)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    let p_buffered = (jI p_buffered)
    local l_cmdListener : i64 = p_cmdListener
    local l_gameLayerManager : i64 = p_gameLayerManager
    local l_highScoresFactoryInterface : i64 = p_highScoresFactoryInterface
    local l_gameInitializationInterfaceFactoryInterface : i64 = p_gameInitializationInterfaceFactoryInterface
    local l_buffered : i64 = p_buffered
    (AllBinaryGameCanvas__init_5 this (deref l_cmdListener) (deref l_gameLayerManager) (deref l_highScoresFactoryInterface) (deref l_gameInitializationInterfaceFactoryInterface) (deref l_buffered))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CombatGameCanvas__initFields this)
    return 0:i64
# jsig CombatGameCanvas__new_5 i64 i64 i64 i64 i64 -> i64
fn CombatGameCanvas__new_5 (p_cmdListener p_gameLayerManager p_highScoresFactoryInterface p_gameInitializationInterfaceFactoryInterface p_buffered)
    returning i64
    let p_cmdListener = (jI p_cmdListener)
    let p_gameLayerManager = (jI p_gameLayerManager)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_gameInitializationInterfaceFactoryInterface = (jI p_gameInitializationInterfaceFactoryInterface)
    let p_buffered = (jI p_buffered)
    (CombatGameCanvas__clinit)
    local this : i64 = (jnew (deref jcid_CombatGameCanvas) (deref jsize_CombatGameCanvas))
    (CombatGameCanvas__init_5 (deref this) p_cmdListener p_gameLayerManager p_highScoresFactoryInterface p_gameInitializationInterfaceFactoryInterface p_buffered)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CombatGameCanvas__m_CombatGameCanvas_init_0 i64 -> i64
fn CombatGameCanvas__m_CombatGameCanvas_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_init_1__hO (DestroyEventCircularStaticPool__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (ProgressCanvasFactory__s_getInstance_0) 50:i64 (jr_str "Destroy Events"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CombatGameCanvas__m_initApp_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn CombatGameCanvas__m_initApp_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_CombatGameCanvas_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameCanvas__m_initApp_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CombatGameCanvas__m_initConfigurablePortion_1__pI i64 i64 -> i64
fn CombatGameCanvas__m_initConfigurablePortion_1__pI (this p_portion)
    returning i64
    let this = (jI this)
    let p_portion = (jI p_portion)
    local l_portion : i64 = p_portion
    (DestroyedLayerProcessor__s_init_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (ProgressCanvasFactory__s_getInstance_0) (deref l_portion) (jr_str "Basic Processors"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameFeatureFactory : i64 = (GameFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isFeature_1__hU (deref l_features) (jgetf_DROPPED_ITEMS (deref l_gameFeatureFactory)))) and (jt (jm_isFeature_1__hU (deref l_features) (jgetf_DROPPED_ITEMS_FROM_DEATH (deref l_gameFeatureFactory)))))))
        (CombatGameCanvas__sset_basicLayerProcessor (jr_newArray 2:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (CombatGameCanvas__sget_basicLayerProcessor) 0:i64 (DestroyedLayerProcessor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (CombatGameCanvas__sget_basicLayerProcessor) 1:i64 (DropLayerProcessor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (CombatGameCanvas__sset_basicLayerProcessor (jr_newArray 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (CombatGameCanvas__sget_basicLayerProcessor) 0:i64 (DestroyedLayerProcessor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CombatGameCanvas__m_processPlayingGame_0 i64 -> i64
fn CombatGameCanvas__m_processPlayingGame_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryGameCanvas__m_processPlayingGame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (CombatGameCanvas__sget_basicLayerProcessor))
    local jfirst_N84503 : bool = true
    loop ()
        jfirst_N84503 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_process_1__hU (jr_aget (CombatGameCanvas__sget_basicLayerProcessor) (deref l_index)) (CombatGameCanvas__uget_gameLayerManager this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CombatGameCanvas__m_cleanupGame_0 i64 -> i64
fn CombatGameCanvas__m_cleanupGame_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryGameCanvas__m_cleanupGame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (CombatGameCanvas__sget_basicLayerProcessor))
    local jfirst_N84698 : bool = true
    loop ()
        jfirst_N84698 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_clear_0 (jm_getList_0 (jr_aget (CombatGameCanvas__sget_basicLayerProcessor) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GroupLayerManagerListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 (GroupLayerManagerListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (DestroyedEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_cleanupManager_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CombatGameCanvas__m_cleanupManager_0 i64 -> i64
fn CombatGameCanvas__m_cleanupManager_0 (this)
    returning i64
    let this = (jI this)
    (jm_cleanup_0 (CombatGameCanvas__uget_gameLayerManager this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

