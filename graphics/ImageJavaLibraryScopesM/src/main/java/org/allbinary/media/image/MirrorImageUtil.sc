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
# jclass MirrorImageUtil extends Object
# jfield MirrorImageUtil logUtil imageUtil
global MirrorImageUtil__sinit = 0:i64
global MirrorImageUtil__sv_instance = 0:i64
# jsig MirrorImageUtil__sget_instance -> i64
fn MirrorImageUtil__sget_instance ()
    returning i64
    (MirrorImageUtil__clinit)
    return (deref MirrorImageUtil__sv_instance)
# jsig MirrorImageUtil__sset_instance i64 -> i64
fn MirrorImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MirrorImageUtil__clinit)
    MirrorImageUtil__sv_instance = v
    return v
# jsig MirrorImageUtil__clinit -> i64
fn MirrorImageUtil__clinit ()
    returning i64
    if ((deref MirrorImageUtil__sinit) != 0:i64)
        return 0:i64
    MirrorImageUtil__sinit = 1:i64
    (Object__clinit)
    MirrorImageUtil__sv_instance = (MirrorImageUtil__new_0)
    return 0:i64
# jsig MirrorImageUtil__initFields i64 -> i64
fn MirrorImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    (MirrorImageUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorImageUtil__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MirrorImageUtil__s_getInstance_0 -> i64
fn MirrorImageUtil__s_getInstance_0 ()
    returning i64
    (MirrorImageUtil__clinit)
    return (MirrorImageUtil__sget_instance)
# jsig MirrorImageUtil__init_0 i64 -> i64
fn MirrorImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MirrorImageUtil__initFields this)
    return 0:i64
# jsig MirrorImageUtil__new_0 -> i64
fn MirrorImageUtil__new_0 ()
    returning i64
    (MirrorImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_MirrorImageUtil) (deref jsize_MirrorImageUtil))
    (MirrorImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MirrorImageUtil__m_getImage_3__pOZZ__xBufferedImage_boolean_boolean i64 i64 i64 i64 -> i64
fn MirrorImageUtil__m_getImage_3__pOZZ__xBufferedImage_boolean_boolean (this p_bufferedImage p_verticle p_horizontal)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_verticle = (jI p_verticle)
    let p_horizontal = (jI p_horizontal)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_verticle : i64 = p_verticle
    local l_horizontal : i64 = p_horizontal
    (jm_putF_3__hSOS (MirrorImageUtil__uget_logUtil this) (jr_str "Starting") this (jr_str "getImage"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newBufferedImage : i64 = (jm_create_2__hUU (MirrorImageUtil__uget_imageUtil this) (jm_getWidth_1__hN (deref l_bufferedImage) 0:i64) (jm_getHeight_1__hN (deref l_bufferedImage) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_g : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_verticle))
        local l_tx : i64 = (AffineTransform__s_getScaleInstance_2__hII 1:i64 -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_translate_2__hIU (deref l_tx) 0:i64 (ji (0:i64 - (jm_getHeight_1__hN (deref l_bufferedImage) 0:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_op : i64 = (AffineTransformOp__new_2 (deref l_tx) (AffineTransformOp__sget_TYPE_NEAREST_NEIGHBOR))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_bufferedImage = (jm_filter_2__hON (deref l_op) (deref l_bufferedImage) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (deref l_horizontal))
        local l_tx : i64 = (AffineTransform__s_getScaleInstance_2__hII -1:i64 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_translate_2__hUI (deref l_tx) (ji (0:i64 - (jm_getWidth_1__hN (deref l_bufferedImage) 0:i64))) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_op : i64 = (AffineTransformOp__new_2 (deref l_tx) (AffineTransformOp__sget_TYPE_NEAREST_NEIGHBOR))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_bufferedImage = (jm_filter_2__hON (deref l_op) (deref l_bufferedImage) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_drawImage_6__hOIIUUN (deref l_g) (deref l_bufferedImage) 0:i64 0:i64 (jm_getWidth_1__hN (deref l_bufferedImage) 0:i64) (jm_getHeight_1__hN (deref l_bufferedImage) 0:i64) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newBufferedImage)
# jsig MirrorImageUtil__m_getImages_3__pOZZ__xBufferedImage_boolean_boolean i64 i64 i64 i64 -> i64
fn MirrorImageUtil__m_getImages_3__pOZZ__xBufferedImage_boolean_boolean (this p_bufferedImage p_verticle p_horizontal)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_verticle = (jI p_verticle)
    let p_horizontal = (jI p_horizontal)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_verticle : i64 = p_verticle
    local l_horizontal : i64 = p_horizontal
    local l_width : i64 = (jm_getWidth_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellHeight : i64 = (deref l_height)
    local l_cellWidth : i64 = (deref l_height)
    local l_numberOfFramesPerOrientation : i64 = (jidiv (deref l_width) (deref l_cellWidth))
    local l_numberOfFrames : i64 = (deref l_numberOfFramesPerOrientation)
    if (jt (deref l_verticle))
        l_numberOfFrames = (ji ((deref l_numberOfFrames) * 2:i64))
        _;
    if (jt (deref l_horizontal))
        l_numberOfFrames = (ji ((deref l_numberOfFrames) * 2:i64))
        _;
    (jm_putF_3__hSOS (MirrorImageUtil__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "numberOfFramesPerOrientation: ") (jr_strOfLong (deref l_numberOfFramesPerOrientation))) (jr_str " numberOfFrames: ")) (jr_strOfLong (deref l_numberOfFrames))) this (jr_str "getImages"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageArray : i64 = (jr_newArray (deref l_numberOfFrames))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70448 : bool = true
    loop ()
        if (not (deref jfirst_N70448))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70448 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfFramesPerOrientation)))))
            break;
        local l_x : i64 = (ji ((deref l_index) * (deref l_cellWidth)))
        (jr_aset (deref l_bufferedImageArray) (deref l_index) (jm_getSubimage_4__hIIII (deref l_bufferedImage) (deref l_x) (deref l_y) (deref l_cellWidth) (deref l_cellHeight)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70646 : bool = true
    loop ()
        if (not (deref jfirst_N70646))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70646 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfFramesPerOrientation)))))
            break;
        (jr_aset (deref l_bufferedImageArray) (ji ((deref l_index) + (deref l_numberOfFramesPerOrientation))) (jm_getImage_3__hOZZ this (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_verticle) (deref l_horizontal)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImageArray)

