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
# jclass HighScoresHelper2 extends HighScoresHelperBase
# jfield HighScoresHelper2 circularIndexUtil selectedHighScores
global HighScoresHelper2__sinit = 0:i64
# jsig HighScoresHelper2__clinit -> i64
fn HighScoresHelper2__clinit ()
    returning i64
    if ((deref HighScoresHelper2__sinit) != 0:i64)
        return 0:i64
    HighScoresHelper2__sinit = 1:i64
    (HighScoresHelperBase__clinit)
    return 0:i64
# jsig HighScoresHelper2__initFields i64 -> i64
fn HighScoresHelper2__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoresHelper2__uset_circularIndexUtil this (CircularIndexUtil__s_createInstanceAt_2__hII 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresHelper2__uset_selectedHighScores this (NullHighScoresSingletonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresHelper2__init_0 i64 -> i64
fn HighScoresHelper2__init_0 (this)
    returning i64
    let this = (jI this)
    (HighScoresHelperBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScoresHelper2__initFields this)
# jsig HighScoresHelper2__new_0 -> i64
fn HighScoresHelper2__new_0 ()
    returning i64
    (HighScoresHelper2__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresHelper2) (deref jsize_HighScoresHelper2))
    (HighScoresHelper2__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresHelper2__m_setSelectedHighScores_1__pO__xHighScores i64 i64 -> i64
fn HighScoresHelper2__m_setSelectedHighScores_1__pO__xHighScores (this p_selectedHighScores)
    returning i64
    let this = (jI this)
    let p_selectedHighScores = (jI p_selectedHighScores)
    local l_selectedHighScores : i64 = p_selectedHighScores
    (HighScoresHelper2__uset_selectedHighScores this (deref l_selectedHighScores))
    return 0:i64
# jsig HighScoresHelper2__m_getSelectedHighScores_0 i64 -> i64
fn HighScoresHelper2__m_getSelectedHighScores_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresHelper2__uget_selectedHighScores this)
# jsig HighScoresHelper2__m_setHighScoresArray_1__pA__xHighScoresA i64 i64 -> i64
fn HighScoresHelper2__m_setHighScoresArray_1__pA__xHighScoresA (this p_highScoresArrayP)
    returning i64
    let this = (jI this)
    let p_highScoresArrayP = (jI p_highScoresArrayP)
    local l_highScoresArrayP : i64 = p_highScoresArrayP
    (HighScoresHelperBase__m_setHighScoresArray_1__hA__xHighScoresA this (deref l_highScoresArrayP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hI (HighScoresHelper2__uget_circularIndexUtil this) (jr_alen (HighScoresHelper2__uget_highScoresArrayP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_selectHighScores_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresHelper2__m_selectHighScores_0 i64 -> i64
fn HighScoresHelper2__m_selectHighScores_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jr_alen (HighScoresHelper2__uget_highScoresArrayP this)) == 0:i64)))
        (jm_setSelectedHighScores_1__hU this (NullHighScoresSingletonFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    (jm_next_0 (HighScoresHelper2__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_highScores : i64 = (jr_aget (HighScoresHelper2__uget_highScoresArrayP this) (jm_getIndex_0 (HighScoresHelper2__uget_circularIndexUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((jt (jb ((jm_getTotal_0 (deref l_highScores)) < 1:i64))) and (jt (jb ((deref l_index) < (jr_alen (HighScoresHelper2__uget_highScoresArrayP this))))))))
            l_highScores = (jr_aget (HighScoresHelper2__uget_highScoresArrayP this) (jm_next_0 (HighScoresHelper2__uget_circularIndexUtil this)))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSelectedHighScores_1__hO__xHighScores this (deref l_highScores))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

