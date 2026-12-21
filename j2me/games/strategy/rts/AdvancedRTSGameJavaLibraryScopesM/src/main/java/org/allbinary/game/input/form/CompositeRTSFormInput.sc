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
# jclass CompositeRTSFormInput extends RTSFormInput
# jfield CompositeRTSFormInput rtsFormInputArray itemIndex isPrimaryWaypointCreator
global CompositeRTSFormInput__sinit = 0:i64
# jsig CompositeRTSFormInput__clinit -> i64
fn CompositeRTSFormInput__clinit ()
    returning i64
    if ((deref CompositeRTSFormInput__sinit) != 0:i64)
        return 0:i64
    CompositeRTSFormInput__sinit = 1:i64
    (RTSFormInput__clinit)
    return 0:i64
# jsig CompositeRTSFormInput__initFields i64 -> i64
fn CompositeRTSFormInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CompositeRTSFormInput__init_3 i64 i64 i64 i64 -> i64
fn CompositeRTSFormInput__init_3 (this p_groupInterface p_isPrimaryWaypointCreator p_itemIndex)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    let p_isPrimaryWaypointCreator = (jI p_isPrimaryWaypointCreator)
    let p_itemIndex = (jI p_itemIndex)
    local l_groupInterface : i64 = p_groupInterface
    local l_isPrimaryWaypointCreator : i64 = p_isPrimaryWaypointCreator
    local l_itemIndex : i64 = p_itemIndex
    (RTSFormInput__init_1 this (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeRTSFormInput__initFields this)
    (CompositeRTSFormInput__uset_itemIndex this (deref l_itemIndex))
    (CompositeRTSFormInput__uset_isPrimaryWaypointCreator this (deref l_isPrimaryWaypointCreator))
    (CompositeRTSFormInput__uset_rtsFormInputArray this (jr_newArray 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64 (WaypointRTSFormInput__new_2 (CompositeRTSFormInput__uget_groupInterfaceArray this) (deref l_isPrimaryWaypointCreator)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (CompositeRTSFormInput__uget_rtsFormInputArray this) 1:i64 (UnitRTSFormInput__new_1 (CompositeRTSFormInput__uget_groupInterfaceArray this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeRTSFormInput__new_3 i64 i64 i64 -> i64
fn CompositeRTSFormInput__new_3 (p_groupInterface p_isPrimaryWaypointCreator p_itemIndex)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    let p_isPrimaryWaypointCreator = (jI p_isPrimaryWaypointCreator)
    let p_itemIndex = (jI p_itemIndex)
    (CompositeRTSFormInput__clinit)
    local this : i64 = (jnew (deref jcid_CompositeRTSFormInput) (deref jsize_CompositeRTSFormInput))
    (CompositeRTSFormInput__init_3 (deref this) p_groupInterface p_isPrimaryWaypointCreator p_itemIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompositeRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn CompositeRTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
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
    local l_size : i64 = (jr_alen (CompositeRTSFormInput__uget_rtsFormInputArray this))
    local l_index : i64 = 0:i64
    local jfirst_N81682 : bool = true
    loop ()
        if (not (deref jfirst_N81682))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N81682 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) (deref l_index)) (deref l_allBinaryGameLayerManager))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeRTSFormInput__m_processAtPoint_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint i64 i64 i64 i64 i64 -> i64
fn CompositeRTSFormInput__m_processAtPoint_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_point = (jI p_point)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_point : i64 = p_point
    local l_scrollSelectionForm : i64 = (jm_getCurrentScrollSelectionForm_0 (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_getSelectedIndexForPoint_1__hO__xGPoint (deref l_scrollSelectionForm) (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isStickyItemSelected_0 this)) and (jt (jb ((deref l_associatedRtsLayer) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))))))
        if (jt (jb ((jm_getSelectedStickyItemIndex_0 this) <= (jr_aget (CompositeRTSFormInput__uget_itemIndex this) 0:i64))))
            (jm_processAtPoint_4__hOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64) (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_point))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb ((deref l_index) > (jr_aget (CompositeRTSFormInput__uget_itemIndex this) 0:i64))))
            (jm_processAtPoint_4__hOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 1:i64) (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_point))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig CompositeRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn CompositeRTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_item = (jI p_item)
    let p_index = (jI p_index)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_item : i64 = p_item
    local l_index : i64 = p_index
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CompositeRTSFormInput__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jgetf_INDEX_LABEL (CommonLabels__s_getInstance_0)) (jr_strOfLong (deref l_index))) (jr_str " > ")) (jr_strOfLong (jr_aget (CompositeRTSFormInput__uget_itemIndex this) 0:i64))) this (jgetf_PROCESS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isStickyItemSelected_0 this)) and (jt (jb ((deref l_associatedRtsLayer) == (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))))))
        if (jt (jb ((jm_getSelectedStickyItemIndex_0 this) <= (jr_aget (CompositeRTSFormInput__uget_itemIndex this) 0:i64))))
            (jm_processGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64) (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_item) (deref l_index))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb ((deref l_index) > (jr_aget (CompositeRTSFormInput__uget_itemIndex this) 0:i64))))
            (jm_processGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 1:i64) (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_item) (deref l_index))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig CompositeRTSFormInput__m_processSticky_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint i64 i64 i64 i64 i64 -> i64
fn CompositeRTSFormInput__m_processSticky_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_point = (jI p_point)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_point : i64 = p_point
    return (jm_processSticky_4__hOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64) (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_point))
# jsig CompositeRTSFormInput__m_processStickyGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn CompositeRTSFormInput__m_processStickyGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index)
    returning i64
    let this = (jI this)
    let p_associatedRtsLayer = (jI p_associatedRtsLayer)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_layerManager = (jI p_layerManager)
    let p_item = (jI p_item)
    let p_index = (jI p_index)
    local l_associatedRtsLayer : i64 = p_associatedRtsLayer
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_layerManager : i64 = p_layerManager
    local l_item : i64 = p_item
    local l_index : i64 = p_index
    (jm_processStickyGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64) (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_item) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeRTSFormInput__m_getSelectedStickyItemIndex_0 i64 -> i64
fn CompositeRTSFormInput__m_getSelectedStickyItemIndex_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSelectedStickyItemIndex_0 (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64))
# jsig CompositeRTSFormInput__m_isStickyItemSelected_0 i64 -> i64
fn CompositeRTSFormInput__m_isStickyItemSelected_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isStickyItemSelected_0 (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64))
# jsig CompositeRTSFormInput__m_setStickyItemSelected_1__pZ i64 i64 -> i64
fn CompositeRTSFormInput__m_setStickyItemSelected_1__pZ (this p_stickyItemSelected)
    returning i64
    let this = (jI this)
    let p_stickyItemSelected = (jI p_stickyItemSelected)
    local l_stickyItemSelected : i64 = p_stickyItemSelected
    (jm_setStickyItemSelected_1__hZ (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64) (deref l_stickyItemSelected))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeRTSFormInput__m_getSelectedStickyItem_0 i64 -> i64
fn CompositeRTSFormInput__m_getSelectedStickyItem_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSelectedStickyItem_0 (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64))
# jsig CompositeRTSFormInput__m_setSelectedStickyItem_1__pO__xABCustomItem i64 i64 -> i64
fn CompositeRTSFormInput__m_setSelectedStickyItem_1__pO__xABCustomItem (this p_selectedStickyItem)
    returning i64
    let this = (jI this)
    let p_selectedStickyItem = (jI p_selectedStickyItem)
    local l_selectedStickyItem : i64 = p_selectedStickyItem
    (jm_setSelectedStickyItem_1__hO__xABCustomItem (jr_aget (CompositeRTSFormInput__uget_rtsFormInputArray this) 0:i64) (deref l_selectedStickyItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

