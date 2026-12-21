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
# jclass ImageComparisonResult extends Object
# jfield ImageComparisonResult logUtil commonStrings bufferedImages name isSameHeight isSameWidth imageHeight imageWidth nonMatchingPixelVector frameOne frameTwo pixelsThatMatch pixelsIgnored tolerance matchingPercent
global ImageComparisonResult__sinit = 0:i64
# jsig ImageComparisonResult__clinit -> i64
fn ImageComparisonResult__clinit ()
    returning i64
    if ((deref ImageComparisonResult__sinit) != 0:i64)
        return 0:i64
    ImageComparisonResult__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageComparisonResult__initFields i64 -> i64
fn ImageComparisonResult__initFields (this)
    returning i64
    let this = (jI this)
    (ImageComparisonResult__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResult__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResult__uset_bufferedImages this (jr_newArray 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResult__uset_matchingPercent this (jd2f (jl2d -1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonResult__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageComparisonResult__init_6 (this p_name p_bufferedImage p_bufferedImage2 p_frameOne p_frameTwo p_tolerance)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_bufferedImage2 = (jI p_bufferedImage2)
    let p_frameOne = (jI p_frameOne)
    let p_frameTwo = (jI p_frameTwo)
    let p_tolerance = (jI p_tolerance)
    local l_name : i64 = p_name
    local l_bufferedImage : i64 = p_bufferedImage
    local l_bufferedImage2 : i64 = p_bufferedImage2
    local l_frameOne : i64 = p_frameOne
    local l_frameTwo : i64 = p_frameTwo
    local l_tolerance : i64 = p_tolerance
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResult__initFields this)
    (ImageComparisonResult__uset_name this (deref l_name))
    (ImageComparisonResult__uset_nonMatchingPixelVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ImageComparisonResult__uget_bufferedImages this) 0:i64 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ImageComparisonResult__uget_bufferedImages this) 1:i64 (deref l_bufferedImage2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResult__uset_frameOne this (deref l_frameOne))
    (ImageComparisonResult__uset_frameTwo this (deref l_frameTwo))
    (jm_setTolerance_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageHeight : i64 = (jm_getHeight_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageWidth : i64 = (jm_getWidth_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getHeight_0 (deref l_bufferedImage)) != (jm_getHeight_0 (deref l_bufferedImage2)))))
        (ImageComparisonResult__uset_isSameHeight this 0:i64)
        if (jt (jb ((deref l_imageHeight) > (jm_getHeight_0 (deref l_bufferedImage2)))))
            l_imageHeight = (jm_getHeight_0 (deref l_bufferedImage2))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (ImageComparisonResult__uset_isSameHeight this 1:i64)
        _;
    if (jt (jb ((jm_getWidth_0 (deref l_bufferedImage)) != (jm_getWidth_0 (deref l_bufferedImage2)))))
        (ImageComparisonResult__uset_isSameWidth this 0:i64)
        if (jt (jb ((deref l_imageWidth) > (jm_getWidth_0 (deref l_bufferedImage2)))))
            l_imageWidth = (jm_getWidth_0 (deref l_bufferedImage2))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (ImageComparisonResult__uset_isSameWidth this 1:i64)
        _;
    (ImageComparisonResult__uset_imageWidth this (deref l_imageWidth))
    (ImageComparisonResult__uset_imageHeight this (deref l_imageHeight))
    if (jt (jb ((jt (jnot (ImageComparisonResult__uget_isSameWidth this))) or (jt (jnot (ImageComparisonResult__uget_isSameHeight this))))))
        local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImageComparisonResult__uget_logUtil this) (jr_str "Images were not the same size? Most likely a resolution change.") this (jgetf_CONSTRUCTOR (ImageComparisonResult__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImageComparisonResult__uget_logUtil this) (jr_concat (jr_str "1: ") (jm_toString_1__hO__xBufferedImage (deref l_imageUtil) (deref l_bufferedImage))) this (jgetf_CONSTRUCTOR (ImageComparisonResult__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImageComparisonResult__uget_logUtil this) (jr_concat (jr_str "2: ") (jm_toString_1__hO__xBufferedImage (deref l_imageUtil) (deref l_bufferedImage2))) this (jgetf_CONSTRUCTOR (ImageComparisonResult__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageComparisonResult__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn ImageComparisonResult__new_6 (p_name p_bufferedImage p_bufferedImage2 p_frameOne p_frameTwo p_tolerance)
    returning i64
    let p_name = (jI p_name)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_bufferedImage2 = (jI p_bufferedImage2)
    let p_frameOne = (jI p_frameOne)
    let p_frameTwo = (jI p_frameTwo)
    let p_tolerance = (jI p_tolerance)
    (ImageComparisonResult__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparisonResult) (deref jsize_ImageComparisonResult))
    (ImageComparisonResult__init_6 (deref this) p_name p_bufferedImage p_bufferedImage2 p_frameOne p_frameTwo p_tolerance)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparisonResult__m_getMatchingPercent_0 i64 -> i64
fn ImageComparisonResult__m_getMatchingPercent_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jf (ImageComparisonResult__uget_matchingPercent this)) == (jf (jd2f (jl2d -1:i64))))))
        (ImageComparisonResult__uset_matchingPercent this (jd2f (jd ((jf (jd2f (jl2d (ImageComparisonResult__uget_pixelsThatMatch this)))) / (jf (jd2f (jl2d (ji ((ImageComparisonResult__uget_imageWidth this) * (ImageComparisonResult__uget_imageHeight this))))))))))
        _;
    return (ImageComparisonResult__uget_matchingPercent this)
# jsig ImageComparisonResult__m_add_1__pO__xPixelDelta i64 i64 -> i64
fn ImageComparisonResult__m_add_1__pO__xPixelDelta (this p_pixel)
    returning i64
    let this = (jI this)
    let p_pixel = (jI p_pixel)
    local l_pixel : i64 = p_pixel
    (jm_add_1__hO__xPixelDelta (ImageComparisonResult__uget_nonMatchingPixelVector this) (deref l_pixel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonResult__m_getNonMatchingPixelVector_0 i64 -> i64
fn ImageComparisonResult__m_getNonMatchingPixelVector_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResult__uget_nonMatchingPixelVector this)
# jsig ImageComparisonResult__m_toString_0 i64 -> i64
fn ImageComparisonResult__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendfloat_1__hD (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "ImageComparisonInfo: ")) (ImageComparisonResult__uget_name this)) (jr_str " Number Of Matching Pixels: ")) (ImageComparisonResult__uget_pixelsThatMatch this)) (jr_str "\x0ANumber Of Non-Matching Pixels: ")) (jm_size_0 (jm_getNonMatchingPixelVector_0 this))) (jr_str "\x0ANumber Of Pixels Ignored: ")) (ImageComparisonResult__uget_pixelsIgnored this)) (jr_str "\x0AMatching Percentage: ")) (jm_getMatchingPercent_0 this)))
# jsig ImageComparisonResult__m_getBufferedImages_0 i64 -> i64
fn ImageComparisonResult__m_getBufferedImages_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResult__uget_bufferedImages this)
# jsig ImageComparisonResult__m_getTolerance_0 i64 -> i64
fn ImageComparisonResult__m_getTolerance_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResult__uget_tolerance this)
# jsig ImageComparisonResult__m_setTolerance_1__pI i64 i64 -> i64
fn ImageComparisonResult__m_setTolerance_1__pI (this p_tolerance)
    returning i64
    let this = (jI this)
    let p_tolerance = (jI p_tolerance)
    local l_tolerance : i64 = p_tolerance
    (ImageComparisonResult__uset_tolerance this (deref l_tolerance))
    return 0:i64
# jsig ImageComparisonResult__m_getFrameOne_0 i64 -> i64
fn ImageComparisonResult__m_getFrameOne_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResult__uget_frameOne this)
# jsig ImageComparisonResult__m_getFrameTwo_0 i64 -> i64
fn ImageComparisonResult__m_getFrameTwo_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResult__uget_frameTwo this)

