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
# jclass AnalogLocationInputProcessor extends Object
global AnalogLocationInputProcessor__sinit = 0:i64
# jsig AnalogLocationInputProcessor__clinit -> i64
fn AnalogLocationInputProcessor__clinit ()
    returning i64
    if ((deref AnalogLocationInputProcessor__sinit) != 0:i64)
        return 0:i64
    AnalogLocationInputProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AnalogLocationInputProcessor__initFields i64 -> i64
fn AnalogLocationInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnalogLocationInputProcessor__init_0 i64 -> i64
fn AnalogLocationInputProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnalogLocationInputProcessor__initFields this)
# jsig AnalogLocationInputProcessor__new_0 -> i64
fn AnalogLocationInputProcessor__new_0 ()
    returning i64
    (AnalogLocationInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_AnalogLocationInputProcessor) (deref jsize_AnalogLocationInputProcessor))
    (AnalogLocationInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogLocationInputProcessor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInput i64 i64 i64 -> i64
fn AnalogLocationInputProcessor__m_process_2__pOO__xAllBinaryLayerManager_AnalogLocationInput (this p_allbinaryLayerManager p_analogLocationInput)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_analogLocationInput = (jI p_analogLocationInput)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_analogLocationInput : i64 = p_analogLocationInput
    return 0:i64

