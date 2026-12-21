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
# jclass ScreenScavangerRobot extends Object
# jfield ScreenScavangerRobot logUtil commonStrings
global ScreenScavangerRobot__sinit = 0:i64
# jsig ScreenScavangerRobot__clinit -> i64
fn ScreenScavangerRobot__clinit ()
    returning i64
    if ((deref ScreenScavangerRobot__sinit) != 0:i64)
        return 0:i64
    ScreenScavangerRobot__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ScreenScavangerRobot__initFields i64 -> i64
fn ScreenScavangerRobot__initFields (this)
    returning i64
    let this = (jI this)
    (ScreenScavangerRobot__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenScavangerRobot__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScreenScavangerRobot__init_0 i64 -> i64
fn ScreenScavangerRobot__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenScavangerRobot__initFields this)
    return 0:i64
# jsig ScreenScavangerRobot__new_0 -> i64
fn ScreenScavangerRobot__new_0 ()
    returning i64
    (ScreenScavangerRobot__clinit)
    local this : i64 = (jnew (deref jcid_ScreenScavangerRobot) (deref jsize_ScreenScavangerRobot))
    (ScreenScavangerRobot__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenScavangerRobot__m_getScreenAsBufferedImages_0 i64 -> i64
fn ScreenScavangerRobot__m_getScreenAsBufferedImages_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (ScreenScavangerRobot__uget_logUtil this) (jgetf_START (ScreenScavangerRobot__uget_commonStrings this)) this (jr_str "getScreenAsBufferedImages"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dimScreenSize : i64 = (jm_getScreenSize_0 (Toolkit__s_getDefaultToolkit_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectScreenSize : i64 = (Rectangle__new_1 (deref l_dimScreenSize))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_robotHashtable : i64 = (jm_get_0 (InputRobotFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageArray : i64 = (jr_newArray 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_inputRobotInterface : i64 = (jm_get_1__hS (deref l_robotHashtable) (jr_str "Java Robot"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_bufferedImageArray) (deref l_index) (jm_createScreenCapture_1__hO__xRectangle (deref l_inputRobotInterface) (deref l_rectScreenSize)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ScreenScavangerRobot__uget_logUtil this) (jr_str "Finish") this (jr_str "getScreenAsBufferedImages"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImageArray)

