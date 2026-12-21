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
# jpackage org.allbinary.input.automation.module.game.test
# jclass TestInputAutomationCaptureWorker extends AbstractInputAutomationWorker
# jfield TestInputAutomationCaptureWorker logUtil genericProfileActions MESSAGE PROCESS_DATA_WORKER_RESULTS IMAGE_AVAILABLE_SO_PROCESSING IMAGE_NOT_AVAILABLE
global TestInputAutomationCaptureWorker__sinit = 0:i64
# jsig TestInputAutomationCaptureWorker__clinit -> i64
fn TestInputAutomationCaptureWorker__clinit ()
    returning i64
    if ((deref TestInputAutomationCaptureWorker__sinit) != 0:i64)
        return 0:i64
    TestInputAutomationCaptureWorker__sinit = 1:i64
    (AbstractInputAutomationWorker__clinit)
    return 0:i64
# jsig TestInputAutomationCaptureWorker__initFields i64 -> i64
fn TestInputAutomationCaptureWorker__initFields (this)
    returning i64
    let this = (jI this)
    (TestInputAutomationCaptureWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationCaptureWorker__uset_MESSAGE this (jr_str "GenericInputAutomationCaptureWorker"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationCaptureWorker__uset_PROCESS_DATA_WORKER_RESULTS this (jr_str "processDataWorkerResults"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationCaptureWorker__uset_IMAGE_AVAILABLE_SO_PROCESSING this (jr_str "Image Available so processing"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationCaptureWorker__uset_IMAGE_NOT_AVAILABLE this (jr_str "Image Not Available"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputAutomationCaptureWorker__init_4 i64 i64 i64 i64 i64 -> i64
fn TestInputAutomationCaptureWorker__init_4 (this p_inputAutomationActionInterface p_genericProfileActions p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    let p_genericProfileActions = (jI p_genericProfileActions)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    local l_inputAutomationActionInterface : i64 = p_inputAutomationActionInterface
    local l_genericProfileActions : i64 = p_genericProfileActions
    local l_imageComparatorConstraintsInterface : i64 = p_imageComparatorConstraintsInterface
    local l_motionRectangleConstraintsInterface : i64 = p_motionRectangleConstraintsInterface
    (AbstractInputAutomationWorker__init_1 this (deref l_inputAutomationActionInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationCaptureWorker__initFields this)
    (jm_putF_3__hSOS (TestInputAutomationCaptureWorker__uget_logUtil this) (TestInputAutomationCaptureWorker__uget_MESSAGE this) this (jgetf_CONSTRUCTOR (TestInputAutomationCaptureWorker__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGenericProfileActions_1__hO__xGenericProfileActions this (deref l_genericProfileActions))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputAutomationCaptureWorker__new_4 i64 i64 i64 i64 -> i64
fn TestInputAutomationCaptureWorker__new_4 (p_inputAutomationActionInterface p_genericProfileActions p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface)
    returning i64
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    let p_genericProfileActions = (jI p_genericProfileActions)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    (TestInputAutomationCaptureWorker__clinit)
    local this : i64 = (jnew (deref jcid_TestInputAutomationCaptureWorker) (deref jsize_TestInputAutomationCaptureWorker))
    (TestInputAutomationCaptureWorker__init_4 (deref this) p_inputAutomationActionInterface p_genericProfileActions p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestInputAutomationCaptureWorker__m_processDataWorkerResults_0 i64 -> i64
fn TestInputAutomationCaptureWorker__m_processDataWorkerResults_0 (this)
    returning i64
    let this = (jI this)
    local l_cacheInterface : i64 = (CapturedBufferedImagesCacheSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (jm_keySet_0 (deref l_cacheInterface))) > 0:i64)))
        (jm_putF_3__hSOS (TestInputAutomationCaptureWorker__uget_logUtil this) (TestInputAutomationCaptureWorker__uget_IMAGE_AVAILABLE_SO_PROCESSING this) this (TestInputAutomationCaptureWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_anyType : i64 = (jr_aget (jm_toArray_0 (jm_keySet_0 (deref l_cacheInterface))) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_hashMap : i64 = (jm_getHashMap_0 (jm_getGenericProfileActions_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_set : i64 = (jm_keySet_0 (deref l_hashMap))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_actionNameArray : i64 = (jm_toArray_0 (deref l_set))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jr_alen (deref l_actionNameArray))
        local l_index : i64 = 0:i64
        local jfirst_N72089 : bool = true
        loop ()
            if (not (deref jfirst_N72089))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72089 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_actionNameString : i64 = (jr_aget (deref l_actionNameArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_genericProfileAction : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_actionNameString))
            if ((deref jexc) != 0:i64)
                break;
            local l_genericProfileActionScript : i64 = (jm_getGenericProfileActionScript_0 (deref l_genericProfileAction))
            if ((deref jexc) != 0:i64)
                break;
            local l_vector : i64 = (jm_getProfileActionConditionInterfaceVector_0 (deref l_genericProfileActionScript))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_get_1__hO__xAny (deref l_cacheInterface) (deref l_anyType))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (TestInputAutomationCaptureWorker__uget_logUtil this) (TestInputAutomationCaptureWorker__uget_IMAGE_NOT_AVAILABLE this) this (TestInputAutomationCaptureWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TestInputAutomationCaptureWorker__m_process_0 i64 -> i64
fn TestInputAutomationCaptureWorker__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (TestInputAutomationCaptureWorker__uget_logUtil this) (jgetf_START (TestInputAutomationCaptureWorker__uget_commonStrings this)) this (jgetf_PROCESS (TestInputAutomationCaptureWorker__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_startDataWorkers_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processDataWorkerResults_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputAutomationCaptureWorker__m_getGenericProfileActions_0 i64 -> i64
fn TestInputAutomationCaptureWorker__m_getGenericProfileActions_0 (this)
    returning i64
    let this = (jI this)
    return (TestInputAutomationCaptureWorker__uget_genericProfileActions this)
# jsig TestInputAutomationCaptureWorker__m_setGenericProfileActions_1__pO__xGenericProfileActions i64 i64 -> i64
fn TestInputAutomationCaptureWorker__m_setGenericProfileActions_1__pO__xGenericProfileActions (this p_genericProfileActions)
    returning i64
    let this = (jI this)
    let p_genericProfileActions = (jI p_genericProfileActions)
    local l_genericProfileActions : i64 = p_genericProfileActions
    (TestInputAutomationCaptureWorker__uset_genericProfileActions this (deref l_genericProfileActions))
    return 0:i64

