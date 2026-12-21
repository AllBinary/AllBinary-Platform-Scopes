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
# jpackage org.allbinary.input.media.image.capture
# jclass SaveCapturedImageWorker extends BasicEventHandler implements CapturedImageWorkerResultsListener
# jfield SaveCapturedImageWorker logUtil commonStrings running capturedImageWorkerResultsEventVector
global SaveCapturedImageWorker__sinit = 0:i64
# jsig SaveCapturedImageWorker__clinit -> i64
fn SaveCapturedImageWorker__clinit ()
    returning i64
    if ((deref SaveCapturedImageWorker__sinit) != 0:i64)
        return 0:i64
    SaveCapturedImageWorker__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig SaveCapturedImageWorker__initFields i64 -> i64
fn SaveCapturedImageWorker__initFields (this)
    returning i64
    let this = (jI this)
    (SaveCapturedImageWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SaveCapturedImageWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SaveCapturedImageWorker__uset_capturedImageWorkerResultsEventVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveCapturedImageWorker__init_0 i64 -> i64
fn SaveCapturedImageWorker__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SaveCapturedImageWorker__initFields this)
    return 0:i64
# jsig SaveCapturedImageWorker__new_0 -> i64
fn SaveCapturedImageWorker__new_0 ()
    returning i64
    (SaveCapturedImageWorker__clinit)
    local this : i64 = (jnew (deref jcid_SaveCapturedImageWorker) (deref jsize_SaveCapturedImageWorker))
    (SaveCapturedImageWorker__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SaveCapturedImageWorker__m_isRunning_0 i64 -> i64
fn SaveCapturedImageWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (SaveCapturedImageWorker__uget_running this)
# jsig SaveCapturedImageWorker__m_setRunning_1__pZ i64 i64 -> i64
fn SaveCapturedImageWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (SaveCapturedImageWorker__uset_running this (deref l_running))
    return 0:i64
# jsig SaveCapturedImageWorker__m_onCaptureEvent_1__pO__xCapturedImageWorkerResultsEvent i64 i64 -> i64
fn SaveCapturedImageWorker__m_onCaptureEvent_1__pO__xCapturedImageWorkerResultsEvent (this p_capturedImageEvent)
    returning i64
    let this = (jI this)
    let p_capturedImageEvent = (jI p_capturedImageEvent)
    local l_capturedImageEvent : i64 = p_capturedImageEvent
    (jm_add_1__hO__xCapturedImageWorkerResultsEvent (SaveCapturedImageWorker__uget_capturedImageWorkerResultsEventVector this) (deref l_capturedImageEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_run_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveCapturedImageWorker__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn SaveCapturedImageWorker__m_onEvent_1__pO__xAllBinaryEventObject (this p_allBinaryEventObject)
    returning i64
    let this = (jI this)
    let p_allBinaryEventObject = (jI p_allBinaryEventObject)
    local l_allBinaryEventObject : i64 = p_allBinaryEventObject
    (jm_onCaptureEvent_1__hO__xCapturedImageWorkerResultsEvent this (deref l_allBinaryEventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveCapturedImageWorker__m_run_0 i64 -> i64
fn SaveCapturedImageWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (SaveCapturedImageWorker__uget_logUtil this) (jgetf_START (SaveCapturedImageWorker__uget_commonStrings this)) this (jgetf_RUN (SaveCapturedImageWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_timeHelper : i64 = (TimeDelayHelper__new_1 1000:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setStartTimeTNT_0 (deref l_timeHelper))
        if ((deref jexc) != 0:i64)
            break;
        local l_capturedImageWorkerResultsEvent : i64 = (jm_get_1__hI (SaveCapturedImageWorker__uget_capturedImageWorkerResultsEventVector this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_screenBufferedImage : i64 = (jm_getBufferedImage_0 (deref l_capturedImageWorkerResultsEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_save_2__hOU (CapturedImageInputOutput__new_0) (deref l_screenBufferedImage) (jm_getFrame_0 (deref l_capturedImageWorkerResultsEvent)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hO__xCapturedImageWorkerResultsEvent (SaveCapturedImageWorker__uget_capturedImageWorkerResultsEventVector this) (deref l_capturedImageWorkerResultsEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (SaveCapturedImageWorker__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (SaveCapturedImageWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (SaveCapturedImageWorker__uget_logUtil this) (jgetf_END (SaveCapturedImageWorker__uget_commonStrings this)) this (jgetf_RUN (SaveCapturedImageWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (SaveCapturedImageWorker__uget_logUtil this) (jgetf_EXCEPTION (SaveCapturedImageWorker__uget_commonStrings this)) this (jgetf_RUN (SaveCapturedImageWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

