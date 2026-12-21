# Generated Code Do Not Modify
# jpackage org.allbinary.graphics
# jclass OpenGLBitmapFactory extends PlatformBitmapBaseFactory
# jfield OpenGLBitmapFactory ARGB_8888
global OpenGLBitmapFactory__sinit = 0:i64
global OpenGLBitmapFactory__sv_instance = 0:i64
# jsig OpenGLBitmapFactory__sget_instance -> i64
fn OpenGLBitmapFactory__sget_instance ()
    returning i64
    (OpenGLBitmapFactory__clinit)
    return (deref OpenGLBitmapFactory__sv_instance)
# jsig OpenGLBitmapFactory__sset_instance i64 -> i64
fn OpenGLBitmapFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLBitmapFactory__clinit)
    OpenGLBitmapFactory__sv_instance = v
    return v
# jsig OpenGLBitmapFactory__clinit -> i64
fn OpenGLBitmapFactory__clinit ()
    returning i64
    if ((deref OpenGLBitmapFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLBitmapFactory__sinit = 1:i64
    (PlatformBitmapBaseFactory__clinit)
    OpenGLBitmapFactory__sv_instance = (OpenGLBitmapFactory__new_0)
    return 0:i64
# jsig OpenGLBitmapFactory__initFields i64 -> i64
fn OpenGLBitmapFactory__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLBitmapFactory__uset_ARGB_8888 this (OpenGLBitmapConfig__new_1 (jgetf_ARGB_8888 (Bitmap__sget_Config))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLBitmapFactory__init_0 i64 -> i64
fn OpenGLBitmapFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (PlatformBitmapBaseFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLBitmapFactory__initFields this)
# jsig OpenGLBitmapFactory__new_0 -> i64
fn OpenGLBitmapFactory__new_0 ()
    returning i64
    (OpenGLBitmapFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLBitmapFactory) (deref jsize_OpenGLBitmapFactory))
    (OpenGLBitmapFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLBitmapFactory__s_getInstance_0 -> i64
fn OpenGLBitmapFactory__s_getInstance_0 ()
    returning i64
    (OpenGLBitmapFactory__clinit)
    return (OpenGLBitmapFactory__sget_instance)
# jsig OpenGLBitmapFactory__m_createBitmap_3__pIIO__xint_int_OpenGLBitmapConfig i64 i64 i64 i64 -> i64
fn OpenGLBitmapFactory__m_createBitmap_3__pIIO__xint_int_OpenGLBitmapConfig (this p_width p_height p_config)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_config = (jI p_config)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_config : i64 = p_config
    return (OpenGLBitmap__new_1 (Bitmap__s_createBitmap_3__hIIU (deref l_width) (deref l_height) (jgetf_bitmapConfig (deref l_config))))
# jsig OpenGLBitmapFactory__m_decodeStream_1__pO__xInputStream i64 i64 -> i64
fn OpenGLBitmapFactory__m_decodeStream_1__pO__xInputStream (this p_inputStream)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    local l_inputStream : i64 = p_inputStream
    return (OpenGLBitmap__new_1 (BitmapFactory__s_decodeStream_1__hO__xInputStream (deref l_inputStream)))
# jsig OpenGLBitmapFactory__m_createBitmap_1__pO__xImage i64 i64 -> i64
fn OpenGLBitmapFactory__m_createBitmap_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    return (OpenGLBitmap__new_1 (jm_getBitmap_0 (deref l_image)))

