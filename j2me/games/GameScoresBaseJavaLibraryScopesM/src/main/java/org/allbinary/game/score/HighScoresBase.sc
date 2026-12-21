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
# jpackage org.allbinary.game.score
# jclass HighScoresBase extends Object implements HighScoresFactoryInterface
# jfield HighScoresBase commonStrings
global HighScoresBase__sinit = 0:i64
# jsig HighScoresBase__clinit -> i64
fn HighScoresBase__clinit ()
    returning i64
    if ((deref HighScoresBase__sinit) != 0:i64)
        return 0:i64
    HighScoresBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HighScoresBase__initFields i64 -> i64
fn HighScoresBase__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoresBase__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresBase__init_0 i64 -> i64
fn HighScoresBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresBase__initFields this)
    return 0:i64
# jsig HighScoresBase__new_0 -> i64
fn HighScoresBase__new_0 ()
    returning i64
    (HighScoresBase__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresBase) (deref jsize_HighScoresBase))
    (HighScoresBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresBase__m_fetchHighScores_2__pOO__xGameInfo_HighScoresResultsListener i64 i64 i64 -> i64
fn HighScoresBase__m_fetchHighScores_2__pOO__xGameInfo_HighScoresResultsListener (this p_gameInfo p_highScoresResultsListener)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    let p_highScoresResultsListener = (jI p_highScoresResultsListener)
    local l_gameInfo : i64 = p_gameInfo
    local l_highScoresResultsListener : i64 = p_highScoresResultsListener
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresBase__m_fetchHighScoresPreload_3__pOOZ__xGameInfo_HighScoresResultsListener_boolean i64 i64 i64 i64 -> i64
fn HighScoresBase__m_fetchHighScoresPreload_3__pOOZ__xGameInfo_HighScoresResultsListener_boolean (this p_gameInfo p_highScoresResultsListener p_preload)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    let p_highScoresResultsListener = (jI p_highScoresResultsListener)
    let p_preload = (jI p_preload)
    local l_gameInfo : i64 = p_gameInfo
    local l_highScoresResultsListener : i64 = p_highScoresResultsListener
    local l_preload : i64 = p_preload
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresBase__m_createHighScoresHelper_0 i64 -> i64
fn HighScoresBase__m_createHighScoresHelper_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

