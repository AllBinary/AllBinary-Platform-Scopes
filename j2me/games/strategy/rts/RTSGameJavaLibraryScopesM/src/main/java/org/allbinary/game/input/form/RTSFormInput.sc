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
# jpackage org.allbinary.game.input.form
# jclass RTSFormInput extends Object
# jfield RTSFormInput logUtil groupCommonFactory hashtable newUnconstructedRTSLayerInterfaceArray groupInterfaceArray selectedGeographicCellPosition stickyItemSelected selectedStickyItemIndex selectedStickyItem
global RTSFormInput__sinit = 0:i64
# jsig RTSFormInput__clinit -> i64
fn RTSFormInput__clinit ()
    returning i64
    if ((deref RTSFormInput__sinit) != 0:i64)
        return 0:i64
    RTSFormInput__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RTSFormInput__initFields i64 -> i64
fn RTSFormInput__initFields (this)
    returning i64
    let this = (jI this)
    (RTSFormInput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__uset_groupCommonFactory this (GroupCommonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__uset_newUnconstructedRTSLayerInterfaceArray this (jr_newArray 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__uset_selectedGeographicCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__uset_selectedStickyItem this (ABCustomItem__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSFormInput__init_1 i64 i64 -> i64
fn RTSFormInput__init_1 (this p_groupInterfaceArray)
    returning i64
    let this = (jI this)
    let p_groupInterfaceArray = (jI p_groupInterfaceArray)
    local l_groupInterfaceArray : i64 = p_groupInterfaceArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__initFields this)
    local l_size : i64 = (jr_alen (RTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this))
    local l_index : i64 = 0:i64
    local jfirst_N84411 : bool = true
    loop ()
        if (not (deref jfirst_N84411))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84411 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (RTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray this) (deref l_index) (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__uset_groupInterfaceArray this (deref l_groupInterfaceArray))
    (jm_put_2__hSU (RTSFormInput__uget_hashtable this) (jgetf_NAME (DirectionFactory__s_getInstance_0)) (jgetf_DOWN (DirectionFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_groupInterfaceArray) != 0:i64)))
        (jm_put_2__hUA (RTSFormInput__uget_hashtable this) (jgetf_ID (RTSFormInput__uget_groupCommonFactory this)) (deref l_groupInterfaceArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RTSFormInput__new_1 i64 -> i64
fn RTSFormInput__new_1 (p_groupInterfaceArray)
    returning i64
    let p_groupInterfaceArray = (jI p_groupInterfaceArray)
    (RTSFormInput__clinit)
    local this : i64 = (jnew (deref jcid_RTSFormInput) (deref jsize_RTSFormInput))
    (RTSFormInput__init_1 (deref this) p_groupInterfaceArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn RTSFormInput__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    return 0:i64
# jsig RTSFormInput__m_processAtPoint_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint i64 i64 i64 i64 i64 -> i64
fn RTSFormInput__m_processAtPoint_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point)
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
    local l_index : i64 = (jm_getIndexAt_2__hOO__xRTSPlayerLayerInterface_GPoint this (deref l_rtsPlayerLayerInterface) (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) < 0:i64)))
        return 0:i64
    local l_scrollSelectionForm : i64 = (jm_getCurrentScrollSelectionForm_0 (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_item : i64 = (jm_get_1__hI (deref l_scrollSelectionForm) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_item) == 0:i64)))
        return 0:i64
    (jm_processGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int this (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_item) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSFormInput__m_process_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RTSFormInput__m_process_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    (jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn RTSFormInput__m_processGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index)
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
    return 0:i64
# jsig RTSFormInput__m_processSticky_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint i64 i64 i64 i64 i64 -> i64
fn RTSFormInput__m_processSticky_4__pOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point)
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
    local l_index : i64 = (jm_getIndexAt_2__hOO__xRTSPlayerLayerInterface_GPoint this (deref l_rtsPlayerLayerInterface) (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) < 0:i64)))
        return 0:i64
    local l_scrollSelectionForm : i64 = (jm_getCurrentScrollSelectionForm_0 (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_item : i64 = (jm_get_1__hI (deref l_scrollSelectionForm) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_item) == 0:i64)))
        return 0:i64
    (jm_processStickyGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int this (deref l_associatedRtsLayer) (deref l_rtsPlayerLayerInterface) (deref l_layerManager) (deref l_item) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig RTSFormInput__m_processStickyGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int i64 i64 i64 i64 i64 i64 -> i64
fn RTSFormInput__m_processStickyGameSpecific_5__pOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int (this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index)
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
    return 0:i64
# jsig RTSFormInput__m_getItemAt_2__pOO__xRTSPlayerLayerInterface_GPoint i64 i64 i64 -> i64
fn RTSFormInput__m_getItemAt_2__pOO__xRTSPlayerLayerInterface_GPoint (this p_rtsPlayerLayerInterface p_point)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_point = (jI p_point)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_point : i64 = p_point
    (jm_putF_3__hSOS (RTSFormInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Point: ")) (jm_toString_1__hO__xGPoint (StringUtil__s_getInstance_0) (deref l_point)))) this (jr_str "getItemAt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scrollSelectionForm : i64 = (jm_getCurrentScrollSelectionForm_0 (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getSelectedItem_1__hO__xGPoint (deref l_scrollSelectionForm) (deref l_point))
# jsig RTSFormInput__m_getIndexAt_2__pOO__xRTSPlayerLayerInterface_GPoint i64 i64 i64 -> i64
fn RTSFormInput__m_getIndexAt_2__pOO__xRTSPlayerLayerInterface_GPoint (this p_rtsPlayerLayerInterface p_point)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    let p_point = (jI p_point)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    local l_point : i64 = p_point
    (jm_putF_3__hSOS (RTSFormInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Point: ")) (jm_toString_1__hO__xGPoint (StringUtil__s_getInstance_0) (deref l_point)))) this (jr_str "getItemAt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scrollSelectionForm : i64 = (jm_getCurrentScrollSelectionForm_0 (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getSelectedIndexForPoint_1__hO__xGPoint (deref l_scrollSelectionForm) (deref l_point))
# jsig RTSFormInput__m_getInstance_3__pOOO__xAllBinaryLayerManager_ABCustomItem_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn RTSFormInput__m_getInstance_3__pOOO__xAllBinaryLayerManager_ABCustomItem_GeographicMapCellPosition (this p_layerManager p_aItem p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_aItem = (jI p_aItem)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_layerManager : i64 = p_layerManager
    local l_aItem : i64 = p_aItem
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_item : i64 = (deref l_aItem)
    local l_layerInterfaceFactoryInterface : i64 = (jm_getLayerInterfaceFactoryInterface_0 (deref l_item))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellPoint : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_layerInterfaceFactoryInterface) != 0:i64)))
        (jm_put_2__hUO (RTSFormInput__uget_hashtable this) (AllBinaryGameLayerManager__sget_ID) (deref l_layerManager))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getNextInstance_4__hOIII (deref l_layerInterfaceFactoryInterface) (jm_getHashtable_0 this) (jm_getX_0 (deref l_cellPoint)) (jm_getY_0 (deref l_cellPoint)) (jm_getZ_0 (deref l_cellPoint)))
    return (CollidableDestroyableDamageableLayer__s_getNullInstance_0)
# jsig RTSFormInput__m_getSelectedGeographicCellPosition_0 i64 -> i64
fn RTSFormInput__m_getSelectedGeographicCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (RTSFormInput__uget_selectedGeographicCellPosition this)
# jsig RTSFormInput__m_setSelectedGeographicCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn RTSFormInput__m_setSelectedGeographicCellPosition_1__pO__xGeographicMapCellPosition (this p_selectedGeographicCellPosition)
    returning i64
    let this = (jI this)
    let p_selectedGeographicCellPosition = (jI p_selectedGeographicCellPosition)
    local l_selectedGeographicCellPosition : i64 = p_selectedGeographicCellPosition
    (jm_putF_3__hSOS (RTSFormInput__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Selected GeographicMapCellPosition: ")) (jm_toString_0 (deref l_selectedGeographicCellPosition)))) this (jr_str "setSelectedGeographicCellPosition"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSFormInput__uset_selectedGeographicCellPosition this (deref l_selectedGeographicCellPosition))
    return 0:i64
# jsig RTSFormInput__m_isStickyItemSelected_0 i64 -> i64
fn RTSFormInput__m_isStickyItemSelected_0 (this)
    returning i64
    let this = (jI this)
    return (RTSFormInput__uget_stickyItemSelected this)
# jsig RTSFormInput__m_setStickyItemSelected_1__pZ i64 i64 -> i64
fn RTSFormInput__m_setStickyItemSelected_1__pZ (this p_stickyItemSelected)
    returning i64
    let this = (jI this)
    let p_stickyItemSelected = (jI p_stickyItemSelected)
    local l_stickyItemSelected : i64 = p_stickyItemSelected
    (RTSFormInput__uset_stickyItemSelected this (deref l_stickyItemSelected))
    return 0:i64
# jsig RTSFormInput__m_getSelectedStickyItem_0 i64 -> i64
fn RTSFormInput__m_getSelectedStickyItem_0 (this)
    returning i64
    let this = (jI this)
    return (RTSFormInput__uget_selectedStickyItem this)
# jsig RTSFormInput__m_setSelectedStickyItem_1__pO__xABCustomItem i64 i64 -> i64
fn RTSFormInput__m_setSelectedStickyItem_1__pO__xABCustomItem (this p_selectedStickyItem)
    returning i64
    let this = (jI this)
    let p_selectedStickyItem = (jI p_selectedStickyItem)
    local l_selectedStickyItem : i64 = p_selectedStickyItem
    (RTSFormInput__uset_selectedStickyItem this (deref l_selectedStickyItem))
    return 0:i64
# jsig RTSFormInput__m_getSelectedStickyItemIndex_0 i64 -> i64
fn RTSFormInput__m_getSelectedStickyItemIndex_0 (this)
    returning i64
    let this = (jI this)
    return (RTSFormInput__uget_selectedStickyItemIndex this)
# jsig RTSFormInput__m_setSelectedStickyItemIndex_1__pI i64 i64 -> i64
fn RTSFormInput__m_setSelectedStickyItemIndex_1__pI (this p_selectedStickyItemIndex)
    returning i64
    let this = (jI this)
    let p_selectedStickyItemIndex = (jI p_selectedStickyItemIndex)
    local l_selectedStickyItemIndex : i64 = p_selectedStickyItemIndex
    (RTSFormInput__uset_selectedStickyItemIndex this (deref l_selectedStickyItemIndex))
    return 0:i64
# jsig RTSFormInput__m_getHashtable_0 i64 -> i64
fn RTSFormInput__m_getHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (RTSFormInput__uget_hashtable this)

