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
# jpackage org.allbinary.game.displayable.canvas
# jclass EndGameInfo extends Object
# jfield EndGameInfo NORMAL_GAME_OVER_WIN TEASER_DEMO_GAME_END_LAST_LEVEL TEASER_DEMO_GAME_END gameOverStr winStr
global EndGameInfo__sinit = 0:i64
# jsig EndGameInfo__clinit -> i64
fn EndGameInfo__clinit ()
    returning i64
    if ((deref EndGameInfo__sinit) != 0:i64)
        return 0:i64
    EndGameInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EndGameInfo__initFields i64 -> i64
fn EndGameInfo__initFields (this)
    returning i64
    let this = (jI this)
    (EndGameInfo__uset_NORMAL_GAME_OVER_WIN this (jr_str "You Won"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EndGameInfo__uset_TEASER_DEMO_GAME_END_LAST_LEVEL this (jr_str "End of Demo."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EndGameInfo__uset_TEASER_DEMO_GAME_END this (jr_str "Demo Game Over."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EndGameInfo__uset_gameOverStr this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EndGameInfo__uset_winStr this (EndGameInfo__uget_gameOverStr this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EndGameInfo__init_0 i64 -> i64
fn EndGameInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (EndGameInfo__initFields this)
# jsig EndGameInfo__new_0 -> i64
fn EndGameInfo__new_0 ()
    returning i64
    (EndGameInfo__clinit)
    local this : i64 = (jnew (deref jcid_EndGameInfo) (deref jsize_EndGameInfo))
    (EndGameInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EndGameInfo__m_update_2__pOO__xGameInfo_MyCanvas i64 i64 i64 -> i64
fn EndGameInfo__m_update_2__pOO__xGameInfo_MyCanvas (this p_gameInfo p_myCanvas)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    let p_myCanvas = (jI p_myCanvas)
    local l_gameInfo : i64 = p_gameInfo
    local l_myCanvas : i64 = p_myCanvas
    if (jt (jm_isLastLevel_0 (deref l_gameInfo)))
        (jm_setWinStr_1__hS this (EndGameInfo__uget_TEASER_DEMO_GAME_END_LAST_LEVEL this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setGameOverStr_1__hS this (EndGameInfo__uget_TEASER_DEMO_GAME_END_LAST_LEVEL this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setWinStr_1__hS this (EndGameInfo__uget_NORMAL_GAME_OVER_WIN this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setGameOverStr_1__hS this (EndGameInfo__uget_TEASER_DEMO_GAME_END this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig EndGameInfo__m_getGameOverStr_0 i64 -> i64
fn EndGameInfo__m_getGameOverStr_0 (this)
    returning i64
    let this = (jI this)
    return (EndGameInfo__uget_gameOverStr this)
# jsig EndGameInfo__m_setGameOverStr_1__pS i64 i64 -> i64
fn EndGameInfo__m_setGameOverStr_1__pS (this p_gameOverStr)
    returning i64
    let this = (jI this)
    let p_gameOverStr = (jI p_gameOverStr)
    local l_gameOverStr : i64 = p_gameOverStr
    (EndGameInfo__uset_gameOverStr this (deref l_gameOverStr))
    return 0:i64
# jsig EndGameInfo__m_getWinStr_0 i64 -> i64
fn EndGameInfo__m_getWinStr_0 (this)
    returning i64
    let this = (jI this)
    return (EndGameInfo__uget_winStr this)
# jsig EndGameInfo__m_setWinStr_1__pS i64 i64 -> i64
fn EndGameInfo__m_setWinStr_1__pS (this p_winStr)
    returning i64
    let this = (jI this)
    let p_winStr = (jI p_winStr)
    local l_winStr : i64 = p_winStr
    (EndGameInfo__uset_winStr this (deref l_winStr))
    return 0:i64

