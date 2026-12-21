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
# jclass InGameOptionsForm extends CommandForm
global InGameOptionsForm__sinit = 0:i64
global InGameOptionsForm__sv_DISPLAY = 0:i64
# jsig InGameOptionsForm__sget_DISPLAY -> i64
fn InGameOptionsForm__sget_DISPLAY ()
    returning i64
    (InGameOptionsForm__clinit)
    return (deref InGameOptionsForm__sv_DISPLAY)
# jsig InGameOptionsForm__sset_DISPLAY i64 -> i64
fn InGameOptionsForm__sset_DISPLAY (v)
    returning i64
    let v = (jI v)
    (InGameOptionsForm__clinit)
    InGameOptionsForm__sv_DISPLAY = v
    return v
global InGameOptionsForm__sv_SAVE = 0:i64
# jsig InGameOptionsForm__sget_SAVE -> i64
fn InGameOptionsForm__sget_SAVE ()
    returning i64
    (InGameOptionsForm__clinit)
    return (deref InGameOptionsForm__sv_SAVE)
# jsig InGameOptionsForm__sset_SAVE i64 -> i64
fn InGameOptionsForm__sset_SAVE (v)
    returning i64
    let v = (jI v)
    (InGameOptionsForm__clinit)
    InGameOptionsForm__sv_SAVE = v
    return v
global InGameOptionsForm__sv_DEFAULT = 0:i64
# jsig InGameOptionsForm__sget_DEFAULT -> i64
fn InGameOptionsForm__sget_DEFAULT ()
    returning i64
    (InGameOptionsForm__clinit)
    return (deref InGameOptionsForm__sv_DEFAULT)
# jsig InGameOptionsForm__sset_DEFAULT i64 -> i64
fn InGameOptionsForm__sset_DEFAULT (v)
    returning i64
    let v = (jI v)
    (InGameOptionsForm__clinit)
    InGameOptionsForm__sv_DEFAULT = v
    return v
# jsig InGameOptionsForm__clinit -> i64
fn InGameOptionsForm__clinit ()
    returning i64
    if ((deref InGameOptionsForm__sinit) != 0:i64)
        return 0:i64
    InGameOptionsForm__sinit = 1:i64
    (CommandForm__clinit)
    InGameOptionsForm__sv_DISPLAY = (Command__new_4 (jr_str "Options In Game") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64)
    InGameOptionsForm__sv_SAVE = (Command__new_4 (jr_str "Save") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64)
    InGameOptionsForm__sv_DEFAULT = (Command__new_4 (jr_str "Default") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64)
    return 0:i64
# jsig InGameOptionsForm__initFields i64 -> i64
fn InGameOptionsForm__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InGameOptionsForm__init_4 i64 i64 i64 i64 i64 -> i64
fn InGameOptionsForm__init_4 (this p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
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
    (InGameOptionsForm__initFields this)
    (jm_putF_3__hSOS (InGameOptionsForm__uget_logUtil this) (jgetf_START (InGameOptionsForm__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (InGameOptionsForm__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameFeatureFormUtil : i64 = (GameFeatureFormUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addChoiceGroup_3__hOUI (deref l_gameFeatureFormUtil) this (jm_get_0 (InGameFeatureChoiceGroups__s_getExclusiveInstance_0)) (Choice__sget_EXCLUSIVE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addChoiceGroup_3__hOUI (deref l_gameFeatureFormUtil) this (jm_get_0 (InGameFeatureChoiceGroups__s_getMultipleInstance_0)) (Choice__sget_MULTIPLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initCommands_1__hO__xCommandListener this (deref l_commandListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameOptionsForm__new_4 i64 i64 i64 i64 -> i64
fn InGameOptionsForm__new_4 (p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (InGameOptionsForm__clinit)
    local this : i64 = (jnew (deref jcid_InGameOptionsForm) (deref jsize_InGameOptionsForm))
    (InGameOptionsForm__init_4 (deref this) p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InGameOptionsForm__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn InGameOptionsForm__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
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
    (jm_addCommand_1__hO this (InGameOptionsForm__sget_DEFAULT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

