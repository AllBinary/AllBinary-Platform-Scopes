# Generated Code Do Not Modify
# jpackage org.allbinary.animation
# jclass NullRotationAnimation extends RotationAnimation
global NullRotationAnimation__sinit = 0:i64
# jsig NullRotationAnimation__clinit -> i64
fn NullRotationAnimation__clinit ()
    returning i64
    if ((deref NullRotationAnimation__sinit) != 0:i64)
        return 0:i64
    NullRotationAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    return 0:i64
# jsig NullRotationAnimation__initFields i64 -> i64
fn NullRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRotationAnimation__s_createTotalAngle_3__pOIO i64 i64 i64 -> i64
fn NullRotationAnimation__s_createTotalAngle_3__pOIO (p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    (NullRotationAnimation__clinit)
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_animationBehavior : i64 = p_animationBehavior
    return (NullRotationAnimation__new_3 (deref l_angleInfo) (CircularIndexUtil__s_createInstance_1__hI (jidiv (deref l_totalAngle) (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (deref l_angleInfo))))) (deref l_animationBehavior))
# jsig NullRotationAnimation__s_createQuarter_1__pO i64 -> i64
fn NullRotationAnimation__s_createQuarter_1__pO (p_animationBehavior)
    returning i64
    let p_animationBehavior = (jI p_animationBehavior)
    (NullRotationAnimation__clinit)
    local l_animationBehavior : i64 = p_animationBehavior
    return (NullRotationAnimation__new_3 (AngleInfo__s_getInstance_1__hI (jgetf_QUARTER_TOTAL_ANGLE (AngleFactory__s_getInstance_0))) (CircularIndexUtil__s_createInstance_1__hI 4:i64) (deref l_animationBehavior))
# jsig NullRotationAnimation__init_3 i64 i64 i64 i64 -> i64
fn NullRotationAnimation__init_3 (this p_angleInfo p_circularIndexUtil p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_angleInfo = (jI p_angleInfo)
    let p_circularIndexUtil = (jI p_circularIndexUtil)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_angleInfo : i64 = p_angleInfo
    local l_circularIndexUtil : i64 = p_circularIndexUtil
    local l_animationBehavior : i64 = p_animationBehavior
    (RotationAnimation__init_3 this (deref l_angleInfo) (deref l_circularIndexUtil) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullRotationAnimation__initFields this)
    return 0:i64
# jsig NullRotationAnimation__new_3 i64 i64 i64 -> i64
fn NullRotationAnimation__new_3 (p_angleInfo p_circularIndexUtil p_animationBehavior)
    returning i64
    let p_angleInfo = (jI p_angleInfo)
    let p_circularIndexUtil = (jI p_circularIndexUtil)
    let p_animationBehavior = (jI p_animationBehavior)
    (NullRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_NullRotationAnimation) (deref jsize_NullRotationAnimation))
    (NullRotationAnimation__init_3 (deref this) p_angleInfo p_circularIndexUtil p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRotationAnimation__m_getAnimationSize_0 i64 -> i64
fn NullRotationAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

