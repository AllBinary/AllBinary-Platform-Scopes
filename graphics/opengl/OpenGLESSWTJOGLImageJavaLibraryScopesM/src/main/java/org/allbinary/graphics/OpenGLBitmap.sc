# Generated Code Do Not Modify
# jpackage org.allbinary.graphics
# jclass OpenGLBitmap extends PlatformBitmapBase
# jfield OpenGLBitmap image
global OpenGLBitmap__sinit = 0:i64
# jsig OpenGLBitmap__clinit -> i64
fn OpenGLBitmap__clinit ()
    returning i64
    if ((deref OpenGLBitmap__sinit) != 0:i64)
        return 0:i64
    OpenGLBitmap__sinit = 1:i64
    (PlatformBitmapBase__clinit)
    return 0:i64
# jsig OpenGLBitmap__initFields i64 -> i64
fn OpenGLBitmap__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLBitmap__init_1 i64 i64 -> i64
fn OpenGLBitmap__init_1 (this p_bitmap)
    returning i64
    let this = (jI this)
    let p_bitmap = (jI p_bitmap)
    local l_bitmap : i64 = p_bitmap
    (PlatformBitmapBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLBitmap__initFields this)
    (OpenGLBitmap__uset_image this (deref l_bitmap))
    return 0:i64
# jsig OpenGLBitmap__new_1 i64 -> i64
fn OpenGLBitmap__new_1 (p_bitmap)
    returning i64
    let p_bitmap = (jI p_bitmap)
    (OpenGLBitmap__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLBitmap) (deref jsize_OpenGLBitmap))
    (OpenGLBitmap__init_1 (deref this) p_bitmap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLBitmap__m_getImage_0 i64 -> i64
fn OpenGLBitmap__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLBitmap__uget_image this)
# jsig OpenGLBitmap__m_getDepth_0 i64 -> i64
fn OpenGLBitmap__m_getDepth_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isMutable_0 (OpenGLBitmap__uget_image this)))
        local l_mutableImage : i64 = (OpenGLBitmap__uget_image this)
        return (jm_getDepth_0 (deref l_mutableImage))
    else
        local l_immutableImage : i64 = (OpenGLBitmap__uget_image this)
        return (jm_getDepth_0 (deref l_immutableImage))
# jsig OpenGLBitmap__m_getPixels_7__pAIIIIII__xintA_int_int_int_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLBitmap__m_getPixels_7__pAIIIIII__xintA_int_int_int_int_int_int (this p_pixels p_offset p_stride p_x p_y p_width p_height)
    returning i64
    let this = (jI this)
    let p_pixels = (jI p_pixels)
    let p_offset = (jI p_offset)
    let p_stride = (jI p_stride)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_pixels : i64 = p_pixels
    local l_offset : i64 = p_offset
    local l_stride : i64 = p_stride
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    if (jt (jm_isMutable_0 (OpenGLBitmap__uget_image this)))
        local l_mutableImage : i64 = (OpenGLBitmap__uget_image this)
        (jm_getRGB_7__hAIIIIII__xintA_int_int_int_int_int_int (deref l_mutableImage) (deref l_pixels) (deref l_offset) (deref l_stride) (deref l_x) (deref l_y) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_immutableImage : i64 = (OpenGLBitmap__uget_image this)
        (jm_getRGB_7__hAIIIIII__xintA_int_int_int_int_int_int (deref l_immutableImage) (deref l_pixels) (deref l_offset) (deref l_stride) (deref l_x) (deref l_y) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OpenGLBitmap__m_setPixels_7__pAIIIIII__xintA_int_int_int_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLBitmap__m_setPixels_7__pAIIIIII__xintA_int_int_int_int_int_int (this p_pixels p_offset p_stride p_x p_y p_width p_height)
    returning i64
    let this = (jI this)
    let p_pixels = (jI p_pixels)
    let p_offset = (jI p_offset)
    let p_stride = (jI p_stride)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_pixels : i64 = p_pixels
    local l_offset : i64 = p_offset
    local l_stride : i64 = p_stride
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (jm_setRGB2_7__hAIIIIII__xintA_int_int_int_int_int_int (OpenGLBitmap__uget_image this) (deref l_pixels) (deref l_offset) (deref l_height) (deref l_x) (deref l_y) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLBitmap__m_getWidth_0 i64 -> i64
fn OpenGLBitmap__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWidth_0 (OpenGLBitmap__uget_image this))
# jsig OpenGLBitmap__m_getHeight_0 i64 -> i64
fn OpenGLBitmap__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getHeight_0 (OpenGLBitmap__uget_image this))
# jsig OpenGLBitmap__m_recycle_0 i64 -> i64
fn OpenGLBitmap__m_recycle_0 (this)
    returning i64
    let this = (jI this)
    (jm_disposeImage_1__hO (DisposalUtil__s_getInstance_0) (OpenGLBitmap__uget_image this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

