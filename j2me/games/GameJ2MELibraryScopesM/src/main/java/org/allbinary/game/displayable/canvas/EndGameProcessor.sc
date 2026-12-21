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
# jclass EndGameProcessor extends Processor
# jfield EndGameProcessor gameStateFactory gameCanvas WAIT
global EndGameProcessor__sinit = 0:i64
# jsig EndGameProcessor__clinit -> i64
fn EndGameProcessor__clinit ()
    returning i64
    if ((deref EndGameProcessor__sinit) != 0:i64)
        return 0:i64
    EndGameProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig EndGameProcessor__initFields i64 -> i64
fn EndGameProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (EndGameProcessor__uset_gameStateFactory this (GameStateFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EndGameProcessor__uset_WAIT this 5000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EndGameProcessor__init_1 i64 i64 -> i64
fn EndGameProcessor__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EndGameProcessor__initFields this)
    (EndGameProcessor__uset_gameCanvas this (deref l_gameCanvas))
    return 0:i64
# jsig EndGameProcessor__new_1 i64 -> i64
fn EndGameProcessor__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (EndGameProcessor__clinit)
    local this : i64 = (jnew (deref jcid_EndGameProcessor) (deref jsize_EndGameProcessor))
    (EndGameProcessor__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EndGameProcessor__m_process_0 i64 -> i64
fn EndGameProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isHighScoreSubmitted_0 (EndGameProcessor__uget_gameCanvas this)))
        if (jt (jm_isElapsedTNT_1__hL (jm_getGameStateTimeHelper_0 (EndGameProcessor__uget_gameCanvas this)) (EndGameProcessor__uget_WAIT this)))
            if (jt (jb ((jm_getGameState_0 (EndGameProcessor__uget_gameCanvas this)) == (jgetf_SHOW_END_RESULT_GAME_STATE (EndGameProcessor__uget_gameStateFactory this)))))
                local l_highScoresBase : i64 = (jgetf_highScoresHelper (EndGameProcessor__uget_gameCanvas this))
                local l_highScores : i64 = (jm_getSelectedHighScores_0 (deref l_highScoresBase))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_highScores) != (NullHighScoresSingletonFactory__s_getInstance_0))))
                    (jm_selectHighScores_0 (deref l_highScoresBase))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setHighScores_1__hO__xHighScores (jm_getRealHighScoresPaintable_0 (EndGameProcessor__uget_gameCanvas this)) (deref l_highScores))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setGameState_1__hU (EndGameProcessor__uget_gameCanvas this) (jgetf_SHOW_HIGH_SCORE_GAME_STATE (EndGameProcessor__uget_gameStateFactory this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setHighScoresPaintable_1__hU (EndGameProcessor__uget_gameCanvas this) (jm_getRealHighScoresPaintable_0 (EndGameProcessor__uget_gameCanvas this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            else
                if (jt (jb ((jm_getGameState_0 (EndGameProcessor__uget_gameCanvas this)) == (jgetf_SHOW_HIGH_SCORE_GAME_STATE (EndGameProcessor__uget_gameStateFactory this)))))
                    (jm_setGameState_1__hU (EndGameProcessor__uget_gameCanvas this) (jgetf_SHOW_END_RESULT_GAME_STATE (EndGameProcessor__uget_gameStateFactory this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setHighScoresPaintable_1__hU (EndGameProcessor__uget_gameCanvas this) (NullPaintable__s_getInstance_0))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    return 0:i64

