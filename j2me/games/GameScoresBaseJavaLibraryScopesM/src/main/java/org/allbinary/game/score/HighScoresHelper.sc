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
# jclass HighScoresHelper extends HighScoresHelperBase
# jfield HighScoresHelper circularIndexUtil lastIndex
global HighScoresHelper__sinit = 0:i64
# jsig HighScoresHelper__clinit -> i64
fn HighScoresHelper__clinit ()
    returning i64
    if ((deref HighScoresHelper__sinit) != 0:i64)
        return 0:i64
    HighScoresHelper__sinit = 1:i64
    (HighScoresHelperBase__clinit)
    return 0:i64
# jsig HighScoresHelper__initFields i64 -> i64
fn HighScoresHelper__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoresHelper__uset_circularIndexUtil this (CircularIndexUtil__s_createInstanceAt_2__hII 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresHelper__uset_lastIndex this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresHelper__init_0 i64 -> i64
fn HighScoresHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (HighScoresHelperBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScoresHelper__initFields this)
# jsig HighScoresHelper__new_0 -> i64
fn HighScoresHelper__new_0 ()
    returning i64
    (HighScoresHelper__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresHelper) (deref jsize_HighScoresHelper))
    (HighScoresHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresHelper__m_setHighScoresArray_1__pA__xHighScoresA i64 i64 -> i64
fn HighScoresHelper__m_setHighScoresArray_1__pA__xHighScoresA (this p_highScoresArrayP)
    returning i64
    let this = (jI this)
    let p_highScoresArrayP = (jI p_highScoresArrayP)
    local l_highScoresArrayP : i64 = p_highScoresArrayP
    (HighScoresHelperBase__m_setHighScoresArray_1__hA__xHighScoresA this (deref l_highScoresArrayP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hI (HighScoresHelper__uget_circularIndexUtil this) (jr_alen (HighScoresHelper__uget_highScoresArrayP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresHelper__m_getNextHighScores_0 i64 -> i64
fn HighScoresHelper__m_getNextHighScores_0 (this)
    returning i64
    let this = (jI this)
    local l_highScores : i64 = (jr_aget (HighScoresHelper__uget_highScoresArrayP this) (jm_getIndex_0 (HighScoresHelper__uget_circularIndexUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((jt (jb ((jt (jb ((jm_getTotal_0 (deref l_highScores)) < 1:i64))) or (jt (jb ((HighScoresHelper__uget_lastIndex this) == (jm_getIndex_0 (HighScoresHelper__uget_circularIndexUtil this)))))))) and (jt (jb ((deref l_index) < (jr_alen (HighScoresHelper__uget_highScoresArrayP this))))))))
            (jm_next_0 (HighScoresHelper__uget_circularIndexUtil this))
            if ((deref jexc) != 0:i64)
                break;
            l_highScores = (jr_aget (HighScoresHelper__uget_highScoresArrayP this) (jm_getIndex_0 (HighScoresHelper__uget_circularIndexUtil this)))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresHelper__uset_lastIndex this (jm_getIndex_0 (HighScoresHelper__uget_circularIndexUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_highScores)
# jsig HighScoresHelper__m_isAnyHighScores_0 i64 -> i64
fn HighScoresHelper__m_isAnyHighScores_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jr_alen (HighScoresHelper__uget_highScoresArrayP this)) < 1:i64)))
        return 0:i64
    local l_anyScores : i64 = 0:i64
    local l_highScores : i64 = 0:i64
    local l_index : i64 = (ji ((jr_alen (HighScoresHelper__uget_highScoresArrayP this)) - 1:i64))
    local jfirst_N67266 : bool = true
    loop ()
        if (not (deref jfirst_N67266))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67266 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_highScores = (jr_aget (HighScoresHelper__uget_highScoresArrayP this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getTotal_0 (deref l_highScores)) > 0:i64)))
            l_anyScores = 1:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_anyScores)

