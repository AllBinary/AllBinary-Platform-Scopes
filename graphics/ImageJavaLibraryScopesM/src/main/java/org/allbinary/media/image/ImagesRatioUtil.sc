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
# jpackage org.allbinary.media.image
# jclass ImagesRatioUtil extends Object
# jfield ImagesRatioUtil logUtil imageUtil
global ImagesRatioUtil__sinit = 0:i64
global ImagesRatioUtil__sv_instance = 0:i64
# jsig ImagesRatioUtil__sget_instance -> i64
fn ImagesRatioUtil__sget_instance ()
    returning i64
    (ImagesRatioUtil__clinit)
    return (deref ImagesRatioUtil__sv_instance)
# jsig ImagesRatioUtil__sset_instance i64 -> i64
fn ImagesRatioUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImagesRatioUtil__clinit)
    ImagesRatioUtil__sv_instance = v
    return v
# jsig ImagesRatioUtil__clinit -> i64
fn ImagesRatioUtil__clinit ()
    returning i64
    if ((deref ImagesRatioUtil__sinit) != 0:i64)
        return 0:i64
    ImagesRatioUtil__sinit = 1:i64
    (Object__clinit)
    ImagesRatioUtil__sv_instance = (ImagesRatioUtil__new_0)
    return 0:i64
# jsig ImagesRatioUtil__initFields i64 -> i64
fn ImagesRatioUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImagesRatioUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImagesRatioUtil__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImagesRatioUtil__s_getInstance_0 -> i64
fn ImagesRatioUtil__s_getInstance_0 ()
    returning i64
    (ImagesRatioUtil__clinit)
    return (ImagesRatioUtil__sget_instance)
# jsig ImagesRatioUtil__init_0 i64 -> i64
fn ImagesRatioUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImagesRatioUtil__initFields this)
    return 0:i64
# jsig ImagesRatioUtil__new_0 -> i64
fn ImagesRatioUtil__new_0 ()
    returning i64
    (ImagesRatioUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImagesRatioUtil) (deref jsize_ImagesRatioUtil))
    (ImagesRatioUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImagesRatioUtil__m_isEqual_2__pAI__xBufferedImageA_int i64 i64 i64 -> i64
fn ImagesRatioUtil__m_isEqual_2__pAI__xBufferedImageA_int (this p_bufferedImageArray p_totalImages)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_totalImages = (jI p_totalImages)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_totalImages : i64 = p_totalImages
    local l_end : i64 = (deref l_totalImages)
    if (jt (jb ((jr_alen (deref l_bufferedImageArray)) < (deref l_totalImages))))
        l_end = (jr_alen (deref l_bufferedImageArray))
        _;
    local l_ratio : i64 = (jd ((jf (jl2d (jm_getWidth_0 (jr_aget (deref l_bufferedImageArray) 0:i64)))) / (jf (jl2d (jm_getHeight_0 (jr_aget (deref l_bufferedImageArray) 0:i64))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N69540 : bool = true
    loop ()
        if (not (deref jfirst_N69540))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69540 = false
        if (not (jt (jb ((deref l_index) < (deref l_end)))))
            break;
        if (jt (jb ((jf (deref l_ratio)) != (jf (jd ((jf (jl2d (jm_getWidth_0 (jr_aget (deref l_bufferedImageArray) (deref l_index))))) / (jf (jl2d (jm_getHeight_0 (jr_aget (deref l_bufferedImageArray) (deref l_index)))))))))))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig ImagesRatioUtil__m_getAverage_2__pAI__xBufferedImageA_int i64 i64 i64 -> i64
fn ImagesRatioUtil__m_getAverage_2__pAI__xBufferedImageA_int (this p_bufferedImageArray p_totalImages)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_totalImages = (jI p_totalImages)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_totalImages : i64 = p_totalImages
    local l_ratio : i64 = (jd 0.0:f64)
    local l_end : i64 = (deref l_totalImages)
    if (jt (jb ((jr_alen (deref l_bufferedImageArray)) < (deref l_totalImages))))
        l_end = (jr_alen (deref l_bufferedImageArray))
        _;
    local l_index : i64 = 0:i64
    local jfirst_N69929 : bool = true
    loop ()
        if (not (deref jfirst_N69929))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69929 = false
        if (not (jt (jb ((deref l_index) < (deref l_end)))))
            break;
        l_ratio = (jd ((jf (deref l_ratio)) + (jf (jd ((jf (jl2d (jm_getWidth_0 (jr_aget (deref l_bufferedImageArray) (deref l_index))))) / (jf (jl2d (jm_getHeight_0 (jr_aget (deref l_bufferedImageArray) (deref l_index))))))))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jd ((jf (deref l_ratio)) / (jf (jl2d (deref l_end)))))
# jsig ImagesRatioUtil__m_fudge_2__pOD__xBufferedImage_double i64 i64 i64 -> i64
fn ImagesRatioUtil__m_fudge_2__pOD__xBufferedImage_double (this p_bufferedImage p_ratio)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_ratio = (jI p_ratio)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_ratio : i64 = p_ratio
    local l_imageRatio : i64 = (jd ((jf (jl2d (jm_getWidth_0 (deref l_bufferedImage)))) / (jf (jl2d (jm_getHeight_0 (deref l_bufferedImage))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = (Point__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newHeight : i64 = (jm_getHeight_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newWidth : i64 = (jm_getWidth_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jf (deref l_ratio)) > (jf (deref l_imageRatio)))))
        l_newWidth = (jr_d2i (jd ((jf (jl2d (jm_getHeight_0 (deref l_bufferedImage)))) * (jf (deref l_ratio)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jsetf_x (deref l_point) (jidiv (ji ((deref l_newWidth) - (jm_getWidth_0 (deref l_bufferedImage)))) 2:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_newHeight = (jr_d2i (jd ((jf (jl2d (jm_getWidth_0 (deref l_bufferedImage)))) / (jf (deref l_ratio)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jsetf_y (deref l_point) (jidiv (ji ((deref l_newHeight) - (jm_getHeight_0 (deref l_bufferedImage)))) 2:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImagesRatioUtil__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jgetf_WIDTH_LABEL (deref l_commonLabels)) (jr_strOfLong (jm_getWidth_0 (deref l_bufferedImage)))) (jr_str " newWidth: ")) (jr_strOfLong (deref l_newWidth))) (jgetf_HEIGHT_LABEL (deref l_commonLabels))) (jr_strOfLong (jm_getHeight_0 (deref l_bufferedImage)))) (jr_str " newHeight: ")) (jr_strOfLong (deref l_newHeight))) (jr_str " needed ratio: ")) (jr_strOfDouble (jd ((jf (jl2d (deref l_newWidth))) / (jf (jl2d (deref l_newHeight))))))) this (jr_str "fudge"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newBufferedImage : i64 = (jm_create_2__hII (ImagesRatioUtil__uget_imageUtil this) (deref l_newWidth) (deref l_newHeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_g : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jgetf_x (deref l_point)) > 0:i64)))
        local l_firstColumnBufferedImage : i64 = (jm_getSubimage_4__hIIII (deref l_bufferedImage) 0:i64 0:i64 1:i64 (jm_getHeight_0 (deref l_bufferedImage)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_lastColumnBufferedImage : i64 = (jm_getSubimage_4__hIIII (deref l_bufferedImage) (ji ((jm_getWidth_0 (deref l_bufferedImage)) - 1:i64)) 0:i64 1:i64 (jm_getHeight_0 (deref l_bufferedImage)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImagesRatioUtil__uget_logUtil this) (jr_str "Draw some columns to fill in gap") this (jr_str "fudge"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71318 : bool = true
        loop ()
            if (not (deref jfirst_N71318))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71318 = false
            if (not (jt (jb ((deref l_index) < (jgetf_x (deref l_point))))))
                break;
            (jm_drawImage_4__hOIIN (deref l_g) (deref l_firstColumnBufferedImage) (deref l_index) 0:i64 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawImage_4__hOIIN (deref l_g) (deref l_lastColumnBufferedImage) (ji ((deref l_newWidth) - (deref l_index))) 0:i64 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jgetf_y (deref l_point)) > 0:i64)))
        local l_firstRowBufferedImage : i64 = (jm_getSubimage_4__hIIII (deref l_bufferedImage) 0:i64 0:i64 (jm_getWidth_0 (deref l_bufferedImage)) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_lastRowBufferedImage : i64 = (jm_getSubimage_4__hIIII (deref l_bufferedImage) 0:i64 (ji ((jm_getHeight_0 (deref l_bufferedImage)) - 1:i64)) (jm_getWidth_0 (deref l_bufferedImage)) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ImagesRatioUtil__uget_logUtil this) (jr_str "Draw some rows to fill in gap") this (jr_str "fudge"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71759 : bool = true
        loop ()
            if (not (deref jfirst_N71759))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71759 = false
            if (not (jt (jb ((deref l_index) < (jgetf_y (deref l_point))))))
                break;
            (jm_drawImage_4__hOIIN (deref l_g) (deref l_firstRowBufferedImage) 0:i64 (deref l_index) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawImage_4__hOIIN (deref l_g) (deref l_lastRowBufferedImage) 0:i64 (ji ((deref l_newHeight) - (deref l_index))) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_drawImage_6__hOIIIIN (deref l_g) (deref l_bufferedImage) (jgetf_x (deref l_point)) (jgetf_y (deref l_point)) (jm_getWidth_0 (deref l_bufferedImage)) (jm_getHeight_0 (deref l_bufferedImage)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newBufferedImage)
# jsig ImagesRatioUtil__m_fudge_3__pAID__xBufferedImageA_int_double i64 i64 i64 i64 -> i64
fn ImagesRatioUtil__m_fudge_3__pAID__xBufferedImageA_int_double (this p_bufferedImageArray p_totalImages p_ratio)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_totalImages = (jI p_totalImages)
    let p_ratio = (jI p_ratio)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_totalImages : i64 = p_totalImages
    local l_ratio : i64 = p_ratio
    local l_end : i64 = (deref l_totalImages)
    if (jt (jb ((jr_alen (deref l_bufferedImageArray)) < (deref l_totalImages))))
        l_end = (jr_alen (deref l_bufferedImageArray))
        _;
    local l_fudgedBufferedImageArray : i64 = (jr_newArray (deref l_end))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72304 : bool = true
    loop ()
        if (not (deref jfirst_N72304))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72304 = false
        if (not (jt (jb ((deref l_index) < (deref l_end)))))
            break;
        (jr_aset (deref l_fudgedBufferedImageArray) (deref l_index) (ImagesRatioUtil__u_fudge_2__hOD this (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_ratio)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_fudgedBufferedImageArray)

