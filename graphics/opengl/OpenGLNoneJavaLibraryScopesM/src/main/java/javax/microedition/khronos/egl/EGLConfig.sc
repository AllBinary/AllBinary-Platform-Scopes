# Generated Code Do Not Modify
# jpackage javax.microedition.khronos.egl
# jclass EGLConfig extends Object
global EGLConfig__sinit = 0:i64
# jsig EGLConfig__clinit -> i64
fn EGLConfig__clinit ()
    returning i64
    if ((deref EGLConfig__sinit) != 0:i64)
        return 0:i64
    EGLConfig__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EGLConfig__initFields i64 -> i64
fn EGLConfig__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EGLConfig__init_0 i64 -> i64
fn EGLConfig__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EGLConfig__initFields this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EGLConfig__new_0 -> i64
fn EGLConfig__new_0 ()
    returning i64
    (EGLConfig__clinit)
    local this : i64 = (jnew (deref jcid_EGLConfig) (deref jsize_EGLConfig))
    (EGLConfig__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

