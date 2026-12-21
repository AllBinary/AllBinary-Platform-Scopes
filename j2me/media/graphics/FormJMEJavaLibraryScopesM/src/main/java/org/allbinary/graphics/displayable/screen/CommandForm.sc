#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.graphics.displayable.screen
# jclass CommandForm extends Form implements MyCommandInterface MenuListener
# jfield CommandForm logUtil commonStrings repaintProcessor commandStack
global CommandForm__sinit = 0:i64
global CommandForm__sv_NULL_COMMAND_FORM = 0:i64
# jsig CommandForm__sget_NULL_COMMAND_FORM -> i64
fn CommandForm__sget_NULL_COMMAND_FORM ()
    returning i64
    (CommandForm__clinit)
    return (deref CommandForm__sv_NULL_COMMAND_FORM)
# jsig CommandForm__sset_NULL_COMMAND_FORM i64 -> i64
fn CommandForm__sset_NULL_COMMAND_FORM (v)
    returning i64
    let v = (jI v)
    (CommandForm__clinit)
    CommandForm__sv_NULL_COMMAND_FORM = v
    return v
# jsig CommandForm__clinit -> i64
fn CommandForm__clinit ()
    returning i64
    if ((deref CommandForm__sinit) != 0:i64)
        return 0:i64
    CommandForm__sinit = 1:i64
    (Form__clinit)
    CommandForm__sv_NULL_COMMAND_FORM = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig CommandForm__initFields i64 -> i64
fn CommandForm__initFields (this)
    returning i64
    let this = (jI this)
    (CommandForm__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandForm__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandForm__uset_repaintProcessor this (jm_create_1__hO (ScreenRepaintProcessorFactory__s_getInstance_0) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandForm__s_getNullCommandForm_0 -> i64
fn CommandForm__s_getNullCommandForm_0 ()
    returning i64
    (CommandForm__clinit)
    if (jt (jb ((CommandForm__sget_NULL_COMMAND_FORM) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (CommandForm__sset_NULL_COMMAND_FORM (CommandForm__new_4 (NullCommandListener__sget_NULL_COMMAND_LISTENER) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (CommandForm__sget_NULL_COMMAND_FORM)
# jsig CommandForm__init_4 i64 i64 i64 i64 i64 -> i64
fn CommandForm__init_4 (this p_commandListener p_formTitle p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_formTitle = (jI p_formTitle)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_commandListener : i64 = p_commandListener
    local l_formTitle : i64 = p_formTitle
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (Form__init_1 this (deref l_formTitle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandForm__initFields this)
    (CommandForm__uset_commandStack this (jm_createStack_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_process_0 (CommandForm__uget_repaintProcessor this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (CommandForm__uget_logUtil this) (jgetf_EXCEPTION (CommandForm__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (CommandForm__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandForm__new_4 i64 i64 i64 i64 -> i64
fn CommandForm__new_4 (p_commandListener p_formTitle p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_formTitle = (jI p_formTitle)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (CommandForm__clinit)
    local this : i64 = (jnew (deref jcid_CommandForm) (deref jsize_CommandForm))
    (CommandForm__init_4 (deref this) p_commandListener p_formTitle p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandForm__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn CommandForm__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    return 0:i64
# jsig CommandForm__m_open_0 i64 -> i64
fn CommandForm__m_open_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (CommandForm__uget_logUtil this) (jgetf_START (CommandForm__uget_commonStrings this)) this (jr_str "open"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandForm__m_close_0 i64 -> i64
fn CommandForm__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (CommandForm__uget_logUtil this) (jgetf_START (CommandForm__uget_commonStrings this)) this (jgetf_CLOSE (CommandForm__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandForm__m_update_0 i64 -> i64
fn CommandForm__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_process_0 (CommandForm__uget_repaintProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandForm__m_getSourceId_0 i64 -> i64
fn CommandForm__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CommandForm__m_addCommand_1__pO__xCommand i64 i64 -> i64
fn CommandForm__m_addCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (jm_push_1__hO__xCommand (CommandForm__uget_commandStack this) (deref l_command))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Form__m_addCommand_1__hO__xCommand this (deref l_command))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandForm__m_removeAllCommands_0 i64 -> i64
fn CommandForm__m_removeAllCommands_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 (CommandForm__uget_commandStack this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78666 : bool = true
    loop ()
        if (not (deref jfirst_N78666))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78666 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (Form__m_removeCommand_1__hO__xCommand this (jm_pop_0 (CommandForm__uget_commandStack this)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

