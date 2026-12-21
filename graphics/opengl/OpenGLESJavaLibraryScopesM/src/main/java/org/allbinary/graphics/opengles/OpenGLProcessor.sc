# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLProcessor extends Object
# jfield OpenGLProcessor logUtil commonStrings
global OpenGLProcessor__sinit = 0:i64
# jsig OpenGLProcessor__clinit -> i64
fn OpenGLProcessor__clinit ()
    returning i64
    if ((deref OpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    OpenGLProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLProcessor__initFields i64 -> i64
fn OpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLProcessor__init_0 i64 -> i64
fn OpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLProcessor__initFields this)
# jsig OpenGLProcessor__new_0 -> i64
fn OpenGLProcessor__new_0 ()
    returning i64
    (OpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLProcessor) (deref jsize_OpenGLProcessor))
    (OpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLProcessor__m_process_1__pO__xGL10 i64 i64 -> i64
fn OpenGLProcessor__m_process_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64

