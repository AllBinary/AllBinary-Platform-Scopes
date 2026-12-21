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
# jclass ImageJ2SERotationUtil extends Object
# jfield ImageJ2SERotationUtil imageUtil imageJ2SEUtil TWO_PIE
global ImageJ2SERotationUtil__sinit = 0:i64
global ImageJ2SERotationUtil__sv_instance = 0:i64
# jsig ImageJ2SERotationUtil__sget_instance -> i64
fn ImageJ2SERotationUtil__sget_instance ()
    returning i64
    (ImageJ2SERotationUtil__clinit)
    return (deref ImageJ2SERotationUtil__sv_instance)
# jsig ImageJ2SERotationUtil__sset_instance i64 -> i64
fn ImageJ2SERotationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageJ2SERotationUtil__clinit)
    ImageJ2SERotationUtil__sv_instance = v
    return v
# jsig ImageJ2SERotationUtil__clinit -> i64
fn ImageJ2SERotationUtil__clinit ()
    returning i64
    if ((deref ImageJ2SERotationUtil__sinit) != 0:i64)
        return 0:i64
    ImageJ2SERotationUtil__sinit = 1:i64
    (Object__clinit)
    ImageJ2SERotationUtil__sv_instance = (ImageJ2SERotationUtil__new_0)
    return 0:i64
# jsig ImageJ2SERotationUtil__initFields i64 -> i64
fn ImageJ2SERotationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageJ2SERotationUtil__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJ2SERotationUtil__uset_imageJ2SEUtil this (ImageJ2SEUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJ2SERotationUtil__uset_TWO_PIE this (jd ((jf (jd 2.0:f64)) * (jf (Math__sget_PI)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageJ2SERotationUtil__s_getInstance_0 -> i64
fn ImageJ2SERotationUtil__s_getInstance_0 ()
    returning i64
    (ImageJ2SERotationUtil__clinit)
    return (ImageJ2SERotationUtil__sget_instance)
# jsig ImageJ2SERotationUtil__init_0 i64 -> i64
fn ImageJ2SERotationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJ2SERotationUtil__initFields this)
    return 0:i64
# jsig ImageJ2SERotationUtil__new_0 -> i64
fn ImageJ2SERotationUtil__new_0 ()
    returning i64
    (ImageJ2SERotationUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageJ2SERotationUtil) (deref jsize_ImageJ2SERotationUtil))
    (ImageJ2SERotationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageJ2SERotationUtil__m_getRotatedImage_2__pOI__xImage_int i64 i64 i64 -> i64
fn ImageJ2SERotationUtil__m_getRotatedImage_2__pOI__xImage_int (this p_bufferedImage p_totalAngle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_totalAngle = (jI p_totalAngle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_totalAngle : i64 = p_totalAngle
    return (jm_getRotatedImageRadians_2__hOD__xImage_double this (deref l_bufferedImage) (jd ((jf (jd ((jf (ImageJ2SERotationUtil__uget_TWO_PIE this)) * (jf (jl2d (deref l_totalAngle)))))) / (jf (jd 360.0:f64)))))
# jsig ImageJ2SERotationUtil__m_getRotatedImageRadians_2__pOD__xImage_double i64 i64 i64 -> i64
fn ImageJ2SERotationUtil__m_getRotatedImageRadians_2__pOD__xImage_double (this p_bufferedImage p_radians)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_radians = (jI p_radians)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_radians : i64 = p_radians
    local l_newBufferedImage : i64 = (jm_create_2__hUU (ImageJ2SERotationUtil__uget_imageUtil this) (jm_getWidth_1__hN (deref l_bufferedImage) 0:i64) (jm_getHeight_1__hN (deref l_bufferedImage) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_drawRotatedImageRadians_4__hOOUD this (deref l_bufferedImage) (deref l_newBufferedImage) (jm_createGraphics_0 (deref l_newBufferedImage)) (deref l_radians))
# jsig ImageJ2SERotationUtil__m_drawRotatedImageRadians_4__pOOOD__xImage_BufferedImage_Graphics2D_double i64 i64 i64 i64 i64 -> i64
fn ImageJ2SERotationUtil__m_drawRotatedImageRadians_4__pOOOD__xImage_BufferedImage_Graphics2D_double (this p_bufferedImage p_newBufferedImage p_g p_radians)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newBufferedImage = (jI p_newBufferedImage)
    let p_g = (jI p_g)
    let p_radians = (jI p_radians)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newBufferedImage : i64 = p_newBufferedImage
    local l_g : i64 = p_g
    local l_radians : i64 = p_radians
    (jm_rotate_3__hDUU (deref l_g) (deref l_radians) (jidiv (jm_getWidth_1__hN (deref l_newBufferedImage) 0:i64) 2:i64) (jidiv (jm_getHeight_1__hN (deref l_newBufferedImage) 0:i64) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawImage_6__hOIIUUN (deref l_g) (deref l_bufferedImage) 0:i64 0:i64 (jm_getWidth_1__hN (deref l_bufferedImage) 0:i64) (jm_getHeight_1__hN (deref l_bufferedImage) 0:i64) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newBufferedImage)
# jsig ImageJ2SERotationUtil__m_rotateImage_3__pOOI__xImage_BufferedImage_int i64 i64 i64 i64 -> i64
fn ImageJ2SERotationUtil__m_rotateImage_3__pOOI__xImage_BufferedImage_int (this p_bufferedImage p_newBufferedImage p_totalAngle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newBufferedImage = (jI p_newBufferedImage)
    let p_totalAngle = (jI p_totalAngle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newBufferedImage : i64 = p_newBufferedImage
    local l_totalAngle : i64 = p_totalAngle
    local l_g : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBackground_1__hU (deref l_g) (jgetf_TRANSPARENT_COLOR (ImageJ2SERotationUtil__uget_imageJ2SEUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clearRect_4__hIIII (deref l_g) 0:i64 0:i64 (jm_getWidth_0 (deref l_newBufferedImage)) (jm_getHeight_0 (deref l_newBufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_drawRotatedImageRadians_4__hOOOD__xImage_BufferedImage_Graphics2D_double this (deref l_bufferedImage) (deref l_newBufferedImage) (deref l_g) (jd ((jf (jd ((jf (ImageJ2SERotationUtil__uget_TWO_PIE this)) * (jf (jl2d (deref l_totalAngle)))))) / (jf (jd 360.0:f64)))))
# jsig ImageJ2SERotationUtil__m_createRotatedImage_3__pOOI__xImage_BufferedImage_int i64 i64 i64 i64 -> i64
fn ImageJ2SERotationUtil__m_createRotatedImage_3__pOOI__xImage_BufferedImage_int (this p_bufferedImage p_newBufferedImage p_totalAngle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newBufferedImage = (jI p_newBufferedImage)
    let p_totalAngle = (jI p_totalAngle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newBufferedImage : i64 = p_newBufferedImage
    local l_totalAngle : i64 = p_totalAngle
    local l_g : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_drawRotatedImageRadians_4__hOOOD__xImage_BufferedImage_Graphics2D_double this (deref l_bufferedImage) (deref l_newBufferedImage) (deref l_g) (jd ((jf (jd ((jf (ImageJ2SERotationUtil__uget_TWO_PIE this)) * (jf (jl2d (deref l_totalAngle)))))) / (jf (jd 360.0:f64)))))
# jsig ImageJ2SERotationUtil__m_getRotatedImages_3__pOII__xImage_int_int i64 i64 i64 i64 -> i64
fn ImageJ2SERotationUtil__m_getRotatedImages_3__pOII__xImage_int_int (this p_bufferedImage p_numberOfFrames p_totalAngle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_numberOfFrames = (jI p_numberOfFrames)
    let p_totalAngle = (jI p_totalAngle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_numberOfFrames : i64 = p_numberOfFrames
    local l_totalAngle : i64 = p_totalAngle
    local l_bufferedImageArray : i64 = (jr_newArray (deref l_numberOfFrames))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_arc : i64 = (jd ((jf (jd ((jf (ImageJ2SERotationUtil__uget_TWO_PIE this)) * (jf (jl2d (deref l_totalAngle)))))) / (jf (jd 360.0:f64))))
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_index : i64 = 0:i64
    local jfirst_N72932 : bool = true
    loop ()
        if (not (deref jfirst_N72932))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72932 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_radians : i64 = (jd ((jf (jd ((jf (deref l_arc)) / (jf (jl2d (deref l_size)))))) * (jf (jl2d (deref l_index)))))
        (jr_aset (deref l_bufferedImageArray) (deref l_index) (jm_getRotatedImageRadians_2__hOD__xImage_double this (deref l_bufferedImage) (deref l_radians)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImageArray)
# jsig ImageJ2SERotationUtil__m_createSpriteImage_1__pA__xBufferedImageA i64 i64 -> i64
fn ImageJ2SERotationUtil__m_createSpriteImage_1__pA__xBufferedImageA (this p_bufferedImageArray)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_columns : i64 = 9:i64
    local l_rows : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    if (jt (jb ((deref l_size) < (deref l_columns))))
        l_columns = (deref l_size)
        _;
    l_rows = (jidiv (deref l_size) (deref l_columns))
    if (jt (jb ((jirem (deref l_size) (deref l_columns)) != 0:i64)))
        l_rows = (ji ((deref l_rows) + 1:i64))
        _;
    local l_firstBufferedImage : i64 = (jr_aget (deref l_bufferedImageArray) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImage : i64 = (jm_create_2__hUU (ImageJ2SERotationUtil__uget_imageUtil this) (ji ((jm_getWidth_1__hN (deref l_firstBufferedImage) 0:i64) * (deref l_columns))) (ji ((jm_getHeight_1__hN (deref l_firstBufferedImage) 0:i64) * (deref l_rows))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_g : i64 = (jm_createGraphics_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnIndex : i64 = 0:i64
    local l_rowIndex : i64 = 0:i64
    local l_nextBufferedImage : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73819 : bool = true
    loop ()
        if (not (deref jfirst_N73819))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73819 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jt (jb ((jidiv (deref l_index) 9:i64) != 0:i64))) and (jt (jb ((jirem (deref l_index) 9:i64) == 0:i64))))))
            l_rowIndex = (ji ((deref l_rowIndex) + 1:i64))
            l_columnIndex = 0:i64
            _;
        l_nextBufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawImage_6__hOUUUUN (deref l_g) (deref l_nextBufferedImage) (ji ((jm_getWidth_1__hN (deref l_nextBufferedImage) 0:i64) * (deref l_columnIndex))) (ji ((jm_getHeight_1__hN (deref l_nextBufferedImage) 0:i64) * (deref l_rowIndex))) (jm_getWidth_1__hN (deref l_nextBufferedImage) 0:i64) (jm_getHeight_1__hN (deref l_nextBufferedImage) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_columnIndex = (ji ((deref l_columnIndex) + 1:i64))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImage)

