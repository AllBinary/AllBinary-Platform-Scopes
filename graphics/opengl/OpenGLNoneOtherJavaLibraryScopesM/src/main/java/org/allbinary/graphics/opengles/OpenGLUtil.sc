# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLUtil extends Object
global OpenGLUtil__sinit = 0:i64
global OpenGLUtil__sv_instance = 0:i64
# jsig OpenGLUtil__sget_instance -> i64
fn OpenGLUtil__sget_instance ()
    returning i64
    (OpenGLUtil__clinit)
    return (deref OpenGLUtil__sv_instance)
# jsig OpenGLUtil__sset_instance i64 -> i64
fn OpenGLUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLUtil__clinit)
    OpenGLUtil__sv_instance = v
    return v
# jsig OpenGLUtil__clinit -> i64
fn OpenGLUtil__clinit ()
    returning i64
    if ((deref OpenGLUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLUtil__sinit = 1:i64
    (Object__clinit)
    OpenGLUtil__sv_instance = (OpenGLUtil__new_0)
    return 0:i64
# jsig OpenGLUtil__initFields i64 -> i64
fn OpenGLUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLUtil__init_0 i64 -> i64
fn OpenGLUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLUtil__initFields this)
# jsig OpenGLUtil__new_0 -> i64
fn OpenGLUtil__new_0 ()
    returning i64
    (OpenGLUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLUtil) (deref jsize_OpenGLUtil))
    (OpenGLUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLUtil__s_getInstance_0 -> i64
fn OpenGLUtil__s_getInstance_0 ()
    returning i64
    (OpenGLUtil__clinit)
    return (OpenGLUtil__sget_instance)
# jsig OpenGLUtil__m_addImage_1__pO__xImage i64 i64 -> i64
fn OpenGLUtil__m_addImage_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    return (deref l_image)
# jsig OpenGLUtil__m_clear_0 i64 -> i64
fn OpenGLUtil__m_clear_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLUtil__m_addRunnable_1__pO__xRunnable i64 i64 -> i64
fn OpenGLUtil__m_addRunnable_1__pO__xRunnable (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    return 0:i64

