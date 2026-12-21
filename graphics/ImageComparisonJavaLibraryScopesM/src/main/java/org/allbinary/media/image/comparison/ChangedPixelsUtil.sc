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
# jclass ChangedPixelsUtil extends Object
global ChangedPixelsUtil__sinit = 0:i64
global ChangedPixelsUtil__sv_START_X = 0:i64
# jsig ChangedPixelsUtil__sget_START_X -> i64
fn ChangedPixelsUtil__sget_START_X ()
    returning i64
    (ChangedPixelsUtil__clinit)
    return (deref ChangedPixelsUtil__sv_START_X)
# jsig ChangedPixelsUtil__sset_START_X i64 -> i64
fn ChangedPixelsUtil__sset_START_X (v)
    returning i64
    let v = (jI v)
    (ChangedPixelsUtil__clinit)
    ChangedPixelsUtil__sv_START_X = v
    return v
global ChangedPixelsUtil__sv_START_Y = 0:i64
# jsig ChangedPixelsUtil__sget_START_Y -> i64
fn ChangedPixelsUtil__sget_START_Y ()
    returning i64
    (ChangedPixelsUtil__clinit)
    return (deref ChangedPixelsUtil__sv_START_Y)
# jsig ChangedPixelsUtil__sset_START_Y i64 -> i64
fn ChangedPixelsUtil__sset_START_Y (v)
    returning i64
    let v = (jI v)
    (ChangedPixelsUtil__clinit)
    ChangedPixelsUtil__sv_START_Y = v
    return v
global ChangedPixelsUtil__sv_OFFSET = 0:i64
# jsig ChangedPixelsUtil__sget_OFFSET -> i64
fn ChangedPixelsUtil__sget_OFFSET ()
    returning i64
    (ChangedPixelsUtil__clinit)
    return (deref ChangedPixelsUtil__sv_OFFSET)
# jsig ChangedPixelsUtil__sset_OFFSET i64 -> i64
fn ChangedPixelsUtil__sset_OFFSET (v)
    returning i64
    let v = (jI v)
    (ChangedPixelsUtil__clinit)
    ChangedPixelsUtil__sv_OFFSET = v
    return v
global ChangedPixelsUtil__sv_SCAN_SIZE = 0:i64
# jsig ChangedPixelsUtil__sget_SCAN_SIZE -> i64
fn ChangedPixelsUtil__sget_SCAN_SIZE ()
    returning i64
    (ChangedPixelsUtil__clinit)
    return (deref ChangedPixelsUtil__sv_SCAN_SIZE)
# jsig ChangedPixelsUtil__sset_SCAN_SIZE i64 -> i64
fn ChangedPixelsUtil__sset_SCAN_SIZE (v)
    returning i64
    let v = (jI v)
    (ChangedPixelsUtil__clinit)
    ChangedPixelsUtil__sv_SCAN_SIZE = v
    return v
global ChangedPixelsUtil__sv_CLEAR_INT_ARRAY = 0:i64
# jsig ChangedPixelsUtil__sget_CLEAR_INT_ARRAY -> i64
fn ChangedPixelsUtil__sget_CLEAR_INT_ARRAY ()
    returning i64
    (ChangedPixelsUtil__clinit)
    return (deref ChangedPixelsUtil__sv_CLEAR_INT_ARRAY)
# jsig ChangedPixelsUtil__sset_CLEAR_INT_ARRAY i64 -> i64
fn ChangedPixelsUtil__sset_CLEAR_INT_ARRAY (v)
    returning i64
    let v = (jI v)
    (ChangedPixelsUtil__clinit)
    ChangedPixelsUtil__sv_CLEAR_INT_ARRAY = v
    return v
# jsig ChangedPixelsUtil__clinit -> i64
fn ChangedPixelsUtil__clinit ()
    returning i64
    if ((deref ChangedPixelsUtil__sinit) != 0:i64)
        return 0:i64
    ChangedPixelsUtil__sinit = 1:i64
    (Object__clinit)
    ChangedPixelsUtil__sv_START_X = 0:i64
    ChangedPixelsUtil__sv_START_Y = 0:i64
    ChangedPixelsUtil__sv_OFFSET = 0:i64
    ChangedPixelsUtil__sv_SCAN_SIZE = 0:i64
    ChangedPixelsUtil__sv_CLEAR_INT_ARRAY = (jr_newArray (ji (1800:i64 * 1600:i64)))
    return 0:i64
# jsig ChangedPixelsUtil__initFields i64 -> i64
fn ChangedPixelsUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ChangedPixelsUtil__init_0 i64 -> i64
fn ChangedPixelsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ChangedPixelsUtil__initFields this)
    return 0:i64
# jsig ChangedPixelsUtil__new_0 -> i64
fn ChangedPixelsUtil__new_0 ()
    returning i64
    (ChangedPixelsUtil__clinit)
    local this : i64 = (jnew (deref jcid_ChangedPixelsUtil) (deref jsize_ChangedPixelsUtil))
    (ChangedPixelsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ChangedPixelsUtil__s_generateBufferedImageChacheables_1__pO i64 -> i64
fn ChangedPixelsUtil__s_generateBufferedImageChacheables_1__pO (p_imageComparisonInfo)
    returning i64
    let p_imageComparisonInfo = (jI p_imageComparisonInfo)
    (ChangedPixelsUtil__clinit)
    local l_imageComparisonInfo : i64 = p_imageComparisonInfo
    local l_bufferedImageCacheables : i64 = 0:i64
    local l_originalBufferedImage : i64 = (jr_aget (jm_getBufferedImages_0 (deref l_imageComparisonInfo)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_bufferedImageCacheables = (jr_newArray 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageInfo : i64 = (BufferedImageInfoFactory__s_getInstance_3__hIII (jgetf_imageWidth (deref l_imageComparisonInfo)) (jgetf_imageHeight (deref l_imageComparisonInfo)) (jm_getType_0 (deref l_originalBufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_poolInterface : i64 = (BufferedImagePoolSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68472 : bool = true
    loop ()
        if (not (deref jfirst_N68472))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68472 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageCacheables))))))
            break;
        local l_bufferedImageCacheable : i64 = (jm_remove_1__hO__xBufferedImageInfo (deref l_poolInterface) (deref l_bufferedImageInfo))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_bufferedImageCacheables) (deref l_index) (deref l_bufferedImageCacheable))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRGB_7__hIIIIAII (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) (deref l_index))) (ChangedPixelsUtil__sget_START_X) (ChangedPixelsUtil__sget_START_Y) (jm_getWidth_0 (deref l_bufferedImageInfo)) (jm_getHeight_0 (deref l_bufferedImageInfo)) (ChangedPixelsUtil__sget_CLEAR_INT_ARRAY) (ChangedPixelsUtil__sget_OFFSET) (ChangedPixelsUtil__sget_SCAN_SIZE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_getNonMatchingPixelVector_0 (deref l_imageComparisonInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68912 : bool = true
    loop ()
        if (not (deref jfirst_N68912))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68912 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_pixelDelta : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getColorDelta_0 (deref l_pixelDelta)) == 0:i64)))
            (jr_print (jr_str "ColorDelta"))
            if ((deref jexc) != 0:i64)
                break;
            (System__s_exit_1__hI 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setRGB_3__hIII (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 0:i64)) (jm_getX_0 (jm_getPoint_0 (deref l_pixelDelta))) (jm_getY_0 (jm_getPoint_0 (deref l_pixelDelta))) (jm_getRgb1_0 (jm_getColorDelta_0 (deref l_pixelDelta))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRGB_3__hIII (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 1:i64)) (jm_getX_0 (jm_getPoint_0 (deref l_pixelDelta))) (jm_getY_0 (jm_getPoint_0 (deref l_pixelDelta))) (jm_getRgb2_0 (jm_getColorDelta_0 (deref l_pixelDelta))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImageCacheables)

