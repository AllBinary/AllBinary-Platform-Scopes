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
# jclass ImageUnifierUtil extends Object
# jfield ImageUnifierUtil logUtil imageUtil
global ImageUnifierUtil__sinit = 0:i64
global ImageUnifierUtil__sv_instance = 0:i64
# jsig ImageUnifierUtil__sget_instance -> i64
fn ImageUnifierUtil__sget_instance ()
    returning i64
    (ImageUnifierUtil__clinit)
    return (deref ImageUnifierUtil__sv_instance)
# jsig ImageUnifierUtil__sset_instance i64 -> i64
fn ImageUnifierUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageUnifierUtil__clinit)
    ImageUnifierUtil__sv_instance = v
    return v
# jsig ImageUnifierUtil__clinit -> i64
fn ImageUnifierUtil__clinit ()
    returning i64
    if ((deref ImageUnifierUtil__sinit) != 0:i64)
        return 0:i64
    ImageUnifierUtil__sinit = 1:i64
    (Object__clinit)
    ImageUnifierUtil__sv_instance = (ImageUnifierUtil__new_0)
    return 0:i64
# jsig ImageUnifierUtil__initFields i64 -> i64
fn ImageUnifierUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageUnifierUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierUtil__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierUtil__s_getInstance_0 -> i64
fn ImageUnifierUtil__s_getInstance_0 ()
    returning i64
    (ImageUnifierUtil__clinit)
    return (ImageUnifierUtil__sget_instance)
# jsig ImageUnifierUtil__init_0 i64 -> i64
fn ImageUnifierUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierUtil__initFields this)
    return 0:i64
# jsig ImageUnifierUtil__new_0 -> i64
fn ImageUnifierUtil__new_0 ()
    returning i64
    (ImageUnifierUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageUnifierUtil) (deref jsize_ImageUnifierUtil))
    (ImageUnifierUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierUtil__m_getDefaultConfiguration_0 i64 -> i64
fn ImageUnifierUtil__m_getDefaultConfiguration_0 (this)
    returning i64
    let this = (jI this)
    local l_ge : i64 = (GraphicsEnvironment__s_getLocalGraphicsEnvironment_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gd : i64 = (jm_getDefaultScreenDevice_0 (deref l_ge))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getDefaultConfiguration_0 (deref l_gd))
# jsig ImageUnifierUtil__m_getImage_2__pAO__xBufferedImageA_ImageUnifierProperties i64 i64 i64 -> i64
fn ImageUnifierUtil__m_getImage_2__pAO__xBufferedImageA_ImageUnifierProperties (this p_bufferedImageArray p_imageUnifierProperties)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_imageUnifierProperties = (jI p_imageUnifierProperties)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_imageUnifierProperties : i64 = p_imageUnifierProperties
    local l_newBufferedImage : i64 = (jm_create_2__hII (ImageUnifierUtil__uget_imageUtil this) (jm_getWidth_0 (deref l_imageUnifierProperties)) (jm_getHeight_0 (deref l_imageUnifierProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ImageUnifierUtil__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Setting Image - ") (jgetf_WIDTH_LABEL (deref l_commonLabels))) (jr_strOf (jm_getWidth_0 (deref l_newBufferedImage)))) (jgetf_HEIGHT_LABEL (deref l_commonLabels))) (jr_strOf (jm_getHeight_0 (deref l_newBufferedImage)))) this (jr_str "getImage"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_g : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnIndex : i64 = 0:i64
    local l_rowIndex : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69965 : bool = true
    loop ()
        if (not (deref jfirst_N69965))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69965 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
            break;
        local l_x : i64 = (ji ((jm_intValue_0 (jm_getWidth_0 (jm_getImageUnifierCell_0 (deref l_imageUnifierProperties)))) * (do (let jo1 = (deref l_columnIndex)) (l_columnIndex = (ji (jo1 + 1:i64))) jo1)))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (ji ((jm_intValue_0 (jm_getHeight_0 (jm_getImageUnifierCell_0 (deref l_imageUnifierProperties)))) * (deref l_rowIndex)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImageUnifierUtil__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Adding Image: ") (jr_strOfLong (deref l_index))) (jr_str " x: ")) (jr_strOfLong (deref l_x))) (jr_str " y: ")) (jr_strOfLong (deref l_y))) this (jr_str "getImage"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawImage_6__hOIIIIN (deref l_g) (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_x) (deref l_y) (jm_intValue_0 (jm_getWidth_0 (jm_getImageUnifierCell_0 (deref l_imageUnifierProperties)))) (jm_intValue_0 (jm_getHeight_0 (jm_getImageUnifierCell_0 (deref l_imageUnifierProperties)))) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_totalColumnsMinusOne : i64 = (ji ((jm_intValue_0 (jm_getColumns_0 (deref l_imageUnifierProperties))) - 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_columnIndex) > (deref l_totalColumnsMinusOne))))
            l_rowIndex = (ji ((deref l_rowIndex) + 1:i64))
            l_columnIndex = 0:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newBufferedImage)

