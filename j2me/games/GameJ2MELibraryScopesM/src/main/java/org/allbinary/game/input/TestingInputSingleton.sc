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
# jclass TestingInputSingleton extends AllBinaryGameLayer implements GameInputInterface
# jfield TestingInputSingleton lockObject inputProcessorArray testInputPaintable
global TestingInputSingleton__sinit = 0:i64
global TestingInputSingleton__sv_instance = 0:i64
# jsig TestingInputSingleton__sget_instance -> i64
fn TestingInputSingleton__sget_instance ()
    returning i64
    (TestingInputSingleton__clinit)
    return (deref TestingInputSingleton__sv_instance)
# jsig TestingInputSingleton__sset_instance i64 -> i64
fn TestingInputSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (TestingInputSingleton__clinit)
    TestingInputSingleton__sv_instance = v
    return v
# jsig TestingInputSingleton__clinit -> i64
fn TestingInputSingleton__clinit ()
    returning i64
    if ((deref TestingInputSingleton__sinit) != 0:i64)
        return 0:i64
    TestingInputSingleton__sinit = 1:i64
    (AllBinaryGameLayer__clinit)
    TestingInputSingleton__sv_instance = (TestingInputSingleton__new_0)
    return 0:i64
# jsig TestingInputSingleton__initFields i64 -> i64
fn TestingInputSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (TestingInputSingleton__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton__uset_inputProcessorArray this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton__uset_testInputPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestingInputSingleton__s_getInstance_0 -> i64
fn TestingInputSingleton__s_getInstance_0 ()
    returning i64
    (TestingInputSingleton__clinit)
    return (TestingInputSingleton__sget_instance)
# jsig TestingInputSingleton__init_0 i64 -> i64
fn TestingInputSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryGameLayer__init_3 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (RectangleFactory__sget_SINGLETON) (ViewPosition__s_getInstanceD_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton__initFields this)
    (GameInputProcessorUtil__s_init_1__hA (TestingInputSingleton__uget_inputProcessorArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestingInputSingleton__new_0 -> i64
fn TestingInputSingleton__new_0 ()
    returning i64
    (TestingInputSingleton__clinit)
    local this : i64 = (jnew (deref jcid_TestingInputSingleton) (deref jsize_TestingInputSingleton))
    (TestingInputSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestingInputSingleton__m_initInputProcessors_0 i64 -> i64
fn TestingInputSingleton__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestingInputSingleton__m_initInputProcessorsForTestInput_1__pO__xTestInputInterface i64 i64 -> i64
fn TestingInputSingleton__m_initInputProcessorsForTestInput_1__pO__xTestInputInterface (this p_aTestInputInterface)
    returning i64
    let this = (jI this)
    let p_aTestInputInterface = (jI p_aTestInputInterface)
    local l_aTestInputInterface : i64 = p_aTestInputInterface
    local l_testInputInterface : i64 = (deref l_aTestInputInterface)
    (TestingInputSingleton__uset_testInputPaintable this (deref l_testInputInterface))
    (jr_aset (TestingInputSingleton__uget_inputProcessorArray this) (Canvas__sget_UP) (TestingInputSingleton_1__new_2 this (deref l_testInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (TestingInputSingleton__uget_inputProcessorArray this) (Canvas__sget_DOWN) (TestingInputSingleton_2__new_2 this (deref l_testInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (TestingInputSingleton__uget_inputProcessorArray this) (Canvas__sget_LEFT) (TestingInputSingleton_3__new_2 this (deref l_testInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (TestingInputSingleton__uget_inputProcessorArray this) (Canvas__sget_RIGHT) (TestingInputSingleton_4__new_2 this (deref l_testInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (TestingInputSingleton__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM7) (TestingInputSingleton_5__new_2 this (deref l_testInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (TestingInputSingleton__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM9) (TestingInputSingleton_6__new_2 this (deref l_testInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputProcessorUtil__s_init_1__hA (TestingInputSingleton__uget_inputProcessorArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestingInputSingleton__m_processInputList_2__pOO__xAllBinaryLayerManager_BasicArrayList i64 i64 i64 -> i64
fn TestingInputSingleton__m_processInputList_2__pOO__xAllBinaryLayerManager_BasicArrayList (this p_allbinaryLayerManager p_list)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_list = (jI p_list)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_list : i64 = p_list
    local l_key : i64 = 0:i64
    local l_gameKeyEvent : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N85096 : bool = true
    loop ()
        if (not (deref jfirst_N85096))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N85096 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_gameKeyEvent = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_key = (jm_getKey_0 (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_processEvent_2__hOU (jr_aget (TestingInputSingleton__uget_inputProcessorArray this) (deref l_key)) (deref l_allbinaryLayerManager) (GameKeyEvent__sget_NONE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestingInputSingleton__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn TestingInputSingleton__m_processInput_1__pO__xAllBinaryLayerManager (this p_allbinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    (jm_processInputList_2__hOU this (deref l_allbinaryLayerManager) (jm_getGameKeyEventList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (jm_getGameKeyEventList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestingInputSingleton__m_paint_1__pO__xGraphics i64 i64 -> i64
fn TestingInputSingleton__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (TestingInputSingleton__uget_testInputPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestingInputSingleton__m_implmentsGameInputInterface_0 i64 -> i64
fn TestingInputSingleton__m_implmentsGameInputInterface_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jclass TestingInputSingleton_1 extends GameInputProcessor
# jfield TestingInputSingleton_1 jouter c_testInputInterface
# jouter TestingInputSingleton_1 TestingInputSingleton
# jsig TestingInputSingleton_1__clinit -> i64
fn TestingInputSingleton_1__clinit ()
    returning i64
    return 0:i64
# jsig TestingInputSingleton_1__initFields i64 -> i64
fn TestingInputSingleton_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestingInputSingleton_1__new_2 i64 i64 -> i64
fn TestingInputSingleton_1__new_2 (p_jouter p_c_testInputInterface)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_testInputInterface = (jI p_c_testInputInterface)
    local this : i64 = (jnew (deref jcid_TestingInputSingleton_1) (deref jsize_TestingInputSingleton_1))
    (TestingInputSingleton_1__uset_jouter (deref this) p_jouter)
    (TestingInputSingleton_1__uset_c_testInputInterface (deref this) p_c_testInputInterface)
    (GameInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestingInputSingleton_1__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn TestingInputSingleton_1__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_up_0 (TestingInputSingleton_1__uget_c_testInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TestingInputSingleton_2 extends GameInputProcessor
# jfield TestingInputSingleton_2 jouter c_testInputInterface
# jouter TestingInputSingleton_2 TestingInputSingleton
# jsig TestingInputSingleton_2__clinit -> i64
fn TestingInputSingleton_2__clinit ()
    returning i64
    return 0:i64
# jsig TestingInputSingleton_2__initFields i64 -> i64
fn TestingInputSingleton_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestingInputSingleton_2__new_2 i64 i64 -> i64
fn TestingInputSingleton_2__new_2 (p_jouter p_c_testInputInterface)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_testInputInterface = (jI p_c_testInputInterface)
    local this : i64 = (jnew (deref jcid_TestingInputSingleton_2) (deref jsize_TestingInputSingleton_2))
    (TestingInputSingleton_2__uset_jouter (deref this) p_jouter)
    (TestingInputSingleton_2__uset_c_testInputInterface (deref this) p_c_testInputInterface)
    (GameInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestingInputSingleton_2__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn TestingInputSingleton_2__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_down_0 (TestingInputSingleton_2__uget_c_testInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TestingInputSingleton_3 extends GameInputProcessor
# jfield TestingInputSingleton_3 jouter c_testInputInterface
# jouter TestingInputSingleton_3 TestingInputSingleton
# jsig TestingInputSingleton_3__clinit -> i64
fn TestingInputSingleton_3__clinit ()
    returning i64
    return 0:i64
# jsig TestingInputSingleton_3__initFields i64 -> i64
fn TestingInputSingleton_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestingInputSingleton_3__new_2 i64 i64 -> i64
fn TestingInputSingleton_3__new_2 (p_jouter p_c_testInputInterface)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_testInputInterface = (jI p_c_testInputInterface)
    local this : i64 = (jnew (deref jcid_TestingInputSingleton_3) (deref jsize_TestingInputSingleton_3))
    (TestingInputSingleton_3__uset_jouter (deref this) p_jouter)
    (TestingInputSingleton_3__uset_c_testInputInterface (deref this) p_c_testInputInterface)
    (GameInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestingInputSingleton_3__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn TestingInputSingleton_3__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_left_0 (TestingInputSingleton_3__uget_c_testInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TestingInputSingleton_4 extends GameInputProcessor
# jfield TestingInputSingleton_4 jouter c_testInputInterface
# jouter TestingInputSingleton_4 TestingInputSingleton
# jsig TestingInputSingleton_4__clinit -> i64
fn TestingInputSingleton_4__clinit ()
    returning i64
    return 0:i64
# jsig TestingInputSingleton_4__initFields i64 -> i64
fn TestingInputSingleton_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestingInputSingleton_4__new_2 i64 i64 -> i64
fn TestingInputSingleton_4__new_2 (p_jouter p_c_testInputInterface)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_testInputInterface = (jI p_c_testInputInterface)
    local this : i64 = (jnew (deref jcid_TestingInputSingleton_4) (deref jsize_TestingInputSingleton_4))
    (TestingInputSingleton_4__uset_jouter (deref this) p_jouter)
    (TestingInputSingleton_4__uset_c_testInputInterface (deref this) p_c_testInputInterface)
    (GameInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestingInputSingleton_4__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn TestingInputSingleton_4__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_right_0 (TestingInputSingleton_4__uget_c_testInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TestingInputSingleton_5 extends GameInputProcessor
# jfield TestingInputSingleton_5 jouter c_testInputInterface
# jouter TestingInputSingleton_5 TestingInputSingleton
# jsig TestingInputSingleton_5__clinit -> i64
fn TestingInputSingleton_5__clinit ()
    returning i64
    return 0:i64
# jsig TestingInputSingleton_5__initFields i64 -> i64
fn TestingInputSingleton_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestingInputSingleton_5__new_2 i64 i64 -> i64
fn TestingInputSingleton_5__new_2 (p_jouter p_c_testInputInterface)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_testInputInterface = (jI p_c_testInputInterface)
    local this : i64 = (jnew (deref jcid_TestingInputSingleton_5) (deref jsize_TestingInputSingleton_5))
    (TestingInputSingleton_5__uset_jouter (deref this) p_jouter)
    (TestingInputSingleton_5__uset_c_testInputInterface (deref this) p_c_testInputInterface)
    (GameInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestingInputSingleton_5__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn TestingInputSingleton_5__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_strafeLeft_0 (TestingInputSingleton_5__uget_c_testInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TestingInputSingleton_6 extends GameInputProcessor
# jfield TestingInputSingleton_6 jouter c_testInputInterface
# jouter TestingInputSingleton_6 TestingInputSingleton
# jsig TestingInputSingleton_6__clinit -> i64
fn TestingInputSingleton_6__clinit ()
    returning i64
    return 0:i64
# jsig TestingInputSingleton_6__initFields i64 -> i64
fn TestingInputSingleton_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestingInputSingleton_6__new_2 i64 i64 -> i64
fn TestingInputSingleton_6__new_2 (p_jouter p_c_testInputInterface)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_testInputInterface = (jI p_c_testInputInterface)
    local this : i64 = (jnew (deref jcid_TestingInputSingleton_6) (deref jsize_TestingInputSingleton_6))
    (TestingInputSingleton_6__uset_jouter (deref this) p_jouter)
    (TestingInputSingleton_6__uset_c_testInputInterface (deref this) p_c_testInputInterface)
    (GameInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestingInputSingleton_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestingInputSingleton_6__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn TestingInputSingleton_6__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_strafeRight_0 (TestingInputSingleton_6__uget_c_testInputInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

