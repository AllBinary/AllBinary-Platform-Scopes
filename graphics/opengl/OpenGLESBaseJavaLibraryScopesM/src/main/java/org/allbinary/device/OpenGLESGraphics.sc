# Generated Code Do Not Modify
# jpackage org.allbinary.device
# jclass OpenGLESGraphics extends Graphics implements OpenGLSurfaceChangedInterface GraphicsInterface
# jfield OpenGLESGraphics commonStrings gl
global OpenGLESGraphics__sinit = 0:i64
# jsig OpenGLESGraphics__clinit -> i64
fn OpenGLESGraphics__clinit ()
    returning i64
    if ((deref OpenGLESGraphics__sinit) != 0:i64)
        return 0:i64
    OpenGLESGraphics__sinit = 1:i64
    (Graphics__clinit)
    return 0:i64
# jsig OpenGLESGraphics__initFields i64 -> i64
fn OpenGLESGraphics__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESGraphics__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGraphics__uset_gl this (NullGL10__sget_NULL_GL10))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGraphics__init_0 i64 -> i64
fn OpenGLESGraphics__init_0 (this)
    returning i64
    let this = (jI this)
    (Graphics__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGraphics__initFields this)
    return 0:i64
# jsig OpenGLESGraphics__new_0 -> i64
fn OpenGLESGraphics__new_0 ()
    returning i64
    (OpenGLESGraphics__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESGraphics) (deref jsize_OpenGLESGraphics))
    (OpenGLESGraphics__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGraphics__m_updateGL_1__pO__xGL i64 i64 -> i64
fn OpenGLESGraphics__m_updateGL_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig OpenGLESGraphics__m_set_1__pO__xGL i64 i64 -> i64
fn OpenGLESGraphics__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig OpenGLESGraphics__m_init_0 i64 -> i64
fn OpenGLESGraphics__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESGraphics__m_update_0 i64 -> i64
fn OpenGLESGraphics__m_update_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESGraphics__m_setOrthoginalMode_0 i64 -> i64
fn OpenGLESGraphics__m_setOrthoginalMode_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESGraphics__m_setCameraMode_0 i64 -> i64
fn OpenGLESGraphics__m_setCameraMode_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESGraphics__m_getGl10_0 i64 -> i64
fn OpenGLESGraphics__m_getGl10_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLESGraphics__uget_gl this)
# jsig OpenGLESGraphics__m_setFontDebug_2__pOO__xFont_FontDebugBase i64 i64 i64 -> i64
fn OpenGLESGraphics__m_setFontDebug_2__pOO__xFont_FontDebugBase (this p_font p_fontDebug)
    returning i64
    let this = (jI this)
    let p_font = (jI p_font)
    let p_fontDebug = (jI p_fontDebug)
    local l_font : i64 = p_font
    local l_fontDebug : i64 = p_fontDebug
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

