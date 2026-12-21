#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *   
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.opengles
# jclass JOGL11 extends JOGL10 implements GL11
# jfield JOGL11 gl11
global JOGL11__sinit = 0:i64
# jsig JOGL11__clinit -> i64
fn JOGL11__clinit ()
    returning i64
    if ((deref JOGL11__sinit) != 0:i64)
        return 0:i64
    JOGL11__sinit = 1:i64
    (JOGL10__clinit)
    return 0:i64
# jsig JOGL11__initFields i64 -> i64
fn JOGL11__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JOGL11__init_1 i64 i64 -> i64
fn JOGL11__init_1 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (JOGL11__init_2 this (deref l_gl) (deref l_gl))
    return 0:i64
# jsig JOGL11__new_1 i64 -> i64
fn JOGL11__new_1 (p_gl)
    returning i64
    let p_gl = (jI p_gl)
    (JOGL11__clinit)
    local this : i64 = (jnew (deref jcid_JOGL11) (deref jsize_JOGL11))
    (JOGL11__init_1 (deref this) p_gl)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JOGL11__init_2 i64 i64 i64 -> i64
fn JOGL11__init_2 (this p_gl p_gl2)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_gl2 = (jI p_gl2)
    local l_gl : i64 = p_gl
    local l_gl2 : i64 = p_gl2
    (JOGL10__init_2 this (deref l_gl) (deref l_gl2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JOGL11__initFields this)
    (JOGL11__uset_gl11 this (JOGL11__u_getJOGLGL_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__new_2 i64 i64 -> i64
fn JOGL11__new_2 (p_gl p_gl2)
    returning i64
    let p_gl = (jI p_gl)
    let p_gl2 = (jI p_gl2)
    (JOGL11__clinit)
    local this : i64 = (jnew (deref jcid_JOGL11) (deref jsize_JOGL11))
    (JOGL11__init_2 (deref this) p_gl p_gl2)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JOGL11__m_glBindBuffer_2__pII i64 i64 i64 -> i64
fn JOGL11__m_glBindBuffer_2__pII (this p_target p_buffer)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_buffer = (jI p_buffer)
    local l_target : i64 = p_target
    local l_buffer : i64 = p_buffer
    (jm_glBindBuffer_2__hII (JOGL11__uget_gl11 this) (deref l_target) (deref l_buffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glBufferData_4__pIIOI__xint_int_Buffer_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glBufferData_4__pIIOI__xint_int_Buffer_int (this p_target p_size p_data p_usage)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_size = (jI p_size)
    let p_data = (jI p_data)
    let p_usage = (jI p_usage)
    local l_target : i64 = p_target
    local l_size : i64 = p_size
    local l_data : i64 = p_data
    local l_usage : i64 = p_usage
    (jm_glBufferData_4__hIIOI__xint_int_Buffer_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_size) (deref l_data) (deref l_usage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glBufferSubData_4__pIIIO__xint_int_int_Buffer i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glBufferSubData_4__pIIIO__xint_int_int_Buffer (this p_target p_offset p_size p_data)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_offset = (jI p_offset)
    let p_size = (jI p_size)
    let p_data = (jI p_data)
    local l_target : i64 = p_target
    local l_offset : i64 = p_offset
    local l_size : i64 = p_size
    local l_data : i64 = p_data
    (jm_glBufferSubData_4__hIIIO__xint_int_int_Buffer (JOGL11__uget_gl11 this) (deref l_target) (deref l_offset) (deref l_size) (deref l_data))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glClipPlanef_3__pIAI__xint_floatA_int i64 i64 i64 i64 -> i64
fn JOGL11__m_glClipPlanef_3__pIAI__xint_floatA_int (this p_plane p_equation p_offset)
    returning i64
    let this = (jI this)
    let p_plane = (jI p_plane)
    let p_equation = (jI p_equation)
    let p_offset = (jI p_offset)
    local l_plane : i64 = p_plane
    local l_equation : i64 = p_equation
    local l_offset : i64 = p_offset
    (jm_glClipPlanef_3__hIAI__xint_floatA_int (JOGL11__uget_gl11 this) (deref l_plane) (deref l_equation) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glClipPlanef_2__pIO__xint_FloatBuffer i64 i64 i64 -> i64
fn JOGL11__m_glClipPlanef_2__pIO__xint_FloatBuffer (this p_plane p_equation)
    returning i64
    let this = (jI this)
    let p_plane = (jI p_plane)
    let p_equation = (jI p_equation)
    local l_plane : i64 = p_plane
    local l_equation : i64 = p_equation
    (jm_glClipPlanef_2__hIO__xint_FloatBuffer (JOGL11__uget_gl11 this) (deref l_plane) (deref l_equation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glColor4ub_4__pIIII i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glColor4ub_4__pIIII (this p_red p_green p_blue p_alpha)
    returning i64
    let this = (jI this)
    let p_red = (jI p_red)
    let p_green = (jI p_green)
    let p_blue = (jI p_blue)
    let p_alpha = (jI p_alpha)
    local l_red : i64 = p_red
    local l_green : i64 = p_green
    local l_blue : i64 = p_blue
    local l_alpha : i64 = p_alpha
    (jm_glColor4ub_4__hIIII (JOGL11__uget_gl11 this) (deref l_red) (deref l_green) (deref l_blue) (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glColorPointer_4__pIIII i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glColorPointer_4__pIIII (this p_size p_type p_stride p_offset)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_offset = (jI p_offset)
    local l_size : i64 = p_size
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_offset : i64 = p_offset
    (jm_glColorPointer_4__hIIII (JOGL11__uget_gl11 this) (deref l_size) (deref l_type) (deref l_stride) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glDeleteBuffers_3__pIAI__xint_intA_int i64 i64 i64 i64 -> i64
fn JOGL11__m_glDeleteBuffers_3__pIAI__xint_intA_int (this p_n p_buffers p_offset)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_buffers = (jI p_buffers)
    let p_offset = (jI p_offset)
    local l_n : i64 = p_n
    local l_buffers : i64 = p_buffers
    local l_offset : i64 = p_offset
    (jm_glDeleteBuffers_3__hIAI__xint_intA_int (JOGL11__uget_gl11 this) (deref l_n) (deref l_buffers) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glDeleteBuffers_2__pIO__xint_IntBuffer i64 i64 i64 -> i64
fn JOGL11__m_glDeleteBuffers_2__pIO__xint_IntBuffer (this p_n p_buffers)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_buffers = (jI p_buffers)
    local l_n : i64 = p_n
    local l_buffers : i64 = p_buffers
    (jm_glDeleteBuffers_2__hIO__xint_IntBuffer (JOGL11__uget_gl11 this) (deref l_n) (deref l_buffers))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glDrawElements_4__pIIII i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glDrawElements_4__pIIII (this p_mode p_count p_type p_offset)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    let p_count = (jI p_count)
    let p_type = (jI p_type)
    let p_offset = (jI p_offset)
    local l_mode : i64 = p_mode
    local l_count : i64 = p_count
    local l_type : i64 = p_type
    local l_offset : i64 = p_offset
    (jm_glDrawElements_4__hIIII (JOGL11__uget_gl11 this) (deref l_mode) (deref l_count) (deref l_type) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGenBuffers_3__pIAI__xint_intA_int i64 i64 i64 i64 -> i64
fn JOGL11__m_glGenBuffers_3__pIAI__xint_intA_int (this p_n p_buffers p_offset)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_buffers = (jI p_buffers)
    let p_offset = (jI p_offset)
    local l_n : i64 = p_n
    local l_buffers : i64 = p_buffers
    local l_offset : i64 = p_offset
    (jm_glGenBuffers_3__hIAI__xint_intA_int (JOGL11__uget_gl11 this) (deref l_n) (deref l_buffers) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGenBuffers_2__pIO__xint_IntBuffer i64 i64 i64 -> i64
fn JOGL11__m_glGenBuffers_2__pIO__xint_IntBuffer (this p_n p_buffers)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_buffers = (jI p_buffers)
    local l_n : i64 = p_n
    local l_buffers : i64 = p_buffers
    (jm_glGenBuffers_2__hIO__xint_IntBuffer (JOGL11__uget_gl11 this) (deref l_n) (deref l_buffers))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetBufferParameteriv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetBufferParameteriv_4__pIIAI__xint_int_intA_int (this p_target p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glGetBufferParameteriv_4__hIIAI__xint_int_intA_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetBufferParameteriv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetBufferParameteriv_3__pIIO__xint_int_IntBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glGetBufferParameteriv_3__hIIO__xint_int_IntBuffer (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetClipPlanef_3__pIAI__xint_floatA_int i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetClipPlanef_3__pIAI__xint_floatA_int (this p_pname p_eqn p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_eqn = (jI p_eqn)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_eqn : i64 = p_eqn
    local l_offset : i64 = p_offset
    (jm_glGetClipPlanef_3__hIAI__xint_floatA_int (JOGL11__uget_gl11 this) (deref l_pname) (deref l_eqn) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetClipPlanef_2__pIO__xint_FloatBuffer i64 i64 i64 -> i64
fn JOGL11__m_glGetClipPlanef_2__pIO__xint_FloatBuffer (this p_pname p_eqn)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_eqn = (jI p_eqn)
    local l_pname : i64 = p_pname
    local l_eqn : i64 = p_eqn
    (jm_glGetClipPlanef_2__hIO__xint_FloatBuffer (JOGL11__uget_gl11 this) (deref l_pname) (deref l_eqn))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetFloatv_3__pIAI__xint_floatA_int i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetFloatv_3__pIAI__xint_floatA_int (this p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glGetFloatv_3__hIAI__xint_floatA_int (JOGL11__uget_gl11 this) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetFloatv_2__pIO__xint_FloatBuffer i64 i64 i64 -> i64
fn JOGL11__m_glGetFloatv_2__pIO__xint_FloatBuffer (this p_pname p_params)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glGetFloatv_2__hIO__xint_FloatBuffer (JOGL11__uget_gl11 this) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetLightfv_4__pIIAI__xint_int_floatA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetLightfv_4__pIIAI__xint_int_floatA_int (this p_light p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_light = (jI p_light)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_light : i64 = p_light
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glGetLightfv_4__hIIAI__xint_int_floatA_int (JOGL11__uget_gl11 this) (deref l_light) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetLightfv_3__pIIO__xint_int_FloatBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetLightfv_3__pIIO__xint_int_FloatBuffer (this p_light p_pname p_params)
    returning i64
    let this = (jI this)
    let p_light = (jI p_light)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_light : i64 = p_light
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glGetLightfv_3__hIIO__xint_int_FloatBuffer (JOGL11__uget_gl11 this) (deref l_light) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetMaterialfv_4__pIIAI__xint_int_floatA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetMaterialfv_4__pIIAI__xint_int_floatA_int (this p_face p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_face = (jI p_face)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_face : i64 = p_face
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glGetMaterialfv_4__hIIAI__xint_int_floatA_int (JOGL11__uget_gl11 this) (deref l_face) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetMaterialfv_3__pIIO__xint_int_FloatBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetMaterialfv_3__pIIO__xint_int_FloatBuffer (this p_face p_pname p_params)
    returning i64
    let this = (jI this)
    let p_face = (jI p_face)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_face : i64 = p_face
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glGetMaterialfv_3__hIIO__xint_int_FloatBuffer (JOGL11__uget_gl11 this) (deref l_face) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetTexEnviv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetTexEnviv_4__pIIAI__xint_int_intA_int (this p_env p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_env = (jI p_env)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_env : i64 = p_env
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glGetTexEnviv_4__hIIAI__xint_int_intA_int (JOGL11__uget_gl11 this) (deref l_env) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetTexEnviv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetTexEnviv_3__pIIO__xint_int_IntBuffer (this p_env p_pname p_params)
    returning i64
    let this = (jI this)
    let p_env = (jI p_env)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_env : i64 = p_env
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glGetTexEnviv_3__hIIO__xint_int_IntBuffer (JOGL11__uget_gl11 this) (deref l_env) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetTexParameterfv_4__pIIAI__xint_int_floatA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetTexParameterfv_4__pIIAI__xint_int_floatA_int (this p_target p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glGetTexParameterfv_4__hIIAI__xint_int_floatA_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetTexParameterfv_3__pIIO__xint_int_FloatBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetTexParameterfv_3__pIIO__xint_int_FloatBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glGetTexParameterfv_3__hIIO__xint_int_FloatBuffer (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetTexParameteriv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetTexParameteriv_4__pIIAI__xint_int_intA_int (this p_target p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glGetTexParameteriv_4__hIIAI__xint_int_intA_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glGetTexParameteriv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glGetTexParameteriv_3__pIIO__xint_int_IntBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glGetTexParameteriv_3__hIIO__xint_int_IntBuffer (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glIsBuffer_1__pI i64 i64 -> i64
fn JOGL11__m_glIsBuffer_1__pI (this p_buffer)
    returning i64
    let this = (jI this)
    let p_buffer = (jI p_buffer)
    local l_buffer : i64 = p_buffer
    return (jm_glIsBuffer_1__hI (JOGL11__uget_gl11 this) (deref l_buffer))
# jsig JOGL11__m_glIsEnabled_1__pI i64 i64 -> i64
fn JOGL11__m_glIsEnabled_1__pI (this p_cap)
    returning i64
    let this = (jI this)
    let p_cap = (jI p_cap)
    local l_cap : i64 = p_cap
    return (jm_glIsEnabled_1__hI (JOGL11__uget_gl11 this) (deref l_cap))
# jsig JOGL11__m_glIsTexture_1__pI i64 i64 -> i64
fn JOGL11__m_glIsTexture_1__pI (this p_texture)
    returning i64
    let this = (jI this)
    let p_texture = (jI p_texture)
    local l_texture : i64 = p_texture
    return (jm_glIsTexture_1__hI (JOGL11__uget_gl11 this) (deref l_texture))
# jsig JOGL11__m_glNormalPointer_3__pIII i64 i64 i64 i64 -> i64
fn JOGL11__m_glNormalPointer_3__pIII (this p_type p_stride p_offset)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_offset = (jI p_offset)
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_offset : i64 = p_offset
    (jm_glNormalPointer_3__hIII (JOGL11__uget_gl11 this) (deref l_type) (deref l_stride) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glPointParameterf_2__pID i64 i64 i64 -> i64
fn JOGL11__m_glPointParameterf_2__pID (this p_pname p_param)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    (jm_glPointParameterf_2__hID (JOGL11__uget_gl11 this) (deref l_pname) (deref l_param))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glPointParameterfv_3__pIAI__xint_floatA_int i64 i64 i64 i64 -> i64
fn JOGL11__m_glPointParameterfv_3__pIAI__xint_floatA_int (this p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glPointParameterfv_3__hIAI__xint_floatA_int (JOGL11__uget_gl11 this) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glPointParameterfv_2__pIO__xint_FloatBuffer i64 i64 i64 -> i64
fn JOGL11__m_glPointParameterfv_2__pIO__xint_FloatBuffer (this p_pname p_params)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glPointParameterfv_2__hIO__xint_FloatBuffer (JOGL11__uget_gl11 this) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexCoordPointer_4__pIIII i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexCoordPointer_4__pIIII (this p_size p_type p_stride p_offset)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_offset = (jI p_offset)
    local l_size : i64 = p_size
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_offset : i64 = p_offset
    (jm_glTexCoordPointer_4__hIIII (JOGL11__uget_gl11 this) (deref l_size) (deref l_type) (deref l_stride) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexEnvi_3__pIII i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexEnvi_3__pIII (this p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    (jm_glTexEnvi_3__hIII (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_param))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexEnviv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexEnviv_4__pIIAI__xint_int_intA_int (this p_target p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glTexEnviv_4__hIIAI__xint_int_intA_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexEnviv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexEnviv_3__pIIO__xint_int_IntBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glTexEnviv_3__hIIO__xint_int_IntBuffer (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexParameterfv_4__pIIAI__xint_int_floatA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexParameterfv_4__pIIAI__xint_int_floatA_int (this p_target p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glTexParameterfv_4__hIIAI__xint_int_floatA_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexParameterfv_3__pIIO__xint_int_FloatBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexParameterfv_3__pIIO__xint_int_FloatBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glTexParameterfv_3__hIIO__xint_int_FloatBuffer (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexParameteri_3__pIII i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexParameteri_3__pIII (this p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    (jm_glTexParameteri_3__hIII (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_param))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexParameteriv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexParameteriv_4__pIIAI__xint_int_intA_int (this p_target p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glTexParameteriv_4__hIIAI__xint_int_intA_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexParameteriv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexParameteriv_3__pIIO__xint_int_IntBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    (jm_glTexParameteriv_3__hIIO__xint_int_IntBuffer (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glTexParameterxv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glTexParameterxv_4__pIIAI__xint_int_intA_int (this p_target p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    (jm_glTexParameteriv_4__hIIAI__xint_int_intA_int (JOGL11__uget_gl11 this) (deref l_target) (deref l_pname) (deref l_params) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JOGL11__m_glVertexPointer_4__pIIII i64 i64 i64 i64 i64 -> i64
fn JOGL11__m_glVertexPointer_4__pIIII (this p_size p_type p_stride p_offset)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_offset = (jI p_offset)
    local l_size : i64 = p_size
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_offset : i64 = p_offset
    (jm_glVertexPointer_4__hIIII (JOGL11__uget_gl11 this) (deref l_size) (deref l_type) (deref l_stride) (deref l_offset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

