# Generated Code Do Not Modify
# jpackage org.platform.opengl
# jclass OpenGLGLUUtils extends Object
global OpenGLGLUUtils__sinit = 0:i64
global OpenGLGLUUtils__sv_instance = 0:i64
# jsig OpenGLGLUUtils__sget_instance -> i64
fn OpenGLGLUUtils__sget_instance ()
    returning i64
    (OpenGLGLUUtils__clinit)
    return (deref OpenGLGLUUtils__sv_instance)
# jsig OpenGLGLUUtils__sset_instance i64 -> i64
fn OpenGLGLUUtils__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLGLUUtils__clinit)
    OpenGLGLUUtils__sv_instance = v
    return v
# jsig OpenGLGLUUtils__clinit -> i64
fn OpenGLGLUUtils__clinit ()
    returning i64
    if ((deref OpenGLGLUUtils__sinit) != 0:i64)
        return 0:i64
    OpenGLGLUUtils__sinit = 1:i64
    (Object__clinit)
    OpenGLGLUUtils__sv_instance = (OpenGLGLUUtils__new_0)
    return 0:i64
# jsig OpenGLGLUUtils__initFields i64 -> i64
fn OpenGLGLUUtils__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLGLUUtils__init_0 i64 -> i64
fn OpenGLGLUUtils__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLGLUUtils__initFields this)
# jsig OpenGLGLUUtils__new_0 -> i64
fn OpenGLGLUUtils__new_0 ()
    returning i64
    (OpenGLGLUUtils__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLGLUUtils) (deref jsize_OpenGLGLUUtils))
    (OpenGLGLUUtils__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLGLUUtils__s_getInstance_0 -> i64
fn OpenGLGLUUtils__s_getInstance_0 ()
    returning i64
    (OpenGLGLUUtils__clinit)
    return (OpenGLGLUUtils__sget_instance)
# jsig OpenGLGLUUtils__m_makeByteBuffer_2__pOZ__xOpenGLBitmap_boolean i64 i64 i64 -> i64
fn OpenGLGLUUtils__m_makeByteBuffer_2__pOZ__xOpenGLBitmap_boolean (this p_bmp p_flip)
    returning i64
    let this = (jI this)
    let p_bmp = (jI p_bmp)
    let p_flip = (jI p_flip)
    local l_bmp : i64 = p_bmp
    local l_flip : i64 = p_flip
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLGLUUtils__m_texImage2D_8__pOSIIZOIZ__xGL10_String_int_int_boolean_OpenGLESImage_int_boolean i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLGLUUtils__m_texImage2D_8__pOSIIZOIZ__xGL10_String_int_int_boolean_OpenGLESImage_int_boolean (this p_gl p_glVersion p_target p_level p_generateMipMap p_openGLESImage p_border p_flip)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_glVersion = (jI p_glVersion)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_generateMipMap = (jI p_generateMipMap)
    let p_openGLESImage = (jI p_openGLESImage)
    let p_border = (jI p_border)
    let p_flip = (jI p_flip)
    local l_gl : i64 = p_gl
    local l_glVersion : i64 = p_glVersion
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_generateMipMap : i64 = p_generateMipMap
    local l_openGLESImage : i64 = p_openGLESImage
    local l_border : i64 = p_border
    local l_flip : i64 = p_flip
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLGLUUtils__m_texImage2D_8__pOSIIZOIZ__xGL10_String_int_int_boolean_OpenGLBitmap_int_boolean i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLGLUUtils__m_texImage2D_8__pOSIIZOIZ__xGL10_String_int_int_boolean_OpenGLBitmap_int_boolean (this p_gl p_glVersion p_target p_level p_generateMipMap p_bitmap p_border p_flip)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_glVersion = (jI p_glVersion)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_generateMipMap = (jI p_generateMipMap)
    let p_bitmap = (jI p_bitmap)
    let p_border = (jI p_border)
    let p_flip = (jI p_flip)
    local l_gl : i64 = p_gl
    local l_glVersion : i64 = p_glVersion
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_generateMipMap : i64 = p_generateMipMap
    local l_bitmap : i64 = p_bitmap
    local l_border : i64 = p_border
    local l_flip : i64 = p_flip
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

