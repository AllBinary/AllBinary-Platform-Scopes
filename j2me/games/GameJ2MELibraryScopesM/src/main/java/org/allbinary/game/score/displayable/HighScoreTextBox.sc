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
# jclass HighScoreTextBox extends CustomTextBox
# jfield HighScoreTextBox virtualKeyboardEventHandler highScoreUtil pleaseWait paintable submitted
global HighScoreTextBox__sinit = 0:i64
# jsig HighScoreTextBox__clinit -> i64
fn HighScoreTextBox__clinit ()
    returning i64
    if ((deref HighScoreTextBox__sinit) != 0:i64)
        return 0:i64
    HighScoreTextBox__sinit = 1:i64
    (CustomTextBox__clinit)
    return 0:i64
# jsig HighScoreTextBox__initFields i64 -> i64
fn HighScoreTextBox__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoreTextBox__uset_virtualKeyboardEventHandler this (VirtualKeyboardEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreTextBox__uset_pleaseWait this (SimpleTextPaintable__new_2 (jgetf_PLEASE_WAIT (HighScoreTextBox__uget_commonStrings this)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreTextBox__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreTextBox__uset_submitted this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreTextBox__init_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn HighScoreTextBox__init_9 (this p_highScoresFactoryInterface p_highScoresHelper p_abeClientInformation p_gameInfo p_cmdListener p_name p_highScore p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_highScoresHelper = (jI p_highScoresHelper)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_highScore = (jI p_highScore)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_highScoresFactoryInterface : i64 = p_highScoresFactoryInterface
    local l_highScoresHelper : i64 = p_highScoresHelper
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_cmdListener : i64 = p_cmdListener
    local l_name : i64 = p_name
    local l_highScore : i64 = p_highScore
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CustomTextBox__init_8 this (deref l_cmdListener) (jr_str "New High Score Enter Name:") (deref l_name) 12:i64 (TextField__sget_ANY) (Font__s_getDefaultFont_0) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreTextBox__initFields this)
    (HighScoreTextBox__uset_highScoreUtil this (HighScoreUtil__new_7 (deref l_highScoresFactoryInterface) (deref l_highScoresHelper) (deref l_abeClientInformation) (deref l_gameInfo) (deref l_cmdListener) (deref l_name) (deref l_highScore)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_operatingSystemInterface : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isOverScan_0 (deref l_operatingSystemInterface)))
        local l_username : i64 = (jm_getUserName_0 (InApplicationPurchaseFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setString_1__hS (jm_getTextFieldItem_0 this) (deref l_username))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HighScoreTextBox__new_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn HighScoreTextBox__new_9 (p_highScoresFactoryInterface p_highScoresHelper p_abeClientInformation p_gameInfo p_cmdListener p_name p_highScore p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_highScoresHelper = (jI p_highScoresHelper)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_highScore = (jI p_highScore)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (HighScoreTextBox__clinit)
    local this : i64 = (jnew (deref jcid_HighScoreTextBox) (deref jsize_HighScoreTextBox))
    (HighScoreTextBox__init_9 (deref this) p_highScoresFactoryInterface p_highScoresHelper p_abeClientInformation p_gameInfo p_cmdListener p_name p_highScore p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoreTextBox__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn HighScoreTextBox__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommands_1__hO (PostGameCommandFactory__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreTextBox__m_open_0 i64 -> i64
fn HighScoreTextBox__m_open_0 (this)
    returning i64
    let this = (jI this)
    (jm_open_0 (HighScoreTextBox__uget_virtualKeyboardEventHandler this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreTextBox__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox__m_open_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreTextBox__m_close_0 i64 -> i64
fn HighScoreTextBox__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_close_0 (HighScoreTextBox__uget_virtualKeyboardEventHandler this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreTextBox__uset_paintable this (HighScoreTextBox__uget_pleaseWait this))
    (jm_onChangeRepaint_1__hO (HighScoreTextBox__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox__m_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeCommand_1__hU this (HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (HighScoreTextBox__uget_submitted this))
        (jm_saveHighScore_0 (HighScoreTextBox__uget_highScoreUtil this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    (HighScoreTextBox__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onChangeRepaint_1__hO (HighScoreTextBox__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreTextBox__m_update_0 i64 -> i64
fn HighScoreTextBox__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_name : i64 = (jm_getString_0 (jm_getTextFieldItem_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hS (HighScoreTextBox__uget_highScoreUtil this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox__m_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreTextBox__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HighScoreTextBox__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (CustomTextBox__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (HighScoreTextBox__uget_paintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreTextBox__m_saveHighScore_0 i64 -> i64
fn HighScoreTextBox__m_saveHighScore_0 (this)
    returning i64
    let this = (jI this)
    (jm_saveHighScore_0 (HighScoreTextBox__uget_highScoreUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreTextBox__m_submit_0 i64 -> i64
fn HighScoreTextBox__m_submit_0 (this)
    returning i64
    let this = (jI this)
    (jm_submit_1__hO (HighScoreTextBox__uget_highScoreUtil this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

