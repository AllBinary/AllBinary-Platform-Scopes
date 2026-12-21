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
# jpackage org.allbinary.game.layer
# jclass AdvancedRTSLayerFormFactory extends RTSLayerFormFactory
# jfield AdvancedRTSLayerFormFactory logUtil scrollSelectionForm
global AdvancedRTSLayerFormFactory__sinit = 0:i64
# jsig AdvancedRTSLayerFormFactory__clinit -> i64
fn AdvancedRTSLayerFormFactory__clinit ()
    returning i64
    if ((deref AdvancedRTSLayerFormFactory__sinit) != 0:i64)
        return 0:i64
    AdvancedRTSLayerFormFactory__sinit = 1:i64
    (RTSLayerFormFactory__clinit)
    return 0:i64
# jsig AdvancedRTSLayerFormFactory__initFields i64 -> i64
fn AdvancedRTSLayerFormFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AdvancedRTSLayerFormFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedRTSLayerFormFactory__init_2 i64 i64 i64 -> i64
fn AdvancedRTSLayerFormFactory__init_2 (this p_label p_itemArrayFactoryInterface)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_itemArrayFactoryInterface = (jI p_itemArrayFactoryInterface)
    local l_label : i64 = p_label
    local l_itemArrayFactoryInterface : i64 = p_itemArrayFactoryInterface
    (RTSLayerFormFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSLayerFormFactory__initFields this)
    local l_scrollSelectionForm : i64 = (ScrollSelectionForm__s_getNullScrollSelectionForm_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_items : i64 = (jm_getItems_0 (deref l_itemArrayFactoryInterface))
        if ((deref jexc) != 0:i64)
            break;
        l_scrollSelectionForm = (RTSScrollSelectionFormFactory__s_getInstance_2__hSA__xString_ABCustomItemA (deref l_label) (deref l_items))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (AdvancedRTSLayerFormFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSLayerFormFactory__uset_scrollSelectionForm this (deref l_scrollSelectionForm))
    return 0:i64
# jsig AdvancedRTSLayerFormFactory__new_2 i64 i64 -> i64
fn AdvancedRTSLayerFormFactory__new_2 (p_label p_itemArrayFactoryInterface)
    returning i64
    let p_label = (jI p_label)
    let p_itemArrayFactoryInterface = (jI p_itemArrayFactoryInterface)
    (AdvancedRTSLayerFormFactory__clinit)
    local this : i64 = (jnew (deref jcid_AdvancedRTSLayerFormFactory) (deref jsize_AdvancedRTSLayerFormFactory))
    (AdvancedRTSLayerFormFactory__init_2 (deref this) p_label p_itemArrayFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvancedRTSLayerFormFactory__m_getInstance_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedRTSLayerFormFactory__m_getInstance_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    return (AdvancedRTSLayerFormFactory__uget_scrollSelectionForm this)

