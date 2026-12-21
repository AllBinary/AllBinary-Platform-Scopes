#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.input
# jclass SelectedRTSLayersPlayerGameInput extends PlayerGameInput
# jfield SelectedRTSLayersPlayerGameInput inputProcessorArray list isSingleKeyProcessing selectedRTSLayersList preSelectedRTSLayersList paintSelectedRTSLayersList rtsPlayerLayerInterface selectRTSLayerVisitorInterface upgradeGameNotificationEvent noMoneyGameNotificationEvent downgradeGameNotificationEvent
global SelectedRTSLayersPlayerGameInput__sinit = 0:i64
# jsig SelectedRTSLayersPlayerGameInput__clinit -> i64
fn SelectedRTSLayersPlayerGameInput__clinit ()
    returning i64
    if ((deref SelectedRTSLayersPlayerGameInput__sinit) != 0:i64)
        return 0:i64
    SelectedRTSLayersPlayerGameInput__sinit = 1:i64
    (PlayerGameInput__clinit)
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__initFields i64 -> i64
fn SelectedRTSLayersPlayerGameInput__initFields (this)
    returning i64
    let this = (jI this)
    (SelectedRTSLayersPlayerGameInput__uset_inputProcessorArray this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_isSingleKeyProcessing this (jb ((jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_REPEAT_PRESS (InputFeatureFactory__s_getInstance_0)))) or (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_PRESS (InputFeatureFactory__s_getInstance_0)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_selectedRTSLayersList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_preSelectedRTSLayersList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__init_5 (this p_towerInfoPaintable p_rtsPlayerLayerInterface p_list p_playerInputId p_selectRTSLayerVisitorFactoryInterface)
    returning i64
    let this = (jI this)
    let p_towerInfoPaintable = (jI p_towerInfoPaintable)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_list = (jI p_list)
    let p_playerInputId = (jI p_playerInputId)
    let p_selectRTSLayerVisitorFactoryInterface = (jI p_selectRTSLayerVisitorFactoryInterface)
    local l_towerInfoPaintable : i64 = p_towerInfoPaintable
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_list : i64 = p_list
    local l_playerInputId : i64 = p_playerInputId
    local l_selectRTSLayerVisitorFactoryInterface : i64 = p_selectRTSLayerVisitorFactoryInterface
    (PlayerGameInput__init_3 this (deref l_list) (BasicArrayListD__new_0) (deref l_playerInputId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__initFields this)
    (jm_initInputProcessors_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_rtsPlayerLayerInterface this (deref l_rtsPlayerLayerInterface))
    (SelectedRTSLayersPlayerGameInput__uset_list this (deref l_list))
    (SelectedRTSLayersPlayerGameInput__uset_selectRTSLayerVisitorInterface this (jm_create_1__hO (deref l_selectRTSLayerVisitorFactoryInterface) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_upgradeGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_UPGRADE (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_noMoneyGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NO_MONEY (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_downgradeGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_DOWNGRADE (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jgetf_PINK (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__new_5 i64 i64 i64 i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__new_5 (p_towerInfoPaintable p_rtsPlayerLayerInterface p_list p_playerInputId p_selectRTSLayerVisitorFactoryInterface)
    returning i64
    let p_towerInfoPaintable = (jI p_towerInfoPaintable)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_list = (jI p_list)
    let p_playerInputId = (jI p_playerInputId)
    let p_selectRTSLayerVisitorFactoryInterface = (jI p_selectRTSLayerVisitorFactoryInterface)
    (SelectedRTSLayersPlayerGameInput__clinit)
    local this : i64 = (jnew (deref jcid_SelectedRTSLayersPlayerGameInput) (deref jsize_SelectedRTSLayersPlayerGameInput))
    (SelectedRTSLayersPlayerGameInput__init_5 (deref this) p_towerInfoPaintable p_rtsPlayerLayerInterface p_list p_playerInputId p_selectRTSLayerVisitorFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectedRTSLayersPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_geographicMapCompositeInterface : i64 = (deref l_allBinaryGameLayerManager)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (SelectedRTSLayersPlayerGameInput__uget_upgradeGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (SelectedRTSLayersPlayerGameInput__uget_noMoneyGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (SelectedRTSLayersPlayerGameInput__uget_downgradeGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_isSelected_1__pO__xRTSLayer i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_isSelected_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    if (jt (jm_contains_1__hO__xRTSLayer (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (deref l_rtsLayer)))
        return 1:i64
    else
        return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_upgrade_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_upgrade_0 (this)
    returning i64
    let this = (jI this)
    local l_anyChanged : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this)) - 1:i64))
    local jfirst_N90880 : bool = true
    loop ()
        if (not (deref jfirst_N90880))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N90880 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rtsLayer : i64 = (jm_get_1__hI (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isUpgradeable_0 (deref l_rtsLayer)))
            local l_capital : i64 = (jm_getCapital_0 (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this))
            if ((deref jexc) != 0:i64)
                break;
            local l_upgradeCost : i64 = (jm_getUpgradeCost_0 (deref l_rtsLayer))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_upgradeCost) <= (jm_getTotalMoney_0 (deref l_capital)))))
                l_anyChanged = 1:i64
                (jm_add_1__hU (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this) (UpgradeSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_upgrade_0 (deref l_rtsLayer))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_removeMoney_1__hI (deref l_capital) (deref l_upgradeCost))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this))))
                    (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (SelectedRTSLayersPlayerGameInput__uget_upgradeGameNotificationEvent this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            else
                (jm_add_1__hU (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this) (ErrorSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this))))
                    (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (SelectedRTSLayersPlayerGameInput__uget_noMoneyGameNotificationEvent this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_anyChanged))
        local l_rtsPlayerGameInput : i64 = (jm_getPlayerGameInput_0 (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updatePaintable_0 (deref l_rtsPlayerGameInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_downgrade_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_downgrade_0 (this)
    returning i64
    let this = (jI this)
    local l_anyChanged : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this))
    local jfirst_N91695 : bool = true
    loop ()
        jfirst_N91695 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_rtsLayer : i64 = (jm_get_1__hI (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isDowngradeable_0 (deref l_rtsLayer)))
            l_anyChanged = 1:i64
            (jm_add_1__hU (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this) (DowngradeSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_downgradeCost : i64 = (jm_getDowngradeCost_0 (deref l_rtsLayer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_downgrade_0 (deref l_rtsLayer))
            if ((deref jexc) != 0:i64)
                break;
            local l_capital : i64 = (jm_getCapital_0 (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addMoney_1__hI (deref l_capital) (deref l_downgradeCost))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this))))
                (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (SelectedRTSLayersPlayerGameInput__uget_downgradeGameNotificationEvent this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_anyChanged))
        local l_rtsPlayerGameInput : i64 = (jm_getPlayerGameInput_0 (SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updatePaintable_0 (deref l_rtsPlayerGameInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_initInputProcessors_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    (jr_aset (SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM1) (SelectedRTSLayersPlayerUpgradeGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM3) (SelectedRTSLayersPlayerDowngradeGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputProcessorUtil__s_init_1__hA (SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_processInputKey_1__pI i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_processInputKey_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    if (jt (jb ((SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) != 0:i64)))
        (jm_processEvent_2__hUU (jr_aget (SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray this) (deref l_key)) (AllBinaryGameLayerManager__s_getNullInstance_0) (GameKeyEvent__sget_NONE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    loop ()
        local l_size : i64 = (jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_list this))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N92697 : bool = true
        loop ()
            if (not (deref jfirst_N92697))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N92697 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_gameKeyEvent : i64 = (jm_get_1__hI (SelectedRTSLayersPlayerGameInput__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_key = (jm_getKey_0 (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_processInputKey_1__hI this (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (SelectedRTSLayersPlayerGameInput__uget_isSingleKeyProcessing this))
            (jm_clear_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_update_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (SelectedRTSLayersPlayerGameInput__uget_logUtil this) (jgetf_EXCEPTION (SelectedRTSLayersPlayerGameInput__uget_commonStrings this)) this (jgetf_PROCESS_INPUT (SelectedRTSLayersPlayerGameInput__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_getSelectedBasicArrayList_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_getSelectedBasicArrayList_0 (this)
    returning i64
    let this = (jI this)
    return (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this)
# jsig SelectedRTSLayersPlayerGameInput__m_addSelectedRTSLayer_1__pO__xRTSLayer i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_addSelectedRTSLayer_1__pO__xRTSLayer (this p_selectedLayer)
    returning i64
    let this = (jI this)
    let p_selectedLayer = (jI p_selectedLayer)
    local l_selectedLayer : i64 = p_selectedLayer
    (SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_selectedLayer) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (jm_deselectAll_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_clear_0 (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jnot (jm_contains_1__hO__xRTSLayer (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (deref l_selectedLayer))))
            (jm_add_1__hO__xRTSLayer (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (deref l_selectedLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList this (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this))
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_setSelectedRTSLayer_1__pO__xCollidableDestroyableDamageableLayer i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_setSelectedRTSLayer_1__pO__xCollidableDestroyableDamageableLayer (this p_selectedLayer)
    returning i64
    let this = (jI this)
    let p_selectedLayer = (jI p_selectedLayer)
    local l_selectedLayer : i64 = p_selectedLayer
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Selected Layer: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_selectedLayer) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_selectedLayer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (SelectedRTSLayersPlayerGameInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "setSelectedRTSLayer"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hO__xCollidableDestroyableDamageableLayer (SelectedRTSLayersPlayerGameInput__uget_selectRTSLayerVisitorInterface this) (deref l_selectedLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_deselectAll_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this)) > 0:i64)))
        (jm_clear_0 (jm_getPreSelectedRTSLayersList_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_tempList : i64 = (jm_getPreSelectedRTSLayersList_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (SelectedRTSLayersPlayerGameInput__uset_preSelectedRTSLayersList this (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this))
        (SelectedRTSLayersPlayerGameInput__uset_selectedRTSLayersList this (deref l_tempList))
        (jm_putF_3__hSOS (SelectedRTSLayersPlayerGameInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Preselected: ")) (jm_toString_0 (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this)))) this (jr_str "setSelectedRTSLayer"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_selectedLayer) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (jm_add_1__hO__xCollidableDestroyableDamageableLayer (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (deref l_selectedLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList this (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this))
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_getLastSelectedRtsLayer_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_getLastSelectedRtsLayer_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isAnyRTSLayerSelected_0 this))
        return (jm_get_1__hI (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (ji ((jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this)) - 1:i64)))
    else
        return (CollidableDestroyableDamageableLayer__s_getNullInstance_0)
# jsig SelectedRTSLayersPlayerGameInput__m_selectAllPreselected_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_selectAllPreselected_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Select all Preselected: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (SelectedRTSLayersPlayerGameInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selectAllPreselected"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this)) - 1:i64))
    local jfirst_N94473 : bool = true
    loop ()
        if (not (deref jfirst_N94473))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N94473 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rtsLayer : i64 = (jm_get_1__hI (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_select_0 (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_deselectAllPreselected_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_deselectAllPreselected_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Deselect all Preselected: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (SelectedRTSLayersPlayerGameInput__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "deselectAllPreselected"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this)) - 1:i64))
    local jfirst_N94845 : bool = true
    loop ()
        if (not (deref jfirst_N94845))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N94845 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rtsLayer : i64 = (jm_get_1__hI (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_deselect_0 (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_deselectAll_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_deselectAll_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (ji ((jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this)) - 1:i64))
    local jfirst_N95076 : bool = true
    loop ()
        if (not (deref jfirst_N95076))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N95076 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rtsLayer : i64 = (jm_get_1__hI (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_deselect_0 (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInput__m_isAnyRTSLayerSelected_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_isAnyRTSLayerSelected_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_size_0 (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList this)) == 0:i64)))
        return 0:i64
    return 1:i64
# jsig SelectedRTSLayersPlayerGameInput__m_getPaintSelectedRTSLayersList_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_getPaintSelectedRTSLayersList_0 (this)
    returning i64
    let this = (jI this)
    return (SelectedRTSLayersPlayerGameInput__uget_paintSelectedRTSLayersList this)
# jsig SelectedRTSLayersPlayerGameInput__m_getPreSelectedRTSLayersList_0 i64 -> i64
fn SelectedRTSLayersPlayerGameInput__m_getPreSelectedRTSLayersList_0 (this)
    returning i64
    let this = (jI this)
    return (SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList this)

