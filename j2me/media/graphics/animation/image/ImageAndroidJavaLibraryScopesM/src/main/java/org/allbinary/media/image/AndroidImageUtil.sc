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
# jclass AndroidImageUtil extends Object
global AndroidImageUtil__sinit = 0:i64
global AndroidImageUtil__sv_instance = 0:i64
# jsig AndroidImageUtil__sget_instance -> i64
fn AndroidImageUtil__sget_instance ()
    returning i64
    (AndroidImageUtil__clinit)
    return (deref AndroidImageUtil__sv_instance)
# jsig AndroidImageUtil__sset_instance i64 -> i64
fn AndroidImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AndroidImageUtil__clinit)
    AndroidImageUtil__sv_instance = v
    return v
# jsig AndroidImageUtil__clinit -> i64
fn AndroidImageUtil__clinit ()
    returning i64
    if ((deref AndroidImageUtil__sinit) != 0:i64)
        return 0:i64
    AndroidImageUtil__sinit = 1:i64
    (Object__clinit)
    AndroidImageUtil__sv_instance = (AndroidImageUtil__new_0)
    return 0:i64
# jsig AndroidImageUtil__initFields i64 -> i64
fn AndroidImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidImageUtil__init_0 i64 -> i64
fn AndroidImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AndroidImageUtil__initFields this)
# jsig AndroidImageUtil__new_0 -> i64
fn AndroidImageUtil__new_0 ()
    returning i64
    (AndroidImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_AndroidImageUtil) (deref jsize_AndroidImageUtil))
    (AndroidImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidImageUtil__s_getInstance_0 -> i64
fn AndroidImageUtil__s_getInstance_0 ()
    returning i64
    (AndroidImageUtil__clinit)
    return (AndroidImageUtil__sget_instance)
# jsig AndroidImageUtil__m_paintBitmap_3__pOOO__xBitmap_Bitmap_Paint i64 i64 i64 i64 -> i64
fn AndroidImageUtil__m_paintBitmap_3__pOOO__xBitmap_Bitmap_Paint (this p_bitmap p_originalBitmap p_paint)
    returning i64
    let this = (jI this)
    let p_bitmap = (jI p_bitmap)
    let p_originalBitmap = (jI p_originalBitmap)
    let p_paint = (jI p_paint)
    local l_bitmap : i64 = p_bitmap
    local l_originalBitmap : i64 = p_originalBitmap
    local l_paint : i64 = p_paint
    (jm_eraseColor_1__hU (deref l_bitmap) (Color__sget_TRANSPARENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (Canvas__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBitmap_1__hO__xBitmap (deref l_canvas) (deref l_bitmap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawBitmap_4__hODDO__xBitmap_float_float_Paint (deref l_canvas) (deref l_originalBitmap) (jd 0.0:f64) (jd 0.0:f64) (deref l_paint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidImageUtil__m_paint_3__pOOO__xImage_Image_Paint i64 i64 i64 i64 -> i64
fn AndroidImageUtil__m_paint_3__pOOO__xImage_Image_Paint (this p_image p_originalImage p_paint)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_originalImage = (jI p_originalImage)
    let p_paint = (jI p_paint)
    local l_image : i64 = p_image
    local l_originalImage : i64 = p_originalImage
    local l_paint : i64 = p_paint
    local l_androidImage : i64 = (deref l_image)
    (jm_eraseColor_1__hU (jm_getBitmap_0 (deref l_androidImage)) (Color__sget_TRANSPARENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (jm_getCanvas_0 (deref l_androidImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_originalAndroidImage : i64 = (deref l_originalImage)
    (jm_drawBitmap_4__hUDDO (deref l_canvas) (jm_getBitmap_0 (deref l_originalAndroidImage)) (jd 0.0:f64) (jd 0.0:f64) (deref l_paint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidImageUtil__m_rotate_4__pOOOO__xImage_Image_Matrix_Paint i64 i64 i64 i64 i64 -> i64
fn AndroidImageUtil__m_rotate_4__pOOOO__xImage_Image_Matrix_Paint (this p_image p_originalImage p_matrix p_paint)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_originalImage = (jI p_originalImage)
    let p_matrix = (jI p_matrix)
    let p_paint = (jI p_paint)
    local l_image : i64 = p_image
    local l_originalImage : i64 = p_originalImage
    local l_matrix : i64 = p_matrix
    local l_paint : i64 = p_paint
    local l_androidImage : i64 = (deref l_image)
    (jm_eraseColor_1__hU (jm_getBitmap_0 (deref l_androidImage)) (Color__sget_TRANSPARENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (jm_getCanvas_0 (deref l_androidImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_concat_1__hO__xMatrix (deref l_canvas) (deref l_matrix))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_originalAndroidImage : i64 = (deref l_originalImage)
    (jm_drawBitmap_4__hUDDO (deref l_canvas) (jm_getBitmap_0 (deref l_originalAndroidImage)) (jd 0.0:f64) (jd 0.0:f64) (deref l_paint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

