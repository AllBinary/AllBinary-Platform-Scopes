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
# jpackage org.allbinary.input.automation.module.generic
# jclass GenericInputAutomationWorker extends AbstractInputAutomationWorker
# jfield GenericInputAutomationWorker logUtil PROCESS_DATA_WORKER_RESULTS lastFrame frame genericProfile
global GenericInputAutomationWorker__sinit = 0:i64
# jsig GenericInputAutomationWorker__clinit -> i64
fn GenericInputAutomationWorker__clinit ()
    returning i64
    if ((deref GenericInputAutomationWorker__sinit) != 0:i64)
        return 0:i64
    GenericInputAutomationWorker__sinit = 1:i64
    (AbstractInputAutomationWorker__clinit)
    return 0:i64
# jsig GenericInputAutomationWorker__initFields i64 -> i64
fn GenericInputAutomationWorker__initFields (this)
    returning i64
    let this = (jI this)
    (GenericInputAutomationWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericInputAutomationWorker__uset_PROCESS_DATA_WORKER_RESULTS this (jr_str "processDataWorkerResults"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericInputAutomationWorker__uset_lastFrame this (Long__new_1 -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericInputAutomationWorker__init_4 i64 i64 i64 i64 i64 -> i64
fn GenericInputAutomationWorker__init_4 (this p_inputAutomationActionInterface p_genericProfile p_motionRectangleConstraintsInterface p_imageComparatorConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    let p_genericProfile = (jI p_genericProfile)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    local l_inputAutomationActionInterface : i64 = p_inputAutomationActionInterface
    local l_genericProfile : i64 = p_genericProfile
    local l_motionRectangleConstraintsInterface : i64 = p_motionRectangleConstraintsInterface
    local l_imageComparatorConstraintsInterface : i64 = p_imageComparatorConstraintsInterface
    (AbstractInputAutomationWorker__init_1 this (deref l_inputAutomationActionInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericInputAutomationWorker__initFields this)
    (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jgetf_START (GenericInputAutomationWorker__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GenericInputAutomationWorker__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCaptureWorker_1__hU this (GenericProfileCaptureWorkerFactory__s_getInstance_1__hO__xGenericProfile (deref l_genericProfile)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInputAutomationActionInterface_1__hO__xInputAutomationActionInterface this (deref l_inputAutomationActionInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setImageComparisonWorker_1__hO__xImageComparisonWorker this (ImageComparisonWorker__new_1 (deref l_imageComparatorConstraintsInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMotionRectanglesWorker_1__hO__xMotionRectanglesWorker this (MotionRectanglesWorker__new_1 (deref l_motionRectangleConstraintsInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGenericProfile_1__hO__xGenericProfile this (deref l_genericProfile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_getGenericProfileDataWorkerTypeVector_0 (jm_getGenericProfile_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70930 : bool = true
    loop ()
        if (not (deref jfirst_N70930))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70930 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_genericProfileDataWorkerType : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jr_concat (jr_str "Adding Listener: ") (jr_strOf (deref l_genericProfileDataWorkerType))) this (jgetf_CONSTRUCTOR (GenericInputAutomationWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_genericProfileDataWorkerType) == (GenericProfileDataWorkerType__sget_COMPARISON))))
            (jm_addListenerInterface_1__hU (jm_getCaptureWorker_0 this) (jm_getImageComparisonWorker_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_genericProfileDataWorkerType) == (GenericProfileDataWorkerType__sget_MOTION))))
                (jm_addListenerInterface_1__hU (jm_getImageComparisonWorker_0 this) (jm_getMotionRectanglesWorker_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericInputAutomationWorker__new_4 i64 i64 i64 i64 -> i64
fn GenericInputAutomationWorker__new_4 (p_inputAutomationActionInterface p_genericProfile p_motionRectangleConstraintsInterface p_imageComparatorConstraintsInterface)
    returning i64
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    let p_genericProfile = (jI p_genericProfile)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    (GenericInputAutomationWorker__clinit)
    local this : i64 = (jnew (deref jcid_GenericInputAutomationWorker) (deref jsize_GenericInputAutomationWorker))
    (GenericInputAutomationWorker__init_4 (deref this) p_inputAutomationActionInterface p_genericProfile p_motionRectangleConstraintsInterface p_imageComparatorConstraintsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericInputAutomationWorker__m_processDataWorkerResults_0 i64 -> i64
fn GenericInputAutomationWorker__m_processDataWorkerResults_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jgetf_START (GenericInputAutomationWorker__uget_commonStrings this)) this (GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_waitForDataWorkers_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cacheInterface : i64 = (CapturedBufferedImagesCacheSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_cacheInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_alen (deref l_keyArray)) > 0:i64)))
        (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jr_str "Image Available") this (GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setFrame_1__hO__xLong this (jr_aget (deref l_keyArray) (ji ((jr_alen (deref l_keyArray)) - 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((GenericInputAutomationWorker__u_getFrame_0 this) > (GenericInputAutomationWorker__uget_lastFrame this))))
            (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jr_concat (jr_str "Processing new frame: ") (jr_strOf (GenericInputAutomationWorker__u_getFrame_0 this))) this (GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_hashMap : i64 = (jm_getHashMap_0 (jm_getGenericProfileActions_0 (jm_getGenericProfile_0 this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_set : i64 = (jm_keySet_0 (deref l_hashMap))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jr_concat (jr_concat (jr_str "Processing ") (jr_strOfLong (jm_size_0 (deref l_set)))) (jr_str "Actions")) this (GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_actionNameArray : i64 = (jm_toArray_0 (deref l_set))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_size : i64 = (jr_alen (deref l_actionNameArray))
            local l_index : i64 = 0:i64
            local jfirst_N72197 : bool = true
            loop ()
                if (not (deref jfirst_N72197))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N72197 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_actionNameString : i64 = (jr_aget (deref l_actionNameArray) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jr_concat (jr_str "Processing Action: ") (deref l_actionNameString)) this (GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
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
                (CaptureWorkerUtil__s_processProfileActionConditions_2__hOO (deref l_vector) (GenericInputAutomationWorker__u_getFrame_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                return 0:i64
            (GenericInputAutomationWorker__uset_lastFrame this (jm_getFrame_0 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jr_str "Image Not Available") this (GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericInputAutomationWorker__m_process_0 i64 -> i64
fn GenericInputAutomationWorker__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GenericInputAutomationWorker__uget_logUtil this) (jgetf_START (GenericInputAutomationWorker__uget_commonStrings this)) this (jgetf_PROCESS (GenericInputAutomationWorker__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_startDataWorkers_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processDataWorkerResults_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericInputAutomationWorker__m_getGenericProfile_0 i64 -> i64
fn GenericInputAutomationWorker__m_getGenericProfile_0 (this)
    returning i64
    let this = (jI this)
    return (GenericInputAutomationWorker__uget_genericProfile this)
# jsig GenericInputAutomationWorker__m_setGenericProfile_1__pO__xGenericProfile i64 i64 -> i64
fn GenericInputAutomationWorker__m_setGenericProfile_1__pO__xGenericProfile (this p_genericProfile)
    returning i64
    let this = (jI this)
    let p_genericProfile = (jI p_genericProfile)
    local l_genericProfile : i64 = p_genericProfile
    (GenericInputAutomationWorker__uset_genericProfile this (deref l_genericProfile))
    return 0:i64
# jsig GenericInputAutomationWorker__m_getFrame_0 i64 -> i64
fn GenericInputAutomationWorker__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (GenericInputAutomationWorker__uget_frame this)
# jsig GenericInputAutomationWorker__m_setFrame_1__pO__xLong i64 i64 -> i64
fn GenericInputAutomationWorker__m_setFrame_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (GenericInputAutomationWorker__uset_frame this (deref l_frame))
    return 0:i64

