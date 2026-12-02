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
# jclass CommandRunnable extends Object implements Runnable
# jfield CommandRunnable logUtil commonStrings commandFormInputProcessor command
global CommandRunnable__sinit = 0:i64
# jsig CommandRunnable__clinit -> i64
fn CommandRunnable__clinit ()
    returning i64
    if ((deref CommandRunnable__sinit) != 0:i64)
        return 0:i64
    CommandRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CommandRunnable__initFields i64 -> i64
fn CommandRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (CommandRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandRunnable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandRunnable__init_2 i64 i64 i64 -> i64
fn CommandRunnable__init_2 (this p_commandFormInputProcessor p_command)
    returning i64
    let this = (jI this)
    let p_commandFormInputProcessor = (jI p_commandFormInputProcessor)
    let p_command = (jI p_command)
    local l_commandFormInputProcessor : i64 = p_commandFormInputProcessor
    local l_command : i64 = p_command
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandRunnable__initFields this)
    (CommandRunnable__uset_commandFormInputProcessor this (deref l_commandFormInputProcessor))
    (CommandRunnable__uset_command this (deref l_command))
    return 0:i64
# jsig CommandRunnable__new_2 i64 i64 -> i64
fn CommandRunnable__new_2 (p_commandFormInputProcessor p_command)
    returning i64
    let p_commandFormInputProcessor = (jI p_commandFormInputProcessor)
    let p_command = (jI p_command)
    (CommandRunnable__clinit)
    local this : i64 = (jnew (deref jcid_CommandRunnable) (deref jsize_CommandRunnable))
    (CommandRunnable__init_2 (deref this) p_commandFormInputProcessor p_command)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandRunnable__m_run_0 i64 -> i64
fn CommandRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (CommandRunnable__uget_logUtil this) (jgetf_START_RUNNABLE (CommandRunnable__uget_commonStrings this)) this (jgetf_RUN (CommandRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_canvas : i64 = (jm_getCanvas_0 (CommandRunnable__uget_commandFormInputProcessor this))
        if ((deref jexc) != 0:i64)
            break;
        local l_commandListener : i64 = (jm_getCustomCommandListener_0 (deref l_canvas))
        if ((deref jexc) != 0:i64)
            break;
        (jm_commandAction_2__hOO (deref l_commandListener) (CommandRunnable__uget_command this) (deref l_canvas))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (CommandRunnable__uget_logUtil this) (jgetf_END_RUNNABLE (CommandRunnable__uget_commonStrings this)) this (jgetf_RUN (CommandRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (CommandRunnable__uget_logUtil this) (jgetf_EXCEPTION (CommandRunnable__uget_commonStrings this)) this (jgetf_RUN (CommandRunnable__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

