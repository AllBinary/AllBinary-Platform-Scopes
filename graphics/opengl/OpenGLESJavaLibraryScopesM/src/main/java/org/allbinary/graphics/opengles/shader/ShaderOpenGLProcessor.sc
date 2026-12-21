# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles.shader
# jclass ShaderOpenGLProcessor extends OpenGLProcessor
global ShaderOpenGLProcessor__sinit = 0:i64
# jsig ShaderOpenGLProcessor__clinit -> i64
fn ShaderOpenGLProcessor__clinit ()
    returning i64
    if ((deref ShaderOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    ShaderOpenGLProcessor__sinit = 1:i64
    (OpenGLProcessor__clinit)
    return 0:i64
# jsig ShaderOpenGLProcessor__initFields i64 -> i64
fn ShaderOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShaderOpenGLProcessor__init_0 i64 -> i64
fn ShaderOpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (OpenGLProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderOpenGLProcessor__initFields this)
    return 0:i64
# jsig ShaderOpenGLProcessor__new_0 -> i64
fn ShaderOpenGLProcessor__new_0 ()
    returning i64
    (ShaderOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ShaderOpenGLProcessor) (deref jsize_ShaderOpenGLProcessor))
    (ShaderOpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShaderOpenGLProcessor__m_process0_1__pO__xGL10 i64 i64 -> i64
fn ShaderOpenGLProcessor__m_process0_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig ShaderOpenGLProcessor__m_process1_1__pO__xGL10 i64 i64 -> i64
fn ShaderOpenGLProcessor__m_process1_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig ShaderOpenGLProcessor__m_process_1__pO__xGL10 i64 i64 -> i64
fn ShaderOpenGLProcessor__m_process_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig ShaderOpenGLProcessor__m_process2_1__pO__xGL10 i64 i64 -> i64
fn ShaderOpenGLProcessor__m_process2_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig ShaderOpenGLProcessor__m_process3_1__pO__xGL10 i64 i64 -> i64
fn ShaderOpenGLProcessor__m_process3_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64

