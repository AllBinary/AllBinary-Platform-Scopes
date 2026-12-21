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
# jclass HighScoreUtil extends Object implements HighScoresResultsListener
# jfield HighScoreUtil logUtil commonStrings highScoresFactoryInterface highScoresArray highScore abeClientInformation gameInfo highScoresHelper firstTime
global HighScoreUtil__sinit = 0:i64
global HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND = 0:i64
# jsig HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND -> i64
fn HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND ()
    returning i64
    (HighScoreUtil__clinit)
    return (deref HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND)
# jsig HighScoreUtil__sset_SUBMIT_TEXTBOX_COMMAND i64 -> i64
fn HighScoreUtil__sset_SUBMIT_TEXTBOX_COMMAND (v)
    returning i64
    let v = (jI v)
    (HighScoreUtil__clinit)
    HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND = v
    return v
# jsig HighScoreUtil__clinit -> i64
fn HighScoreUtil__clinit ()
    returning i64
    if ((deref HighScoreUtil__sinit) != 0:i64)
        return 0:i64
    HighScoreUtil__sinit = 1:i64
    (Object__clinit)
    HighScoreUtil__sv_SUBMIT_TEXTBOX_COMMAND = (Command__new_4 (jr_str "Submit") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64)
    return 0:i64
# jsig HighScoreUtil__initFields i64 -> i64
fn HighScoreUtil__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoreUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreUtil__uset_firstTime this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreUtil__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn HighScoreUtil__init_7 (this p_highScoresFactoryInterface p_highScoresHelper p_abeClientInformation p_gameInfo p_cmdListener p_name p_highScore)
    returning i64
    let this = (jI this)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_highScoresHelper = (jI p_highScoresHelper)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_highScore = (jI p_highScore)
    local l_highScoresFactoryInterface : i64 = p_highScoresFactoryInterface
    local l_highScoresHelper : i64 = p_highScoresHelper
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_cmdListener : i64 = p_cmdListener
    local l_name : i64 = p_name
    local l_highScore : i64 = p_highScore
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreUtil__initFields this)
    (HighScoreUtil__uset_highScoresFactoryInterface this (deref l_highScoresFactoryInterface))
    (HighScoreUtil__uset_highScoresHelper this (deref l_highScoresHelper))
    (HighScoreUtil__uset_highScoresArray this (jm_getHighScoresArray_0 (HighScoreUtil__uget_highScoresHelper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreUtil__uset_highScore this (deref l_highScore))
    (HighScoreUtil__uset_abeClientInformation this (deref l_abeClientInformation))
    (HighScoreUtil__uset_gameInfo this (deref l_gameInfo))
    return 0:i64
# jsig HighScoreUtil__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn HighScoreUtil__new_7 (p_highScoresFactoryInterface p_highScoresHelper p_abeClientInformation p_gameInfo p_cmdListener p_name p_highScore)
    returning i64
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_highScoresHelper = (jI p_highScoresHelper)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_highScore = (jI p_highScore)
    (HighScoreUtil__clinit)
    local this : i64 = (jnew (deref jcid_HighScoreUtil) (deref jsize_HighScoreUtil))
    (HighScoreUtil__init_7 (deref this) p_highScoresFactoryInterface p_highScoresHelper p_abeClientInformation p_gameInfo p_cmdListener p_name p_highScore)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoreUtil__m_setHighScoresArray_1__pA__xHighScoresA i64 i64 -> i64
fn HighScoreUtil__m_setHighScoresArray_1__pA__xHighScoresA (this p_highScoresArray)
    returning i64
    let this = (jI this)
    let p_highScoresArray = (jI p_highScoresArray)
    local l_highScoresArray : i64 = p_highScoresArray
    (HighScoreUtil__uset_highScoresArray this (deref l_highScoresArray))
    (HighScoreUtil__uset_firstTime this 0:i64)
    (jm_saveHighScore_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreUtil__m_update_1__pS i64 i64 -> i64
fn HighScoreUtil__m_update_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_save_3__hOOS (HighScoreNamePersistanceSingleton__s_getInstance_0) (HighScoreUtil__uget_abeClientInformation this) (HighScoreUtil__uget_gameInfo this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (HighScoreUtil__uget_highScore this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreUtil__m_saveHighScore_0 i64 -> i64
fn HighScoreUtil__m_saveHighScore_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (HighScoreUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START (HighScoreUtil__uget_commonStrings this))) (jm_toString_1__hO (StringUtil__s_getInstance_0) (HighScoreUtil__uget_highScore this)))) this (jr_str "saveHighScore"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (HighScoreUtil__uget_highScoresArray this))
    if (jt (jb ((jt (HighScoreUtil__uget_firstTime this)) and (jt (jb ((deref l_size) == 0:i64))))))
        (jm_putF_3__hSOS (HighScoreUtil__uget_logUtil this) (jr_str "Games canvas did not give us any HighScores") this (jr_str "saveHighScore"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fetchHighScores_2__hOO (HighScoreUtil__uget_highScoresFactoryInterface this) (HighScoreUtil__uget_gameInfo this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local l_highScores : i64 = 0:i64
    local l_highScoresAsString : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N80167 : bool = true
    loop ()
        if (not (deref jfirst_N80167))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N80167 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_highScores = (jr_aget (HighScoreUtil__uget_highScoresArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addHighScore_1__hO (deref l_highScores) (HighScoreUtil__uget_highScore this))
        if ((deref jexc) != 0:i64)
            break;
        l_highScoresAsString = (jm_toString_0 (deref l_highScores))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (HighScoreUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Added/Adding Score: ")) (deref l_highScoresAsString))) this (jr_str "saveHighScore"))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHighScoresArray_1__hA (HighScoreUtil__uget_highScoresHelper this) (HighScoreUtil__uget_highScoresArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreUtil__m_submit_1__pO__xMyCanvas i64 i64 -> i64
fn HighScoreUtil__m_submit_1__pO__xMyCanvas (this p_myCanvas)
    returning i64
    let this = (jI this)
    let p_myCanvas = (jI p_myCanvas)
    local l_myCanvas : i64 = p_myCanvas
    local l_commandListener : i64 = (jm_getCustomCommandListener_0 (deref l_myCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_commandAction_2__hOO (deref l_commandListener) (HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND) (deref l_myCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

