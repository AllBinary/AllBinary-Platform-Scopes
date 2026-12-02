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
# jpackage org.allbinary.graphics.form
# jclass FormPlayerGameInputProcessor extends Processor
# jfield FormPlayerGameInputProcessor playerGameInputCompositeInterface
global FormPlayerGameInputProcessor__sinit = 0:i64
# jsig FormPlayerGameInputProcessor__clinit -> i64
fn FormPlayerGameInputProcessor__clinit ()
    returning i64
    if ((deref FormPlayerGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    FormPlayerGameInputProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig FormPlayerGameInputProcessor__initFields i64 -> i64
fn FormPlayerGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FormPlayerGameInputProcessor__init_1 i64 i64 -> i64
fn FormPlayerGameInputProcessor__init_1 (this p_playerGameInputCompositeInterface)
    returning i64
    let this = (jI this)
    let p_playerGameInputCompositeInterface = (jI p_playerGameInputCompositeInterface)
    local l_playerGameInputCompositeInterface : i64 = p_playerGameInputCompositeInterface
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormPlayerGameInputProcessor__initFields this)
    (FormPlayerGameInputProcessor__uset_playerGameInputCompositeInterface this (deref l_playerGameInputCompositeInterface))
    return 0:i64
# jsig FormPlayerGameInputProcessor__new_1 i64 -> i64
fn FormPlayerGameInputProcessor__new_1 (p_playerGameInputCompositeInterface)
    returning i64
    let p_playerGameInputCompositeInterface = (jI p_playerGameInputCompositeInterface)
    (FormPlayerGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_FormPlayerGameInputProcessor) (deref jsize_FormPlayerGameInputProcessor))
    (FormPlayerGameInputProcessor__init_1 (deref this) p_playerGameInputCompositeInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FormPlayerGameInputProcessor__m_process_0 i64 -> i64
fn FormPlayerGameInputProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_update_0 (jm_getPlayerGameInput_0 (FormPlayerGameInputProcessor__uget_playerGameInputCompositeInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

