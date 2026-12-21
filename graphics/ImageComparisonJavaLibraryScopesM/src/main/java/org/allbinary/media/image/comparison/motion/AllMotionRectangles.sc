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
# jclass AllMotionRectangles extends MotionRectangles
global AllMotionRectangles__sinit = 0:i64
global AllMotionRectangles__sv_NAME = 0:i64
# jsig AllMotionRectangles__sget_NAME -> i64
fn AllMotionRectangles__sget_NAME ()
    returning i64
    (AllMotionRectangles__clinit)
    return (deref AllMotionRectangles__sv_NAME)
# jsig AllMotionRectangles__sset_NAME i64 -> i64
fn AllMotionRectangles__sset_NAME (v)
    returning i64
    let v = (jI v)
    (AllMotionRectangles__clinit)
    AllMotionRectangles__sv_NAME = v
    return v
# jsig AllMotionRectangles__clinit -> i64
fn AllMotionRectangles__clinit ()
    returning i64
    if ((deref AllMotionRectangles__sinit) != 0:i64)
        return 0:i64
    AllMotionRectangles__sinit = 1:i64
    (MotionRectangles__clinit)
    AllMotionRectangles__sv_NAME = (jr_str "allMotionRectangles_")
    return 0:i64
# jsig AllMotionRectangles__initFields i64 -> i64
fn AllMotionRectangles__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllMotionRectangles__init_1 i64 i64 -> i64
fn AllMotionRectangles__init_1 (this p_imageComparisonResult)
    returning i64
    let this = (jI this)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    local l_imageComparisonResult : i64 = p_imageComparisonResult
    (MotionRectangles__init_2 this (AllMotionRectangles__uget_NAME this) (deref l_imageComparisonResult))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllMotionRectangles__initFields this)
    (jm_createMotionRectangles_1__hO__xImageComparisonResult this (deref l_imageComparisonResult))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllMotionRectangles__new_1 i64 -> i64
fn AllMotionRectangles__new_1 (p_imageComparisonResult)
    returning i64
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    (AllMotionRectangles__clinit)
    local this : i64 = (jnew (deref jcid_AllMotionRectangles) (deref jsize_AllMotionRectangles))
    (AllMotionRectangles__init_1 (deref this) p_imageComparisonResult)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllMotionRectangles__m_createMotionRectangles_1__pO__xImageComparisonResult i64 i64 -> i64
fn AllMotionRectangles__m_createMotionRectangles_1__pO__xImageComparisonResult (this p_imageComparisonInfo)
    returning i64
    let this = (jI this)
    let p_imageComparisonInfo = (jI p_imageComparisonInfo)
    local l_imageComparisonInfo : i64 = p_imageComparisonInfo
    local l_vector : i64 = (jm_getNonMatchingPixelVector_0 (deref l_imageComparisonInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67955 : bool = true
    loop ()
        if (not (deref jfirst_N67955))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67955 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_pixelDelta : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addPixelDeltaToAMotionRectangle_1__hO__xPixelDelta this (deref l_pixelDelta))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllMotionRectangles__m_addPixelDeltaToExistingMotionRectangle_1__pO__xPixelDelta i64 i64 -> i64
fn AllMotionRectangles__m_addPixelDeltaToExistingMotionRectangle_1__pO__xPixelDelta (this p_pixelDelta)
    returning i64
    let this = (jI this)
    let p_pixelDelta = (jI p_pixelDelta)
    local l_pixelDelta : i64 = p_pixelDelta
    local l_vector : i64 = (jm_getVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68272 : bool = true
    loop ()
        if (not (deref jfirst_N68272))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68272 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_motionRectangle : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (AllMotionRectangles__u_shouldPixelDeltaPartOfMotionRectangle_2__hOO__xMotionRectangle_PixelDelta this (deref l_motionRectangle) (deref l_pixelDelta)))
            local l_newWidth : i64 = (ji ((jm_getX_0 (jm_getPoint_0 (deref l_pixelDelta))) - (jgetf_x (jm_getRectangle_0 (deref l_motionRectangle)))))
            if ((deref jexc) != 0:i64)
                break;
            local l_newHeight : i64 = (ji ((jm_getY_0 (jm_getPoint_0 (deref l_pixelDelta))) - (jgetf_y (jm_getRectangle_0 (deref l_motionRectangle)))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_newWidth) < (jgetf_width (jm_getRectangle_0 (deref l_motionRectangle))))))
                l_newWidth = (jgetf_width (jm_getRectangle_0 (deref l_motionRectangle)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((deref l_newHeight) < (jgetf_height (jm_getRectangle_0 (deref l_motionRectangle))))))
                l_newHeight = (jgetf_height (jm_getRectangle_0 (deref l_motionRectangle)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_setSize_2__hII (jm_getRectangle_0 (deref l_motionRectangle)) (deref l_newWidth) (deref l_newHeight))
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllMotionRectangles__m_addPixelDeltaToAMotionRectangle_1__pO__xPixelDelta i64 i64 -> i64
fn AllMotionRectangles__m_addPixelDeltaToAMotionRectangle_1__pO__xPixelDelta (this p_pixelDelta)
    returning i64
    let this = (jI this)
    let p_pixelDelta = (jI p_pixelDelta)
    local l_pixelDelta : i64 = p_pixelDelta
    if (jt (jnot (AllMotionRectangles__u_addPixelDeltaToExistingMotionRectangle_1__hO__xPixelDelta this (deref l_pixelDelta))))
        local l_newRectangle : i64 = (Rectangle__new_4 (jm_getX_0 (jm_getPoint_0 (deref l_pixelDelta))) (jm_getY_0 (jm_getPoint_0 (deref l_pixelDelta))) 1:i64 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_motionRectangle : i64 = (MotionRectangle__new_1 (deref l_newRectangle))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xPixelDelta (jm_getPixelDeltaVector_0 (deref l_motionRectangle)) (deref l_pixelDelta))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xMotionRectangle (jm_getVector_0 this) (deref l_motionRectangle))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllMotionRectangles__m_shouldPixelDeltaPartOfMotionRectangle_2__pOO__xMotionRectangle_PixelDelta i64 i64 i64 -> i64
fn AllMotionRectangles__m_shouldPixelDeltaPartOfMotionRectangle_2__pOO__xMotionRectangle_PixelDelta (this p_motionRectangle p_pixelDelta)
    returning i64
    let this = (jI this)
    let p_motionRectangle = (jI p_motionRectangle)
    let p_pixelDelta = (jI p_pixelDelta)
    local l_motionRectangle : i64 = p_motionRectangle
    local l_pixelDelta : i64 = p_pixelDelta
    local l_isPixelLeftOfTheRectangle : i64 = 0:i64
    if (jt (jb ((jgetf_y (jm_getRectangle_0 (deref l_motionRectangle))) > (jm_getY_0 (jm_getPoint_0 (deref l_pixelDelta))))))
        (jthrow (Exception__new_1 (jr_str "PixelAboveTheRectangle")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jgetf_x (jm_getRectangle_0 (deref l_motionRectangle))) > (jm_getX_0 (jm_getPoint_0 (deref l_pixelDelta))))))
        l_isPixelLeftOfTheRectangle = 1:i64
        _;
    if (jt (jnot (deref l_isPixelLeftOfTheRectangle)))
        return (jm_isPixelDeltaLikelyPartOfMotionRectangle_2__hOO__xMotionRectangle_PixelDelta this (deref l_motionRectangle) (deref l_pixelDelta))
    return 0:i64
# jsig AllMotionRectangles__m_isPixelDeltaLikelyPartOfMotionRectangle_2__pOO__xMotionRectangle_PixelDelta i64 i64 i64 -> i64
fn AllMotionRectangles__m_isPixelDeltaLikelyPartOfMotionRectangle_2__pOO__xMotionRectangle_PixelDelta (this p_motionRectangle p_pixelDelta)
    returning i64
    let this = (jI this)
    let p_motionRectangle = (jI p_motionRectangle)
    let p_pixelDelta = (jI p_pixelDelta)
    local l_motionRectangle : i64 = p_motionRectangle
    local l_pixelDelta : i64 = p_pixelDelta
    local l_maxX : i64 = (ji ((jgetf_x (jm_getRectangle_0 (deref l_motionRectangle))) + (jgetf_width (jm_getRectangle_0 (deref l_motionRectangle)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_maxY : i64 = (ji ((jgetf_y (jm_getRectangle_0 (deref l_motionRectangle))) + (jgetf_height (jm_getRectangle_0 (deref l_motionRectangle)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_horizontalDistance : i64 = (ji ((jm_getX_0 (jm_getPoint_0 (deref l_pixelDelta))) - (deref l_maxX)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_verticalDistance : i64 = (ji ((jm_getY_0 (jm_getPoint_0 (deref l_pixelDelta))) - (deref l_maxY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_horizontalDistance) < (AllMotionRectangles__uget_MAX_PIXEL_DISTANCE_THRESHOLD this)))) and (jt (jb ((deref l_verticalDistance) < (AllMotionRectangles__uget_MAX_PIXEL_DISTANCE_THRESHOLD this)))))))
        return 1:i64
    return 0:i64

