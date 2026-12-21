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
# jpackage org.allbinary.media.image.comparison.motion
# jclass SaveMotionRectanglesResultsWorker extends Object implements MotionRectanglesResultsListener
# jfield SaveMotionRectanglesResultsWorker logUtil commonStrings running motionRectanglesVector
global SaveMotionRectanglesResultsWorker__sinit = 0:i64
# jsig SaveMotionRectanglesResultsWorker__clinit -> i64
fn SaveMotionRectanglesResultsWorker__clinit ()
    returning i64
    if ((deref SaveMotionRectanglesResultsWorker__sinit) != 0:i64)
        return 0:i64
    SaveMotionRectanglesResultsWorker__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SaveMotionRectanglesResultsWorker__initFields i64 -> i64
fn SaveMotionRectanglesResultsWorker__initFields (this)
    returning i64
    let this = (jI this)
    (SaveMotionRectanglesResultsWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SaveMotionRectanglesResultsWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveMotionRectanglesResultsWorker__init_0 i64 -> i64
fn SaveMotionRectanglesResultsWorker__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SaveMotionRectanglesResultsWorker__initFields this)
    (SaveMotionRectanglesResultsWorker__uset_motionRectanglesVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveMotionRectanglesResultsWorker__new_0 -> i64
fn SaveMotionRectanglesResultsWorker__new_0 ()
    returning i64
    (SaveMotionRectanglesResultsWorker__clinit)
    local this : i64 = (jnew (deref jcid_SaveMotionRectanglesResultsWorker) (deref jsize_SaveMotionRectanglesResultsWorker))
    (SaveMotionRectanglesResultsWorker__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SaveMotionRectanglesResultsWorker__m_getMotionRectanglesVector_0 i64 -> i64
fn SaveMotionRectanglesResultsWorker__m_getMotionRectanglesVector_0 (this)
    returning i64
    let this = (jI this)
    return (SaveMotionRectanglesResultsWorker__uget_motionRectanglesVector this)
# jsig SaveMotionRectanglesResultsWorker__m_onMotionRectanglesImageComparisonResultsEvent_1__pO__xMotionRectanglesResultsEvent i64 i64 -> i64
fn SaveMotionRectanglesResultsWorker__m_onMotionRectanglesImageComparisonResultsEvent_1__pO__xMotionRectanglesResultsEvent (this p_motionRectanglesResultsEvent)
    returning i64
    let this = (jI this)
    let p_motionRectanglesResultsEvent = (jI p_motionRectanglesResultsEvent)
    local l_motionRectanglesResultsEvent : i64 = p_motionRectanglesResultsEvent
    (jm_add_1__hO__xMotionRectanglesResultsEvent (jm_getMotionRectanglesVector_0 this) (deref l_motionRectanglesResultsEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_run_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveMotionRectanglesResultsWorker__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn SaveMotionRectanglesResultsWorker__m_onEvent_1__pO__xAllBinaryEventObject (this p_allBinaryEventObject)
    returning i64
    let this = (jI this)
    let p_allBinaryEventObject = (jI p_allBinaryEventObject)
    local l_allBinaryEventObject : i64 = p_allBinaryEventObject
    (jm_onMotionRectanglesImageComparisonResultsEvent_1__hO__xMotionRectanglesResultsEvent this (deref l_allBinaryEventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SaveMotionRectanglesResultsWorker__m_isRunning_0 i64 -> i64
fn SaveMotionRectanglesResultsWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (SaveMotionRectanglesResultsWorker__uget_running this)
# jsig SaveMotionRectanglesResultsWorker__m_setRunning_1__pZ i64 i64 -> i64
fn SaveMotionRectanglesResultsWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (SaveMotionRectanglesResultsWorker__uset_running this (deref l_running))
    return 0:i64
# jsig SaveMotionRectanglesResultsWorker__m_run_0 i64 -> i64
fn SaveMotionRectanglesResultsWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (SaveMotionRectanglesResultsWorker__uget_logUtil this) (jgetf_START (SaveMotionRectanglesResultsWorker__uget_commonStrings this)) this (jgetf_RUN (SaveMotionRectanglesResultsWorker__uget_commonStrings this)))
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
        local l_motionRectanglesResultsEvent : i64 = (jm_get_1__hI (jm_getMotionRectanglesVector_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_motionRectangles : i64 = (jm_getMotionRectangles_0 (deref l_motionRectanglesResultsEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_save_2__hOU (MotionRectanglesImageInputOutput__new_0) (deref l_motionRectangles) (jm_getFrame_0 (deref l_motionRectanglesResultsEvent)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hO__xMotionRectangles (jm_getMotionRectanglesVector_0 this) (deref l_motionRectangles))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (SaveMotionRectanglesResultsWorker__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (SaveMotionRectanglesResultsWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (SaveMotionRectanglesResultsWorker__uget_logUtil this) (jgetf_END (SaveMotionRectanglesResultsWorker__uget_commonStrings this)) this (jgetf_RUN (SaveMotionRectanglesResultsWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (SaveMotionRectanglesResultsWorker__uget_logUtil this) (jgetf_EXCEPTION (SaveMotionRectanglesResultsWorker__uget_commonStrings this)) this (jgetf_RUN (SaveMotionRectanglesResultsWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

