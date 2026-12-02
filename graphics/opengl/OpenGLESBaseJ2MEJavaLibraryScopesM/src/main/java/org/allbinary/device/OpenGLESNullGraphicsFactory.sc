# Generated Code Do Not Modify
# jpackage org.allbinary.device
# jclass OpenGLESNullGraphicsFactory extends Object
global OpenGLESNullGraphicsFactory__sinit = 0:i64
global OpenGLESNullGraphicsFactory__sv_instance = 0:i64
# jsig OpenGLESNullGraphicsFactory__sget_instance -> i64
fn OpenGLESNullGraphicsFactory__sget_instance ()
    returning i64
    (OpenGLESNullGraphicsFactory__clinit)
    return (deref OpenGLESNullGraphicsFactory__sv_instance)
# jsig OpenGLESNullGraphicsFactory__sset_instance i64 -> i64
fn OpenGLESNullGraphicsFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLESNullGraphicsFactory__clinit)
    OpenGLESNullGraphicsFactory__sv_instance = v
    return v
# jsig OpenGLESNullGraphicsFactory__clinit -> i64
fn OpenGLESNullGraphicsFactory__clinit ()
    returning i64
    if ((deref OpenGLESNullGraphicsFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLESNullGraphicsFactory__sinit = 1:i64
    (Object__clinit)
    OpenGLESNullGraphicsFactory__sv_instance = (OpenGLESGraphics__new_0)
    return 0:i64
# jsig OpenGLESNullGraphicsFactory__initFields i64 -> i64
fn OpenGLESNullGraphicsFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESNullGraphicsFactory__init_0 i64 -> i64
fn OpenGLESNullGraphicsFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESNullGraphicsFactory__initFields this)
# jsig OpenGLESNullGraphicsFactory__new_0 -> i64
fn OpenGLESNullGraphicsFactory__new_0 ()
    returning i64
    (OpenGLESNullGraphicsFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESNullGraphicsFactory) (deref jsize_OpenGLESNullGraphicsFactory))
    (OpenGLESNullGraphicsFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESNullGraphicsFactory__s_getInstance_0 -> i64
fn OpenGLESNullGraphicsFactory__s_getInstance_0 ()
    returning i64
    (OpenGLESNullGraphicsFactory__clinit)
    return (OpenGLESNullGraphicsFactory__sget_instance)

