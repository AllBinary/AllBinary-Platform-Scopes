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
# jclass ConsolidateMotionRectangles extends MotionRectangles
# jfield ConsolidateMotionRectangles logUtil
global ConsolidateMotionRectangles__sinit = 0:i64
global ConsolidateMotionRectangles__sv_NAME = 0:i64
# jsig ConsolidateMotionRectangles__sget_NAME -> i64
fn ConsolidateMotionRectangles__sget_NAME ()
    returning i64
    (ConsolidateMotionRectangles__clinit)
    return (deref ConsolidateMotionRectangles__sv_NAME)
# jsig ConsolidateMotionRectangles__sset_NAME i64 -> i64
fn ConsolidateMotionRectangles__sset_NAME (v)
    returning i64
    let v = (jI v)
    (ConsolidateMotionRectangles__clinit)
    ConsolidateMotionRectangles__sv_NAME = v
    return v
# jsig ConsolidateMotionRectangles__clinit -> i64
fn ConsolidateMotionRectangles__clinit ()
    returning i64
    if ((deref ConsolidateMotionRectangles__sinit) != 0:i64)
        return 0:i64
    ConsolidateMotionRectangles__sinit = 1:i64
    (MotionRectangles__clinit)
    ConsolidateMotionRectangles__sv_NAME = (jr_str "consolidatedMotionRectangles_")
    return 0:i64
# jsig ConsolidateMotionRectangles__initFields i64 -> i64
fn ConsolidateMotionRectangles__initFields (this)
    returning i64
    let this = (jI this)
    (ConsolidateMotionRectangles__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConsolidateMotionRectangles__init_1 i64 i64 -> i64
fn ConsolidateMotionRectangles__init_1 (this p_motionRectangles)
    returning i64
    let this = (jI this)
    let p_motionRectangles = (jI p_motionRectangles)
    local l_motionRectangles : i64 = p_motionRectangles
    (MotionRectangles__init_2 this (ConsolidateMotionRectangles__uget_NAME this) (jm_getImageComparisonResult_0 (deref l_motionRectangles)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ConsolidateMotionRectangles__initFields this)
    local l_vector : i64 = (jm_getVector_0 (deref l_motionRectangles))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69146 : bool = true
    loop ()
        if (not (deref jfirst_N69146))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69146 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_motionRectangle : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_vector) (jm_clone_0 (deref l_motionRectangle)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_consolidateMotionRectangles_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConsolidateMotionRectangles__new_1 i64 -> i64
fn ConsolidateMotionRectangles__new_1 (p_motionRectangles)
    returning i64
    let p_motionRectangles = (jI p_motionRectangles)
    (ConsolidateMotionRectangles__clinit)
    local this : i64 = (jnew (deref jcid_ConsolidateMotionRectangles) (deref jsize_ConsolidateMotionRectangles))
    (ConsolidateMotionRectangles__init_1 (deref this) p_motionRectangles)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ConsolidateMotionRectangles__m_consolidateMotionRectangles_0 i64 -> i64
fn ConsolidateMotionRectangles__m_consolidateMotionRectangles_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (jm_getVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ConsolidateMotionRectangles__uget_logUtil this) (jr_concat (jr_str "Start - Size Before: ") (jr_strOfLong (jm_size_0 (deref l_vector)))) this (jr_str "consolidateMotionRectangleConstraints"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_removeVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69588 : bool = true
    loop ()
        if (not (deref jfirst_N69588))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69588 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_motionRectangle : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = (ji ((deref l_index) + 1:i64))
        local jfirst_N69662 : bool = true
        loop ()
            if (not (deref jfirst_N69662))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N69662 = false
            if (not (jt (jb ((deref l_i) < (jm_size_0 (deref l_vector))))))
                break;
            local l_motionRectangle2 : i64 = (jm_get_1__hI (deref l_vector) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_rectangle : i64 = (jm_getRectangle_0 (deref l_motionRectangle))
            if ((deref jexc) != 0:i64)
                break;
            local l_rectangle2 : i64 = (jm_getRectangle_0 (deref l_motionRectangle2))
            if ((deref jexc) != 0:i64)
                break;
            local l_x2 : i64 = (ji ((jgetf_x (deref l_rectangle)) + (jgetf_width (deref l_rectangle))))
            local l_y2 : i64 = (ji ((jgetf_y (deref l_rectangle)) + (jgetf_height (deref l_rectangle))))
            local l_rightX : i64 = (ji ((jgetf_x (deref l_rectangle2)) + (jgetf_width (deref l_rectangle2))))
            local l_bottomY : i64 = (ji ((jgetf_y (deref l_rectangle2)) + (jgetf_height (deref l_rectangle2))))
            if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jgetf_x (deref l_rectangle)) <= (jgetf_x (deref l_rectangle2))))) and (jt (jb ((jgetf_y (deref l_rectangle)) <= (jgetf_y (deref l_rectangle2)))))))) and (jt (jb ((deref l_x2) >= (deref l_rightX))))))) and (jt (jb ((deref l_y2) >= (deref l_bottomY)))))))
                (jm_add_1__hO__xMotionRectangle (deref l_removeVector) (deref l_motionRectangle2))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xBasicArrayList this (deref l_removeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConsolidateMotionRectangles__m_remove_1__pO__xBasicArrayList i64 i64 -> i64
fn ConsolidateMotionRectangles__m_remove_1__pO__xBasicArrayList (this p_removeVector)
    returning i64
    let this = (jI this)
    let p_removeVector = (jI p_removeVector)
    local l_removeVector : i64 = p_removeVector
    local l_vector : i64 = (jm_getVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_removeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70542 : bool = true
    loop ()
        if (not (deref jfirst_N70542))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70542 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_remove_1__hU (deref l_vector) (jm_get_1__hI (deref l_removeVector) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

