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
# jpackage org.allbinary.media.image.comparison
# jclass ImageComparisonWorker extends BasicEventHandler implements CapturedImageWorkerResultsListener
# jfield ImageComparisonWorker logUtil commonStrings bufferedImageVector imageComparatorConstraintsInterface imageComparator running index2
global ImageComparisonWorker__sinit = 0:i64
# jsig ImageComparisonWorker__clinit -> i64
fn ImageComparisonWorker__clinit ()
    returning i64
    if ((deref ImageComparisonWorker__sinit) != 0:i64)
        return 0:i64
    ImageComparisonWorker__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig ImageComparisonWorker__initFields i64 -> i64
fn ImageComparisonWorker__initFields (this)
    returning i64
    let this = (jI this)
    (ImageComparisonWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonWorker__uset_bufferedImageVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonWorker__init_1 i64 i64 -> i64
fn ImageComparisonWorker__init_1 (this p_imageComparatorConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    local l_imageComparatorConstraintsInterface : i64 = p_imageComparatorConstraintsInterface
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonWorker__initFields this)
    (ImageComparisonWorker__uset_imageComparatorConstraintsInterface this (deref l_imageComparatorConstraintsInterface))
    (ImageComparisonWorker__uset_imageComparator this (ImageComparator__new_1 (deref l_imageComparatorConstraintsInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonWorker__new_1 i64 -> i64
fn ImageComparisonWorker__new_1 (p_imageComparatorConstraintsInterface)
    returning i64
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    (ImageComparisonWorker__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparisonWorker) (deref jsize_ImageComparisonWorker))
    (ImageComparisonWorker__init_1 (deref this) p_imageComparatorConstraintsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparisonWorker__m_isRunning_0 i64 -> i64
fn ImageComparisonWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonWorker__uget_running this)
# jsig ImageComparisonWorker__m_setRunning_1__pZ i64 i64 -> i64
fn ImageComparisonWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (ImageComparisonWorker__uset_running this (deref l_running))
    return 0:i64
# jsig ImageComparisonWorker__m_onCaptureEvent_1__pO__xCapturedImageWorkerResultsEvent i64 i64 -> i64
fn ImageComparisonWorker__m_onCaptureEvent_1__pO__xCapturedImageWorkerResultsEvent (this p_capturedImageWorkerResultsEvent)
    returning i64
    let this = (jI this)
    let p_capturedImageWorkerResultsEvent = (jI p_capturedImageWorkerResultsEvent)
    local l_capturedImageWorkerResultsEvent : i64 = p_capturedImageWorkerResultsEvent
    (jm_add_1__hO__xCapturedImageWorkerResultsEvent (ImageComparisonWorker__uget_bufferedImageVector this) (deref l_capturedImageWorkerResultsEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (ImageComparisonWorker__uget_bufferedImageVector this)) > 1:i64)))
        (jm_run_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageComparisonWorker__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn ImageComparisonWorker__m_onEvent_1__pO__xAllBinaryEventObject (this p_allBinaryEventObject)
    returning i64
    let this = (jI this)
    let p_allBinaryEventObject = (jI p_allBinaryEventObject)
    local l_allBinaryEventObject : i64 = p_allBinaryEventObject
    (jm_onCaptureEvent_1__hO__xCapturedImageWorkerResultsEvent this (deref l_allBinaryEventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonWorker__m_run_0 i64 -> i64
fn ImageComparisonWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (ImageComparisonWorker__uget_logUtil this) (jgetf_START (ImageComparisonWorker__uget_commonStrings this)) this (jgetf_RUN (ImageComparisonWorker__uget_commonStrings this)))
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
        if (jt (jm_isFrameAllowed_1__hI (ImageComparisonWorker__uget_imageComparatorConstraintsInterface this) (ImageComparisonWorker__uget_index2 this)))
            local l_capturedImageWorkerResultsEvent : i64 = (jr_newArray 2:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_capturedImageWorkerResultsEvent) 0:i64 (jm_get_1__hI (ImageComparisonWorker__uget_bufferedImageVector this) 0:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_capturedImageWorkerResultsEvent) 1:i64 (jm_get_1__hI (ImageComparisonWorker__uget_bufferedImageVector this) 1:i64))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jm_isImageValid_1__hU (ImageComparisonWorker__uget_imageComparatorConstraintsInterface this) (jm_getBufferedImage_0 (jr_aget (deref l_capturedImageWorkerResultsEvent) 0:i64)))) and (jt (jm_isImageValid_1__hU (ImageComparisonWorker__uget_imageComparatorConstraintsInterface this) (jm_getBufferedImage_0 (jr_aget (deref l_capturedImageWorkerResultsEvent) 1:i64)))))))
                local l_imageComparisonResult : i64 = (jm_compare_5__hUUUUI (ImageComparisonWorker__uget_imageComparator this) (jm_getBufferedImage_0 (jr_aget (deref l_capturedImageWorkerResultsEvent) 0:i64)) (jm_getBufferedImage_0 (jr_aget (deref l_capturedImageWorkerResultsEvent) 1:i64)) (jm_getFrame_0 (jr_aget (deref l_capturedImageWorkerResultsEvent) 0:i64)) (jm_getFrame_0 (jr_aget (deref l_capturedImageWorkerResultsEvent) 1:i64)) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                local l_frame : i64 = (jm_getFrame_0 (jr_aget (deref l_capturedImageWorkerResultsEvent) 1:i64))
                if ((deref jexc) != 0:i64)
                    break;
                local l_imageComparisonResultFrameCacheable : i64 = (ImageComparisonResultFrameCacheable__new_2 (deref l_imageComparisonResult) (deref l_frame))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xImageComparisonResultFrameCacheable (ImageComparisonResultCacheSingleton__s_getInstance_0) (deref l_imageComparisonResultFrameCacheable))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_fireEvent_1__hO__xImageComparisonResultsEvent this (ImageComparisonResultsEvent__new_2 this (deref l_imageComparisonResult)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (ImageComparisonWorker__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hO__xLong (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Image Comparison Result: ")) (jm_toString_0 (deref l_imageComparisonResult))) (jr_str " for frame: ")) (deref l_frame))) this (jgetf_RUN (ImageComparisonWorker__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_putF_3__hSOS (ImageComparisonWorker__uget_logUtil this) (jr_str "An Image Was Not Valid: Image Worker Event Processing terminated") this (jgetf_RUN (ImageComparisonWorker__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (jm_removeAt_1 (ImageComparisonWorker__uget_bufferedImageVector this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (ImageComparisonWorker__uset_index2 this (ji ((ImageComparisonWorker__uget_index2 this) + 1:i64)))
        local l_message : i64 = (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Frame: ")) (ImageComparisonWorker__uget_index2 this)) (jgetf_ELAPSED (CommonLabels__s_getInstance_0))) (jm_getElapsedTNT_0 (deref l_timeHelper))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImageComparisonWorker__uget_logUtil this) (deref l_message) this (jgetf_RUN (ImageComparisonWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImageComparisonWorker__uget_logUtil this) (jgetf_END (ImageComparisonWorker__uget_commonStrings this)) this (jgetf_RUN (ImageComparisonWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageComparisonWorker__uget_logUtil this) (jgetf_EXCEPTION (ImageComparisonWorker__uget_commonStrings this)) this (jgetf_RUN (ImageComparisonWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

