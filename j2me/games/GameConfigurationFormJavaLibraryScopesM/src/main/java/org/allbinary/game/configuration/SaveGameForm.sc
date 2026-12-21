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
# jpackage org.allbinary.game.configuration
# jclass SaveGameForm extends CommandForm
# jfield SaveGameForm meUtil
global SaveGameForm__sinit = 0:i64
global SaveGameForm__sv_FORM = 0:i64
# jsig SaveGameForm__sget_FORM -> i64
fn SaveGameForm__sget_FORM ()
    returning i64
    (SaveGameForm__clinit)
    return (deref SaveGameForm__sv_FORM)
# jsig SaveGameForm__sset_FORM i64 -> i64
fn SaveGameForm__sset_FORM (v)
    returning i64
    let v = (jI v)
    (SaveGameForm__clinit)
    SaveGameForm__sv_FORM = v
    return v
# jsig SaveGameForm__clinit -> i64
fn SaveGameForm__clinit ()
    returning i64
    if ((deref SaveGameForm__sinit) != 0:i64)
        return 0:i64
    SaveGameForm__sinit = 1:i64
    (CommandForm__clinit)
    SaveGameForm__sv_FORM = (CommandForm__s_getNullCommandForm_0)
    return 0:i64
# jsig SaveGameForm__initFields i64 -> i64
fn SaveGameForm__initFields (this)
    returning i64
    let this = (jI this)
    (SaveGameForm__uset_meUtil this (MIDPUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveGameForm__s_createForm_4__pOSOO i64 i64 i64 i64 -> i64
fn SaveGameForm__s_createForm_4__pOSOO (p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (SaveGameForm__clinit)
    local l_commandListener : i64 = p_commandListener
    local l_title : i64 = p_title
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (SaveGameForm__sset_FORM (SaveGameForm__new_4 (deref l_commandListener) (deref l_title) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SaveGameForm__sget_FORM)
# jsig SaveGameForm__s_getInstance_0 -> i64
fn SaveGameForm__s_getInstance_0 ()
    returning i64
    (SaveGameForm__clinit)
    return (SaveGameForm__sget_FORM)
# jsig SaveGameForm__init_4 i64 i64 i64 i64 i64 -> i64
fn SaveGameForm__init_4 (this p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_commandListener : i64 = p_commandListener
    local l_title : i64 = p_title
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CommandForm__init_4 this (deref l_commandListener) (deref l_title) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SaveGameForm__initFields this)
    (jm_putF_3__hSOS (SaveGameForm__uget_logUtil this) (jgetf_START (SaveGameForm__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (SaveGameForm__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeString : i64 = (jr_strOfLong (jm_currentTimeMillis_0 (ABSystemWrapper__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendItem_2__hOO (SaveGameForm__uget_meUtil this) this (TextField__new_4 (jr_str "Name: ") (deref l_timeString) 30:i64 (TextField__sget_ANY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initCommands_1__hO__xCommandListener this (deref l_commandListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveGameForm__new_4 i64 i64 i64 i64 -> i64
fn SaveGameForm__new_4 (p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (SaveGameForm__clinit)
    local this : i64 = (jnew (deref jcid_SaveGameForm) (deref jsize_SaveGameForm))
    (SaveGameForm__init_4 (deref this) p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SaveGameForm__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn SaveGameForm__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_SAVE (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

