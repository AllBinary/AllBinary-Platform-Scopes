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
# jpackage org.allbinary.game.displayable.screen
# jclass LicenseRegistrationTextBox extends CustomTextBox
# jfield LicenseRegistrationTextBox logUtil pleaseWaitPaintable paintable
global LicenseRegistrationTextBox__sinit = 0:i64
global LicenseRegistrationTextBox__sv_DISPLAY_COMMAND = 0:i64
# jsig LicenseRegistrationTextBox__sget_DISPLAY_COMMAND -> i64
fn LicenseRegistrationTextBox__sget_DISPLAY_COMMAND ()
    returning i64
    (LicenseRegistrationTextBox__clinit)
    return (deref LicenseRegistrationTextBox__sv_DISPLAY_COMMAND)
# jsig LicenseRegistrationTextBox__sset_DISPLAY_COMMAND i64 -> i64
fn LicenseRegistrationTextBox__sset_DISPLAY_COMMAND (v)
    returning i64
    let v = (jI v)
    (LicenseRegistrationTextBox__clinit)
    LicenseRegistrationTextBox__sv_DISPLAY_COMMAND = v
    return v
global LicenseRegistrationTextBox__sv_SUBMIT_COMMAND = 0:i64
# jsig LicenseRegistrationTextBox__sget_SUBMIT_COMMAND -> i64
fn LicenseRegistrationTextBox__sget_SUBMIT_COMMAND ()
    returning i64
    (LicenseRegistrationTextBox__clinit)
    return (deref LicenseRegistrationTextBox__sv_SUBMIT_COMMAND)
# jsig LicenseRegistrationTextBox__sset_SUBMIT_COMMAND i64 -> i64
fn LicenseRegistrationTextBox__sset_SUBMIT_COMMAND (v)
    returning i64
    let v = (jI v)
    (LicenseRegistrationTextBox__clinit)
    LicenseRegistrationTextBox__sv_SUBMIT_COMMAND = v
    return v
# jsig LicenseRegistrationTextBox__clinit -> i64
fn LicenseRegistrationTextBox__clinit ()
    returning i64
    if ((deref LicenseRegistrationTextBox__sinit) != 0:i64)
        return 0:i64
    LicenseRegistrationTextBox__sinit = 1:i64
    (CustomTextBox__clinit)
    LicenseRegistrationTextBox__sv_DISPLAY_COMMAND = (Command__new_4 (jr_str "Register") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 3:i64)
    LicenseRegistrationTextBox__sv_SUBMIT_COMMAND = (Command__new_4 (jr_str "Submit") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 3:i64)
    return 0:i64
# jsig LicenseRegistrationTextBox__initFields i64 -> i64
fn LicenseRegistrationTextBox__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseRegistrationTextBox__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseRegistrationTextBox__uset_pleaseWaitPaintable this (SimpleTextPaintable__new_2 (jgetf_PLEASE_WAIT (LicenseRegistrationTextBox__uget_commonStrings this)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseRegistrationTextBox__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseRegistrationTextBox__init_3 i64 i64 i64 i64 -> i64
fn LicenseRegistrationTextBox__init_3 (this p_cmdListener p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_cmdListener : i64 = p_cmdListener
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CustomTextBox__init_8 this (deref l_cmdListener) (jr_str "Enter Registration Code:") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) 60:i64 (TextField__sget_ANY) (Font__s_getDefaultFont_0) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseRegistrationTextBox__initFields this)
    return 0:i64
# jsig LicenseRegistrationTextBox__new_3 i64 i64 i64 -> i64
fn LicenseRegistrationTextBox__new_3 (p_cmdListener p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_cmdListener = (jI p_cmdListener)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (LicenseRegistrationTextBox__clinit)
    local this : i64 = (jnew (deref jcid_LicenseRegistrationTextBox) (deref jsize_LicenseRegistrationTextBox))
    (LicenseRegistrationTextBox__init_3 (deref this) p_cmdListener p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseRegistrationTextBox__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn LicenseRegistrationTextBox__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (GameCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_TOGGLE_KEYBOARD (GameCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hO__xCommand this (LicenseRegistrationTextBox__uget_SUBMIT_COMMAND this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseRegistrationTextBox__m_open_0 i64 -> i64
fn LicenseRegistrationTextBox__m_open_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_virtualKeyboardEventHandler : i64 = (VirtualKeyboardEventHandler__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hU (deref l_virtualKeyboardEventHandler) (jgetf_SHOW_EVENT (deref l_virtualKeyboardEventHandler)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LicenseRegistrationTextBox__uget_logUtil this) (jgetf_EXCEPTION (LicenseRegistrationTextBox__uget_commonStrings this)) this (jr_str "open") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox__m_open_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseRegistrationTextBox__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseRegistrationTextBox__m_close_0 i64 -> i64
fn LicenseRegistrationTextBox__m_close_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_virtualKeyboardEventHandler : i64 = (VirtualKeyboardEventHandler__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hU (deref l_virtualKeyboardEventHandler) (jgetf_HIDE_EVENT (deref l_virtualKeyboardEventHandler)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LicenseRegistrationTextBox__uget_logUtil this) (jgetf_EXCEPTION (LicenseRegistrationTextBox__uget_commonStrings this)) this (jr_str "open") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseRegistrationTextBox__uset_paintable this (LicenseRegistrationTextBox__uget_pleaseWaitPaintable this))
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomTextBox__m_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseRegistrationTextBox__m_paint_1__pO__xGraphics i64 i64 -> i64
fn LicenseRegistrationTextBox__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (CustomTextBox__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (LicenseRegistrationTextBox__uget_paintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseRegistrationTextBox__m_submit_0 i64 -> i64
fn LicenseRegistrationTextBox__m_submit_0 (this)
    returning i64
    let this = (jI this)
    local l_commandListener : i64 = (jm_getCustomCommandListener_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_commandAction_2__hOO (deref l_commandListener) (LicenseRegistrationTextBox__uget_SUBMIT_COMMAND this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

