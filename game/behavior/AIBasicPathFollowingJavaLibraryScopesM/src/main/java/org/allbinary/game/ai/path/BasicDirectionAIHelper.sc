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
# jpackage org.allbinary.game.ai.path
# jclass BasicDirectionAIHelper extends Object
# jfield BasicDirectionAIHelper name angleInfo
global BasicDirectionAIHelper__sinit = 0:i64
# jsig BasicDirectionAIHelper__clinit -> i64
fn BasicDirectionAIHelper__clinit ()
    returning i64
    if ((deref BasicDirectionAIHelper__sinit) != 0:i64)
        return 0:i64
    BasicDirectionAIHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicDirectionAIHelper__initFields i64 -> i64
fn BasicDirectionAIHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicDirectionAIHelper__init_2 i64 i64 i64 -> i64
fn BasicDirectionAIHelper__init_2 (this p_name p_angleInfo)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_angleInfo = (jI p_angleInfo)
    local l_name : i64 = p_name
    local l_angleInfo : i64 = p_angleInfo
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicDirectionAIHelper__initFields this)
    (BasicDirectionAIHelper__uset_name this (deref l_name))
    (BasicDirectionAIHelper__uset_angleInfo this (deref l_angleInfo))
    return 0:i64
# jsig BasicDirectionAIHelper__new_2 i64 i64 -> i64
fn BasicDirectionAIHelper__new_2 (p_name p_angleInfo)
    returning i64
    let p_name = (jI p_name)
    let p_angleInfo = (jI p_angleInfo)
    (BasicDirectionAIHelper__clinit)
    local this : i64 = (jnew (deref jcid_BasicDirectionAIHelper) (deref jsize_BasicDirectionAIHelper))
    (BasicDirectionAIHelper__init_2 (deref this) p_name p_angleInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicDirectionAIHelper__m_turnAI_1__pI i64 i64 -> i64
fn BasicDirectionAIHelper__m_turnAI_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_keyDirection : i64 = -1:i64
    local l_directionAngle : i64 = (jm_getFrameAngle_1__hI (jm_getAngleIncrementInfo_0 (BasicDirectionAIHelper__uget_angleInfo this)) (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = (jm_getAngle_0 (BasicDirectionAIHelper__uget_angleInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_degrees : i64 = (jr_iabs (ji ((deref l_directionAngle) - (deref l_angle))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_degrees) < 180:i64)))
        if (jt (jb ((deref l_angle) > (deref l_directionAngle))))
            l_keyDirection = (Canvas__sget_LEFT)
            _;
        else
            if (jt (jb ((deref l_angle) < (deref l_directionAngle))))
                l_keyDirection = (Canvas__sget_RIGHT)
                _;
            _;
        _;
    else
        if (jt (jb ((deref l_angle) > (deref l_directionAngle))))
            l_keyDirection = (Canvas__sget_RIGHT)
            _;
        else
            if (jt (jb ((deref l_angle) < (deref l_directionAngle))))
                l_keyDirection = (Canvas__sget_LEFT)
                _;
            _;
        _;
    return (deref l_keyDirection)
# jsig BasicDirectionAIHelper__m_getAIKeyPressed_1__pO__xInteger i64 i64 -> i64
fn BasicDirectionAIHelper__m_getAIKeyPressed_1__pO__xInteger (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_angle : i64 = (jr_i16 (jm_getFrameAngle_1__hI (jm_getAngleIncrementInfo_0 (BasicDirectionAIHelper__uget_angleInfo this)) (jm_intValue_0 (deref l_frame))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getAngle_0 (BasicDirectionAIHelper__uget_angleInfo this)) != (deref l_angle))))
        return (jm_turnAI_1__hI this (jm_intValue_0 (deref l_frame)))
    else
        return (Canvas__sget_UP)
# jsig BasicDirectionAIHelper__m_getAIKeyPressedFromDirection_1__pO__xDirection i64 i64 -> i64
fn BasicDirectionAIHelper__m_getAIKeyPressedFromDirection_1__pO__xDirection (this p_geographicMapDirectionData)
    returning i64
    let this = (jI this)
    let p_geographicMapDirectionData = (jI p_geographicMapDirectionData)
    local l_geographicMapDirectionData : i64 = p_geographicMapDirectionData
    local l_keyDirection : i64 = -1:i64
    local l_angleIncrementInfo : i64 = (jm_getAngleIncrementInfo_0 (BasicDirectionAIHelper__uget_angleInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapDirectionData) == (jgetf_DOWN (deref l_directionFactory)))))
        l_keyDirection = (jm_getAIKeyPressed_1__hU this (jgetf_DOWN_FRAME (deref l_angleIncrementInfo)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_geographicMapDirectionData) == (jgetf_UP (deref l_directionFactory)))))
            l_keyDirection = (jm_getAIKeyPressed_1__hU this (jgetf_UP_FRAME (deref l_angleIncrementInfo)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_geographicMapDirectionData) == (jgetf_LEFT (deref l_directionFactory)))))
                l_keyDirection = (jm_getAIKeyPressed_1__hU this (jgetf_LEFT_FRAME (deref l_angleIncrementInfo)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((deref l_geographicMapDirectionData) == (jgetf_RIGHT (deref l_directionFactory)))))
                    l_keyDirection = (jm_getAIKeyPressed_1__hU this (jgetf_RIGHT_FRAME (deref l_angleIncrementInfo)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    return (deref l_keyDirection)
# jsig BasicDirectionAIHelper__m_getAngleInfoP_0 i64 -> i64
fn BasicDirectionAIHelper__m_getAngleInfoP_0 (this)
    returning i64
    let this = (jI this)
    return (BasicDirectionAIHelper__uget_angleInfo this)
# jsig BasicDirectionAIHelper__m_getName_0 i64 -> i64
fn BasicDirectionAIHelper__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicDirectionAIHelper__uget_name this)

