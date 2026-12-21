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
# jclass NoHighScoresFactory extends HighScoresBase
# jfield NoHighScoresFactory logUtil NO_HIGH_SCORES
global NoHighScoresFactory__sinit = 0:i64
global NoHighScoresFactory__sv_instance = 0:i64
# jsig NoHighScoresFactory__sget_instance -> i64
fn NoHighScoresFactory__sget_instance ()
    returning i64
    (NoHighScoresFactory__clinit)
    return (deref NoHighScoresFactory__sv_instance)
# jsig NoHighScoresFactory__sset_instance i64 -> i64
fn NoHighScoresFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoHighScoresFactory__clinit)
    NoHighScoresFactory__sv_instance = v
    return v
# jsig NoHighScoresFactory__clinit -> i64
fn NoHighScoresFactory__clinit ()
    returning i64
    if ((deref NoHighScoresFactory__sinit) != 0:i64)
        return 0:i64
    NoHighScoresFactory__sinit = 1:i64
    (HighScoresBase__clinit)
    NoHighScoresFactory__sv_instance = (NoHighScoresFactory__new_0)
    return 0:i64
# jsig NoHighScoresFactory__initFields i64 -> i64
fn NoHighScoresFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NoHighScoresFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoHighScoresFactory__uset_NO_HIGH_SCORES this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoHighScoresFactory__s_getInstance_0 -> i64
fn NoHighScoresFactory__s_getInstance_0 ()
    returning i64
    (NoHighScoresFactory__clinit)
    return (NoHighScoresFactory__sget_instance)
# jsig NoHighScoresFactory__init_0 i64 -> i64
fn NoHighScoresFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (HighScoresBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoHighScoresFactory__initFields this)
    return 0:i64
# jsig NoHighScoresFactory__new_0 -> i64
fn NoHighScoresFactory__new_0 ()
    returning i64
    (NoHighScoresFactory__clinit)
    local this : i64 = (jnew (deref jcid_NoHighScoresFactory) (deref jsize_NoHighScoresFactory))
    (NoHighScoresFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoHighScoresFactory__m_fetchHighScores_2__pOO__xGameInfo_HighScoresResultsListener i64 i64 i64 -> i64
fn NoHighScoresFactory__m_fetchHighScores_2__pOO__xGameInfo_HighScoresResultsListener (this p_gameInfo p_highScoresResultsListener)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    let p_highScoresResultsListener = (jI p_highScoresResultsListener)
    local l_gameInfo : i64 = p_gameInfo
    local l_highScoresResultsListener : i64 = p_highScoresResultsListener
    (jm_putF_3__hSOS (NoHighScoresFactory__uget_logUtil this) (jr_str "Getting No HighScores") this (jr_str "fetchHighScores"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHighScoresArray_1__hA (deref l_highScoresResultsListener) (NoHighScoresFactory__uget_NO_HIGH_SCORES this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoHighScoresFactory__m_createHighScoresHelper_0 i64 -> i64
fn NoHighScoresFactory__m_createHighScoresHelper_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresHelperBase__new_0)

