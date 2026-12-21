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
# jpackage org.allbinary.game.score.displayable
# jclass HighScoreRunnable extends ARunnable
# jfield HighScoreRunnable highScoresCanvas
global HighScoreRunnable__sinit = 0:i64
# jsig HighScoreRunnable__clinit -> i64
fn HighScoreRunnable__clinit ()
    returning i64
    if ((deref HighScoreRunnable__sinit) != 0:i64)
        return 0:i64
    HighScoreRunnable__sinit = 1:i64
    (ARunnable__clinit)
    return 0:i64
# jsig HighScoreRunnable__initFields i64 -> i64
fn HighScoreRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HighScoreRunnable__init_1 i64 i64 -> i64
fn HighScoreRunnable__init_1 (this p_highScoresCanvas)
    returning i64
    let this = (jI this)
    let p_highScoresCanvas = (jI p_highScoresCanvas)
    local l_highScoresCanvas : i64 = p_highScoresCanvas
    (ARunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreRunnable__initFields this)
    (HighScoreRunnable__uset_highScoresCanvas this (deref l_highScoresCanvas))
    return 0:i64
# jsig HighScoreRunnable__new_1 i64 -> i64
fn HighScoreRunnable__new_1 (p_highScoresCanvas)
    returning i64
    let p_highScoresCanvas = (jI p_highScoresCanvas)
    (HighScoreRunnable__clinit)
    local this : i64 = (jnew (deref jcid_HighScoreRunnable) (deref jsize_HighScoreRunnable))
    (HighScoreRunnable__init_1 (deref this) p_highScoresCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoreRunnable__m_run_0 i64 -> i64
fn HighScoreRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_highScoresCanvas : i64 = (HighScoreRunnable__uget_highScoresCanvas this)
    loop ()
        local l_isHTML : i64 = (J2MEUtil__s_isHTML_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (deref l_isHTML)))
            loop ()
                if (jt (jnot (jgetf_hasPainted (deref l_highScoresCanvas))))
                    repeat;
                else
                    break;
            (jsetf_hasPainted (deref l_highScoresCanvas) 0:i64)
            _;
        local l_stringMaker : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_systemWrapper : i64 = (ABSystemWrapper__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_currentTimeMillis : i64 = (jm_currentTimeMillis_0 (deref l_systemWrapper))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (deref l_stringMaker) (jr_str "HighScoresCanvas - Request repaint to be sure: ")) (deref l_currentTimeMillis))) this (jgetf_RUN (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onChangeRepaint_1__hO__xHighScoresCanvas (jgetf_repaintBehavior (deref l_highScoresCanvas)) (deref l_highScoresCanvas))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (deref l_isHTML)))
            loop ()
                if (jt (jnot (jgetf_hasPainted (deref l_highScoresCanvas))))
                    repeat;
                else
                    break;
            _;
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (deref l_stringMaker) (jr_str "HighScoresCanvas - Now that the canvas has completed repaint go ahead and fetch the scores: ")) (deref l_currentTimeMillis))) this (jgetf_RUN (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeUpdate_0 (deref l_highScoresCanvas))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

