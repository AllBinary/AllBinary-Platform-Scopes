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
# jclass SavedCaptureImagesWorker extends BasicEventHandler implements CaptureWorkerInterface
# jfield SavedCaptureImagesWorker logUtil commonStrings running screenScavangerRobot savedCaptureGenericProfileDataWorkerType
global SavedCaptureImagesWorker__sinit = 0:i64
global SavedCaptureImagesWorker__sv_index = 0:i64
# jsig SavedCaptureImagesWorker__sget_index -> i64
fn SavedCaptureImagesWorker__sget_index ()
    returning i64
    (SavedCaptureImagesWorker__clinit)
    return (deref SavedCaptureImagesWorker__sv_index)
# jsig SavedCaptureImagesWorker__sset_index i64 -> i64
fn SavedCaptureImagesWorker__sset_index (v)
    returning i64
    let v = (jI v)
    (SavedCaptureImagesWorker__clinit)
    SavedCaptureImagesWorker__sv_index = v
    return v
# jsig SavedCaptureImagesWorker__clinit -> i64
fn SavedCaptureImagesWorker__clinit ()
    returning i64
    if ((deref SavedCaptureImagesWorker__sinit) != 0:i64)
        return 0:i64
    SavedCaptureImagesWorker__sinit = 1:i64
    (BasicEventHandler__clinit)
    return 0:i64
# jsig SavedCaptureImagesWorker__initFields i64 -> i64
fn SavedCaptureImagesWorker__initFields (this)
    returning i64
    let this = (jI this)
    (SavedCaptureImagesWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SavedCaptureImagesWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SavedCaptureImagesWorker__init_1 i64 i64 -> i64
fn SavedCaptureImagesWorker__init_1 (this p_savedCaptureGenericProfileDataWorkerType)
    returning i64
    let this = (jI this)
    let p_savedCaptureGenericProfileDataWorkerType = (jI p_savedCaptureGenericProfileDataWorkerType)
    local l_savedCaptureGenericProfileDataWorkerType : i64 = p_savedCaptureGenericProfileDataWorkerType
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SavedCaptureImagesWorker__initFields this)
    (SavedCaptureImagesWorker__uset_savedCaptureGenericProfileDataWorkerType this (deref l_savedCaptureGenericProfileDataWorkerType))
    (SavedCaptureImagesWorker__uset_screenScavangerRobot this (ScreenScavangerRobot__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SavedCaptureImagesWorker__sset_index (ProcessingFrameIndexFactory__s_next_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SavedCaptureImagesWorker__new_1 i64 -> i64
fn SavedCaptureImagesWorker__new_1 (p_savedCaptureGenericProfileDataWorkerType)
    returning i64
    let p_savedCaptureGenericProfileDataWorkerType = (jI p_savedCaptureGenericProfileDataWorkerType)
    (SavedCaptureImagesWorker__clinit)
    local this : i64 = (jnew (deref jcid_SavedCaptureImagesWorker) (deref jsize_SavedCaptureImagesWorker))
    (SavedCaptureImagesWorker__init_1 (deref this) p_savedCaptureGenericProfileDataWorkerType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SavedCaptureImagesWorker__m_setThread_1__pO__xThread i64 i64 -> i64
fn SavedCaptureImagesWorker__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    return 0:i64
# jsig SavedCaptureImagesWorker__m_isRunning_0 i64 -> i64
fn SavedCaptureImagesWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (SavedCaptureImagesWorker__uget_running this)
# jsig SavedCaptureImagesWorker__m_setRunning_1__pZ i64 i64 -> i64
fn SavedCaptureImagesWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (SavedCaptureImagesWorker__uset_running this (deref l_running))
    return 0:i64
# jsig SavedCaptureImagesWorker__m_run_0 i64 -> i64
fn SavedCaptureImagesWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (SavedCaptureImagesWorker__uget_logUtil this) (jgetf_START (SavedCaptureImagesWorker__uget_commonStrings this)) this (jgetf_RUN (SavedCaptureImagesWorker__uget_commonStrings this)))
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
                local l_frame : i64 = (Long__new_1 (SavedCaptureImagesWorker__uget_index this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_filePathStringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_filePathStringBuffer) (jm_getPath_0 (SavedCaptureImagesWorker__uget_savedCaptureGenericProfileDataWorkerType this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_filePathStringBuffer) (LongUtil__s_fillIn_1__hS (jm_toString_0 (deref l_frame))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_filePathStringBuffer) (jm_getExtension_0 (jgetf_JPG (MediaDataFactory__s_getInstance_0))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_filePath : i64 = (jm_toString_0 (deref l_filePathStringBuffer))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (SavedCaptureImagesWorker__uget_logUtil this) (jr_concat (jr_str "Loading Image File Path: ") (deref l_filePath)) this (jgetf_RUN (SavedCaptureImagesWorker__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_file : i64 = (File__new_1 (deref l_filePath))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_isFile_0 (deref l_file)))
                    local l_bufferedImage : i64 = (ImageIO__s_read_1__hO__xFile (deref l_file))
                    if ((deref jexc) != 0:i64)
                        break;
                    (SavedCaptureImagesWorker__sset_index (jladd (SavedCaptureImagesWorker__sget_index) 1:i64))
                    (jm_add_1__hO__xBufferedImageFrameCacheable (CapturedBufferedImagesCacheSingleton__s_getInstance_0) (BufferedImageFrameCacheable__new_2 (deref l_bufferedImage) (deref l_frame)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_capturedImageEvent : i64 = (CapturedImageWorkerResultsEvent__new_3 this (deref l_frame) (deref l_bufferedImage))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_fireEvent_1__hO__xCapturedImageWorkerResultsEvent this (deref l_capturedImageEvent))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jm_putF_3__hSOS (SavedCaptureImagesWorker__uget_logUtil this) (jr_concat (jr_str "Could Not Load File: ") (deref l_filePath)) this (jgetf_RUN (SavedCaptureImagesWorker__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_putF_3__hSOS (SavedCaptureImagesWorker__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (SavedCaptureImagesWorker__uget_commonStrings this)))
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
        (jm_putF_3__hSOS (SavedCaptureImagesWorker__uget_logUtil this) (jgetf_END (SavedCaptureImagesWorker__uget_commonStrings this)) this (jgetf_RUN (SavedCaptureImagesWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (SavedCaptureImagesWorker__uget_logUtil this) (jgetf_EXCEPTION (SavedCaptureImagesWorker__uget_commonStrings this)) this (jgetf_RUN (SavedCaptureImagesWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

