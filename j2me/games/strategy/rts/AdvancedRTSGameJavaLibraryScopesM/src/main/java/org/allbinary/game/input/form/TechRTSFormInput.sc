#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.input.form
# jclass TechRTSFormInput extends RTSFormInput
# jfield TechRTSFormInput EVENT noMoneyGameNotificationEvent
global TechRTSFormInput__sinit = 0:i64
# jsig TechRTSFormInput__clinit -> i64
fn TechRTSFormInput__clinit ()
    returning i64
    if ((deref TechRTSFormInput__sinit) != 0:i64)
        return 0:i64
    TechRTSFormInput__sinit = 1:i64
    (RTSFormInput__clinit)
    return 0:i64
# jsig TechRTSFormInput__initFields i64 -> i64
fn TechRTSFormInput__initFields (this)
    returning i64
    let this = (jI this)
    (TechRTSFormInput__uset_EVENT this (AllBinaryEventObject__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TechRTSFormInput__init_1 i64 i64 -> i64
fn TechRTSFormInput__init_1 (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    (RTSFormInput__init_1 this (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechRTSFormInput__initFields this)
    local l_basicColorFactory : i64 = (BasicColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechRTSFormInput__uset_noMoneyGameNotificationEvent this (GameNotificationEvent__new_5 this (jgetf_NO_MONEY (RTSGameStrings__s_getInstance_0)) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 2:i64) (jgetf_WHITE (deref l_basicColorFactory)) (jgetf_FALSE (BooleanFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TechRTSFormInput__new_1 i64 -> i64
fn TechRTSFormInput__new_1 (p_groupInterface)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    (TechRTSFormInput__clinit)
    local this : i64 = (jnew (deref jcid_TechRTSFormInput) (deref jsize_TechRTSFormInput))
    (TechRTSFormInput__init_1 (deref this) p_groupInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TechRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn TechRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (RTSFormInput__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (deref l_allBinaryGameLayerManager)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (TechRTSFormInput__uget_noMoneyGameNotificationEvent this) (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TechRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn TechRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_item = (jI p_item)
    let p_itemIndex = (jI p_itemIndex)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_item : i64 = p_item
    local l_itemIndex : i64 = p_itemIndex
    (RTSFormInput__m_process_1__hO__xAllBinaryLayerManager this (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_technologyRTSInterfaceImageItem : i64 = (deref l_item)
    local l_rtsInterface : i64 = (jm_getRtsInterface_0 (deref l_technologyRTSInterfaceImageItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (TechRTSFormInput__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (deref l_stringMaker) (jr_str "isUpgradeable: ")) (jm_isUpgradeable_0 (deref l_rtsInterface)))) this (jgetf_PROCESS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isUpgradeable_0 (deref l_rtsInterface)))
        local l_cost : i64 = (jm_getUpgradeCost_0 (deref l_rtsInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_capital : i64 = (jm_getCapital_0 (deref l_rtsPlayerLayerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TechRTSFormInput__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (deref l_stringMaker) (deref l_cost)) (jr_str "<=")) (jm_getTotalMoney_0 (deref l_capital)))) this (jgetf_PROCESS (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_cost) <= (jm_getTotalMoney_0 (deref l_capital)))))
            (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (BuildingSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_removeMoney_1__hI (deref l_capital) (deref l_cost))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_upgrade_0 (deref l_rtsInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_update_0 (deref l_technologyRTSInterfaceImageItem))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_fireEvent_1__hO (TechEventHandler__s_getInstance_0) (TechRTSFormInput__uget_EVENT this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_add_1__hU (deref l_rtsPlayerLayerInterface) (ErrorSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jnot (jm_implmentsArtificialIntelligenceCompositeInterface_0 (deref l_rtsPlayerLayerInterface))))
                (jm_fireEvent_1__hO (GameNotificationEventHandler__s_getInstance_0) (TechRTSFormInput__uget_noMoneyGameNotificationEvent this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64

