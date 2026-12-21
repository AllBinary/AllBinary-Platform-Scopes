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
# jpackage org.allbinary.game.input
# jclass PreGameSelectionGameInputProcessor extends Processor implements GameInputProcessorInterface PlayerGameInputCompositeInterface
# jfield PreGameSelectionGameInputProcessor logUtil gameCanvas preGameSelectorPaintable inputTimeHelper nextGameState playerGameInput lockedIndex abRunnable
global PreGameSelectionGameInputProcessor__sinit = 0:i64
# jsig PreGameSelectionGameInputProcessor__clinit -> i64
fn PreGameSelectionGameInputProcessor__clinit ()
    returning i64
    if ((deref PreGameSelectionGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    PreGameSelectionGameInputProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig PreGameSelectionGameInputProcessor__initFields i64 -> i64
fn PreGameSelectionGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (PreGameSelectionGameInputProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectionGameInputProcessor__uset_inputTimeHelper this (TimeDelayHelper__new_1 650:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectionGameInputProcessor__uset_abRunnable this (PreGameSelectionRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreGameSelectionGameInputProcessor__init_4 i64 i64 i64 i64 i64 -> i64
fn PreGameSelectionGameInputProcessor__init_4 (this p_gameCanvas p_preGameSelectorPaintable p_nextGameState p_lockedIndex)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_preGameSelectorPaintable = (jI p_preGameSelectorPaintable)
    let p_nextGameState = (jI p_nextGameState)
    let p_lockedIndex = (jI p_lockedIndex)
    local l_gameCanvas : i64 = p_gameCanvas
    local l_preGameSelectorPaintable : i64 = p_preGameSelectorPaintable
    local l_nextGameState : i64 = p_nextGameState
    local l_lockedIndex : i64 = p_lockedIndex
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectionGameInputProcessor__initFields this)
    (PreGameSelectionGameInputProcessor__uset_gameCanvas this (deref l_gameCanvas))
    (PreGameSelectionGameInputProcessor__uset_preGameSelectorPaintable this (deref l_preGameSelectorPaintable))
    (PreGameSelectionGameInputProcessor__uset_nextGameState this (deref l_nextGameState))
    (PreGameSelectionGameInputProcessor__uset_playerGameInput this (GameInputProcessorComposite__new_2 (jr_str "Pre Game Selection") this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectionGameInputProcessor__uset_lockedIndex this (deref l_lockedIndex))
    return 0:i64
# jsig PreGameSelectionGameInputProcessor__new_4 i64 i64 i64 i64 -> i64
fn PreGameSelectionGameInputProcessor__new_4 (p_gameCanvas p_preGameSelectorPaintable p_nextGameState p_lockedIndex)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    let p_preGameSelectorPaintable = (jI p_preGameSelectorPaintable)
    let p_nextGameState = (jI p_nextGameState)
    let p_lockedIndex = (jI p_lockedIndex)
    (PreGameSelectionGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_PreGameSelectionGameInputProcessor) (deref jsize_PreGameSelectionGameInputProcessor))
    (PreGameSelectionGameInputProcessor__init_4 (deref this) p_gameCanvas p_preGameSelectorPaintable p_nextGameState p_lockedIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreGameSelectionGameInputProcessor__m_process_0 i64 -> i64
fn PreGameSelectionGameInputProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_update_0 (jm_getPlayerGameInput_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreGameSelectionGameInputProcessor__m_onInput_1__pO__xBasicArrayList i64 i64 -> i64
fn PreGameSelectionGameInputProcessor__m_onInput_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N85179 : bool = true
    loop ()
        if (not (deref jfirst_N85179))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N85179 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = (GameKeyEventUtil__s_getKey_1__hO__xAny (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_key) == (Canvas__sget_LEFT)))) or (jt (jb ((deref l_key) == (Canvas__sget_RIGHT))))))) or (jt (jb ((deref l_key) == (Canvas__sget_UP))))))) or (jt (jb ((deref l_key) == (Canvas__sget_DOWN)))))))
            if (jt (jm_isTimeTNT_0 (PreGameSelectionGameInputProcessor__uget_inputTimeHelper this)))
                (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_processInputKey_1__hI (jm_getPreGameSelectionForm_0 (jm_getPreGameSelectorPaintable_0 this)) (deref l_key))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            _;
        else
            if (jt (jb ((deref l_key) == (Canvas__sget_KEY_NUM0))))
                local l_selectedIndex : i64 = (jm_getSelectedIndex_0 (jm_getPreGameSelectionForm_0 (PreGameSelectionGameInputProcessor__uget_preGameSelectorPaintable this)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((deref l_selectedIndex) < (PreGameSelectionGameInputProcessor__uget_lockedIndex this)))) or (jt (jnot (jm_isLocked_0 (LockedUtil__s_getInstance_0)))))))
                    if (jt (jnot (jm_isRunning_0 (PreGameSelectionGameInputProcessor__uget_abRunnable this))))
                        (jm_setRunning_1__hZ (PreGameSelectionGameInputProcessor__uget_abRunnable this) 1:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_processThread_1__hO__xABRunnable (ThreadObjectUtil__s_getInstance_0) (PreGameSelectionGameInputProcessor__uget_abRunnable this))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    break;
                else
                    (jm_fire_0 (LockedFeatureNotificationUtil__s_getInstance_0))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreGameSelectionGameInputProcessor__m_getPreGameSelectorPaintable_0 i64 -> i64
fn PreGameSelectionGameInputProcessor__m_getPreGameSelectorPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (PreGameSelectionGameInputProcessor__uget_preGameSelectorPaintable this)
# jsig PreGameSelectionGameInputProcessor__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn PreGameSelectionGameInputProcessor__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    return 0:i64
# jsig PreGameSelectionGameInputProcessor__m_initInputProcessors_0 i64 -> i64
fn PreGameSelectionGameInputProcessor__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreGameSelectionGameInputProcessor__m_getName_0 i64 -> i64
fn PreGameSelectionGameInputProcessor__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 this)
# jsig PreGameSelectionGameInputProcessor__m_getPlayerGameInput_0 i64 -> i64
fn PreGameSelectionGameInputProcessor__m_getPlayerGameInput_0 (this)
    returning i64
    let this = (jI this)
    return (PreGameSelectionGameInputProcessor__uget_playerGameInput this)
# jclass PreGameSelectionRunnable extends ABRunnable
# jfield PreGameSelectionRunnable jouter inputProcessor
# jouter PreGameSelectionRunnable PreGameSelectionGameInputProcessor
global PreGameSelectionRunnable__sinit = 0:i64
# jsig PreGameSelectionRunnable__clinit -> i64
fn PreGameSelectionRunnable__clinit ()
    returning i64
    if ((deref PreGameSelectionRunnable__sinit) != 0:i64)
        return 0:i64
    PreGameSelectionRunnable__sinit = 1:i64
    (ABRunnable__clinit)
    return 0:i64
# jsig PreGameSelectionRunnable__initFields i64 -> i64
fn PreGameSelectionRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreGameSelectionRunnable__init_2 i64 i64 i64 -> i64
fn PreGameSelectionRunnable__init_2 (this p_jouter p_inputProcessor)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_inputProcessor = (jI p_inputProcessor)
    (PreGameSelectionRunnable__uset_jouter this p_jouter)
    local l_inputProcessor : i64 = p_inputProcessor
    (ABRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectionRunnable__initFields this)
    (PreGameSelectionRunnable__uset_inputProcessor this (deref l_inputProcessor))
    return 0:i64
# jsig PreGameSelectionRunnable__new_2 i64 i64 -> i64
fn PreGameSelectionRunnable__new_2 (p_jouter p_inputProcessor)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_inputProcessor = (jI p_inputProcessor)
    (PreGameSelectionRunnable__clinit)
    local this : i64 = (jnew (deref jcid_PreGameSelectionRunnable) (deref jsize_PreGameSelectionRunnable))
    (PreGameSelectionRunnable__init_2 (deref this) p_jouter p_inputProcessor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreGameSelectionRunnable__m_run_0 i64 -> i64
fn PreGameSelectionRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setGameState_1__hU (jgetf_gameCanvas (PreGameSelectionRunnable__uget_inputProcessor this)) (jgetf_nextGameState (PreGameSelectionRunnable__uget_inputProcessor this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeListener_1__hU (GameKeyEventHandler__s_getInstance_0) (jm_getPlayerGameInput_0 (PreGameSelectionRunnable__uget_inputProcessor this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

