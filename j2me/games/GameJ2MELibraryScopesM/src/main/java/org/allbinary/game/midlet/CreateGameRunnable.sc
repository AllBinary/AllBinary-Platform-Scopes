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
# jpackage org.allbinary.game.midlet
# jclass CreateGameRunnable extends Object implements Runnable
# jfield CreateGameRunnable logUtil commonStrings demoGameMidlet hashtable startGameMidletEvent
global CreateGameRunnable__sinit = 0:i64
# jsig CreateGameRunnable__clinit -> i64
fn CreateGameRunnable__clinit ()
    returning i64
    if ((deref CreateGameRunnable__sinit) != 0:i64)
        return 0:i64
    CreateGameRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CreateGameRunnable__initFields i64 -> i64
fn CreateGameRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (CreateGameRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateGameRunnable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CreateGameRunnable__init_2 i64 i64 i64 -> i64
fn CreateGameRunnable__init_2 (this p_demoGameMidlet p_hashtable)
    returning i64
    let this = (jI this)
    let p_demoGameMidlet = (jI p_demoGameMidlet)
    let p_hashtable = (jI p_hashtable)
    local l_demoGameMidlet : i64 = p_demoGameMidlet
    local l_hashtable : i64 = p_hashtable
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CreateGameRunnable__initFields this)
    (CreateGameRunnable__uset_demoGameMidlet this (deref l_demoGameMidlet))
    (CreateGameRunnable__uset_hashtable this (deref l_hashtable))
    (CreateGameRunnable__uset_startGameMidletEvent this (DemoGameMidletEvent__new_2 this (jgetf_START_GAME (DemoGameMidletStateFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CreateGameRunnable__new_2 i64 i64 -> i64
fn CreateGameRunnable__new_2 (p_demoGameMidlet p_hashtable)
    returning i64
    let p_demoGameMidlet = (jI p_demoGameMidlet)
    let p_hashtable = (jI p_hashtable)
    (CreateGameRunnable__clinit)
    local this : i64 = (jnew (deref jcid_CreateGameRunnable) (deref jsize_CreateGameRunnable))
    (CreateGameRunnable__init_2 (deref this) p_demoGameMidlet p_hashtable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CreateGameRunnable__m_run_0 i64 -> i64
fn CreateGameRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (CreateGameRunnable__uget_logUtil this) (jgetf_START_RUNNABLE (CreateGameRunnable__uget_commonStrings this)) this (jgetf_RUN (CreateGameRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_commandAction_2__hUO (CreateGameRunnable__uget_demoGameMidlet this) (jgetf_SET_DISPLAYABLE (MyCommandsFactory__s_getInstance_0)) (deref l_progressCanvas))
        if ((deref jexc) != 0:i64)
            break;
        (jm_stopGameCanvasRunnableInterface_0 (CreateGameRunnable__uget_demoGameMidlet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setGameCanvasRunnableInterface_1__hU (CreateGameRunnable__uget_demoGameMidlet this) (jm_createGameCanvasRunnableInterface_0 (CreateGameRunnable__uget_demoGameMidlet this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setLoadStateHashtable_1__hO (jm_getGameCanvasRunnableInterface_0 (CreateGameRunnable__uget_demoGameMidlet this)) (CreateGameRunnable__uget_hashtable this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_startGameCanvasRunnableInterface_0 (CreateGameRunnable__uget_demoGameMidlet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO (DemoGameMidletEventHandler__s_getInstance_0) (CreateGameRunnable__uget_startGameMidletEvent this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (CreateGameRunnable__uget_logUtil this) (jgetf_END_RUNNABLE (CreateGameRunnable__uget_commonStrings this)) this (jgetf_RUN (CreateGameRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (CreateGameRunnable__uget_logUtil this) (jgetf_EXCEPTION (CreateGameRunnable__uget_commonStrings this)) this (jgetf_RUN (CreateGameRunnable__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

