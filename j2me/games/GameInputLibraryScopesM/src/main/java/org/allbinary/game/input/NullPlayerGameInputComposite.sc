#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass NullPlayerGameInputComposite extends Object implements PlayerGameInputCompositeInterface
global NullPlayerGameInputComposite__sinit = 0:i64
global NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE = 0:i64
# jsig NullPlayerGameInputComposite__sget_NULL_PLAYER_GAME_INPUT_COMPOSITE -> i64
fn NullPlayerGameInputComposite__sget_NULL_PLAYER_GAME_INPUT_COMPOSITE ()
    returning i64
    (NullPlayerGameInputComposite__clinit)
    return (deref NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE)
# jsig NullPlayerGameInputComposite__sset_NULL_PLAYER_GAME_INPUT_COMPOSITE i64 -> i64
fn NullPlayerGameInputComposite__sset_NULL_PLAYER_GAME_INPUT_COMPOSITE (v)
    returning i64
    let v = (jI v)
    (NullPlayerGameInputComposite__clinit)
    NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE = v
    return v
# jsig NullPlayerGameInputComposite__clinit -> i64
fn NullPlayerGameInputComposite__clinit ()
    returning i64
    if ((deref NullPlayerGameInputComposite__sinit) != 0:i64)
        return 0:i64
    NullPlayerGameInputComposite__sinit = 1:i64
    (Object__clinit)
    NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE = (NullPlayerGameInputComposite__new_0)
    return 0:i64
# jsig NullPlayerGameInputComposite__initFields i64 -> i64
fn NullPlayerGameInputComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullPlayerGameInputComposite__init_0 i64 -> i64
fn NullPlayerGameInputComposite__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullPlayerGameInputComposite__initFields this)
# jsig NullPlayerGameInputComposite__new_0 -> i64
fn NullPlayerGameInputComposite__new_0 ()
    returning i64
    (NullPlayerGameInputComposite__clinit)
    local this : i64 = (jnew (deref jcid_NullPlayerGameInputComposite) (deref jsize_NullPlayerGameInputComposite))
    (NullPlayerGameInputComposite__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullPlayerGameInputComposite__m_getName_0 i64 -> i64
fn NullPlayerGameInputComposite__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig NullPlayerGameInputComposite__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn NullPlayerGameInputComposite__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    return 0:i64
# jsig NullPlayerGameInputComposite__m_initInputProcessors_0 i64 -> i64
fn NullPlayerGameInputComposite__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullPlayerGameInputComposite__m_getPlayerGameInput_0 i64 -> i64
fn NullPlayerGameInputComposite__m_getPlayerGameInput_0 (this)
    returning i64
    let this = (jI this)
    return (NoPlayerGameInput__s_getInstance_0)

