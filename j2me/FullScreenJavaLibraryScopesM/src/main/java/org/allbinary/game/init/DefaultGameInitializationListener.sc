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
# jpackage org.allbinary.game.init
# jclass DefaultGameInitializationListener extends Object implements GameInitializedListenerInterface
# jfield DefaultGameInitializationListener logUtil swtJOGLProcessor firstTime
global DefaultGameInitializationListener__sinit = 0:i64
# jsig DefaultGameInitializationListener__clinit -> i64
fn DefaultGameInitializationListener__clinit ()
    returning i64
    if ((deref DefaultGameInitializationListener__sinit) != 0:i64)
        return 0:i64
    DefaultGameInitializationListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DefaultGameInitializationListener__initFields i64 -> i64
fn DefaultGameInitializationListener__initFields (this)
    returning i64
    let this = (jI this)
    (DefaultGameInitializationListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DefaultGameInitializationListener__uset_swtJOGLProcessor this (SWTJOGLProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DefaultGameInitializationListener__uset_firstTime this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DefaultGameInitializationListener__init_0 i64 -> i64
fn DefaultGameInitializationListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DefaultGameInitializationListener__initFields this)
    local l_gameInitializedEventHandler : i64 = (GameInitializedEventHandler__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (deref l_gameInitializedEventHandler))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO__xGameInitializedListenerInterface (deref l_gameInitializedEventHandler) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DefaultGameInitializationListener__new_0 -> i64
fn DefaultGameInitializationListener__new_0 ()
    returning i64
    (DefaultGameInitializationListener__clinit)
    local this : i64 = (jnew (deref jcid_DefaultGameInitializationListener) (deref jsize_DefaultGameInitializationListener))
    (DefaultGameInitializationListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DefaultGameInitializationListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn DefaultGameInitializationListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DefaultGameInitializationListener__m_onGameInitialized_1__pO__xGameInitializedEvent i64 i64 -> i64
fn DefaultGameInitializationListener__m_onGameInitialized_1__pO__xGameInitializedEvent (this p_gameInitializedEvent)
    returning i64
    let this = (jI this)
    let p_gameInitializedEvent = (jI p_gameInitializedEvent)
    local l_gameInitializedEvent : i64 = p_gameInitializedEvent
    local l_ON_GAME_INITIALIZED : i64 = (jr_str "onGameInitialized")
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_putF_3__hSOS (DefaultGameInitializationListener__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (deref l_ON_GAME_INITIALIZED))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jnot (jm_isHolderCreated_0 (DefaultGameInitializationListener__uget_swtJOGLProcessor this))))
                (jm_putF_3__hSOS (DefaultGameInitializationListener__uget_logUtil this) (jgetf_UPDATE (deref l_commonStrings)) this (deref l_ON_GAME_INITIALIZED))
                if ((deref jexc) != 0:i64)
                    break;
                (Thread__s_sleep_1__hI 20:i64)
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_1__hI (FeatureResourceInitializationUtil__s_getInstance_0) (jm_getLevel_0 (deref l_gameInitializedEvent)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (DefaultGameInitializationListener__uget_firstTime this))
            (DefaultGameInitializationListener__uset_firstTime this 0:i64)
            _;
        else
            (jm_onSurfaceChanged_0 (DefaultGameInitializationListener__uget_swtJOGLProcessor this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (DefaultGameInitializationListener__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (deref l_ON_GAME_INITIALIZED) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

