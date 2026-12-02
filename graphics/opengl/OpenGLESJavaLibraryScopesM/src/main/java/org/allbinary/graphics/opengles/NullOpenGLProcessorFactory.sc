# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass NullOpenGLProcessorFactory extends Object
global NullOpenGLProcessorFactory__sinit = 0:i64
global NullOpenGLProcessorFactory__sv_instance = 0:i64
# jsig NullOpenGLProcessorFactory__sget_instance -> i64
fn NullOpenGLProcessorFactory__sget_instance ()
    returning i64
    (NullOpenGLProcessorFactory__clinit)
    return (deref NullOpenGLProcessorFactory__sv_instance)
# jsig NullOpenGLProcessorFactory__sset_instance i64 -> i64
fn NullOpenGLProcessorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullOpenGLProcessorFactory__clinit)
    NullOpenGLProcessorFactory__sv_instance = v
    return v
# jsig NullOpenGLProcessorFactory__clinit -> i64
fn NullOpenGLProcessorFactory__clinit ()
    returning i64
    if ((deref NullOpenGLProcessorFactory__sinit) != 0:i64)
        return 0:i64
    NullOpenGLProcessorFactory__sinit = 1:i64
    (Object__clinit)
    NullOpenGLProcessorFactory__sv_instance = (OpenGLProcessor__new_0)
    return 0:i64
# jsig NullOpenGLProcessorFactory__initFields i64 -> i64
fn NullOpenGLProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullOpenGLProcessorFactory__init_0 i64 -> i64
fn NullOpenGLProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullOpenGLProcessorFactory__initFields this)
# jsig NullOpenGLProcessorFactory__new_0 -> i64
fn NullOpenGLProcessorFactory__new_0 ()
    returning i64
    (NullOpenGLProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullOpenGLProcessorFactory) (deref jsize_NullOpenGLProcessorFactory))
    (NullOpenGLProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullOpenGLProcessorFactory__s_getInstance_0 -> i64
fn NullOpenGLProcessorFactory__s_getInstance_0 ()
    returning i64
    (NullOpenGLProcessorFactory__clinit)
    return (NullOpenGLProcessorFactory__sget_instance)

