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
# jpackage org.allbinary.media.image.comparison
# jclass ImageComparator extends Object
# jfield ImageComparator imageComparatorConstraintsInterface
global ImageComparator__sinit = 0:i64
# jsig ImageComparator__clinit -> i64
fn ImageComparator__clinit ()
    returning i64
    if ((deref ImageComparator__sinit) != 0:i64)
        return 0:i64
    ImageComparator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageComparator__initFields i64 -> i64
fn ImageComparator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageComparator__init_1 i64 i64 -> i64
fn ImageComparator__init_1 (this p_imageComparatorConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    local l_imageComparatorConstraintsInterface : i64 = p_imageComparatorConstraintsInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparator__initFields this)
    (ImageComparator__uset_imageComparatorConstraintsInterface this (deref l_imageComparatorConstraintsInterface))
    return 0:i64
# jsig ImageComparator__new_1 i64 -> i64
fn ImageComparator__new_1 (p_imageComparatorConstraintsInterface)
    returning i64
    let p_imageComparatorConstraintsInterface = (jI p_imageComparatorConstraintsInterface)
    (ImageComparator__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparator) (deref jsize_ImageComparator))
    (ImageComparator__init_1 (deref this) p_imageComparatorConstraintsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparator__m_process_2__pOO__xImageComparisonResult_GPoint i64 i64 i64 -> i64
fn ImageComparator__m_process_2__pOO__xImageComparisonResult_GPoint (this p_imageComparisonInfo p_point)
    returning i64
    let this = (jI this)
    let p_imageComparisonInfo = (jI p_imageComparisonInfo)
    let p_point = (jI p_point)
    local l_imageComparisonInfo : i64 = p_imageComparisonInfo
    local l_point : i64 = p_point
    local l_isCollsionWithAvoidRectangles : i64 = (jm_isCollisionWithAvoidRectangles_1__hO__xGPoint (ImageComparator__uget_imageComparatorConstraintsInterface this) (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (deref l_isCollsionWithAvoidRectangles)))
        local l_rgb1 : i64 = (jm_getRGB_2__hII (jr_aget (jm_getBufferedImages_0 (deref l_imageComparisonInfo)) 0:i64) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rgb2 : i64 = (jm_getRGB_2__hII (jr_aget (jm_getBufferedImages_0 (deref l_imageComparisonInfo)) 1:i64) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_automaticCacheInterface : i64 = (ColorCacheFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_colorInteger : i64 = (Integer__s_valueOf_1__hI (deref l_rgb1))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_colorCacheable : i64 = (jm_get_1__hO__xInteger (deref l_automaticCacheInterface) (deref l_colorInteger))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_color : i64 = (jm_getColor_0 (deref l_colorCacheable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_colorInteger2 : i64 = (Integer__s_valueOf_1__hI (deref l_rgb2))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_colorCacheable2 : i64 = (jm_get_1__hO__xInteger (deref l_automaticCacheInterface) (deref l_colorInteger))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_color2 : i64 = (jm_getColor_0 (deref l_colorCacheable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jm_isColorAllowed_3__hIOO__xint_GPoint_Color (ImageComparator__uget_imageComparatorConstraintsInterface this) 0:i64 (deref l_point) (deref l_color))) or (jt (jm_isColorAllowed_3__hIOO__xint_GPoint_Color (ImageComparator__uget_imageComparatorConstraintsInterface this) 1:i64 (deref l_point) (deref l_color2))))))
            if (jt (jb ((jr_iabs (ji ((deref l_rgb1) - (deref l_rgb2)))) <= (jm_getTolerance_0 (deref l_imageComparisonInfo)))))
                (jsetf_pixelsThatMatch (deref l_imageComparisonInfo) (ji ((jgetf_pixelsThatMatch (deref l_imageComparisonInfo)) + 1:i64)))
                _;
            else
                (jm_add_1__hU (deref l_imageComparisonInfo) (PixelDeltaFactory__s_getInstance_4__hIIII (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)) (deref l_rgb1) (deref l_rgb2)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    else
        (jsetf_pixelsIgnored (deref l_imageComparisonInfo) (ji ((jgetf_pixelsIgnored (deref l_imageComparisonInfo)) + 1:i64)))
        _;
    return 0:i64
# jsig ImageComparator__m_compare_5__pOOOOI__xBufferedImage_BufferedImage_Long_Long_int i64 i64 i64 i64 i64 i64 -> i64
fn ImageComparator__m_compare_5__pOOOOI__xBufferedImage_BufferedImage_Long_Long_int (this p_bufferedImage1 p_bufferedImage2 p_frameOne p_frameTwo p_tolerance)
    returning i64
    let this = (jI this)
    let p_bufferedImage1 = (jI p_bufferedImage1)
    let p_bufferedImage2 = (jI p_bufferedImage2)
    let p_frameOne = (jI p_frameOne)
    let p_frameTwo = (jI p_frameTwo)
    let p_tolerance = (jI p_tolerance)
    local l_bufferedImage1 : i64 = p_bufferedImage1
    local l_bufferedImage2 : i64 = p_bufferedImage2
    local l_frameOne : i64 = p_frameOne
    local l_frameTwo : i64 = p_frameTwo
    local l_tolerance : i64 = p_tolerance
    return (jm_compare_6__hOOOOIS__xBufferedImage_BufferedImage_Long_Long_int_String this (deref l_bufferedImage1) (deref l_bufferedImage2) (deref l_frameOne) (deref l_frameTwo) (deref l_tolerance) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig ImageComparator__m_compare_6__pOOOOIS__xBufferedImage_BufferedImage_Long_Long_int_String i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageComparator__m_compare_6__pOOOOIS__xBufferedImage_BufferedImage_Long_Long_int_String (this p_bufferedImage1 p_bufferedImage2 p_frameOne p_frameTwo p_tolerance p_name)
    returning i64
    let this = (jI this)
    let p_bufferedImage1 = (jI p_bufferedImage1)
    let p_bufferedImage2 = (jI p_bufferedImage2)
    let p_frameOne = (jI p_frameOne)
    let p_frameTwo = (jI p_frameTwo)
    let p_tolerance = (jI p_tolerance)
    let p_name = (jI p_name)
    local l_bufferedImage1 : i64 = p_bufferedImage1
    local l_bufferedImage2 : i64 = p_bufferedImage2
    local l_frameOne : i64 = p_frameOne
    local l_frameTwo : i64 = p_frameTwo
    local l_tolerance : i64 = p_tolerance
    local l_name : i64 = p_name
    if (jt (jb ((jt (jb ((deref l_bufferedImage1) == 0:i64))) or (jt (jb ((deref l_bufferedImage2) == 0:i64))))))
        (jthrow (Exception__new_1 (jr_str "Input images must not be null.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_imageComparisonInfo : i64 = (ImageComparisonResult__new_6 (deref l_name) (deref l_bufferedImage1) (deref l_bufferedImage2) (deref l_frameOne) (deref l_frameTwo) (deref l_tolerance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_indexY : i64 = 0:i64
    local jfirst_N70214 : bool = true
    loop ()
        if (not (deref jfirst_N70214))
            l_indexY = (ji ((deref l_indexY) + 1:i64))
            _;
        jfirst_N70214 = false
        if (not (jt (jb ((deref l_indexY) < (jgetf_imageHeight (deref l_imageComparisonInfo))))))
            break;
        local l_indexX : i64 = 0:i64
        local jfirst_N70222 : bool = true
        loop ()
            if (not (deref jfirst_N70222))
                l_indexX = (ji ((deref l_indexX) + 1:i64))
                _;
            jfirst_N70222 = false
            if (not (jt (jb ((deref l_indexX) < (jgetf_imageWidth (deref l_imageComparisonInfo))))))
                break;
            (jm_process_2__hOU this (deref l_imageComparisonInfo) (jm_createXY_2__hII (PointFactory__s_getInstance_0) (deref l_indexX) (deref l_indexY)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_size_0 (jm_getNonMatchingPixelVector_0 (deref l_imageComparisonInfo))) > (jm_getMaxNonMatchingPixelDeltas_0 (ImageComparator__uget_imageComparatorConstraintsInterface this)))))
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageComparisonInfo)

