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
# jclass AnalogControllerVisitor extends Object
global AnalogControllerVisitor__sinit = 0:i64
# jsig AnalogControllerVisitor__clinit -> i64
fn AnalogControllerVisitor__clinit ()
    returning i64
    if ((deref AnalogControllerVisitor__sinit) != 0:i64)
        return 0:i64
    AnalogControllerVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AnalogControllerVisitor__initFields i64 -> i64
fn AnalogControllerVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnalogControllerVisitor__init_0 i64 -> i64
fn AnalogControllerVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnalogControllerVisitor__initFields this)
# jsig AnalogControllerVisitor__new_0 -> i64
fn AnalogControllerVisitor__new_0 ()
    returning i64
    (AnalogControllerVisitor__clinit)
    local this : i64 = (jnew (deref jcid_AnalogControllerVisitor) (deref jsize_AnalogControllerVisitor))
    (AnalogControllerVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogControllerVisitor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInputProcessor i64 i64 i64 -> i64
fn AnalogControllerVisitor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInputProcessor (this p_allbinaryLayerManager p_analogLocationInputProcessor)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_analogLocationInputProcessor = (jI p_analogLocationInputProcessor)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_analogLocationInputProcessor : i64 = p_analogLocationInputProcessor
    return 0:i64

