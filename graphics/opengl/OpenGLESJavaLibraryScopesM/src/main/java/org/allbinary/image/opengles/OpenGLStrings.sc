# Generated Code Do Not Modify
# jpackage org.allbinary.image.opengles
# jclass OpenGLStrings extends Object
# jfield OpenGLStrings GL_ERROR_LABEL SET
global OpenGLStrings__sinit = 0:i64
global OpenGLStrings__sv_instance = 0:i64
# jsig OpenGLStrings__sget_instance -> i64
fn OpenGLStrings__sget_instance ()
    returning i64
    (OpenGLStrings__clinit)
    return (deref OpenGLStrings__sv_instance)
# jsig OpenGLStrings__sset_instance i64 -> i64
fn OpenGLStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLStrings__clinit)
    OpenGLStrings__sv_instance = v
    return v
# jsig OpenGLStrings__clinit -> i64
fn OpenGLStrings__clinit ()
    returning i64
    if ((deref OpenGLStrings__sinit) != 0:i64)
        return 0:i64
    OpenGLStrings__sinit = 1:i64
    (Object__clinit)
    OpenGLStrings__sv_instance = (OpenGLStrings__new_0)
    return 0:i64
# jsig OpenGLStrings__initFields i64 -> i64
fn OpenGLStrings__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLStrings__uset_GL_ERROR_LABEL this (jr_str "GLError: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLStrings__uset_SET this (jr_str "set(GL10)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLStrings__init_0 i64 -> i64
fn OpenGLStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLStrings__initFields this)
# jsig OpenGLStrings__new_0 -> i64
fn OpenGLStrings__new_0 ()
    returning i64
    (OpenGLStrings__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLStrings) (deref jsize_OpenGLStrings))
    (OpenGLStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLStrings__s_getInstance_0 -> i64
fn OpenGLStrings__s_getInstance_0 ()
    returning i64
    (OpenGLStrings__clinit)
    return (OpenGLStrings__sget_instance)

