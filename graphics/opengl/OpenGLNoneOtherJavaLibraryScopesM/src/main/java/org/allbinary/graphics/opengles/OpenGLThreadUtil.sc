# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLThreadUtil extends Object
global OpenGLThreadUtil__sinit = 0:i64
global OpenGLThreadUtil__sv_instance = 0:i64
# jsig OpenGLThreadUtil__sget_instance -> i64
fn OpenGLThreadUtil__sget_instance ()
    returning i64
    (OpenGLThreadUtil__clinit)
    return (deref OpenGLThreadUtil__sv_instance)
# jsig OpenGLThreadUtil__sset_instance i64 -> i64
fn OpenGLThreadUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLThreadUtil__clinit)
    OpenGLThreadUtil__sv_instance = v
    return v
# jsig OpenGLThreadUtil__clinit -> i64
fn OpenGLThreadUtil__clinit ()
    returning i64
    if ((deref OpenGLThreadUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLThreadUtil__sinit = 1:i64
    (Object__clinit)
    OpenGLThreadUtil__sv_instance = (OpenGLThreadUtil__new_0)
    return 0:i64
# jsig OpenGLThreadUtil__initFields i64 -> i64
fn OpenGLThreadUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLThreadUtil__init_0 i64 -> i64
fn OpenGLThreadUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLThreadUtil__initFields this)
# jsig OpenGLThreadUtil__new_0 -> i64
fn OpenGLThreadUtil__new_0 ()
    returning i64
    (OpenGLThreadUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLThreadUtil) (deref jsize_OpenGLThreadUtil))
    (OpenGLThreadUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLThreadUtil__s_getInstance_0 -> i64
fn OpenGLThreadUtil__s_getInstance_0 ()
    returning i64
    (OpenGLThreadUtil__clinit)
    return (OpenGLThreadUtil__sget_instance)
# jsig OpenGLThreadUtil__m_set_1__pO__xAny i64 i64 -> i64
fn OpenGLThreadUtil__m_set_1__pO__xAny (this p_glSurfaceView)
    returning i64
    let this = (jI this)
    let p_glSurfaceView = (jI p_glSurfaceView)
    local l_glSurfaceView : i64 = p_glSurfaceView
    return 0:i64
# jsig OpenGLThreadUtil__m_onPause_0 i64 -> i64
fn OpenGLThreadUtil__m_onPause_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLThreadUtil__m_onResume_0 i64 -> i64
fn OpenGLThreadUtil__m_onResume_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

