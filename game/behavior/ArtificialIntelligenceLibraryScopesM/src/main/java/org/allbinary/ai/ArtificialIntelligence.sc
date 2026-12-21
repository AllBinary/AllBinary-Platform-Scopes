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
# jpackage org.allbinary.ai
# jclass ArtificialIntelligence extends Object implements ArtificialIntelligenceInterface
global ArtificialIntelligence__sinit = 0:i64
global ArtificialIntelligence__sv_AI_ID = 0:i64
# jsig ArtificialIntelligence__sget_AI_ID -> i64
fn ArtificialIntelligence__sget_AI_ID ()
    returning i64
    (ArtificialIntelligence__clinit)
    return (deref ArtificialIntelligence__sv_AI_ID)
# jsig ArtificialIntelligence__sset_AI_ID i64 -> i64
fn ArtificialIntelligence__sset_AI_ID (v)
    returning i64
    let v = (jI v)
    (ArtificialIntelligence__clinit)
    ArtificialIntelligence__sv_AI_ID = v
    return v
global ArtificialIntelligence__sv_instance = 0:i64
# jsig ArtificialIntelligence__sget_instance -> i64
fn ArtificialIntelligence__sget_instance ()
    returning i64
    (ArtificialIntelligence__clinit)
    return (deref ArtificialIntelligence__sv_instance)
# jsig ArtificialIntelligence__sset_instance i64 -> i64
fn ArtificialIntelligence__sset_instance (v)
    returning i64
    let v = (jI v)
    (ArtificialIntelligence__clinit)
    ArtificialIntelligence__sv_instance = v
    return v
# jsig ArtificialIntelligence__clinit -> i64
fn ArtificialIntelligence__clinit ()
    returning i64
    if ((deref ArtificialIntelligence__sinit) != 0:i64)
        return 0:i64
    ArtificialIntelligence__sinit = 1:i64
    (Object__clinit)
    ArtificialIntelligence__sv_AI_ID = 2:i64
    ArtificialIntelligence__sv_instance = (ArtificialIntelligence__new_0)
    return 0:i64
# jsig ArtificialIntelligence__initFields i64 -> i64
fn ArtificialIntelligence__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ArtificialIntelligence__s_getInstance_0 -> i64
fn ArtificialIntelligence__s_getInstance_0 ()
    returning i64
    (ArtificialIntelligence__clinit)
    return (ArtificialIntelligence__sget_instance)
# jsig ArtificialIntelligence__init_0 i64 -> i64
fn ArtificialIntelligence__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ArtificialIntelligence__initFields this)
    return 0:i64
# jsig ArtificialIntelligence__new_0 -> i64
fn ArtificialIntelligence__new_0 ()
    returning i64
    (ArtificialIntelligence__clinit)
    local this : i64 = (jnew (deref jcid_ArtificialIntelligence) (deref jsize_ArtificialIntelligence))
    (ArtificialIntelligence__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ArtificialIntelligence__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn ArtificialIntelligence__m_processAI_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    return 0:i64
# jsig ArtificialIntelligence__m_getId_0 i64 -> i64
fn ArtificialIntelligence__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64

