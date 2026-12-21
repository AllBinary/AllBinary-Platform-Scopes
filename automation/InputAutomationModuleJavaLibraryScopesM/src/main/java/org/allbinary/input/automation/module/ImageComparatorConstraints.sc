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
# jclass ImageComparatorConstraints extends Object implements ImageComparatorConstraintsInterface
# jfield ImageComparatorConstraints logUtil avoidVector maxNonMatchingPixelDeltas doImageComparisonEveryNthFrame
global ImageComparatorConstraints__sinit = 0:i64
# jsig ImageComparatorConstraints__clinit -> i64
fn ImageComparatorConstraints__clinit ()
    returning i64
    if ((deref ImageComparatorConstraints__sinit) != 0:i64)
        return 0:i64
    ImageComparatorConstraints__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageComparatorConstraints__initFields i64 -> i64
fn ImageComparatorConstraints__initFields (this)
    returning i64
    let this = (jI this)
    (ImageComparatorConstraints__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparatorConstraints__init_1 i64 i64 -> i64
fn ImageComparatorConstraints__init_1 (this p_doImageComparisonEveryNthFrame)
    returning i64
    let this = (jI this)
    let p_doImageComparisonEveryNthFrame = (jI p_doImageComparisonEveryNthFrame)
    local l_doImageComparisonEveryNthFrame : i64 = p_doImageComparisonEveryNthFrame
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparatorConstraints__initFields this)
    (ImageComparatorConstraints__uset_doImageComparisonEveryNthFrame this (deref l_doImageComparisonEveryNthFrame))
    (jm_setAvoidVector_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparatorConstraints__new_1 i64 -> i64
fn ImageComparatorConstraints__new_1 (p_doImageComparisonEveryNthFrame)
    returning i64
    let p_doImageComparisonEveryNthFrame = (jI p_doImageComparisonEveryNthFrame)
    (ImageComparatorConstraints__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparatorConstraints) (deref jsize_ImageComparatorConstraints))
    (ImageComparatorConstraints__init_1 (deref this) p_doImageComparisonEveryNthFrame)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparatorConstraints__m_getAvoidVector_0 i64 -> i64
fn ImageComparatorConstraints__m_getAvoidVector_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparatorConstraints__uget_avoidVector this)
# jsig ImageComparatorConstraints__m_isColorAllowed_3__pIOO__xint_GPoint_Color i64 i64 i64 i64 -> i64
fn ImageComparatorConstraints__m_isColorAllowed_3__pIOO__xint_GPoint_Color (this p_frame p_point p_color)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    let p_point = (jI p_point)
    let p_color = (jI p_color)
    local l_frame : i64 = p_frame
    local l_point : i64 = p_point
    local l_color : i64 = p_color
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparatorConstraints__m_isCollisionWithAvoidRectangles_1__pO__xRectangle i64 i64 -> i64
fn ImageComparatorConstraints__m_isCollisionWithAvoidRectangles_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    local l_isCollsionWithAvoidRectangles : i64 = 0:i64
    local l_avoidVector : i64 = (jm_getAvoidVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_avoidVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69206 : bool = true
    loop ()
        if (not (deref jfirst_N69206))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69206 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_avoidRectangle : i64 = (jm_get_1__hI (deref l_avoidVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (RectangleCollisionUtil__s_isCollision_2__hOO__xRectangle_Rectangle (deref l_avoidRectangle) (deref l_rectangle)))
            l_isCollsionWithAvoidRectangles = 1:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_isCollsionWithAvoidRectangles)
# jsig ImageComparatorConstraints__m_isCollisionWithAvoidRectangles_1__pO__xGPoint i64 i64 -> i64
fn ImageComparatorConstraints__m_isCollisionWithAvoidRectangles_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    local l_isCollsionWithAvoidRectangles : i64 = 0:i64
    local l_avoidVector : i64 = (jm_getAvoidVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_avoidVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69593 : bool = true
    loop ()
        if (not (deref jfirst_N69593))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69593 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_avoidRectangle : i64 = (jm_get_1__hI (deref l_avoidVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (RectangleCollisionUtil__s_isCollision_2__hOO__xRectangle_GPoint (deref l_avoidRectangle) (deref l_point)))
            l_isCollsionWithAvoidRectangles = 1:i64
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_isCollsionWithAvoidRectangles)
# jsig ImageComparatorConstraints__m_setAvoidVector_1__pO__xBasicArrayList i64 i64 -> i64
fn ImageComparatorConstraints__m_setAvoidVector_1__pO__xBasicArrayList (this p_avoidVector)
    returning i64
    let this = (jI this)
    let p_avoidVector = (jI p_avoidVector)
    local l_avoidVector : i64 = p_avoidVector
    (ImageComparatorConstraints__uset_avoidVector this (deref l_avoidVector))
    return 0:i64
# jsig ImageComparatorConstraints__m_getMaxNonMatchingPixelDeltas_0 i64 -> i64
fn ImageComparatorConstraints__m_getMaxNonMatchingPixelDeltas_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparatorConstraints__uget_maxNonMatchingPixelDeltas this)
# jsig ImageComparatorConstraints__m_setMaxNonMatchingPixelDeltas_1__pI i64 i64 -> i64
fn ImageComparatorConstraints__m_setMaxNonMatchingPixelDeltas_1__pI (this p_maxNonMatchingPixelDeltas)
    returning i64
    let this = (jI this)
    let p_maxNonMatchingPixelDeltas = (jI p_maxNonMatchingPixelDeltas)
    local l_maxNonMatchingPixelDeltas : i64 = p_maxNonMatchingPixelDeltas
    (ImageComparatorConstraints__uset_maxNonMatchingPixelDeltas this (deref l_maxNonMatchingPixelDeltas))
    return 0:i64
# jsig ImageComparatorConstraints__m_isFrameAllowed_1__pI i64 i64 -> i64
fn ImageComparatorConstraints__m_isFrameAllowed_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_remainder : i64 = (jirem (ji ((deref l_frame) + 1:i64)) (ImageComparatorConstraints__uget_doImageComparisonEveryNthFrame this))
    (jm_putF_3__hSOS (ImageComparatorConstraints__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str " Frame: ") (jr_strOfLong (deref l_frame))) (jr_str " remainder: ")) (jr_strOfLong (deref l_remainder))) (jr_str " this.doImageComparisonEveryNthFrame: ")) (jr_strOfLong (ImageComparatorConstraints__uget_doImageComparisonEveryNthFrame this))) this (jr_str "isCollisionWithAvoidRectangles"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_remainder) == 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig ImageComparatorConstraints__m_isImageValid_1__pO__xBufferedImage i64 i64 -> i64
fn ImageComparatorConstraints__m_isImageValid_1__pO__xBufferedImage (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparatorConstraints__m_log_0 i64 -> i64
fn ImageComparatorConstraints__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_avoidVector : i64 = (jm_getAvoidVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_avoidVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70466 : bool = true
    loop ()
        if (not (deref jfirst_N70466))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70466 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_avoidRectangle : i64 = (jm_get_1__hI (deref l_avoidVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImageComparatorConstraints__uget_logUtil this) (jr_concat (jr_str "Avoid Rectangle: ") (jr_strOf (deref l_avoidRectangle))) this (jr_str "log"))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

