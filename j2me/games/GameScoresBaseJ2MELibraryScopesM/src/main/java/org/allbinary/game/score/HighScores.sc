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
# jclass HighScores extends Object implements HighScoresInterface
# jfield HighScores orderedHighScoresList name heading columnOneHeading columnTwoHeading
global HighScores__sinit = 0:i64
# jsig HighScores__clinit -> i64
fn HighScores__clinit ()
    returning i64
    if ((deref HighScores__sinit) != 0:i64)
        return 0:i64
    HighScores__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HighScores__initFields i64 -> i64
fn HighScores__initFields (this)
    returning i64
    let this = (jI this)
    (HighScores__uset_orderedHighScoresList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScores__uset_columnOneHeading this (jr_str "Name"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScores__init_3 i64 i64 i64 i64 -> i64
fn HighScores__init_3 (this p_name p_heading p_columnTwoHeading)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    local l_name : i64 = p_name
    local l_heading : i64 = p_heading
    local l_columnTwoHeading : i64 = p_columnTwoHeading
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScores__initFields this)
    (HighScores__uset_name this (deref l_name))
    (HighScores__uset_heading this (deref l_heading))
    (HighScores__uset_columnTwoHeading this (deref l_columnTwoHeading))
    return 0:i64
# jsig HighScores__new_3 i64 i64 i64 -> i64
fn HighScores__new_3 (p_name p_heading p_columnTwoHeading)
    returning i64
    let p_name = (jI p_name)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    (HighScores__clinit)
    local this : i64 = (jnew (deref jcid_HighScores) (deref jsize_HighScores))
    (HighScores__init_3 (deref this) p_name p_heading p_columnTwoHeading)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScores__m_setList_1__pO__xBasicArrayList i64 i64 -> i64
fn HighScores__m_setList_1__pO__xBasicArrayList (this p_orderedHighScoresList)
    returning i64
    let this = (jI this)
    let p_orderedHighScoresList = (jI p_orderedHighScoresList)
    local l_orderedHighScoresList : i64 = p_orderedHighScoresList
    (HighScores__uset_orderedHighScoresList this (deref l_orderedHighScoresList))
    return 0:i64
# jsig HighScores__m_getList_0 i64 -> i64
fn HighScores__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (HighScores__uget_orderedHighScoresList this)
# jsig HighScores__m_getName_0 i64 -> i64
fn HighScores__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (HighScores__uget_name this)
# jsig HighScores__m_getTotal_0 i64 -> i64
fn HighScores__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (jm_getList_0 this))
# jsig HighScores__m_addHighScore_1__pO__xHighScore i64 i64 -> i64
fn HighScores__m_addHighScore_1__pO__xHighScore (this p_newHighScore)
    returning i64
    let this = (jI this)
    let p_newHighScore = (jI p_newHighScore)
    local l_newHighScore : i64 = p_newHighScore
    (jm_add_1__hO__xHighScore (HighScores__uget_orderedHighScoresList this) (deref l_newHighScore))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScores__m_getHeading_0 i64 -> i64
fn HighScores__m_getHeading_0 (this)
    returning i64
    let this = (jI this)
    return (HighScores__uget_heading this)
# jsig HighScores__m_getColumnOneHeading_0 i64 -> i64
fn HighScores__m_getColumnOneHeading_0 (this)
    returning i64
    let this = (jI this)
    return (HighScores__uget_columnOneHeading this)
# jsig HighScores__m_getColumnTwoHeading_0 i64 -> i64
fn HighScores__m_getColumnTwoHeading_0 (this)
    returning i64
    let this = (jI this)
    return (HighScores__uget_columnTwoHeading this)
# jsig HighScores__m_isBestScore_1__pO__xHighScore i64 i64 -> i64
fn HighScores__m_isBestScore_1__pO__xHighScore (this p_newHighScore)
    returning i64
    let this = (jI this)
    let p_newHighScore = (jI p_newHighScore)
    local l_newHighScore : i64 = p_newHighScore
    return 0:i64
# jsig HighScores__m_toString_0 i64 -> i64
fn HighScores__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "HighScores: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HighScores__uget_heading this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TOTAL_LABEL (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (HighScores__uget_orderedHighScoresList this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

