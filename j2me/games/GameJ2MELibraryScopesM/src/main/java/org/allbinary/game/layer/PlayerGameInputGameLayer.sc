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
# jpackage org.allbinary.game.layer
# jclass PlayerGameInputGameLayer extends AllBinaryGameLayer implements PlayerGameInputCompositeInterface
# jfield PlayerGameInputGameLayer playerGameInput
global PlayerGameInputGameLayer__sinit = 0:i64
# jsig PlayerGameInputGameLayer__clinit -> i64
fn PlayerGameInputGameLayer__clinit ()
    returning i64
    if ((deref PlayerGameInputGameLayer__sinit) != 0:i64)
        return 0:i64
    PlayerGameInputGameLayer__sinit = 1:i64
    (AllBinaryGameLayer__clinit)
    return 0:i64
# jsig PlayerGameInputGameLayer__initFields i64 -> i64
fn PlayerGameInputGameLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlayerGameInputGameLayer__init_1 i64 i64 -> i64
fn PlayerGameInputGameLayer__init_1 (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    (AllBinaryGameLayer__init_3 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 0:i64 0:i64) (StaticViewPosition__new_3 0:i64 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameInputGameLayer__initFields this)
    (PlayerGameInputGameLayer__uset_playerGameInput this (PlayerGameInput__new_3 (jm_getGameKeyEventList_0 this) (BasicArrayListD__new_0) (deref l_playerInputId)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvasStrings : i64 = (CanvasStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (PlayerGameInputGameLayer__uget_logUtil this) (jr_str "Danger Danger Danger: Should Not Be Called Except For Testing Input") this (jgetf_PAINT (deref l_canvasStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameInputGameLayer__new_1 i64 -> i64
fn PlayerGameInputGameLayer__new_1 (p_playerInputId)
    returning i64
    let p_playerInputId = (jI p_playerInputId)
    (PlayerGameInputGameLayer__clinit)
    local this : i64 = (jnew (deref jcid_PlayerGameInputGameLayer) (deref jsize_PlayerGameInputGameLayer))
    (PlayerGameInputGameLayer__init_1 (deref this) p_playerInputId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerGameInputGameLayer__m_getPlayerGameInput_0 i64 -> i64
fn PlayerGameInputGameLayer__m_getPlayerGameInput_0 (this)
    returning i64
    let this = (jI this)
    return (PlayerGameInputGameLayer__uget_playerGameInput this)
# jsig PlayerGameInputGameLayer__m_initInputProcessors_0 i64 -> i64
fn PlayerGameInputGameLayer__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlayerGameInputGameLayer__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn PlayerGameInputGameLayer__m_processInput_1__pO__xAllBinaryLayerManager (this p_myManager)
    returning i64
    let this = (jI this)
    let p_myManager = (jI p_myManager)
    local l_myManager : i64 = p_myManager
    return 0:i64
# jsig PlayerGameInputGameLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PlayerGameInputGameLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

