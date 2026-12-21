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
# jclass TestInputForMotionRectanglesResultsWorker extends Object implements MotionRectanglesResultsListener
# jfield TestInputForMotionRectanglesResultsWorker logUtil commonStrings index running motionRectanglesVector
global TestInputForMotionRectanglesResultsWorker__sinit = 0:i64
# jsig TestInputForMotionRectanglesResultsWorker__clinit -> i64
fn TestInputForMotionRectanglesResultsWorker__clinit ()
    returning i64
    if ((deref TestInputForMotionRectanglesResultsWorker__sinit) != 0:i64)
        return 0:i64
    TestInputForMotionRectanglesResultsWorker__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TestInputForMotionRectanglesResultsWorker__initFields i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__initFields (this)
    returning i64
    let this = (jI this)
    (TestInputForMotionRectanglesResultsWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputForMotionRectanglesResultsWorker__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputForMotionRectanglesResultsWorker__init_0 i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputForMotionRectanglesResultsWorker__initFields this)
    (TestInputForMotionRectanglesResultsWorker__uset_motionRectanglesVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputForMotionRectanglesResultsWorker__new_0 -> i64
fn TestInputForMotionRectanglesResultsWorker__new_0 ()
    returning i64
    (TestInputForMotionRectanglesResultsWorker__clinit)
    local this : i64 = (jnew (deref jcid_TestInputForMotionRectanglesResultsWorker) (deref jsize_TestInputForMotionRectanglesResultsWorker))
    (TestInputForMotionRectanglesResultsWorker__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestInputForMotionRectanglesResultsWorker__m_getMotionRectanglesVector_0 i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__m_getMotionRectanglesVector_0 (this)
    returning i64
    let this = (jI this)
    return (TestInputForMotionRectanglesResultsWorker__uget_motionRectanglesVector this)
# jsig TestInputForMotionRectanglesResultsWorker__m_onMotionRectanglesImageComparisonResultsEvent_1__pO__xMotionRectanglesResultsEvent i64 i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__m_onMotionRectanglesImageComparisonResultsEvent_1__pO__xMotionRectanglesResultsEvent (this p_motionRectanglesImageComparisonResultsEvent)
    returning i64
    let this = (jI this)
    let p_motionRectanglesImageComparisonResultsEvent = (jI p_motionRectanglesImageComparisonResultsEvent)
    local l_motionRectanglesImageComparisonResultsEvent : i64 = p_motionRectanglesImageComparisonResultsEvent
    (jm_add_1__hU (jm_getMotionRectanglesVector_0 this) (jm_getMotionRectangles_0 (deref l_motionRectanglesImageComparisonResultsEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_run_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputForMotionRectanglesResultsWorker__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__m_onEvent_1__pO__xAllBinaryEventObject (this p_allBinaryEventObject)
    returning i64
    let this = (jI this)
    let p_allBinaryEventObject = (jI p_allBinaryEventObject)
    local l_allBinaryEventObject : i64 = p_allBinaryEventObject
    (jm_onMotionRectanglesImageComparisonResultsEvent_1__hO__xMotionRectanglesResultsEvent this (deref l_allBinaryEventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputForMotionRectanglesResultsWorker__m_isRunning_0 i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (TestInputForMotionRectanglesResultsWorker__uget_running this)
# jsig TestInputForMotionRectanglesResultsWorker__m_setRunning_1__pZ i64 i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (TestInputForMotionRectanglesResultsWorker__uset_running this (deref l_running))
    return 0:i64
# jsig TestInputForMotionRectanglesResultsWorker__m_run_0 i64 -> i64
fn TestInputForMotionRectanglesResultsWorker__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (TestInputForMotionRectanglesResultsWorker__uget_logUtil this) (jgetf_START (TestInputForMotionRectanglesResultsWorker__uget_commonStrings this)) this (jgetf_RUN (TestInputForMotionRectanglesResultsWorker__uget_commonStrings this)))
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
        local l_motionRectangles : i64 = (jm_get_1__hI (jm_getMotionRectanglesVector_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_motionRectangleVector : i64 = (jm_getVector_0 (deref l_motionRectangles))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_motionRectangleVector)) > 0:i64)))
            local l_rectangle : i64 = (jm_get_1__hI (deref l_motionRectangleVector) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_robotHashtable : i64 = (jm_get_0 (InputRobotFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_inputTypeNameArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_robotHashtable)))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jr_alen (deref l_inputTypeNameArray))
            local l_index : i64 = 0:i64
            local jfirst_N72859 : bool = true
            loop ()
                if (not (deref jfirst_N72859))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N72859 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_inputTypeNameString : i64 = (jr_aget (deref l_inputTypeNameArray) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                local l_inputRobotInterface : i64 = (jm_get_1__hS (deref l_robotHashtable) (deref l_inputTypeNameString))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_mouseMoveToTarget_1__hO__xRectangle (deref l_inputRobotInterface) (deref l_rectangle))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (deref l_inputRobotInterface)) (TempInputRobotNames__sget_DX_NAME)) == 0:i64)))
                    (jm_mousePress_1__hU (deref l_inputRobotInterface) (InputEvent__sget_BUTTON1_MASK))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_mouseRelease_1__hU (deref l_inputRobotInterface) (InputEvent__sget_BUTTON1_MASK))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_mousePress_1__hU (deref l_inputRobotInterface) (InputEvent__sget_BUTTON2_MASK))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_mouseRelease_1__hU (deref l_inputRobotInterface) (InputEvent__sget_BUTTON2_MASK))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_mousePress_1__hU (deref l_inputRobotInterface) (InputEvent__sget_BUTTON3_MASK))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_mouseRelease_1__hU (deref l_inputRobotInterface) (InputEvent__sget_BUTTON3_MASK))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyPress_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_1))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyRelease_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_1))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyPress_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_2))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyRelease_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_2))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyPress_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_3))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyRelease_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_3))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyPress_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_4))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyRelease_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_4))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyPress_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_F1))
                    if ((deref jexc) != 0:i64)
                        break;
                    (Thread__s_sleep_1__hI 300:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_keyRelease_1__hU (deref l_inputRobotInterface) (AwtKeyEvent__sget_VK_F1))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        (TestInputForMotionRectanglesResultsWorker__uset_index this (jladd (TestInputForMotionRectanglesResultsWorker__uget_index this) 1:i64))
        (jm_remove_1__hO__xMotionRectangles (jm_getMotionRectanglesVector_0 this) (deref l_motionRectangles))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (TestInputForMotionRectanglesResultsWorker__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (TestInputForMotionRectanglesResultsWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (TestInputForMotionRectanglesResultsWorker__uget_logUtil this) (jgetf_END (TestInputForMotionRectanglesResultsWorker__uget_commonStrings this)) this (jgetf_RUN (TestInputForMotionRectanglesResultsWorker__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (TestInputForMotionRectanglesResultsWorker__uget_logUtil this) (jgetf_EXCEPTION (TestInputForMotionRectanglesResultsWorker__uget_commonStrings this)) this (jgetf_RUN (TestInputForMotionRectanglesResultsWorker__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

