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
# jclass SelectedRTSLayersPlayerGameInputProcessor extends GameInputProcessor
# jfield SelectedRTSLayersPlayerGameInputProcessor selectedRTSLayersPlayerGameInput
global SelectedRTSLayersPlayerGameInputProcessor__sinit = 0:i64
# jsig SelectedRTSLayersPlayerGameInputProcessor__clinit -> i64
fn SelectedRTSLayersPlayerGameInputProcessor__clinit ()
    returning i64
    if ((deref SelectedRTSLayersPlayerGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    SelectedRTSLayersPlayerGameInputProcessor__sinit = 1:i64
    (GameInputProcessor__clinit)
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInputProcessor__initFields i64 -> i64
fn SelectedRTSLayersPlayerGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInputProcessor__init_1 i64 i64 -> i64
fn SelectedRTSLayersPlayerGameInputProcessor__init_1 (this p_selectedRTSLayersPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    local l_selectedRTSLayersPlayerGameInput : i64 = p_selectedRTSLayersPlayerGameInput
    (GameInputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectedRTSLayersPlayerGameInputProcessor__initFields this)
    (SelectedRTSLayersPlayerGameInputProcessor__uset_selectedRTSLayersPlayerGameInput this (deref l_selectedRTSLayersPlayerGameInput))
    return 0:i64
# jsig SelectedRTSLayersPlayerGameInputProcessor__new_1 i64 -> i64
fn SelectedRTSLayersPlayerGameInputProcessor__new_1 (p_selectedRTSLayersPlayerGameInput)
    returning i64
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    (SelectedRTSLayersPlayerGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SelectedRTSLayersPlayerGameInputProcessor) (deref jsize_SelectedRTSLayersPlayerGameInputProcessor))
    (SelectedRTSLayersPlayerGameInputProcessor__init_1 (deref this) p_selectedRTSLayersPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

