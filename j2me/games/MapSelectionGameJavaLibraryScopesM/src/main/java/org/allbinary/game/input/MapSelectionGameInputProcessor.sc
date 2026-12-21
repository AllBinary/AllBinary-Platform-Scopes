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
# jclass MapSelectionGameInputProcessor extends Processor implements GameInputProcessorInterface PlayerGameInputCompositeInterface
# jfield MapSelectionGameInputProcessor logUtil gameCanvas raceTrackGeographicMapInterfaceFactoryInterface preGameSelectorPaintable inputTimeHelper playerGameInput lockedIndex abRunnable
global MapSelectionGameInputProcessor__sinit = 0:i64
# jsig MapSelectionGameInputProcessor__clinit -> i64
fn MapSelectionGameInputProcessor__clinit ()
    returning i64
    if ((deref MapSelectionGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    MapSelectionGameInputProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig MapSelectionGameInputProcessor__initFields i64 -> i64
fn MapSelectionGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (MapSelectionGameInputProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MapSelectionGameInputProcessor__uset_inputTimeHelper this (TimeDelayHelper__new_1 650:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MapSelectionGameInputProcessor__uset_abRunnable this (MapSelectionRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MapSelectionGameInputProcessor__init_4 i64 i64 i64 i64 i64 -> i64
fn MapSelectionGameInputProcessor__init_4 (this p_gameCanvas p_raceTrackGeographicMapInterfaceFactoryInterface p_mapSelectorPaintable p_lockedIndex)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_raceTrackGeographicMapInterfaceFactoryInterface = (jI p_raceTrackGeographicMapInterfaceFactoryInterface)
    let p_mapSelectorPaintable = (jI p_mapSelectorPaintable)
    let p_lockedIndex = (jI p_lockedIndex)
    local l_gameCanvas : i64 = p_gameCanvas
    local l_raceTrackGeographicMapInterfaceFactoryInterface : i64 = p_raceTrackGeographicMapInterfaceFactoryInterface
    local l_mapSelectorPaintable : i64 = p_mapSelectorPaintable
    local l_lockedIndex : i64 = p_lockedIndex
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MapSelectionGameInputProcessor__initFields this)
    (MapSelectionGameInputProcessor__uset_gameCanvas this (deref l_gameCanvas))
    (MapSelectionGameInputProcessor__uset_raceTrackGeographicMapInterfaceFactoryInterface this (deref l_raceTrackGeographicMapInterfaceFactoryInterface))
    (MapSelectionGameInputProcessor__uset_preGameSelectorPaintable this (deref l_mapSelectorPaintable))
    (MapSelectionGameInputProcessor__uset_playerGameInput this (GameInputProcessorComposite__new_2 (jr_str "Map Selection") this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MapSelectionGameInputProcessor__uset_lockedIndex this (deref l_lockedIndex))
    return 0:i64
# jsig MapSelectionGameInputProcessor__new_4 i64 i64 i64 i64 -> i64
fn MapSelectionGameInputProcessor__new_4 (p_gameCanvas p_raceTrackGeographicMapInterfaceFactoryInterface p_mapSelectorPaintable p_lockedIndex)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    let p_raceTrackGeographicMapInterfaceFactoryInterface = (jI p_raceTrackGeographicMapInterfaceFactoryInterface)
    let p_mapSelectorPaintable = (jI p_mapSelectorPaintable)
    let p_lockedIndex = (jI p_lockedIndex)
    (MapSelectionGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_MapSelectionGameInputProcessor) (deref jsize_MapSelectionGameInputProcessor))
    (MapSelectionGameInputProcessor__init_4 (deref this) p_gameCanvas p_raceTrackGeographicMapInterfaceFactoryInterface p_mapSelectorPaintable p_lockedIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MapSelectionGameInputProcessor__m_process_0 i64 -> i64
fn MapSelectionGameInputProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_update_0 (jm_getPlayerGameInput_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MapSelectionGameInputProcessor__m_onInput_1__pO__xBasicArrayList i64 i64 -> i64
fn MapSelectionGameInputProcessor__m_onInput_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N85961 : bool = true
    loop ()
        if (not (deref jfirst_N85961))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N85961 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = (GameKeyEventUtil__s_getKey_1__hO__xAny (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_key) == (Canvas__sget_LEFT)))) or (jt (jb ((deref l_key) == (Canvas__sget_RIGHT))))))) or (jt (jb ((deref l_key) == (Canvas__sget_UP))))))) or (jt (jb ((deref l_key) == (Canvas__sget_DOWN)))))))
            if (jt (jm_isTimeTNT_0 (MapSelectionGameInputProcessor__uget_inputTimeHelper this)))
                (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_processInputKey_1__hI (jm_getPreGameSelectionForm_0 (MapSelectionGameInputProcessor__uget_preGameSelectorPaintable this)) (deref l_key))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            _;
        else
            if (jt (jb ((deref l_key) == (Canvas__sget_KEY_NUM0))))
                local l_selectedIndex : i64 = (jm_getSelectedIndex_0 (jm_getPreGameSelectionForm_0 (MapSelectionGameInputProcessor__uget_preGameSelectorPaintable this)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((deref l_selectedIndex) < (MapSelectionGameInputProcessor__uget_lockedIndex this)))) or (jt (jnot (jm_isLocked_0 (LockedUtil__s_getInstance_0)))))))
                    if (jt (jnot (jm_isRunning_0 (MapSelectionGameInputProcessor__uget_abRunnable this))))
                        (jm_setRunning_1__hZ (MapSelectionGameInputProcessor__uget_abRunnable this) 1:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_processThread_1__hO__xABRunnable (ThreadObjectUtil__s_getInstance_0) (MapSelectionGameInputProcessor__uget_abRunnable this))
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
        (jm_clear_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MapSelectionGameInputProcessor__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn MapSelectionGameInputProcessor__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    return 0:i64
# jsig MapSelectionGameInputProcessor__m_initInputProcessors_0 i64 -> i64
fn MapSelectionGameInputProcessor__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MapSelectionGameInputProcessor__m_getName_0 i64 -> i64
fn MapSelectionGameInputProcessor__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 this)
# jsig MapSelectionGameInputProcessor__m_getPlayerGameInput_0 i64 -> i64
fn MapSelectionGameInputProcessor__m_getPlayerGameInput_0 (this)
    returning i64
    let this = (jI this)
    return (MapSelectionGameInputProcessor__uget_playerGameInput this)
# jclass MapSelectionRunnable extends ABRunnable
# jfield MapSelectionRunnable jouter inputProcessor
# jouter MapSelectionRunnable MapSelectionGameInputProcessor
global MapSelectionRunnable__sinit = 0:i64
# jsig MapSelectionRunnable__clinit -> i64
fn MapSelectionRunnable__clinit ()
    returning i64
    if ((deref MapSelectionRunnable__sinit) != 0:i64)
        return 0:i64
    MapSelectionRunnable__sinit = 1:i64
    (ABRunnable__clinit)
    return 0:i64
# jsig MapSelectionRunnable__initFields i64 -> i64
fn MapSelectionRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MapSelectionRunnable__init_2 i64 i64 i64 -> i64
fn MapSelectionRunnable__init_2 (this p_jouter p_inputProcessor)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_inputProcessor = (jI p_inputProcessor)
    (MapSelectionRunnable__uset_jouter this p_jouter)
    local l_inputProcessor : i64 = p_inputProcessor
    (ABRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MapSelectionRunnable__initFields this)
    (MapSelectionRunnable__uset_inputProcessor this (deref l_inputProcessor))
    return 0:i64
# jsig MapSelectionRunnable__new_2 i64 i64 -> i64
fn MapSelectionRunnable__new_2 (p_jouter p_inputProcessor)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_inputProcessor = (jI p_inputProcessor)
    (MapSelectionRunnable__clinit)
    local this : i64 = (jnew (deref jcid_MapSelectionRunnable) (deref jsize_MapSelectionRunnable))
    (MapSelectionRunnable__init_2 (deref this) p_jouter p_inputProcessor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MapSelectionRunnable__m_run_0 i64 -> i64
fn MapSelectionRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (SecondaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_track : i64 = (ji ((jm_getSelectedIndex_0 (jm_getPreGameSelectionForm_0 (jgetf_preGameSelectorPaintable (MapSelectionRunnable__uget_inputProcessor this)))) + 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        local l_wave : i64 = (jm_getFirstWaveWithTrack_1__hI (jgetf_raceTrackGeographicMapInterfaceFactoryInterface (MapSelectionRunnable__uget_inputProcessor this)) (deref l_track))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCurrentLevel_1__hI (jm_getGameInfo_0 (jm_getLayerManager_0 (jgetf_gameCanvas (MapSelectionRunnable__uget_inputProcessor this)))) (deref l_wave))
        if ((deref jexc) != 0:i64)
            break;
        (jm_buildGameInit_1__hZ (jgetf_gameCanvas (MapSelectionRunnable__uget_inputProcessor this)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeListener_1__hU (GameKeyEventHandler__s_getInstance_0) (jm_getPlayerGameInput_0 (MapSelectionRunnable__uget_inputProcessor this)))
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

