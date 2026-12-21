# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles.shader
# jclass OpenGLObject3dProcessor extends Object
# jfield OpenGLObject3dProcessor commonStrings
global OpenGLObject3dProcessor__sinit = 0:i64
# jsig OpenGLObject3dProcessor__clinit -> i64
fn OpenGLObject3dProcessor__clinit ()
    returning i64
    if ((deref OpenGLObject3dProcessor__sinit) != 0:i64)
        return 0:i64
    OpenGLObject3dProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLObject3dProcessor__initFields i64 -> i64
fn OpenGLObject3dProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLObject3dProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLObject3dProcessor__init_0 i64 -> i64
fn OpenGLObject3dProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLObject3dProcessor__initFields this)
# jsig OpenGLObject3dProcessor__new_0 -> i64
fn OpenGLObject3dProcessor__new_0 ()
    returning i64
    (OpenGLObject3dProcessor__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLObject3dProcessor) (deref jsize_OpenGLObject3dProcessor))
    (OpenGLObject3dProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLObject3dProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn OpenGLObject3dProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_object3d)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_object3d = (jI p_object3d)
    local l_gl : i64 = p_gl
    local l_object3d : i64 = p_object3d
    return 0:i64
# jsig OpenGLObject3dProcessor__m_process_3__pOOI__xGL10_Any_int i64 i64 i64 i64 -> i64
fn OpenGLObject3dProcessor__m_process_3__pOOI__xGL10_Any_int (this p_gl p_object3d p_index)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_object3d = (jI p_object3d)
    let p_index = (jI p_index)
    local l_gl : i64 = p_gl
    local l_object3d : i64 = p_object3d
    local l_index : i64 = p_index
    return 0:i64

