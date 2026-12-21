#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass HighScoresHelperBase extends Object implements HighScoresHelperBaseInterface
# jfield HighScoresHelperBase logUtil highScoresArrayP
global HighScoresHelperBase__sinit = 0:i64
# jsig HighScoresHelperBase__clinit -> i64
fn HighScoresHelperBase__clinit ()
    returning i64
    if ((deref HighScoresHelperBase__sinit) != 0:i64)
        return 0:i64
    HighScoresHelperBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HighScoresHelperBase__initFields i64 -> i64
fn HighScoresHelperBase__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoresHelperBase__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresHelperBase__uset_highScoresArrayP this (jgetf_highScoresArray (LastFetchHighScoresFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresHelperBase__init_0 i64 -> i64
fn HighScoresHelperBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScoresHelperBase__initFields this)
# jsig HighScoresHelperBase__new_0 -> i64
fn HighScoresHelperBase__new_0 ()
    returning i64
    (HighScoresHelperBase__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresHelperBase) (deref jsize_HighScoresHelperBase))
    (HighScoresHelperBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresHelperBase__m_setHighScoresArray_1__pA__xHighScoresA i64 i64 -> i64
fn HighScoresHelperBase__m_setHighScoresArray_1__pA__xHighScoresA (this p_highScoresArrayP)
    returning i64
    let this = (jI this)
    let p_highScoresArrayP = (jI p_highScoresArrayP)
    local l_highScoresArrayP : i64 = p_highScoresArrayP
    if (jt (jb ((deref l_highScoresArrayP) != 0:i64)))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (HighScoresHelperBase__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_START (deref l_commonStrings))) (jr_alen (deref l_highScoresArrayP)))) this (jr_str "setHighScoresArray"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (HighScoresHelperBase__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jr_str "setHighScoresArray"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (HighScoresHelperBase__uset_highScoresArrayP this (deref l_highScoresArrayP))
    return 0:i64
# jsig HighScoresHelperBase__m_getNextHighScores_0 i64 -> i64
fn HighScoresHelperBase__m_getNextHighScores_0 (this)
    returning i64
    let this = (jI this)
    return (NullHighScoresSingletonFactory__s_getInstance_0)
# jsig HighScoresHelperBase__m_isAnyHighScores_0 i64 -> i64
fn HighScoresHelperBase__m_isAnyHighScores_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresHelperBase__m_setSelectedHighScores_1__pO__xHighScores i64 i64 -> i64
fn HighScoresHelperBase__m_setSelectedHighScores_1__pO__xHighScores (this p_selectedHighScores)
    returning i64
    let this = (jI this)
    let p_selectedHighScores = (jI p_selectedHighScores)
    local l_selectedHighScores : i64 = p_selectedHighScores
    return 0:i64
# jsig HighScoresHelperBase__m_getSelectedHighScores_0 i64 -> i64
fn HighScoresHelperBase__m_getSelectedHighScores_0 (this)
    returning i64
    let this = (jI this)
    return (NullHighScoresSingletonFactory__s_getInstance_0)
# jsig HighScoresHelperBase__m_getHighScoresArray_0 i64 -> i64
fn HighScoresHelperBase__m_getHighScoresArray_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresHelperBase__uget_highScoresArrayP this)
# jsig HighScoresHelperBase__m_selectHighScores_0 i64 -> i64
fn HighScoresHelperBase__m_selectHighScores_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

