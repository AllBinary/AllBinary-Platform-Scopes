# Generated Code Do Not Modify
# jpackage org.platform.opengl
# jclass OpenGLGLU extends Object
global OpenGLGLU__sinit = 0:i64
global OpenGLGLU__sv_instance = 0:i64
# jsig OpenGLGLU__sget_instance -> i64
fn OpenGLGLU__sget_instance ()
    returning i64
    (OpenGLGLU__clinit)
    return (deref OpenGLGLU__sv_instance)
# jsig OpenGLGLU__sset_instance i64 -> i64
fn OpenGLGLU__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLGLU__clinit)
    OpenGLGLU__sv_instance = v
    return v
# jsig OpenGLGLU__clinit -> i64
fn OpenGLGLU__clinit ()
    returning i64
    if ((deref OpenGLGLU__sinit) != 0:i64)
        return 0:i64
    OpenGLGLU__sinit = 1:i64
    (Object__clinit)
    OpenGLGLU__sv_instance = (OpenGLGLU__new_0)
    return 0:i64
# jsig OpenGLGLU__initFields i64 -> i64
fn OpenGLGLU__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLGLU__init_0 i64 -> i64
fn OpenGLGLU__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLGLU__initFields this)
# jsig OpenGLGLU__new_0 -> i64
fn OpenGLGLU__new_0 ()
    returning i64
    (OpenGLGLU__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLGLU) (deref jsize_OpenGLGLU))
    (OpenGLGLU__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLGLU__s_getInstance_0 -> i64
fn OpenGLGLU__s_getInstance_0 ()
    returning i64
    (OpenGLGLU__clinit)
    return (OpenGLGLU__sget_instance)
# jsig OpenGLGLU__m_gluLookAt_10__pODDDDDDDDD__xGL10_float_float_float_float_float_float_float_float_float i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLGLU__m_gluLookAt_10__pODDDDDDDDD__xGL10_float_float_float_float_float_float_float_float_float (this p_gl p_eyeX p_eyeY p_eyeZ p_centerX p_centerY p_centerZ p_upX p_upY p_upZ)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_eyeX = (jI p_eyeX)
    let p_eyeY = (jI p_eyeY)
    let p_eyeZ = (jI p_eyeZ)
    let p_centerX = (jI p_centerX)
    let p_centerY = (jI p_centerY)
    let p_centerZ = (jI p_centerZ)
    let p_upX = (jI p_upX)
    let p_upY = (jI p_upY)
    let p_upZ = (jI p_upZ)
    local l_gl : i64 = p_gl
    local l_eyeX : i64 = p_eyeX
    local l_eyeY : i64 = p_eyeY
    local l_eyeZ : i64 = p_eyeZ
    local l_centerX : i64 = p_centerX
    local l_centerY : i64 = p_centerY
    local l_centerZ : i64 = p_centerZ
    local l_upX : i64 = p_upX
    local l_upY : i64 = p_upY
    local l_upZ : i64 = p_upZ
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLGLU__m_gluProject_12__pODDDAIAIAIAI__xGL10_float_float_float_floatA_int_floatA_int_intA_int_floatA_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLGLU__m_gluProject_12__pODDDAIAIAIAI__xGL10_float_float_float_floatA_int_floatA_int_intA_int_floatA_int (this p_gl p_objX p_objY p_objZ p_model p_modelOffset p_project p_projectOffset p_view p_viewOffset p_win p_winOffset)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_objX = (jI p_objX)
    let p_objY = (jI p_objY)
    let p_objZ = (jI p_objZ)
    let p_model = (jI p_model)
    let p_modelOffset = (jI p_modelOffset)
    let p_project = (jI p_project)
    let p_projectOffset = (jI p_projectOffset)
    let p_view = (jI p_view)
    let p_viewOffset = (jI p_viewOffset)
    let p_win = (jI p_win)
    let p_winOffset = (jI p_winOffset)
    local l_gl : i64 = p_gl
    local l_objX : i64 = p_objX
    local l_objY : i64 = p_objY
    local l_objZ : i64 = p_objZ
    local l_model : i64 = p_model
    local l_modelOffset : i64 = p_modelOffset
    local l_project : i64 = p_project
    local l_projectOffset : i64 = p_projectOffset
    local l_view : i64 = p_view
    local l_viewOffset : i64 = p_viewOffset
    local l_win : i64 = p_win
    local l_winOffset : i64 = p_winOffset
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLGLU__m_gluUnProject_12__pODDDAIAIAIAI__xGL10_float_float_float_floatA_int_floatA_int_intA_int_floatA_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLGLU__m_gluUnProject_12__pODDDAIAIAIAI__xGL10_float_float_float_floatA_int_floatA_int_intA_int_floatA_int (this p_gl p_winX p_winY p_winZ p_model p_modelOffset p_project p_projectOffset p_view p_viewOffset p_obj p_objOffset)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_winX = (jI p_winX)
    let p_winY = (jI p_winY)
    let p_winZ = (jI p_winZ)
    let p_model = (jI p_model)
    let p_modelOffset = (jI p_modelOffset)
    let p_project = (jI p_project)
    let p_projectOffset = (jI p_projectOffset)
    let p_view = (jI p_view)
    let p_viewOffset = (jI p_viewOffset)
    let p_obj = (jI p_obj)
    let p_objOffset = (jI p_objOffset)
    local l_gl : i64 = p_gl
    local l_winX : i64 = p_winX
    local l_winY : i64 = p_winY
    local l_winZ : i64 = p_winZ
    local l_model : i64 = p_model
    local l_modelOffset : i64 = p_modelOffset
    local l_project : i64 = p_project
    local l_projectOffset : i64 = p_projectOffset
    local l_view : i64 = p_view
    local l_viewOffset : i64 = p_viewOffset
    local l_obj : i64 = p_obj
    local l_objOffset : i64 = p_objOffset
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLGLU__m_glFrustumf_7__pODDDDDD__xGL10_float_float_float_float_float_float i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLGLU__m_glFrustumf_7__pODDDDDD__xGL10_float_float_float_float_float_float (this p_gl p_lt p_rt p_btm p_top p_zNear p_zFar)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_lt = (jI p_lt)
    let p_rt = (jI p_rt)
    let p_btm = (jI p_btm)
    let p_top = (jI p_top)
    let p_zNear = (jI p_zNear)
    let p_zFar = (jI p_zFar)
    local l_gl : i64 = p_gl
    local l_lt : i64 = p_lt
    local l_rt : i64 = p_rt
    local l_btm : i64 = p_btm
    local l_top : i64 = p_top
    local l_zNear : i64 = p_zNear
    local l_zFar : i64 = p_zFar
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

