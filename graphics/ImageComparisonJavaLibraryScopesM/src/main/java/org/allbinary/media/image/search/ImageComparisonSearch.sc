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
# jpackage org.allbinary.media.image.search
# jclass ImageComparisonSearch extends Object
# jfield ImageComparisonSearch logUtil commonStrings isSameHeight isSameWidth pixelsThatMatch pixelsIgnored imageHeight imageWidth tolerance nonMatchingPixelVector bufferedImages matchingPercent
global ImageComparisonSearch__sinit = 0:i64
# jsig ImageComparisonSearch__clinit -> i64
fn ImageComparisonSearch__clinit ()
    returning i64
    if ((deref ImageComparisonSearch__sinit) != 0:i64)
        return 0:i64
    ImageComparisonSearch__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageComparisonSearch__initFields i64 -> i64
fn ImageComparisonSearch__initFields (this)
    returning i64
    let this = (jI this)
    (ImageComparisonSearch__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearch__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearch__uset_matchingPercent this (jd2f (jl2d -1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonSearch__init_3 i64 i64 i64 i64 -> i64
fn ImageComparisonSearch__init_3 (this p_bufferedImage p_bufferedImage2 p_tolerance)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_bufferedImage2 = (jI p_bufferedImage2)
    let p_tolerance = (jI p_tolerance)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_bufferedImage2 : i64 = p_bufferedImage2
    local l_tolerance : i64 = p_tolerance
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearch__initFields this)
    (ImageComparisonSearch__uset_nonMatchingPixelVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBufferedImages_1__hA__xBufferedImageA this (jr_newArray 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jm_getBufferedImages_0 this) 0:i64 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jm_getBufferedImages_0 this) 1:i64 (deref l_bufferedImage2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearch__uset_imageHeight this (jm_getHeight_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearch__uset_imageWidth this (jm_getWidth_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getHeight_0 (deref l_bufferedImage)) != (jm_getHeight_0 (deref l_bufferedImage2)))))
        (ImageComparisonSearch__uset_isSameHeight this 0:i64)
        if (jt (jb ((ImageComparisonSearch__uget_imageHeight this) > (jm_getHeight_0 (deref l_bufferedImage2)))))
            (ImageComparisonSearch__uset_imageHeight this (jm_getHeight_0 (deref l_bufferedImage2)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (ImageComparisonSearch__uset_isSameHeight this 1:i64)
        _;
    if (jt (jb ((jm_getWidth_0 (deref l_bufferedImage)) != (jm_getWidth_0 (deref l_bufferedImage2)))))
        (ImageComparisonSearch__uset_isSameWidth this 0:i64)
        if (jt (jb ((ImageComparisonSearch__uget_imageWidth this) > (jm_getWidth_0 (deref l_bufferedImage2)))))
            (ImageComparisonSearch__uset_imageWidth this (jm_getWidth_0 (deref l_bufferedImage2)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (ImageComparisonSearch__uset_isSameWidth this 1:i64)
        _;
    if (jt (jb ((jt (jnot (ImageComparisonSearch__uget_isSameWidth this))) or (jt (jnot (ImageComparisonSearch__uget_isSameHeight this))))))
        local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImageComparisonSearch__uget_logUtil this) (jr_str "Images were not the same size? Most likely a resolution change.") this (jgetf_CONSTRUCTOR (ImageComparisonSearch__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImageComparisonSearch__uget_logUtil this) (jr_concat (jr_str "1: ") (jm_toString_1__hO__xBufferedImage (deref l_imageUtil) (deref l_bufferedImage))) this (jgetf_CONSTRUCTOR (ImageComparisonSearch__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImageComparisonSearch__uget_logUtil this) (jr_concat (jr_str "2: ") (jm_toString_1__hO__xBufferedImage (deref l_imageUtil) (deref l_bufferedImage2))) this (jgetf_CONSTRUCTOR (ImageComparisonSearch__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageComparisonSearch__new_3 i64 i64 i64 -> i64
fn ImageComparisonSearch__new_3 (p_bufferedImage p_bufferedImage2 p_tolerance)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_bufferedImage2 = (jI p_bufferedImage2)
    let p_tolerance = (jI p_tolerance)
    (ImageComparisonSearch__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparisonSearch) (deref jsize_ImageComparisonSearch))
    (ImageComparisonSearch__init_3 (deref this) p_bufferedImage p_bufferedImage2 p_tolerance)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparisonSearch__m_getMatchingPercent_0 i64 -> i64
fn ImageComparisonSearch__m_getMatchingPercent_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jf (ImageComparisonSearch__uget_matchingPercent this)) == (jf (jd2f (jl2d -1:i64))))))
        (ImageComparisonSearch__uset_matchingPercent this (jd2f (jd ((jf (jd2f (jl2d (ImageComparisonSearch__uget_pixelsThatMatch this)))) / (jf (jd2f (jl2d (ji ((ImageComparisonSearch__uget_imageWidth this) * (ImageComparisonSearch__uget_imageHeight this))))))))))
        _;
    return (ImageComparisonSearch__uget_matchingPercent this)
# jsig ImageComparisonSearch__m_add_1__pO__xPixelDelta i64 i64 -> i64
fn ImageComparisonSearch__m_add_1__pO__xPixelDelta (this p_pixel)
    returning i64
    let this = (jI this)
    let p_pixel = (jI p_pixel)
    local l_pixel : i64 = p_pixel
    (jm_add_1__hO__xPixelDelta (ImageComparisonSearch__uget_nonMatchingPixelVector this) (deref l_pixel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonSearch__m_getNonMatchingPixelVector_0 i64 -> i64
fn ImageComparisonSearch__m_getNonMatchingPixelVector_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonSearch__uget_nonMatchingPixelVector this)
# jsig ImageComparisonSearch__m_toString_0 i64 -> i64
fn ImageComparisonSearch__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "ImageComparisonInfo: ") (jr_str " Number Of Matching Pixels: ")) (jr_strOfLong (ImageComparisonSearch__uget_pixelsThatMatch this))) (jr_str "\x0ANumber Of Non-Matching Pixels: ")) (jr_strOfLong (jm_size_0 (jm_getNonMatchingPixelVector_0 this)))) (jr_str "\x0ANumber Of Pixels Ignored: ")) (jr_strOfLong (ImageComparisonSearch__uget_pixelsIgnored this))) (jr_str "\x0AMatching Percentage: ")) (jr_strOfFloat (jm_getMatchingPercent_0 this)))
# jsig ImageComparisonSearch__m_getBufferedImages_0 i64 -> i64
fn ImageComparisonSearch__m_getBufferedImages_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonSearch__uget_bufferedImages this)
# jsig ImageComparisonSearch__m_setBufferedImages_1__pA__xBufferedImageA i64 i64 -> i64
fn ImageComparisonSearch__m_setBufferedImages_1__pA__xBufferedImageA (this p_bufferedImages)
    returning i64
    let this = (jI this)
    let p_bufferedImages = (jI p_bufferedImages)
    local l_bufferedImages : i64 = p_bufferedImages
    (ImageComparisonSearch__uset_bufferedImages this (deref l_bufferedImages))
    return 0:i64
# jsig ImageComparisonSearch__m_getTolerance_0 i64 -> i64
fn ImageComparisonSearch__m_getTolerance_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonSearch__uget_tolerance this)
# jsig ImageComparisonSearch__m_setTolerance_1__pI i64 i64 -> i64
fn ImageComparisonSearch__m_setTolerance_1__pI (this p_tolerance)
    returning i64
    let this = (jI this)
    let p_tolerance = (jI p_tolerance)
    local l_tolerance : i64 = p_tolerance
    (ImageComparisonSearch__uset_tolerance this (deref l_tolerance))
    return 0:i64

