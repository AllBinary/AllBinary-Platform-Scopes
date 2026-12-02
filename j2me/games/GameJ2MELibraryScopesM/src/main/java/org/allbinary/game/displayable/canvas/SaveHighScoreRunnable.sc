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
# jclass SaveHighScoreRunnable extends Object implements Runnable
# jfield SaveHighScoreRunnable progressCanvas isLast textBox
global SaveHighScoreRunnable__sinit = 0:i64
# jsig SaveHighScoreRunnable__clinit -> i64
fn SaveHighScoreRunnable__clinit ()
    returning i64
    if ((deref SaveHighScoreRunnable__sinit) != 0:i64)
        return 0:i64
    SaveHighScoreRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SaveHighScoreRunnable__initFields i64 -> i64
fn SaveHighScoreRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (SaveHighScoreRunnable__uset_progressCanvas this (ProgressCanvasFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveHighScoreRunnable__init_2 i64 i64 i64 -> i64
fn SaveHighScoreRunnable__init_2 (this p_isLast p_textBox)
    returning i64
    let this = (jI this)
    let p_isLast = (jI p_isLast)
    let p_textBox = (jI p_textBox)
    local l_isLast : i64 = p_isLast
    local l_textBox : i64 = p_textBox
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SaveHighScoreRunnable__initFields this)
    (SaveHighScoreRunnable__uset_isLast this (deref l_isLast))
    (SaveHighScoreRunnable__uset_textBox this (deref l_textBox))
    return 0:i64
# jsig SaveHighScoreRunnable__new_2 i64 i64 -> i64
fn SaveHighScoreRunnable__new_2 (p_isLast p_textBox)
    returning i64
    let p_isLast = (jI p_isLast)
    let p_textBox = (jI p_textBox)
    (SaveHighScoreRunnable__clinit)
    local this : i64 = (jnew (deref jcid_SaveHighScoreRunnable) (deref jsize_SaveHighScoreRunnable))
    (SaveHighScoreRunnable__init_2 (deref this) p_isLast p_textBox)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SaveHighScoreRunnable__m_run_0 i64 -> i64
fn SaveHighScoreRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (SaveHighScoreRunnable__uget_isLast this))
            (jm_submit_0 (SaveHighScoreRunnable__uget_textBox this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_saveHighScore_0 (SaveHighScoreRunnable__uget_textBox this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "run") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_end_0 (SaveHighScoreRunnable__uget_progressCanvas this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

