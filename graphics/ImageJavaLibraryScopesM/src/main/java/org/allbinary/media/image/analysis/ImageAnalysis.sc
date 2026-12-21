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
# jpackage org.allbinary.media.image.analysis
# jclass ImageAnalysis extends Object
# jfield ImageAnalysis logUtil
global ImageAnalysis__sinit = 0:i64
global ImageAnalysis__sv_instance = 0:i64
# jsig ImageAnalysis__sget_instance -> i64
fn ImageAnalysis__sget_instance ()
    returning i64
    (ImageAnalysis__clinit)
    return (deref ImageAnalysis__sv_instance)
# jsig ImageAnalysis__sset_instance i64 -> i64
fn ImageAnalysis__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageAnalysis__clinit)
    ImageAnalysis__sv_instance = v
    return v
# jsig ImageAnalysis__clinit -> i64
fn ImageAnalysis__clinit ()
    returning i64
    if ((deref ImageAnalysis__sinit) != 0:i64)
        return 0:i64
    ImageAnalysis__sinit = 1:i64
    (Object__clinit)
    ImageAnalysis__sv_instance = (ImageAnalysis__new_0)
    return 0:i64
# jsig ImageAnalysis__initFields i64 -> i64
fn ImageAnalysis__initFields (this)
    returning i64
    let this = (jI this)
    (ImageAnalysis__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnalysis__s_getInstance_0 -> i64
fn ImageAnalysis__s_getInstance_0 ()
    returning i64
    (ImageAnalysis__clinit)
    return (ImageAnalysis__sget_instance)
# jsig ImageAnalysis__init_0 i64 -> i64
fn ImageAnalysis__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysis__initFields this)
    return 0:i64
# jsig ImageAnalysis__new_0 -> i64
fn ImageAnalysis__new_0 ()
    returning i64
    (ImageAnalysis__clinit)
    local this : i64 = (jnew (deref jcid_ImageAnalysis) (deref jsize_ImageAnalysis))
    (ImageAnalysis__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageAnalysis__m_process_2__pAO__xBufferedImageA_ColorRangeInterface i64 i64 i64 -> i64
fn ImageAnalysis__m_process_2__pAO__xBufferedImageA_ColorRangeInterface (this p_bufferedImageArray p_colorRangeInterface)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_colorRangeInterface = (jI p_colorRangeInterface)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_colorRangeInterface : i64 = p_colorRangeInterface
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImageAnalysis__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (jm_toString_0 (deref l_colorRangeInterface))) this (jgetf_PROCESS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageAnalysisResultsArray : i64 = (jr_newArray (jr_alen (deref l_bufferedImageArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69377 : bool = true
    loop ()
        if (not (deref jfirst_N69377))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69377 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
            break;
        (jr_aset (deref l_imageAnalysisResultsArray) (deref l_index) (ImageAnalysis__s_process_2__hOO (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_colorRangeInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageAnalysisResultsArray)
# jsig ImageAnalysis__s_process_2__pOO i64 i64 -> i64
fn ImageAnalysis__s_process_2__pOO (p_bufferedImage p_colorRangeInterface)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_colorRangeInterface = (jI p_colorRangeInterface)
    (ImageAnalysis__clinit)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_colorRangeInterface : i64 = p_colorRangeInterface
    local l_imageAnalysisResults : i64 = (ImageAnalysisResults__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_redTotal : i64 = 0:i64
    local l_greenTotal : i64 = 0:i64
    local l_blueTotal : i64 = 0:i64
    local l_indexY : i64 = 0:i64
    local jfirst_N69755 : bool = true
    loop ()
        if (not (deref jfirst_N69755))
            l_indexY = (ji ((deref l_indexY) + 1:i64))
            _;
        jfirst_N69755 = false
        if (not (jt (jb ((deref l_indexY) < (jm_getHeight_0 (deref l_bufferedImage))))))
            break;
        local l_indexX : i64 = 0:i64
        local jfirst_N69763 : bool = true
        loop ()
            if (not (deref jfirst_N69763))
                l_indexX = (ji ((deref l_indexX) + 1:i64))
                _;
            jfirst_N69763 = false
            if (not (jt (jb ((deref l_indexX) < (jm_getWidth_0 (deref l_bufferedImage))))))
                break;
            local l_keyInteger : i64 = (Integer__s_valueOf_1__hU (jm_getRGB_2__hII (deref l_bufferedImage) (deref l_indexX) (deref l_indexY)))
            if ((deref jexc) != 0:i64)
                break;
            local l_colorCacheable : i64 = (jm_get_1__hO__xInteger (ColorCacheFactory__s_getInstance_0) (deref l_keyInteger))
            if ((deref jexc) != 0:i64)
                break;
            local l_color : i64 = (jm_getColor_0 (deref l_colorCacheable))
            if ((deref jexc) != 0:i64)
                break;
            (ImageAnalysis__s_processColorRangeResults_3__hOOO__xImageAnalysisResults_ColorRangeInterface_Color (deref l_imageAnalysisResults) (deref l_colorRangeInterface) (deref l_color))
            if ((deref jexc) != 0:i64)
                break;
            (ImageAnalysis__s_processImageColorResults_3__hUOO (jm_getImageColorResults_0 (deref l_imageAnalysisResults)) (deref l_colorRangeInterface) (deref l_color))
            if ((deref jexc) != 0:i64)
                break;
            l_redTotal = (jladd (deref l_redTotal) (jm_getRed_0 (deref l_color)))
            if ((deref jexc) != 0:i64)
                break;
            l_greenTotal = (jladd (deref l_greenTotal) (jm_getGreen_0 (deref l_color)))
            if ((deref jexc) != 0:i64)
                break;
            l_blueTotal = (jladd (deref l_blueTotal) (jm_getBlue_0 (deref l_color)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalPixels : i64 = (jm_getTotalPixelsChecked_0 (jm_getImageColorRangeResults_0 (deref l_imageAnalysisResults)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorAverage : i64 = (jm_getColorAverage_0 (jm_getImageColorResults_0 (deref l_imageAnalysisResults)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAvgRed_1__hD (deref l_colorAverage) (jd2f (jd ((jf (jd2f (jl2d (deref l_redTotal)))) / (jf (jd2f (jl2d (deref l_totalPixels))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAvgGreen_1__hD (deref l_colorAverage) (jd2f (jd ((jf (jd2f (jl2d (deref l_greenTotal)))) / (jf (jd2f (jl2d (deref l_totalPixels))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAvgBlue_1__hD (deref l_colorAverage) (jd2f (jd ((jf (jd2f (jl2d (deref l_blueTotal)))) / (jf (jd2f (jl2d (deref l_totalPixels))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageAnalysisResults)
# jsig ImageAnalysis__s_processColorRangeResults_3__pOOO i64 i64 i64 -> i64
fn ImageAnalysis__s_processColorRangeResults_3__pOOO (p_imageAnalysisResults p_colorRangeInterface p_color)
    returning i64
    let p_imageAnalysisResults = (jI p_imageAnalysisResults)
    let p_colorRangeInterface = (jI p_colorRangeInterface)
    let p_color = (jI p_color)
    (ImageAnalysis__clinit)
    local l_imageAnalysisResults : i64 = p_imageAnalysisResults
    local l_colorRangeInterface : i64 = p_colorRangeInterface
    local l_color : i64 = p_color
    if (jt (jm_isInRange_1__hO__xColor (deref l_colorRangeInterface) (deref l_color)))
        (jm_addMatchingPixelsChecked_0 (jm_getImageColorRangeResults_0 (deref l_imageAnalysisResults)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        _;
    (jm_addTotalPixelsChecked_0 (jm_getImageColorRangeResults_0 (deref l_imageAnalysisResults)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnalysis__s_processImageColorResults_3__pOOO i64 i64 i64 -> i64
fn ImageAnalysis__s_processImageColorResults_3__pOOO (p_imageColorResults p_colorRangeInterface p_color)
    returning i64
    let p_imageColorResults = (jI p_imageColorResults)
    let p_colorRangeInterface = (jI p_colorRangeInterface)
    let p_color = (jI p_color)
    (ImageAnalysis__clinit)
    local l_imageColorResults : i64 = p_imageColorResults
    local l_colorRangeInterface : i64 = p_colorRangeInterface
    local l_color : i64 = p_color
    if (jt (jb ((jm_getRed_0 (deref l_color)) < (jm_getMinRed_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
        (jm_setMinRed_1__hI (jm_getColorRange_0 (deref l_imageColorResults)) (jm_getRed_0 (deref l_color)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getGreen_0 (deref l_color)) < (jm_getMinGreen_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
        (jm_setMinGreen_1__hI (jm_getColorRange_0 (deref l_imageColorResults)) (jm_getGreen_0 (deref l_color)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getBlue_0 (deref l_color)) < (jm_getMinBlue_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
        (jm_setMinBlue_1__hI (jm_getColorRange_0 (deref l_imageColorResults)) (jm_getBlue_0 (deref l_color)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getRed_0 (deref l_color)) > (jm_getMaxRed_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
        (jm_setMaxRed_1__hI (jm_getColorRange_0 (deref l_imageColorResults)) (jm_getRed_0 (deref l_color)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getGreen_0 (deref l_color)) > (jm_getMaxGreen_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
        (jm_setMaxGreen_1__hI (jm_getColorRange_0 (deref l_imageColorResults)) (jm_getGreen_0 (deref l_color)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getBlue_0 (deref l_color)) > (jm_getMaxBlue_0 (jm_getColorRange_0 (deref l_imageColorResults))))))
        (jm_setMaxBlue_1__hI (jm_getColorRange_0 (deref l_imageColorResults)) (jm_getBlue_0 (deref l_color)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

