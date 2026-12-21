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
# jclass TestInputAutomationActionWorker extends AbstractInputAutomationWorker
# jfield TestInputAutomationActionWorker logUtil sleep
global TestInputAutomationActionWorker__sinit = 0:i64
# jsig TestInputAutomationActionWorker__clinit -> i64
fn TestInputAutomationActionWorker__clinit ()
    returning i64
    if ((deref TestInputAutomationActionWorker__sinit) != 0:i64)
        return 0:i64
    TestInputAutomationActionWorker__sinit = 1:i64
    (AbstractInputAutomationWorker__clinit)
    return 0:i64
# jsig TestInputAutomationActionWorker__initFields i64 -> i64
fn TestInputAutomationActionWorker__initFields (this)
    returning i64
    let this = (jI this)
    (TestInputAutomationActionWorker__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputAutomationActionWorker__init_4 i64 i64 i64 i64 i64 -> i64
fn TestInputAutomationActionWorker__init_4 (this p_sleep p_inputAutomationActionInterface p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_sleep = (jI p_sleep)
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    local l_sleep : i64 = p_sleep
    local l_inputAutomationActionInterface : i64 = p_inputAutomationActionInterface
    local l_imageComparatorConstraintsInterface : i64 = p_imageComparatorConstraintsInterface
    local l_motionRectangleConstraintsInterface : i64 = p_motionRectangleConstraintsInterface
    (AbstractInputAutomationWorker__init_1 this (deref l_inputAutomationActionInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationActionWorker__initFields this)
    (jm_putF_3__hSOS (TestInputAutomationActionWorker__uget_logUtil this) (jr_str "BasicTestAttackWorder") this (jgetf_CONSTRUCTOR (TestInputAutomationActionWorker__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationActionWorker__uset_sleep this (deref l_sleep))
    return 0:i64
# jsig TestInputAutomationActionWorker__new_4 i64 i64 i64 i64 -> i64
fn TestInputAutomationActionWorker__new_4 (p_sleep p_inputAutomationActionInterface p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface)
    returning i64
    let p_sleep = (jI p_sleep)
    let p_inputAutomationActionInterface = (jI p_inputAutomationActionInterface)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    (TestInputAutomationActionWorker__clinit)
    local this : i64 = (jnew (deref jcid_TestInputAutomationActionWorker) (deref jsize_TestInputAutomationActionWorker))
    (TestInputAutomationActionWorker__init_4 (deref this) p_sleep p_inputAutomationActionInterface p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestInputAutomationActionWorker__m_processBetweenWorkers_0 i64 -> i64
fn TestInputAutomationActionWorker__m_processBetweenWorkers_0 (this)
    returning i64
    let this = (jI this)
    (Thread__s_sleep_1__hI 2000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputAutomationActionWorker__m_process_0 i64 -> i64
fn TestInputAutomationActionWorker__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (TestInputAutomationActionWorker__uget_logUtil this) (jgetf_START (TestInputAutomationActionWorker__uget_commonStrings this)) this (jgetf_PROCESS (TestInputAutomationActionWorker__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_get_0 (InputRobotFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputTypeNameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_inputTypeNameArray))
    local l_index : i64 = 0:i64
    local jfirst_N71592 : bool = true
    loop ()
        if (not (deref jfirst_N71592))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71592 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_inputTypeNameString : i64 = (jr_aget (deref l_inputTypeNameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_robot : i64 = (jm_get_1__hS (deref l_hashtable) (deref l_inputTypeNameString))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((TestInputAutomationActionWorker__uget_sleep this) > 0:i64)))
            (Thread__s_sleep_1__hI (TestInputAutomationActionWorker__uget_sleep this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

