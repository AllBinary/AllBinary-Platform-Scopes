# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass EnableFacesShaderOpenGLProcessor extends ObjectThreedOpenGLProcessor
global EnableFacesShaderOpenGLProcessor__sinit = 0:i64
global EnableFacesShaderOpenGLProcessor__sv_instance = 0:i64
# jsig EnableFacesShaderOpenGLProcessor__sget_instance -> i64
fn EnableFacesShaderOpenGLProcessor__sget_instance ()
    returning i64
    (EnableFacesShaderOpenGLProcessor__clinit)
    return (deref EnableFacesShaderOpenGLProcessor__sv_instance)
# jsig EnableFacesShaderOpenGLProcessor__sset_instance i64 -> i64
fn EnableFacesShaderOpenGLProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (EnableFacesShaderOpenGLProcessor__clinit)
    EnableFacesShaderOpenGLProcessor__sv_instance = v
    return v
# jsig EnableFacesShaderOpenGLProcessor__clinit -> i64
fn EnableFacesShaderOpenGLProcessor__clinit ()
    returning i64
    if ((deref EnableFacesShaderOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    EnableFacesShaderOpenGLProcessor__sinit = 1:i64
    (ObjectThreedOpenGLProcessor__clinit)
    EnableFacesShaderOpenGLProcessor__sv_instance = (EnableFacesShaderOpenGLProcessor__new_0)
    return 0:i64
# jsig EnableFacesShaderOpenGLProcessor__initFields i64 -> i64
fn EnableFacesShaderOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EnableFacesShaderOpenGLProcessor__s_getInstance_0 -> i64
fn EnableFacesShaderOpenGLProcessor__s_getInstance_0 ()
    returning i64
    (EnableFacesShaderOpenGLProcessor__clinit)
    return (EnableFacesShaderOpenGLProcessor__sget_instance)
# jsig EnableFacesShaderOpenGLProcessor__init_0 i64 -> i64
fn EnableFacesShaderOpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ObjectThreedOpenGLProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EnableFacesShaderOpenGLProcessor__initFields this)
    return 0:i64
# jsig EnableFacesShaderOpenGLProcessor__new_0 -> i64
fn EnableFacesShaderOpenGLProcessor__new_0 ()
    returning i64
    (EnableFacesShaderOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_EnableFacesShaderOpenGLProcessor) (deref jsize_EnableFacesShaderOpenGLProcessor))
    (EnableFacesShaderOpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EnableFacesShaderOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn EnableFacesShaderOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_anyType)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_anyType = (jI p_anyType)
    local l_gl : i64 = p_gl
    local l_anyType : i64 = p_anyType
    return 0:i64

