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
# jpackage org.allbinary.layer.event
# jclass LayerManagerEvent extends AllBinaryEventObject
# jfield LayerManagerEvent layerInterface crud
global LayerManagerEvent__sinit = 0:i64
# jsig LayerManagerEvent__clinit -> i64
fn LayerManagerEvent__clinit ()
    returning i64
    if ((deref LayerManagerEvent__sinit) != 0:i64)
        return 0:i64
    LayerManagerEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig LayerManagerEvent__initFields i64 -> i64
fn LayerManagerEvent__initFields (this)
    returning i64
    let this = (jI this)
    (LayerManagerEvent__uset_layerInterface this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerEvent__init_2 i64 i64 i64 -> i64
fn LayerManagerEvent__init_2 (this p_layerManager p_crud)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_crud = (jI p_crud)
    local l_layerManager : i64 = p_layerManager
    local l_crud : i64 = p_crud
    (AllBinaryEventObject__init_1 this (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerEvent__initFields this)
    (LayerManagerEvent__uset_crud this (deref l_crud))
    return 0:i64
# jsig LayerManagerEvent__new_2 i64 i64 -> i64
fn LayerManagerEvent__new_2 (p_layerManager p_crud)
    returning i64
    let p_layerManager = (jI p_layerManager)
    let p_crud = (jI p_crud)
    (LayerManagerEvent__clinit)
    local this : i64 = (jnew (deref jcid_LayerManagerEvent) (deref jsize_LayerManagerEvent))
    (LayerManagerEvent__init_2 (deref this) p_layerManager p_crud)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerManagerEvent__m_getLayerInterface_0 i64 -> i64
fn LayerManagerEvent__m_getLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (LayerManagerEvent__uget_layerInterface this)
# jsig LayerManagerEvent__m_setLayerInterface_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManagerEvent__m_setLayerInterface_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (LayerManagerEvent__uset_layerInterface this (deref l_layerInterface))
    return 0:i64
# jsig LayerManagerEvent__m_toString_0 i64 -> i64
fn LayerManagerEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "LayerManagerEvent: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "LayerInterface: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getLayerInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ACRUD: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LayerManagerEvent__uget_crud this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

