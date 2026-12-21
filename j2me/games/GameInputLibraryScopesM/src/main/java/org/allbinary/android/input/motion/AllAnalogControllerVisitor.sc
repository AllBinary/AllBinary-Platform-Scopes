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
# jclass AllAnalogControllerVisitor extends AnalogControllerVisitor
global AllAnalogControllerVisitor__sinit = 0:i64
# jsig AllAnalogControllerVisitor__clinit -> i64
fn AllAnalogControllerVisitor__clinit ()
    returning i64
    if ((deref AllAnalogControllerVisitor__sinit) != 0:i64)
        return 0:i64
    AllAnalogControllerVisitor__sinit = 1:i64
    (AnalogControllerVisitor__clinit)
    return 0:i64
# jsig AllAnalogControllerVisitor__initFields i64 -> i64
fn AllAnalogControllerVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllAnalogControllerVisitor__init_0 i64 -> i64
fn AllAnalogControllerVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (AnalogControllerVisitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllAnalogControllerVisitor__initFields this)
# jsig AllAnalogControllerVisitor__new_0 -> i64
fn AllAnalogControllerVisitor__new_0 ()
    returning i64
    (AllAnalogControllerVisitor__clinit)
    local this : i64 = (jnew (deref jcid_AllAnalogControllerVisitor) (deref jsize_AllAnalogControllerVisitor))
    (AllAnalogControllerVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllAnalogControllerVisitor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInputProcessor i64 i64 i64 -> i64
fn AllAnalogControllerVisitor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInputProcessor (this p_allbinaryLayerManager p_analogLocationInputProcessor)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_analogLocationInputProcessor = (jI p_analogLocationInputProcessor)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_analogLocationInputProcessor : i64 = p_analogLocationInputProcessor
    local l_analogLocationInputList : i64 = (jm_getList_0 (AnalogLocationInputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_analogLocationInput : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_analogLocationInputList)) - 1:i64))
    local jfirst_N68345 : bool = true
    loop ()
        if (not (deref jfirst_N68345))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68345 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_analogLocationInput = (jm_get_1__hI (deref l_analogLocationInputList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_2__hOO__xAllBinaryLayerManager_AnalogLocationInput (deref l_analogLocationInputProcessor) (deref l_allbinaryLayerManager) (deref l_analogLocationInput))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

