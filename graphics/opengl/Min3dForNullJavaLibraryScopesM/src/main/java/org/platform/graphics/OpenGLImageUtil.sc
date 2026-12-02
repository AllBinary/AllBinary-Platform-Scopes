# Generated Code Do Not Modify
# jpackage org.platform.graphics
# jclass OpenGLImageUtil extends OpenGLImageUtilBase
global OpenGLImageUtil__sinit = 0:i64
global OpenGLImageUtil__sv_instance = 0:i64
# jsig OpenGLImageUtil__sget_instance -> i64
fn OpenGLImageUtil__sget_instance ()
    returning i64
    (OpenGLImageUtil__clinit)
    return (deref OpenGLImageUtil__sv_instance)
# jsig OpenGLImageUtil__sset_instance i64 -> i64
fn OpenGLImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLImageUtil__clinit)
    OpenGLImageUtil__sv_instance = v
    return v
# jsig OpenGLImageUtil__clinit -> i64
fn OpenGLImageUtil__clinit ()
    returning i64
    if ((deref OpenGLImageUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLImageUtil__sinit = 1:i64
    (OpenGLImageUtilBase__clinit)
    OpenGLImageUtil__sv_instance = (OpenGLImageUtil__new_0)
    return 0:i64
# jsig OpenGLImageUtil__initFields i64 -> i64
fn OpenGLImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLImageUtil__init_0 i64 -> i64
fn OpenGLImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (OpenGLImageUtilBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLImageUtil__initFields this)
# jsig OpenGLImageUtil__new_0 -> i64
fn OpenGLImageUtil__new_0 ()
    returning i64
    (OpenGLImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLImageUtil) (deref jsize_OpenGLImageUtil))
    (OpenGLImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLImageUtil__s_getInstance_0 -> i64
fn OpenGLImageUtil__s_getInstance_0 ()
    returning i64
    (OpenGLImageUtil__clinit)
    return (OpenGLImageUtil__sget_instance)

