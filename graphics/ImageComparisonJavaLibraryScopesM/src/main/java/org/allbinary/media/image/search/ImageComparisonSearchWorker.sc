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
# jpackage org.allbinary.media.image.search
# jclass ImageComparisonSearchWorker extends BasicEventHandler implements ImageComparisonResultsListener
# jfield ImageComparisonSearchWorker logUtil commonStrings imageComparisonInfoVector index running imageSearchConstraintsInterface
global ImageComparisonSearchWorker__sinit = 0:i64
# jsig ImageComparisonSearchWorker__clinit -> i64
fn ImageComparisonSearchWorker__clinit ()
    returning i64
    if ((deref ImageComparisonSearchWorker__sinit) != 0:i64)
        return 0:i64
    ImageComparisonSearchWorker__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig ImageComparisonSearchWorker__initFields i64 -> i64
fn ImageComparisonSearchWorker__initFields (this)
    returning i64
    let this = (jI this)
    (ImageComparisonSearchWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearchWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonSearchWorker__init_1 i64 i64 -> i64
fn ImageComparisonSearchWorker__init_1 (this p_imageSearchConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_imageSearchConstraintsInterface = (jI p_imageSearchConstraintsInterface)
    local l_imageSearchConstraintsInterface : i64 = p_imageSearchConstraintsInterface
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearchWorker__initFields this)
    (ImageComparisonSearchWorker__uset_imageComparisonInfoVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearchWorker__uset_imageSearchConstraintsInterface this (deref l_imageSearchConstraintsInterface))
    return 0:i64
# jsig ImageComparisonSearchWorker__new_1 i64 -> i64
fn ImageComparisonSearchWorker__new_1 (p_imageSearchConstraintsInterface)
    returning i64
    let p_imageSearchConstraintsInterface = (jI p_imageSearchConstraintsInterface)
    (ImageComparisonSearchWorker__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparisonSearchWorker) (deref jsize_ImageComparisonSearchWorker))
    (ImageComparisonSearchWorker__init_1 (deref this) p_imageSearchConstraintsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparisonSearchWorker__m_onImageComparisonResultsEvent_1__pO__xImageComparisonResultsEvent i64 i64 -> i64
fn ImageComparisonSearchWorker__m_onImageComparisonResultsEvent_1__pO__xImageComparisonResultsEvent (this p_imageComparisonResultsEvent)
    returning i64
    let this = (jI this)
    let p_imageComparisonResultsEvent = (jI p_imageComparisonResultsEvent)
    local l_imageComparisonResultsEvent : i64 = p_imageComparisonResultsEvent
    (jm_add_1__hU (ImageComparisonSearchWorker__uget_imageComparisonInfoVector this) (jm_getImageComparisonResult_0 (deref l_imageComparisonResultsEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_run_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonSearchWorker__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn ImageComparisonSearchWorker__m_onEvent_1__pO__xAllBinaryEventObject (this p_allBinaryEventObject)
    returning i64
    let this = (jI this)
    let p_allBinaryEventObject = (jI p_allBinaryEventObject)
    local l_allBinaryEventObject : i64 = p_allBinaryEventObject
    (jm_onImageComparisonResultsEvent_1__hO__xImageComparisonResultsEvent this (deref l_allBinaryEventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonSearchWorker__m_isRunning_0 i64 -> i64
fn ImageComparisonSearchWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonSearchWorker__uget_running this)
# jsig ImageComparisonSearchWorker__m_setRunning_1__pZ i64 i64 -> i64
fn ImageComparisonSearchWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (ImageComparisonSearchWorker__uset_running this (deref l_running))
    return 0:i64
# jsig ImageComparisonSearchWorker__m_run_0 i64 -> i64
fn ImageComparisonSearchWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (ImageComparisonSearchWorker__uget_logUtil this) (jgetf_START (ImageComparisonSearchWorker__uget_commonStrings this)) this (jgetf_RUN (ImageComparisonSearchWorker__uget_commonStrings this)))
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
        local l_imageComparisonInfo : i64 = (jm_get_1__hI (ImageComparisonSearchWorker__uget_imageComparisonInfoVector this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImageComparisonSearchWorker__uget_logUtil this) (jm_toString_0 (deref l_imageComparisonInfo)) this (jgetf_RUN (ImageComparisonSearchWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_latestBufferedImage : i64 = (jr_aget (jm_getBufferedImages_0 (deref l_imageComparisonInfo)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hO__xImageComparisonResult (ImageComparisonSearchWorker__uget_imageComparisonInfoVector this) (deref l_imageComparisonInfo))
        if ((deref jexc) != 0:i64)
            break;
        (ImageComparisonSearchWorker__uset_index this (jladd (ImageComparisonSearchWorker__uget_index this) 1:i64))
        (jm_putF_3__hSOS (ImageComparisonSearchWorker__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (ImageComparisonSearchWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImageComparisonSearchWorker__uget_logUtil this) (jgetf_END (ImageComparisonSearchWorker__uget_commonStrings this)) this (jgetf_RUN (ImageComparisonSearchWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageComparisonSearchWorker__uget_logUtil this) (jgetf_EXCEPTION (ImageComparisonSearchWorker__uget_commonStrings this)) this (jgetf_RUN (ImageComparisonSearchWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

