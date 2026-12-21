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
# jclass ScreenCaptureImagesWorker extends BasicEventHandler implements CaptureWorkerInterface
# jfield ScreenCaptureImagesWorker logUtil commonStrings running screenScavangerRobot
global ScreenCaptureImagesWorker__sinit = 0:i64
global ScreenCaptureImagesWorker__sv_index = 0:i64
# jsig ScreenCaptureImagesWorker__sget_index -> i64
fn ScreenCaptureImagesWorker__sget_index ()
    returning i64
    (ScreenCaptureImagesWorker__clinit)
    return (deref ScreenCaptureImagesWorker__sv_index)
# jsig ScreenCaptureImagesWorker__sset_index i64 -> i64
fn ScreenCaptureImagesWorker__sset_index (v)
    returning i64
    let v = (jI v)
    (ScreenCaptureImagesWorker__clinit)
    ScreenCaptureImagesWorker__sv_index = v
    return v
# jsig ScreenCaptureImagesWorker__clinit -> i64
fn ScreenCaptureImagesWorker__clinit ()
    returning i64
    if ((deref ScreenCaptureImagesWorker__sinit) != 0:i64)
        return 0:i64
    ScreenCaptureImagesWorker__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig ScreenCaptureImagesWorker__initFields i64 -> i64
fn ScreenCaptureImagesWorker__initFields (this)
    returning i64
    let this = (jI this)
    (ScreenCaptureImagesWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenCaptureImagesWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScreenCaptureImagesWorker__init_0 i64 -> i64
fn ScreenCaptureImagesWorker__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenCaptureImagesWorker__initFields this)
    (ScreenCaptureImagesWorker__uset_screenScavangerRobot this (ScreenScavangerRobot__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenCaptureImagesWorker__sset_index (ProcessingFrameIndexFactory__s_next_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScreenCaptureImagesWorker__new_0 -> i64
fn ScreenCaptureImagesWorker__new_0 ()
    returning i64
    (ScreenCaptureImagesWorker__clinit)
    local this : i64 = (jnew (deref jcid_ScreenCaptureImagesWorker) (deref jsize_ScreenCaptureImagesWorker))
    (ScreenCaptureImagesWorker__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenCaptureImagesWorker__m_isRunning_0 i64 -> i64
fn ScreenCaptureImagesWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (ScreenCaptureImagesWorker__uget_running this)
# jsig ScreenCaptureImagesWorker__m_setRunning_1__pZ i64 i64 -> i64
fn ScreenCaptureImagesWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (ScreenCaptureImagesWorker__uset_running this (deref l_running))
    return 0:i64
# jsig ScreenCaptureImagesWorker__m_setThread_1__pO__xThread i64 i64 -> i64
fn ScreenCaptureImagesWorker__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    return 0:i64
# jsig ScreenCaptureImagesWorker__m_run_0 i64 -> i64
fn ScreenCaptureImagesWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (ScreenCaptureImagesWorker__uget_logUtil this) (jgetf_START (ScreenCaptureImagesWorker__uget_commonStrings this)) this (jgetf_RUN (ScreenCaptureImagesWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_timeHelper : i64 = (TimeDelayHelper__new_1 1000:i64)
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (ScreenCaptureImagesWorker__u_isRunning_0 this))
                (jm_setStartTimeTNT_0 (deref l_timeHelper))
                if ((deref jexc) != 0:i64)
                    break;
                local l_bufferedImage : i64 = (jr_aget (jm_getScreenAsBufferedImages_0 (ScreenCaptureImagesWorker__uget_screenScavangerRobot this)) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                local l_frame : i64 = (Long__new_1 (ScreenCaptureImagesWorker__uget_index this))
                if ((deref jexc) != 0:i64)
                    break;
                (ScreenCaptureImagesWorker__sset_index (jladd (ScreenCaptureImagesWorker__sget_index) 1:i64))
                (jm_add_1__hO__xBufferedImageFrameCacheable (CapturedBufferedImagesCacheSingleton__s_getInstance_0) (BufferedImageFrameCacheable__new_2 (deref l_bufferedImage) (deref l_frame)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_capturedImageEvent : i64 = (CapturedImageWorkerResultsEvent__new_3 this (deref l_frame) (deref l_bufferedImage))
                if ((deref jexc) != 0:i64)
                    break;
                (ScreenCaptureImagesWorker__u_fireEvent_1__hO__xCapturedImageWorkerResultsEvent this (deref l_capturedImageEvent))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (ScreenCaptureImagesWorker__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (ScreenCaptureImagesWorker__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setRunning_1__hZ this 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ScreenCaptureImagesWorker__uget_logUtil this) (jgetf_END (ScreenCaptureImagesWorker__uget_commonStrings this)) this (jgetf_RUN (ScreenCaptureImagesWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ScreenCaptureImagesWorker__uget_logUtil this) (jgetf_EXCEPTION (ScreenCaptureImagesWorker__uget_commonStrings this)) this (jgetf_RUN (ScreenCaptureImagesWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

