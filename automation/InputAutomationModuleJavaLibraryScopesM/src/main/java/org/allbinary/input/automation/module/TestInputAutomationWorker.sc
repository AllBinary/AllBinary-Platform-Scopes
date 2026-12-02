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
# jclass TestInputAutomationWorker extends Object
# jfield TestInputAutomationWorker captureWorker imageComparisonWorker motionRectanglesWorker changedPixelsImageComparisonResultsWorker saveMotionRectanglesAsImagesWorker moveMouseToFirstMotionRectanglesResultsWorker
global TestInputAutomationWorker__sinit = 0:i64
# jsig TestInputAutomationWorker__clinit -> i64
fn TestInputAutomationWorker__clinit ()
    returning i64
    if ((deref TestInputAutomationWorker__sinit) != 0:i64)
        return 0:i64
    TestInputAutomationWorker__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TestInputAutomationWorker__initFields i64 -> i64
fn TestInputAutomationWorker__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestInputAutomationWorker__init_0 i64 -> i64
fn TestInputAutomationWorker__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationWorker__initFields this)
    (TestInputAutomationWorker__uset_captureWorker this (ScreenCaptureImagesWorker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationWorker__uset_changedPixelsImageComparisonResultsWorker this (SaveImageComparisonWorker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationWorker__uset_saveMotionRectanglesAsImagesWorker this (SaveMotionRectanglesResultsWorker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestInputAutomationWorker__uset_moveMouseToFirstMotionRectanglesResultsWorker this (TestInputForMotionRectanglesResultsWorker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (TestInputAutomationWorker__uget_motionRectanglesWorker this) (TestInputAutomationWorker__uget_saveMotionRectanglesAsImagesWorker this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (TestInputAutomationWorker__uget_motionRectanglesWorker this) (TestInputAutomationWorker__uget_moveMouseToFirstMotionRectanglesResultsWorker this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (TestInputAutomationWorker__uget_imageComparisonWorker this) (TestInputAutomationWorker__uget_changedPixelsImageComparisonResultsWorker this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (TestInputAutomationWorker__uget_imageComparisonWorker this) (TestInputAutomationWorker__uget_motionRectanglesWorker this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (TestInputAutomationWorker__uget_captureWorker this) (TestInputAutomationWorker__uget_imageComparisonWorker this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TestInputAutomationWorker__new_0 -> i64
fn TestInputAutomationWorker__new_0 ()
    returning i64
    (TestInputAutomationWorker__clinit)
    local this : i64 = (jnew (deref jcid_TestInputAutomationWorker) (deref jsize_TestInputAutomationWorker))
    (TestInputAutomationWorker__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

