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
# jpackage org.allbinary.game.ag.ai
# jclass NullAI extends ArtificialIntelligence
global NullAI__sinit = 0:i64
# jsig NullAI__clinit -> i64
fn NullAI__clinit ()
    returning i64
    if ((deref NullAI__sinit) != 0:i64)
        return 0:i64
    NullAI__sinit = 1:i64
    (ArtificialIntelligence__clinit)
    return 0:i64
# jsig NullAI__initFields i64 -> i64
fn NullAI__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullAI__init_0 i64 -> i64
fn NullAI__init_0 (this)
    returning i64
    let this = (jI this)
    (ArtificialIntelligence__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullAI__initFields this)
    return 0:i64
# jsig NullAI__new_0 -> i64
fn NullAI__new_0 ()
    returning i64
    (NullAI__clinit)
    local this : i64 = (jnew (deref jcid_NullAI) (deref jsize_NullAI))
    (NullAI__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn NullAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    return 0:i64

