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
# jpackage org.allbinary.android.input.motion
# jclass SingleAnalogControllerVisitor extends AnalogControllerVisitor
# jfield SingleAnalogControllerVisitor playerInputId
global SingleAnalogControllerVisitor__sinit = 0:i64
# jsig SingleAnalogControllerVisitor__clinit -> i64
fn SingleAnalogControllerVisitor__clinit ()
    returning i64
    if ((deref SingleAnalogControllerVisitor__sinit) != 0:i64)
        return 0:i64
    SingleAnalogControllerVisitor__sinit = 1:i64
    (AnalogControllerVisitor__clinit)
    return 0:i64
# jsig SingleAnalogControllerVisitor__initFields i64 -> i64
fn SingleAnalogControllerVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SingleAnalogControllerVisitor__init_1 i64 i64 -> i64
fn SingleAnalogControllerVisitor__init_1 (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    (AnalogControllerVisitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SingleAnalogControllerVisitor__initFields this)
    (SingleAnalogControllerVisitor__uset_playerInputId this (deref l_playerInputId))
    return 0:i64
# jsig SingleAnalogControllerVisitor__new_1 i64 -> i64
fn SingleAnalogControllerVisitor__new_1 (p_playerInputId)
    returning i64
    let p_playerInputId = (jI p_playerInputId)
    (SingleAnalogControllerVisitor__clinit)
    local this : i64 = (jnew (deref jcid_SingleAnalogControllerVisitor) (deref jsize_SingleAnalogControllerVisitor))
    (SingleAnalogControllerVisitor__init_1 (deref this) p_playerInputId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SingleAnalogControllerVisitor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInputProcessor i64 i64 i64 -> i64
fn SingleAnalogControllerVisitor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInputProcessor (this p_allbinaryLayerManager p_analogLocationInputProcessor)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_analogLocationInputProcessor = (jI p_analogLocationInputProcessor)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_analogLocationInputProcessor : i64 = p_analogLocationInputProcessor
    local l_analogLocationInput : i64 = (jm_getInstanceForPlayer_1__hI (AnalogLocationInputFactory__s_getInstance_0) (SingleAnalogControllerVisitor__uget_playerInputId this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_2__hOO__xAllBinaryLayerManager_AnalogLocationInput (deref l_analogLocationInputProcessor) (deref l_allbinaryLayerManager) (deref l_analogLocationInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

