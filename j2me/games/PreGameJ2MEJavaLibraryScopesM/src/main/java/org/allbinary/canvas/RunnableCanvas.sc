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
# jpackage org.allbinary.canvas
# jclass RunnableCanvas extends MyCanvas implements RunnableInterface
# jfield RunnableCanvas nullUtil stdUtil systemWrapper tsUtil thread currentThread running loopTimeHelper runnableCanvasRefreshHelper commonLabels threadObjectUtil SET_RUNNING IS_RUNNING THREAD NOT_EQUAL PAUSE_SLEEP START_PAUSE END_PAUSE PROCESS_LOOP_SLEEP pauseWait notified
global RunnableCanvas__sinit = 0:i64
# jsig RunnableCanvas__clinit -> i64
fn RunnableCanvas__clinit ()
    returning i64
    if ((deref RunnableCanvas__sinit) != 0:i64)
        return 0:i64
    RunnableCanvas__sinit = 1:i64
    (MyCanvas__clinit)
    return 0:i64
# jsig RunnableCanvas__initFields i64 -> i64
fn RunnableCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (RunnableCanvas__uset_nullUtil this (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_stdUtil this (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_systemWrapper this (ABSystemWrapper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_thread this (NullThread__sget_NULL_THREAD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_currentThread this (NullThread__sget_NULL_THREAD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_loopTimeHelper this (TimeDelayHelper__new_1 (jgetf_WAIT (NullWaitGameRunnable__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_runnableCanvasRefreshHelper this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_commonLabels this (CommonLabels__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_threadObjectUtil this (ThreadObjectUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_SET_RUNNING this (jr_str "setRunning"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_IS_RUNNING this (jr_str "isRunning"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_THREAD this (jr_str "Thread: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_NOT_EQUAL this (jr_str " != "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_PAUSE_SLEEP this (jr_str "pause sleep"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_START_PAUSE this (jr_str "start pause - game thread sleep at: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_END_PAUSE this (jr_str "end pause - game thread sleep at: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_PROCESS_LOOP_SLEEP this (jr_str "processLoopSleep"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_pauseWait this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_notified this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__init_3 i64 i64 i64 i64 -> i64
fn RunnableCanvas__init_3 (this p_commandListener p_childNameList p_hasParam)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_childNameList = (jI p_childNameList)
    let p_hasParam = (jI p_hasParam)
    local l_commandListener : i64 = p_commandListener
    local l_childNameList : i64 = p_childNameList
    local l_hasParam : i64 = p_hasParam
    (MyCanvas__init_2 this (jgetf_UNKNOWN (CommonStrings__s_getInstance_0)) (deref l_childNameList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__initFields this)
    (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "RunnableCanvas delay: ")) (jgetf_delay (RunnableCanvas__uget_loopTimeHelper this)))) this (jgetf_CONSTRUCTOR (RunnableCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvas__uset_runnableCanvasRefreshHelper this (RunnableCanvasRefreshHelper__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_commandListener) != 0:i64)))
        (jm_initCommands_1__hO__xCommandListener this (deref l_commandListener))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (deref l_hasParam))
            (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jr_str "commandListener was null") this (jr_str "initCommands"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig RunnableCanvas__new_3 i64 i64 i64 -> i64
fn RunnableCanvas__new_3 (p_commandListener p_childNameList p_hasParam)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_childNameList = (jI p_childNameList)
    let p_hasParam = (jI p_hasParam)
    (RunnableCanvas__clinit)
    local this : i64 = (jnew (deref jcid_RunnableCanvas) (deref jsize_RunnableCanvas))
    (RunnableCanvas__init_3 (deref this) p_commandListener p_childNameList p_hasParam)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RunnableCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn RunnableCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jgetf_NOT_IMPLEMENTED (RunnableCanvas__uget_commonStrings this)) this (jr_str "initCommands"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_isMainCanvas_0 i64 -> i64
fn RunnableCanvas__m_isMainCanvas_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getCustomCommandListener_0 this) != 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig RunnableCanvas__m_setThread_1__pO__xThread i64 i64 -> i64
fn RunnableCanvas__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    (RunnableCanvas__uset_thread this (deref l_thread))
    return 0:i64
# jsig RunnableCanvas__m_setRunning_1__pZ i64 i64 -> i64
fn RunnableCanvas__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (RunnableCanvas__uset_running this (deref l_running))
    if (jt (jnot (RunnableCanvas__uget_running this)))
        (RunnableCanvas__uset_thread this (NullThread__sget_NULL_THREAD))
        (jm_notifyObject_1__hU (RunnableCanvas__uget_threadObjectUtil this) (RunnableCanvas__uget_lockObject this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (StringMaker__new_0) (RunnableCanvas__uget_IS_RUNNING this)) (RunnableCanvas__uget_running this))) this (RunnableCanvas__uget_SET_RUNNING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_isRunning_0 i64 -> i64
fn RunnableCanvas__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((RunnableCanvas__uget_thread this) == (RunnableCanvas__uget_currentThread this))))
        return (RunnableCanvas__uget_running this)
    else
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (RunnableCanvas__uget_THREAD this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((RunnableCanvas__uget_thread this) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (RunnableCanvas__uget_thread this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_append_1__hS (deref l_stringBuffer) (RunnableCanvas__uget_NOT_EQUAL this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((RunnableCanvas__uget_currentThread this) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (RunnableCanvas__uget_currentThread this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (RunnableCanvas__uget_IS_RUNNING this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
# jsig RunnableCanvas__m_getLoopTimeHelperP_0 i64 -> i64
fn RunnableCanvas__m_getLoopTimeHelperP_0 (this)
    returning i64
    let this = (jI this)
    return (RunnableCanvas__uget_loopTimeHelper this)
# jsig RunnableCanvas__m_setWait_1__pI i64 i64 -> i64
fn RunnableCanvas__m_setWait_1__pI (this p_wait)
    returning i64
    let this = (jI this)
    let p_wait = (jI p_wait)
    local l_wait : i64 = p_wait
    (jsetf_delay (RunnableCanvas__uget_loopTimeHelper this) (deref l_wait))
    (RunnableCanvas__uset_pauseWait this (jlmul (deref l_wait) 3:i64))
    (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "setWait - delay: ")) (jgetf_delay (RunnableCanvas__uget_loopTimeHelper this)))) this (jgetf_CONSTRUCTOR (RunnableCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_getWait_0 i64 -> i64
fn RunnableCanvas__m_getWait_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_delay (RunnableCanvas__uget_loopTimeHelper this))
# jsig RunnableCanvas__m_setCurrentThread_0 i64 -> i64
fn RunnableCanvas__m_setCurrentThread_0 (this)
    returning i64
    let this = (jI this)
    (RunnableCanvas__uset_currentThread this (Thread__s_currentThread_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_setCurrentThreadFake_0 i64 -> i64
fn RunnableCanvas__m_setCurrentThreadFake_0 (this)
    returning i64
    let this = (jI this)
    (RunnableCanvas__uset_currentThread this (RunnableCanvas__uget_thread this))
    return 0:i64
# jsig RunnableCanvas__m_showNotify_0 i64 -> i64
fn RunnableCanvas__m_showNotify_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_stopWaiting_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RunnableCanvas__uget_logUtil this) (jgetf_EXCEPTION (RunnableCanvas__uget_commonStrings this)) this (jr_str "showNotify") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_stopWaiting_0 i64 -> i64
fn RunnableCanvas__m_stopWaiting_0 (this)
    returning i64
    let this = (jI this)
    (RunnableCanvas__uset_notified this 1:i64)
    (jm_notifyObject_1__hU (RunnableCanvas__uget_threadObjectUtil this) (RunnableCanvas__uget_lockObject this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_repaint_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_waitOnNotify_1__pL i64 i64 -> i64
fn RunnableCanvas__m_waitOnNotify_1__pL (this p_wait)
    returning i64
    let this = (jI this)
    let p_wait = (jI p_wait)
    local l_wait : i64 = p_wait
    if (jt (jnot (RunnableCanvas__uget_notified this)))
        if (jt (jb ((deref l_wait) > 0:i64)))
            (jm_waitObjectFor_2__hUL (RunnableCanvas__uget_threadObjectUtil this) (RunnableCanvas__uget_lockObject this) (deref l_wait))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_waitObject_1__hU (RunnableCanvas__uget_threadObjectUtil this) (RunnableCanvas__uget_lockObject this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig RunnableCanvas__m_processSleep_0 i64 -> i64
fn RunnableCanvas__m_processSleep_0 (this)
    returning i64
    let this = (jI this)
    (Thread__s_sleep_1__hL (RunnableCanvas__uget_pauseWait this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_isPausable_0 i64 -> i64
fn RunnableCanvas__m_isPausable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RunnableCanvas__m_processGameSleep_1__pL i64 i64 -> i64
fn RunnableCanvas__m_processGameSleep_1__pL (this p_sleep)
    returning i64
    let this = (jI this)
    let p_sleep = (jI p_sleep)
    local l_sleep : i64 = p_sleep
    (Thread__s_sleep_1__hL (deref l_sleep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_processLoopSleep_0 i64 -> i64
fn RunnableCanvas__m_processLoopSleep_0 (this)
    returning i64
    let this = (jI this)
    (jm_process_0 (RunnableCanvas__uget_runnableCanvasRefreshHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isPaused_0 this))
        local l_stringMaker : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jm_isRunning_0 this)) and (jt (jnot (jm_isSingleThread_0 this))))))
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_currentTimeMillis : i64 = (jm_currentTimeMillis_0 (RunnableCanvas__uget_systemWrapper this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_appendlong_1__hL (jm_append_1__hS (deref l_stringMaker) (RunnableCanvas__uget_START_PAUSE this)) (deref l_currentTimeMillis)) (RunnableCanvas__uget_PAUSE_SLEEP this)) (RunnableCanvas__uget_pauseWait this))) this (RunnableCanvas__uget_PROCESS_LOOP_SLEEP this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            loop ()
                if (jt (jb ((jt (jb ((jt (jm_isPaused_0 this)) and (jt (jm_isRunning_0 this))))) and (jt (jnot (jm_isSingleThread_0 this))))))
                    (jm_processSleep_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jnot (jm_isPausable_0 this)))
                        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_putF_3__hSOS (RunnableCanvas__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (deref l_stringMaker) (RunnableCanvas__uget_END_PAUSE this)) (deref l_currentTimeMillis))) this (RunnableCanvas__uget_PROCESS_LOOP_SLEEP this))
                        if ((deref jexc) != 0:i64)
                            break;
                        return 0:i64
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_elapsedTime : i64 = (jm_getElapsedTNT_0 (RunnableCanvas__uget_loopTimeHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_wait : i64 = (jgetf_delay (RunnableCanvas__uget_loopTimeHelper this))
    if (jt (jb ((deref l_elapsedTime) > (deref l_wait))))
        l_elapsedTime = (deref l_wait)
        _;
    else
        (jm_processGameSleep_1__hL this (jlsub (deref l_wait) (deref l_elapsedTime)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RunnableCanvas__m_isSingleThread_0 i64 -> i64
fn RunnableCanvas__m_isSingleThread_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RunnableCanvas__m_run_0 i64 -> i64
fn RunnableCanvas__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_setCurrentThread_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvas__m_end2_0 i64 -> i64
fn RunnableCanvas__m_end2_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RunnableCanvas__m_getType_0 i64 -> i64
fn RunnableCanvas__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64

