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
# jpackage org.allbinary.input.automation.module
# jclass AbstractInputAutomationWorker extends Object implements RunnableInterface
# jfield AbstractInputAutomationWorker logUtil commonStrings index running inputAutomationActionInterface captureWorkerInterface imageComparisonWorker motionRectanglesWorker captureThread
global AbstractInputAutomationWorker__sinit = 0:i64
# jsig AbstractInputAutomationWorker__clinit -> i64
fn AbstractInputAutomationWorker__clinit ()
    returning i64
    if ((deref AbstractInputAutomationWorker__sinit) != 0:i64)
        return 0:i64
    AbstractInputAutomationWorker__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbstractInputAutomationWorker__initFields i64 -> i64
fn AbstractInputAutomationWorker__initFields (this)
    returning i64
    let this = (jI this)
    (AbstractInputAutomationWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractInputAutomationWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputAutomationWorker__init_1 i64 i64 -> i64
fn AbstractInputAutomationWorker__init_1 (this p_inputAutomationActionInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    local l_inputAutomationActionInterface : i64 = p_inputAutomationActionInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractInputAutomationWorker__initFields this)
    return 0:i64
# jsig AbstractInputAutomationWorker__new_1 i64 -> i64
fn AbstractInputAutomationWorker__new_1 (p_inputAutomationActionInterface)
    returning i64
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    (AbstractInputAutomationWorker__clinit)
    local this : i64 = (jnew (deref jcid_AbstractInputAutomationWorker) (deref jsize_AbstractInputAutomationWorker))
    (AbstractInputAutomationWorker__init_1 (deref this) p_inputAutomationActionInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbstractInputAutomationWorker__m_setThread_1__pO__xThread i64 i64 -> i64
fn AbstractInputAutomationWorker__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    return 0:i64
# jsig AbstractInputAutomationWorker__m_isRunning_0 i64 -> i64
fn AbstractInputAutomationWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationWorker__uget_running this)
# jsig AbstractInputAutomationWorker__m_setRunning_1__pZ i64 i64 -> i64
fn AbstractInputAutomationWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (AbstractInputAutomationWorker__uset_running this (deref l_running))
    return 0:i64
# jsig AbstractInputAutomationWorker__m_isAnyDataWorkerRunning_0 i64 -> i64
fn AbstractInputAutomationWorker__m_isAnyDataWorkerRunning_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((AbstractInputAutomationWorker__uget_captureThread this) != 0:i64))) and (jt (jb ((jt (jb ((jt (jb ((jt (jm_isAlive_0 (AbstractInputAutomationWorker__uget_captureThread this))) or (jt (jm_isRunning_0 (jm_getCaptureWorker_0 this)))))) or (jt (jm_isRunning_0 (jm_getMotionRectanglesWorker_0 this)))))) or (jt (jm_isRunning_0 (jm_getImageComparisonWorker_0 this)))))))))
        return 1:i64
    return 0:i64
# jsig AbstractInputAutomationWorker__m_startDataWorkers_0 i64 -> i64
fn AbstractInputAutomationWorker__m_startDataWorkers_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (AbstractInputAutomationWorker__u_isAnyDataWorkerRunning_0 this)))
        (AbstractInputAutomationWorker__uset_captureThread this (Thread__new_1 (jm_getCaptureWorker_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (AbstractInputAutomationWorker__uget_logUtil this) (jr_concat (jr_str "Starting CaptureWorkers - Need more images - Thread State: ") (jm_toString_0 (jm_getState_0 (AbstractInputAutomationWorker__uget_captureThread this)))) this (jr_str "startCaptureWorkers"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_start_0 (AbstractInputAutomationWorker__uget_captureThread this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AbstractInputAutomationWorker__m_waitForDataWorkers_0 i64 -> i64
fn AbstractInputAutomationWorker__m_waitForDataWorkers_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (AbstractInputAutomationWorker__u_isAnyDataWorkerRunning_0 this))
            (jm_putF_3__hSOS (AbstractInputAutomationWorker__uget_logUtil this) (jr_str "Waiting") this (jgetf_RUN (AbstractInputAutomationWorker__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (Thread__s_sleep_1__hI 250:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputAutomationWorker__m_stopDataWorkers_0 i64 -> i64
fn AbstractInputAutomationWorker__m_stopDataWorkers_0 (this)
    returning i64
    let this = (jI this)
    (jm_setRunning_1__hZ (jm_getCaptureWorker_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputAutomationWorker__m_process_0 i64 -> i64
fn AbstractInputAutomationWorker__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputAutomationWorker__m_run_0 i64 -> i64
fn AbstractInputAutomationWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (AbstractInputAutomationWorker__uget_logUtil this) (jgetf_START (AbstractInputAutomationWorker__uget_commonStrings this)) this (jgetf_RUN (AbstractInputAutomationWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_timeHelper : i64 = (TimeDelayHelper__new_1 1000:i64)
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_isRunning_0 this))
                (jm_setStartTimeTNT_0 (deref l_timeHelper))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_process_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                (AbstractInputAutomationWorker__uset_index this (jladd (AbstractInputAutomationWorker__uget_index this) 1:i64))
                (jm_putF_3__hSOS (AbstractInputAutomationWorker__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) (jr_str " Index: ")) (jr_strOfLong (AbstractInputAutomationWorker__uget_index this))) this (jgetf_RUN (AbstractInputAutomationWorker__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_stopDataWorkers_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_waitForDataWorkers_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (AbstractInputAutomationWorker__uget_logUtil this) (jgetf_END (AbstractInputAutomationWorker__uget_commonStrings this)) this (jgetf_RUN (AbstractInputAutomationWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AbstractInputAutomationWorker__uget_logUtil this) (jgetf_EXCEPTION (AbstractInputAutomationWorker__uget_commonStrings this)) this (jgetf_RUN (AbstractInputAutomationWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputAutomationWorker__m_getInputAutomationActionInterface_0 i64 -> i64
fn AbstractInputAutomationWorker__m_getInputAutomationActionInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationWorker__uget_inputAutomationActionInterface this)
# jsig AbstractInputAutomationWorker__m_setInputAutomationActionInterface_1__pO__xInputAutomationActionInterface i64 i64 -> i64
fn AbstractInputAutomationWorker__m_setInputAutomationActionInterface_1__pO__xInputAutomationActionInterface (this p_inputAutomationActionInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    local l_inputAutomationActionInterface : i64 = p_inputAutomationActionInterface
    (AbstractInputAutomationWorker__uset_inputAutomationActionInterface this (deref l_inputAutomationActionInterface))
    return 0:i64
# jsig AbstractInputAutomationWorker__m_getCaptureWorker_0 i64 -> i64
fn AbstractInputAutomationWorker__m_getCaptureWorker_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationWorker__uget_captureWorkerInterface this)
# jsig AbstractInputAutomationWorker__m_setCaptureWorker_1__pO__xCaptureWorkerInterface i64 i64 -> i64
fn AbstractInputAutomationWorker__m_setCaptureWorker_1__pO__xCaptureWorkerInterface (this p_captureWorkerInterface)
    returning i64
    let this = (jI this)
    let p_captureWorkerInterface = (jI p_captureWorkerInterface)
    local l_captureWorkerInterface : i64 = p_captureWorkerInterface
    (AbstractInputAutomationWorker__uset_captureWorkerInterface this (deref l_captureWorkerInterface))
    return 0:i64
# jsig AbstractInputAutomationWorker__m_getImageComparisonWorker_0 i64 -> i64
fn AbstractInputAutomationWorker__m_getImageComparisonWorker_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationWorker__uget_imageComparisonWorker this)
# jsig AbstractInputAutomationWorker__m_setImageComparisonWorker_1__pO__xImageComparisonWorker i64 i64 -> i64
fn AbstractInputAutomationWorker__m_setImageComparisonWorker_1__pO__xImageComparisonWorker (this p_imageComparisonWorker)
    returning i64
    let this = (jI this)
    let p_imageComparisonWorker = (jI p_imageComparisonWorker)
    local l_imageComparisonWorker : i64 = p_imageComparisonWorker
    (AbstractInputAutomationWorker__uset_imageComparisonWorker this (deref l_imageComparisonWorker))
    return 0:i64
# jsig AbstractInputAutomationWorker__m_getMotionRectanglesWorker_0 i64 -> i64
fn AbstractInputAutomationWorker__m_getMotionRectanglesWorker_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationWorker__uget_motionRectanglesWorker this)
# jsig AbstractInputAutomationWorker__m_setMotionRectanglesWorker_1__pO__xMotionRectanglesWorker i64 i64 -> i64
fn AbstractInputAutomationWorker__m_setMotionRectanglesWorker_1__pO__xMotionRectanglesWorker (this p_motionRectanglesWorker)
    returning i64
    let this = (jI this)
    let p_motionRectanglesWorker = (jI p_motionRectanglesWorker)
    local l_motionRectanglesWorker : i64 = p_motionRectanglesWorker
    (AbstractInputAutomationWorker__uset_motionRectanglesWorker this (deref l_motionRectanglesWorker))
    return 0:i64

