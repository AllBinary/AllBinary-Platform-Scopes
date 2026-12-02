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
# jpackage org.allbinary.math
# jclass FrameUtil extends Object
global FrameUtil__sinit = 0:i64
global FrameUtil__sv_instance = 0:i64
# jsig FrameUtil__sget_instance -> i64
fn FrameUtil__sget_instance ()
    returning i64
    (FrameUtil__clinit)
    return (deref FrameUtil__sv_instance)
# jsig FrameUtil__sset_instance i64 -> i64
fn FrameUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FrameUtil__clinit)
    FrameUtil__sv_instance = v
    return v
# jsig FrameUtil__clinit -> i64
fn FrameUtil__clinit ()
    returning i64
    if ((deref FrameUtil__sinit) != 0:i64)
        return 0:i64
    FrameUtil__sinit = 1:i64
    (Object__clinit)
    FrameUtil__sv_instance = (FrameUtil__new_0)
    return 0:i64
# jsig FrameUtil__initFields i64 -> i64
fn FrameUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FrameUtil__s_getInstance_0 -> i64
fn FrameUtil__s_getInstance_0 ()
    returning i64
    (FrameUtil__clinit)
    return (FrameUtil__sget_instance)
# jsig FrameUtil__init_0 i64 -> i64
fn FrameUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FrameUtil__initFields this)
    return 0:i64
# jsig FrameUtil__new_0 -> i64
fn FrameUtil__new_0 ()
    returning i64
    (FrameUtil__clinit)
    local this : i64 = (jnew (deref jcid_FrameUtil) (deref jsize_FrameUtil))
    (FrameUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FrameUtil__m_getFrameForAngle_2__pII i64 i64 i64 -> i64
fn FrameUtil__m_getFrameForAngle_2__pII (this p_angle p_angleIncrement)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    let p_angleIncrement = (jI p_angleIncrement)
    local l_angle : i64 = p_angle
    local l_angleIncrement : i64 = p_angleIncrement
    return (jidiv (jm_adjustAngleToFrameAngle_1__hI this (deref l_angle)) (deref l_angleIncrement))
# jsig FrameUtil__m_getFrameAngle_2__pII i64 i64 i64 -> i64
fn FrameUtil__m_getFrameAngle_2__pII (this p_frame p_angleIncrement)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    let p_angleIncrement = (jI p_angleIncrement)
    local l_frame : i64 = p_frame
    local l_angleIncrement : i64 = p_angleIncrement
    local l_frameAngle : i64 = (ji ((ji ((deref l_angleIncrement) * (deref l_frame))) - 90:i64))
    return (jm_adjustAngleToFrameAngle_1__hI this (deref l_frameAngle))
# jsig FrameUtil__m_adjustAngleToFrameAngle_1__pI i64 i64 -> i64
fn FrameUtil__m_adjustAngleToFrameAngle_1__pI (this p_currentAngle)
    returning i64
    let this = (jI this)
    let p_currentAngle = (jI p_currentAngle)
    local l_currentAngle : i64 = p_currentAngle
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_currentAngle) > 359:i64)))
        l_currentAngle = (ji ((deref l_currentAngle) - (jgetf_TOTAL_ANGLE (deref l_angleFactory))))
        loop ()
            if (jt (jb ((deref l_currentAngle) > 359:i64)))
                l_currentAngle = (ji ((deref l_currentAngle) - (jgetf_TOTAL_ANGLE (deref l_angleFactory))))
                repeat;
            else
                break;
        _;
    if (jt (jb ((deref l_currentAngle) < 0:i64)))
        l_currentAngle = (ji ((deref l_currentAngle) + (jgetf_TOTAL_ANGLE (deref l_angleFactory))))
        loop ()
            if (jt (jb ((deref l_currentAngle) < 0:i64)))
                l_currentAngle = (ji ((deref l_currentAngle) + (jgetf_TOTAL_ANGLE (deref l_angleFactory))))
                repeat;
            else
                break;
        _;
    return (deref l_currentAngle)

