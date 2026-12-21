# Generated Code Do Not Modify
# jpackage org.platform.opengl
# jclass OpenGLTextureFactory extends PlatformTextureBaseFactory
# jfield OpenGLTextureFactory gluUtils
global OpenGLTextureFactory__sinit = 0:i64
global OpenGLTextureFactory__sv_instance = 0:i64
# jsig OpenGLTextureFactory__sget_instance -> i64
fn OpenGLTextureFactory__sget_instance ()
    returning i64
    (OpenGLTextureFactory__clinit)
    return (deref OpenGLTextureFactory__sv_instance)
# jsig OpenGLTextureFactory__sset_instance i64 -> i64
fn OpenGLTextureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLTextureFactory__clinit)
    OpenGLTextureFactory__sv_instance = v
    return v
# jsig OpenGLTextureFactory__clinit -> i64
fn OpenGLTextureFactory__clinit ()
    returning i64
    if ((deref OpenGLTextureFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLTextureFactory__sinit = 1:i64
    (PlatformTextureBaseFactory__clinit)
    OpenGLTextureFactory__sv_instance = (OpenGLTextureFactory__new_0)
    return 0:i64
# jsig OpenGLTextureFactory__initFields i64 -> i64
fn OpenGLTextureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLTextureFactory__uset_gluUtils this (OpenGLGLUUtils__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLTextureFactory__s_getInstance_0 -> i64
fn OpenGLTextureFactory__s_getInstance_0 ()
    returning i64
    (OpenGLTextureFactory__clinit)
    return (OpenGLTextureFactory__sget_instance)
# jsig OpenGLTextureFactory__init_0 i64 -> i64
fn OpenGLTextureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (PlatformTextureBaseFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLTextureFactory__initFields this)
    return 0:i64
# jsig OpenGLTextureFactory__new_0 -> i64
fn OpenGLTextureFactory__new_0 ()
    returning i64
    (OpenGLTextureFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLTextureFactory) (deref jsize_OpenGLTextureFactory))
    (OpenGLTextureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLTextureFactory__m_load_6__pOIIOIZ__xGL10_int_int_Image_int_boolean i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLTextureFactory__m_load_6__pOIIOIZ__xGL10_int_int_Image_int_boolean (this p_gl p_target p_level p_image p_border p_flip)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_image = (jI p_image)
    let p_border = (jI p_border)
    let p_flip = (jI p_flip)
    local l_gl : i64 = p_gl
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_image : i64 = p_image
    local l_border : i64 = p_border
    local l_flip : i64 = p_flip
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

