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
# jclass MotionRectanglesWorker extends BasicEventHandler implements ImageComparisonResultsListener
# jfield MotionRectanglesWorker logUtil commonStrings imageComparisonInfoVector motionRectangleConstraintsInterface index running
global MotionRectanglesWorker__sinit = 0:i64
# jsig MotionRectanglesWorker__clinit -> i64
fn MotionRectanglesWorker__clinit ()
    returning i64
    if ((deref MotionRectanglesWorker__sinit) != 0:i64)
        return 0:i64
    MotionRectanglesWorker__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig MotionRectanglesWorker__initFields i64 -> i64
fn MotionRectanglesWorker__initFields (this)
    returning i64
    let this = (jI this)
    (MotionRectanglesWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectanglesWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectanglesWorker__uset_imageComparisonInfoVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectanglesWorker__init_1 i64 i64 -> i64
fn MotionRectanglesWorker__init_1 (this p_motionRectangleConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    local l_motionRectangleConstraintsInterface : i64 = p_motionRectangleConstraintsInterface
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectanglesWorker__initFields this)
    (MotionRectanglesWorker__uset_motionRectangleConstraintsInterface this (deref l_motionRectangleConstraintsInterface))
    return 0:i64
# jsig MotionRectanglesWorker__new_1 i64 -> i64
fn MotionRectanglesWorker__new_1 (p_motionRectangleConstraintsInterface)
    returning i64
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    (MotionRectanglesWorker__clinit)
    local this : i64 = (jnew (deref jcid_MotionRectanglesWorker) (deref jsize_MotionRectanglesWorker))
    (MotionRectanglesWorker__init_1 (deref this) p_motionRectangleConstraintsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRectanglesWorker__m_onImageComparisonResultsEvent_1__pO__xImageComparisonResultsEvent i64 i64 -> i64
fn MotionRectanglesWorker__m_onImageComparisonResultsEvent_1__pO__xImageComparisonResultsEvent (this p_imageComparisonResultsEvent)
    returning i64
    let this = (jI this)
    let p_imageComparisonResultsEvent = (jI p_imageComparisonResultsEvent)
    local l_imageComparisonResultsEvent : i64 = p_imageComparisonResultsEvent
    (jm_add_1__hO__xImageComparisonResultsEvent (MotionRectanglesWorker__uget_imageComparisonInfoVector this) (deref l_imageComparisonResultsEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_run_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectanglesWorker__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn MotionRectanglesWorker__m_onEvent_1__pO__xAllBinaryEventObject (this p_allBinaryEventObject)
    returning i64
    let this = (jI this)
    let p_allBinaryEventObject = (jI p_allBinaryEventObject)
    local l_allBinaryEventObject : i64 = p_allBinaryEventObject
    (jm_onImageComparisonResultsEvent_1__hO__xImageComparisonResultsEvent this (deref l_allBinaryEventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectanglesWorker__m_isRunning_0 i64 -> i64
fn MotionRectanglesWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectanglesWorker__uget_running this)
# jsig MotionRectanglesWorker__m_setRunning_1__pZ i64 i64 -> i64
fn MotionRectanglesWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (MotionRectanglesWorker__uset_running this (deref l_running))
    return 0:i64
# jsig MotionRectanglesWorker__m_run_0 i64 -> i64
fn MotionRectanglesWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (MotionRectanglesWorker__uget_logUtil this) (jgetf_START (MotionRectanglesWorker__uget_commonStrings this)) this (jgetf_RUN (MotionRectanglesWorker__uget_commonStrings this)))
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
        local l_imageComparisonResultsEvent : i64 = (jm_get_1__hI (MotionRectanglesWorker__uget_imageComparisonInfoVector this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_imageComparisonInfo : i64 = (jm_getImageComparisonResult_0 (deref l_imageComparisonResultsEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (MotionRectanglesWorker__uget_logUtil this) (jm_toString_0 (deref l_imageComparisonInfo)) this (jgetf_RUN (MotionRectanglesWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_allMotionRectangles : i64 = (AllMotionRectangles__new_1 (deref l_imageComparisonInfo))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xMotionRectanglesResultsFrameCacheable (AllMotionRectanglesResultsCacheSingleton__s_getInstance_0) (MotionRectanglesResultsFrameCacheable__new_2 (deref l_allMotionRectangles) (jm_getFrameTwo_0 (deref l_imageComparisonInfo))))
        if ((deref jexc) != 0:i64)
            break;
        local l_consolidatedMotionRectangles : i64 = (ConsolidateMotionRectangles__new_1 (deref l_allMotionRectangles))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xMotionRectanglesResultsFrameCacheable (ConsolidatedMotionRectanglesResultsCacheSingleton__s_getInstance_0) (MotionRectanglesResultsFrameCacheable__new_2 (deref l_consolidatedMotionRectangles) (jm_getFrameTwo_0 (deref l_imageComparisonInfo))))
        if ((deref jexc) != 0:i64)
            break;
        local l_constrainedMotionRectangles : i64 = (ConstrainedMotionRectangles__new_2 (MotionRectanglesWorker__uget_motionRectangleConstraintsInterface this) (deref l_consolidatedMotionRectangles))
        if ((deref jexc) != 0:i64)
            break;
        (jm_applyMotionRectangleConstraints_1__hO__xConsolidateMotionRectangles (deref l_constrainedMotionRectangles) (deref l_consolidatedMotionRectangles))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xMotionRectanglesResultsFrameCacheable (ConstrainedMotionRectanglesResultsCacheSingleton__s_getInstance_0) (MotionRectanglesResultsFrameCacheable__new_2 (deref l_constrainedMotionRectangles) (jm_getFrameTwo_0 (deref l_imageComparisonInfo))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO__xMotionRectanglesResultsEvent this (MotionRectanglesResultsEvent__new_3 this (jm_getFrameTwo_0 (deref l_imageComparisonInfo)) (deref l_constrainedMotionRectangles)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hO__xImageComparisonResultsEvent (MotionRectanglesWorker__uget_imageComparisonInfoVector this) (deref l_imageComparisonResultsEvent))
        if ((deref jexc) != 0:i64)
            break;
        (MotionRectanglesWorker__uset_index this (jladd (MotionRectanglesWorker__uget_index this) 1:i64))
        (jm_putF_3__hSOS (MotionRectanglesWorker__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (MotionRectanglesWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (MotionRectanglesWorker__uget_logUtil this) (jgetf_END (MotionRectanglesWorker__uget_commonStrings this)) this (jgetf_RUN (MotionRectanglesWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (MotionRectanglesWorker__uget_logUtil this) (jgetf_EXCEPTION (MotionRectanglesWorker__uget_commonStrings this)) this (jgetf_RUN (MotionRectanglesWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

