#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.device
# jclass NullGL10 extends Object implements GL10
global NullGL10__sinit = 0:i64
global NullGL10__sv_NULL_GL10 = 0:i64
# jsig NullGL10__sget_NULL_GL10 -> i64
fn NullGL10__sget_NULL_GL10 ()
    returning i64
    (NullGL10__clinit)
    return (deref NullGL10__sv_NULL_GL10)
# jsig NullGL10__sset_NULL_GL10 i64 -> i64
fn NullGL10__sset_NULL_GL10 (v)
    returning i64
    let v = (jI v)
    (NullGL10__clinit)
    NullGL10__sv_NULL_GL10 = v
    return v
# jsig NullGL10__clinit -> i64
fn NullGL10__clinit ()
    returning i64
    if ((deref NullGL10__sinit) != 0:i64)
        return 0:i64
    NullGL10__sinit = 1:i64
    (Object__clinit)
    NullGL10__sv_NULL_GL10 = (NullGL10__new_0)
    return 0:i64
# jsig NullGL10__initFields i64 -> i64
fn NullGL10__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__init_0 i64 -> i64
fn NullGL10__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullGL10__initFields this)
# jsig NullGL10__new_0 -> i64
fn NullGL10__new_0 ()
    returning i64
    (NullGL10__clinit)
    local this : i64 = (jnew (deref jcid_NullGL10) (deref jsize_NullGL10))
    (NullGL10__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullGL10__m_glActiveTexture_1__pI i64 i64 -> i64
fn NullGL10__m_glActiveTexture_1__pI (this p_texture)
    returning i64
    let this = (jI this)
    let p_texture = (jI p_texture)
    local l_texture : i64 = p_texture
    return 0:i64
# jsig NullGL10__m_glAlphaFunc_2__pID i64 i64 i64 -> i64
fn NullGL10__m_glAlphaFunc_2__pID (this p_func p_ref)
    returning i64
    let this = (jI this)
    let p_func = (jI p_func)
    let p_ref = (jI p_ref)
    local l_func : i64 = p_func
    local l_ref : i64 = p_ref
    return 0:i64
# jsig NullGL10__m_glAlphaFuncx_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glAlphaFuncx_2__pII (this p_func p_ref)
    returning i64
    let this = (jI this)
    let p_func = (jI p_func)
    let p_ref = (jI p_ref)
    local l_func : i64 = p_func
    local l_ref : i64 = p_ref
    return 0:i64
# jsig NullGL10__m_glBindTexture_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glBindTexture_2__pII (this p_target p_texture)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_texture = (jI p_texture)
    local l_target : i64 = p_target
    local l_texture : i64 = p_texture
    return 0:i64
# jsig NullGL10__m_glBlendFunc_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glBlendFunc_2__pII (this p_sfactor p_dfactor)
    returning i64
    let this = (jI this)
    let p_sfactor = (jI p_sfactor)
    let p_dfactor = (jI p_dfactor)
    local l_sfactor : i64 = p_sfactor
    local l_dfactor : i64 = p_dfactor
    return 0:i64
# jsig NullGL10__m_glClear_1__pI i64 i64 -> i64
fn NullGL10__m_glClear_1__pI (this p_mask)
    returning i64
    let this = (jI this)
    let p_mask = (jI p_mask)
    local l_mask : i64 = p_mask
    return 0:i64
# jsig NullGL10__m_glClearColor_4__pDDDD i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glClearColor_4__pDDDD (this p_red p_green p_blue p_alpha)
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
    return 0:i64
# jsig NullGL10__m_glClearColorx_4__pIIII i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glClearColorx_4__pIIII (this p_red p_green p_blue p_alpha)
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
    return 0:i64
# jsig NullGL10__m_glClearDepthf_1__pD i64 i64 -> i64
fn NullGL10__m_glClearDepthf_1__pD (this p_depth)
    returning i64
    let this = (jI this)
    let p_depth = (jI p_depth)
    local l_depth : i64 = p_depth
    return 0:i64
# jsig NullGL10__m_glClearDepthx_1__pI i64 i64 -> i64
fn NullGL10__m_glClearDepthx_1__pI (this p_depth)
    returning i64
    let this = (jI this)
    let p_depth = (jI p_depth)
    local l_depth : i64 = p_depth
    return 0:i64
# jsig NullGL10__m_glClearStencil_1__pI i64 i64 -> i64
fn NullGL10__m_glClearStencil_1__pI (this p_s)
    returning i64
    let this = (jI this)
    let p_s = (jI p_s)
    local l_s : i64 = p_s
    return 0:i64
# jsig NullGL10__m_glClientActiveTexture_1__pI i64 i64 -> i64
fn NullGL10__m_glClientActiveTexture_1__pI (this p_texture)
    returning i64
    let this = (jI this)
    let p_texture = (jI p_texture)
    local l_texture : i64 = p_texture
    return 0:i64
# jsig NullGL10__m_glColor4f_4__pDDDD i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glColor4f_4__pDDDD (this p_red p_green p_blue p_alpha)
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
    return 0:i64
# jsig NullGL10__m_glColor4x_4__pIIII i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glColor4x_4__pIIII (this p_red p_green p_blue p_alpha)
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
    return 0:i64
# jsig NullGL10__m_glColorMask_4__pZZZZ i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glColorMask_4__pZZZZ (this p_red p_green p_blue p_alpha)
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
    return 0:i64
# jsig NullGL10__m_glColorPointer_4__pIIIO__xint_int_int_Buffer i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glColorPointer_4__pIIIO__xint_int_int_Buffer (this p_size p_type p_stride p_pointer)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_pointer = (jI p_pointer)
    local l_size : i64 = p_size
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_pointer : i64 = p_pointer
    return 0:i64
# jsig NullGL10__m_glCompressedTexImage2D_8__pIIIIIIIO__xint_int_int_int_int_int_int_Buffer i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glCompressedTexImage2D_8__pIIIIIIIO__xint_int_int_int_int_int_int_Buffer (this p_target p_level p_internalformat p_width p_height p_border p_imageSize p_data)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_internalformat = (jI p_internalformat)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_border = (jI p_border)
    let p_imageSize = (jI p_imageSize)
    let p_data = (jI p_data)
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_internalformat : i64 = p_internalformat
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_border : i64 = p_border
    local l_imageSize : i64 = p_imageSize
    local l_data : i64 = p_data
    return 0:i64
# jsig NullGL10__m_glCompressedTexSubImage2D_9__pIIIIIIIIO__xint_int_int_int_int_int_int_int_Buffer i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glCompressedTexSubImage2D_9__pIIIIIIIIO__xint_int_int_int_int_int_int_int_Buffer (this p_target p_level p_xoffset p_yoffset p_width p_height p_format p_imageSize p_data)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_xoffset = (jI p_xoffset)
    let p_yoffset = (jI p_yoffset)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_format = (jI p_format)
    let p_imageSize = (jI p_imageSize)
    let p_data = (jI p_data)
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_xoffset : i64 = p_xoffset
    local l_yoffset : i64 = p_yoffset
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_format : i64 = p_format
    local l_imageSize : i64 = p_imageSize
    local l_data : i64 = p_data
    return 0:i64
# jsig NullGL10__m_glCopyTexImage2D_8__pIIIIIIII i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glCopyTexImage2D_8__pIIIIIIII (this p_target p_level p_internalformat p_x p_y p_width p_height p_border)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_internalformat = (jI p_internalformat)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_border = (jI p_border)
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_internalformat : i64 = p_internalformat
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_border : i64 = p_border
    return 0:i64
# jsig NullGL10__m_glCopyTexSubImage2D_8__pIIIIIIII i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glCopyTexSubImage2D_8__pIIIIIIII (this p_target p_level p_xoffset p_yoffset p_x p_y p_width p_height)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_xoffset = (jI p_xoffset)
    let p_yoffset = (jI p_yoffset)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_xoffset : i64 = p_xoffset
    local l_yoffset : i64 = p_yoffset
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return 0:i64
# jsig NullGL10__m_glCullFace_1__pI i64 i64 -> i64
fn NullGL10__m_glCullFace_1__pI (this p_mode)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    local l_mode : i64 = p_mode
    return 0:i64
# jsig NullGL10__m_glDeleteTextures_3__pIAI__xint_intA_int i64 i64 i64 i64 -> i64
fn NullGL10__m_glDeleteTextures_3__pIAI__xint_intA_int (this p_n p_textures p_offset)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_textures = (jI p_textures)
    let p_offset = (jI p_offset)
    local l_n : i64 = p_n
    local l_textures : i64 = p_textures
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glDeleteTextures_2__pIO__xint_IntBuffer i64 i64 i64 -> i64
fn NullGL10__m_glDeleteTextures_2__pIO__xint_IntBuffer (this p_n p_textures)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_textures = (jI p_textures)
    local l_n : i64 = p_n
    local l_textures : i64 = p_textures
    return 0:i64
# jsig NullGL10__m_glDepthFunc_1__pI i64 i64 -> i64
fn NullGL10__m_glDepthFunc_1__pI (this p_func)
    returning i64
    let this = (jI this)
    let p_func = (jI p_func)
    local l_func : i64 = p_func
    return 0:i64
# jsig NullGL10__m_glDepthMask_1__pZ i64 i64 -> i64
fn NullGL10__m_glDepthMask_1__pZ (this p_flag)
    returning i64
    let this = (jI this)
    let p_flag = (jI p_flag)
    local l_flag : i64 = p_flag
    return 0:i64
# jsig NullGL10__m_glDepthRangef_2__pDD i64 i64 i64 -> i64
fn NullGL10__m_glDepthRangef_2__pDD (this p_zNear p_zFar)
    returning i64
    let this = (jI this)
    let p_zNear = (jI p_zNear)
    let p_zFar = (jI p_zFar)
    local l_zNear : i64 = p_zNear
    local l_zFar : i64 = p_zFar
    return 0:i64
# jsig NullGL10__m_glDepthRangex_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glDepthRangex_2__pII (this p_zNear p_zFar)
    returning i64
    let this = (jI this)
    let p_zNear = (jI p_zNear)
    let p_zFar = (jI p_zFar)
    local l_zNear : i64 = p_zNear
    local l_zFar : i64 = p_zFar
    return 0:i64
# jsig NullGL10__m_glDisable_1__pI i64 i64 -> i64
fn NullGL10__m_glDisable_1__pI (this p_cap)
    returning i64
    let this = (jI this)
    let p_cap = (jI p_cap)
    local l_cap : i64 = p_cap
    return 0:i64
# jsig NullGL10__m_glDisableClientState_1__pI i64 i64 -> i64
fn NullGL10__m_glDisableClientState_1__pI (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return 0:i64
# jsig NullGL10__m_glDrawArrays_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glDrawArrays_3__pIII (this p_mode p_first p_count)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    let p_first = (jI p_first)
    let p_count = (jI p_count)
    local l_mode : i64 = p_mode
    local l_first : i64 = p_first
    local l_count : i64 = p_count
    return 0:i64
# jsig NullGL10__m_glDrawElements_4__pIIIO__xint_int_int_Buffer i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glDrawElements_4__pIIIO__xint_int_int_Buffer (this p_mode p_count p_type p_indices)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    let p_count = (jI p_count)
    let p_type = (jI p_type)
    let p_indices = (jI p_indices)
    local l_mode : i64 = p_mode
    local l_count : i64 = p_count
    local l_type : i64 = p_type
    local l_indices : i64 = p_indices
    return 0:i64
# jsig NullGL10__m_glEnable_1__pI i64 i64 -> i64
fn NullGL10__m_glEnable_1__pI (this p_cap)
    returning i64
    let this = (jI this)
    let p_cap = (jI p_cap)
    local l_cap : i64 = p_cap
    return 0:i64
# jsig NullGL10__m_glEnableClientState_1__pI i64 i64 -> i64
fn NullGL10__m_glEnableClientState_1__pI (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return 0:i64
# jsig NullGL10__m_glFinish_0 i64 -> i64
fn NullGL10__m_glFinish_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__m_glFlush_0 i64 -> i64
fn NullGL10__m_glFlush_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__m_glFogf_2__pID i64 i64 i64 -> i64
fn NullGL10__m_glFogf_2__pID (this p_pname p_param)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glFogfv_3__pIAI__xint_floatA_int i64 i64 i64 i64 -> i64
fn NullGL10__m_glFogfv_3__pIAI__xint_floatA_int (this p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glFogfv_2__pIO__xint_FloatBuffer i64 i64 i64 -> i64
fn NullGL10__m_glFogfv_2__pIO__xint_FloatBuffer (this p_pname p_params)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glFogx_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glFogx_2__pII (this p_pname p_param)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glFogxv_3__pIAI__xint_intA_int i64 i64 i64 i64 -> i64
fn NullGL10__m_glFogxv_3__pIAI__xint_intA_int (this p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glFogxv_2__pIO__xint_IntBuffer i64 i64 i64 -> i64
fn NullGL10__m_glFogxv_2__pIO__xint_IntBuffer (this p_pname p_params)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glFrontFace_1__pI i64 i64 -> i64
fn NullGL10__m_glFrontFace_1__pI (this p_mode)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    local l_mode : i64 = p_mode
    return 0:i64
# jsig NullGL10__m_glFrustumf_6__pDDDDDD i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glFrustumf_6__pDDDDDD (this p_left p_right p_bottom p_top p_zNear p_zFar)
    returning i64
    let this = (jI this)
    let p_left = (jI p_left)
    let p_right = (jI p_right)
    let p_bottom = (jI p_bottom)
    let p_top = (jI p_top)
    let p_zNear = (jI p_zNear)
    let p_zFar = (jI p_zFar)
    local l_left : i64 = p_left
    local l_right : i64 = p_right
    local l_bottom : i64 = p_bottom
    local l_top : i64 = p_top
    local l_zNear : i64 = p_zNear
    local l_zFar : i64 = p_zFar
    return 0:i64
# jsig NullGL10__m_glFrustumx_6__pIIIIII i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glFrustumx_6__pIIIIII (this p_left p_right p_bottom p_top p_zNear p_zFar)
    returning i64
    let this = (jI this)
    let p_left = (jI p_left)
    let p_right = (jI p_right)
    let p_bottom = (jI p_bottom)
    let p_top = (jI p_top)
    let p_zNear = (jI p_zNear)
    let p_zFar = (jI p_zFar)
    local l_left : i64 = p_left
    local l_right : i64 = p_right
    local l_bottom : i64 = p_bottom
    local l_top : i64 = p_top
    local l_zNear : i64 = p_zNear
    local l_zFar : i64 = p_zFar
    return 0:i64
# jsig NullGL10__m_glGenTextures_3__pIAI__xint_intA_int i64 i64 i64 i64 -> i64
fn NullGL10__m_glGenTextures_3__pIAI__xint_intA_int (this p_n p_textures p_offset)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_textures = (jI p_textures)
    let p_offset = (jI p_offset)
    local l_n : i64 = p_n
    local l_textures : i64 = p_textures
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glGenTextures_2__pIO__xint_IntBuffer i64 i64 i64 -> i64
fn NullGL10__m_glGenTextures_2__pIO__xint_IntBuffer (this p_n p_textures)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    let p_textures = (jI p_textures)
    local l_n : i64 = p_n
    local l_textures : i64 = p_textures
    return 0:i64
# jsig NullGL10__m_glGetError_0 i64 -> i64
fn NullGL10__m_glGetError_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__m_glGetIntegerv_3__pIAI__xint_intA_int i64 i64 i64 i64 -> i64
fn NullGL10__m_glGetIntegerv_3__pIAI__xint_intA_int (this p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glGetIntegerv_2__pIO__xint_IntBuffer i64 i64 i64 -> i64
fn NullGL10__m_glGetIntegerv_2__pIO__xint_IntBuffer (this p_pname p_params)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glGetString_1__pI i64 i64 -> i64
fn NullGL10__m_glGetString_1__pI (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig NullGL10__m_glHint_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glHint_2__pII (this p_target p_mode)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_mode = (jI p_mode)
    local l_target : i64 = p_target
    local l_mode : i64 = p_mode
    return 0:i64
# jsig NullGL10__m_glLightModelf_2__pID i64 i64 i64 -> i64
fn NullGL10__m_glLightModelf_2__pID (this p_pname p_param)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glLightModelfv_3__pIAI__xint_floatA_int i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightModelfv_3__pIAI__xint_floatA_int (this p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glLightModelfv_2__pIO__xint_FloatBuffer i64 i64 i64 -> i64
fn NullGL10__m_glLightModelfv_2__pIO__xint_FloatBuffer (this p_pname p_params)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glLightModelx_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glLightModelx_2__pII (this p_pname p_param)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glLightModelxv_3__pIAI__xint_intA_int i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightModelxv_3__pIAI__xint_intA_int (this p_pname p_params p_offset)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    let p_offset = (jI p_offset)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glLightModelxv_2__pIO__xint_IntBuffer i64 i64 i64 -> i64
fn NullGL10__m_glLightModelxv_2__pIO__xint_IntBuffer (this p_pname p_params)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glLightf_3__pIID i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightf_3__pIID (this p_light p_pname p_param)
    returning i64
    let this = (jI this)
    let p_light = (jI p_light)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_light : i64 = p_light
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glLightfv_4__pIIAI__xint_int_floatA_int i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightfv_4__pIIAI__xint_int_floatA_int (this p_light p_pname p_params p_offset)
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
    return 0:i64
# jsig NullGL10__m_glLightfv_3__pIIO__xint_int_FloatBuffer i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightfv_3__pIIO__xint_int_FloatBuffer (this p_light p_pname p_params)
    returning i64
    let this = (jI this)
    let p_light = (jI p_light)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_light : i64 = p_light
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glLightx_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightx_3__pIII (this p_light p_pname p_param)
    returning i64
    let this = (jI this)
    let p_light = (jI p_light)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_light : i64 = p_light
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glLightxv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightxv_4__pIIAI__xint_int_intA_int (this p_light p_pname p_params p_offset)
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
    return 0:i64
# jsig NullGL10__m_glLightxv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn NullGL10__m_glLightxv_3__pIIO__xint_int_IntBuffer (this p_light p_pname p_params)
    returning i64
    let this = (jI this)
    let p_light = (jI p_light)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_light : i64 = p_light
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glLineWidth_1__pD i64 i64 -> i64
fn NullGL10__m_glLineWidth_1__pD (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    return 0:i64
# jsig NullGL10__m_glLineWidthx_1__pI i64 i64 -> i64
fn NullGL10__m_glLineWidthx_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    return 0:i64
# jsig NullGL10__m_glLoadIdentity_0 i64 -> i64
fn NullGL10__m_glLoadIdentity_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__m_glLoadMatrixf_2__pAI__xfloatA_int i64 i64 i64 -> i64
fn NullGL10__m_glLoadMatrixf_2__pAI__xfloatA_int (this p_m p_offset)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    let p_offset = (jI p_offset)
    local l_m : i64 = p_m
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glLoadMatrixf_1__pO__xFloatBuffer i64 i64 -> i64
fn NullGL10__m_glLoadMatrixf_1__pO__xFloatBuffer (this p_m)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    local l_m : i64 = p_m
    return 0:i64
# jsig NullGL10__m_glLoadMatrixx_2__pAI__xintA_int i64 i64 i64 -> i64
fn NullGL10__m_glLoadMatrixx_2__pAI__xintA_int (this p_m p_offset)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    let p_offset = (jI p_offset)
    local l_m : i64 = p_m
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glLoadMatrixx_1__pO__xIntBuffer i64 i64 -> i64
fn NullGL10__m_glLoadMatrixx_1__pO__xIntBuffer (this p_m)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    local l_m : i64 = p_m
    return 0:i64
# jsig NullGL10__m_glLogicOp_1__pI i64 i64 -> i64
fn NullGL10__m_glLogicOp_1__pI (this p_opcode)
    returning i64
    let this = (jI this)
    let p_opcode = (jI p_opcode)
    local l_opcode : i64 = p_opcode
    return 0:i64
# jsig NullGL10__m_glMaterialf_3__pIID i64 i64 i64 i64 -> i64
fn NullGL10__m_glMaterialf_3__pIID (this p_face p_pname p_param)
    returning i64
    let this = (jI this)
    let p_face = (jI p_face)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_face : i64 = p_face
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glMaterialfv_4__pIIAI__xint_int_floatA_int i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glMaterialfv_4__pIIAI__xint_int_floatA_int (this p_face p_pname p_params p_offset)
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
    return 0:i64
# jsig NullGL10__m_glMaterialfv_3__pIIO__xint_int_FloatBuffer i64 i64 i64 i64 -> i64
fn NullGL10__m_glMaterialfv_3__pIIO__xint_int_FloatBuffer (this p_face p_pname p_params)
    returning i64
    let this = (jI this)
    let p_face = (jI p_face)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_face : i64 = p_face
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glMaterialx_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glMaterialx_3__pIII (this p_face p_pname p_param)
    returning i64
    let this = (jI this)
    let p_face = (jI p_face)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_face : i64 = p_face
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glMaterialxv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glMaterialxv_4__pIIAI__xint_int_intA_int (this p_face p_pname p_params p_offset)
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
    return 0:i64
# jsig NullGL10__m_glMaterialxv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn NullGL10__m_glMaterialxv_3__pIIO__xint_int_IntBuffer (this p_face p_pname p_params)
    returning i64
    let this = (jI this)
    let p_face = (jI p_face)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_face : i64 = p_face
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glMatrixMode_1__pI i64 i64 -> i64
fn NullGL10__m_glMatrixMode_1__pI (this p_mode)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    local l_mode : i64 = p_mode
    return 0:i64
# jsig NullGL10__m_glMultMatrixf_2__pAI__xfloatA_int i64 i64 i64 -> i64
fn NullGL10__m_glMultMatrixf_2__pAI__xfloatA_int (this p_m p_offset)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    let p_offset = (jI p_offset)
    local l_m : i64 = p_m
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glMultMatrixf_1__pO__xFloatBuffer i64 i64 -> i64
fn NullGL10__m_glMultMatrixf_1__pO__xFloatBuffer (this p_m)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    local l_m : i64 = p_m
    return 0:i64
# jsig NullGL10__m_glMultMatrixx_2__pAI__xintA_int i64 i64 i64 -> i64
fn NullGL10__m_glMultMatrixx_2__pAI__xintA_int (this p_m p_offset)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    let p_offset = (jI p_offset)
    local l_m : i64 = p_m
    local l_offset : i64 = p_offset
    return 0:i64
# jsig NullGL10__m_glMultMatrixx_1__pO__xIntBuffer i64 i64 -> i64
fn NullGL10__m_glMultMatrixx_1__pO__xIntBuffer (this p_m)
    returning i64
    let this = (jI this)
    let p_m = (jI p_m)
    local l_m : i64 = p_m
    return 0:i64
# jsig NullGL10__m_glMultiTexCoord4f_5__pIDDDD i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glMultiTexCoord4f_5__pIDDDD (this p_target p_s p_t p_r p_q)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_s = (jI p_s)
    let p_t = (jI p_t)
    let p_r = (jI p_r)
    let p_q = (jI p_q)
    local l_target : i64 = p_target
    local l_s : i64 = p_s
    local l_t : i64 = p_t
    local l_r : i64 = p_r
    local l_q : i64 = p_q
    return 0:i64
# jsig NullGL10__m_glMultiTexCoord4x_5__pIIIII i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glMultiTexCoord4x_5__pIIIII (this p_target p_s p_t p_r p_q)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_s = (jI p_s)
    let p_t = (jI p_t)
    let p_r = (jI p_r)
    let p_q = (jI p_q)
    local l_target : i64 = p_target
    local l_s : i64 = p_s
    local l_t : i64 = p_t
    local l_r : i64 = p_r
    local l_q : i64 = p_q
    return 0:i64
# jsig NullGL10__m_glNormal3f_3__pDDD i64 i64 i64 i64 -> i64
fn NullGL10__m_glNormal3f_3__pDDD (this p_nx p_ny p_nz)
    returning i64
    let this = (jI this)
    let p_nx = (jI p_nx)
    let p_ny = (jI p_ny)
    let p_nz = (jI p_nz)
    local l_nx : i64 = p_nx
    local l_ny : i64 = p_ny
    local l_nz : i64 = p_nz
    return 0:i64
# jsig NullGL10__m_glNormal3x_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glNormal3x_3__pIII (this p_nx p_ny p_nz)
    returning i64
    let this = (jI this)
    let p_nx = (jI p_nx)
    let p_ny = (jI p_ny)
    let p_nz = (jI p_nz)
    local l_nx : i64 = p_nx
    local l_ny : i64 = p_ny
    local l_nz : i64 = p_nz
    return 0:i64
# jsig NullGL10__m_glNormalPointer_3__pIIO__xint_int_Buffer i64 i64 i64 i64 -> i64
fn NullGL10__m_glNormalPointer_3__pIIO__xint_int_Buffer (this p_type p_stride p_pointer)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_pointer = (jI p_pointer)
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_pointer : i64 = p_pointer
    return 0:i64
# jsig NullGL10__m_glOrthof_6__pDDDDDD i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glOrthof_6__pDDDDDD (this p_left p_right p_bottom p_top p_zNear p_zFar)
    returning i64
    let this = (jI this)
    let p_left = (jI p_left)
    let p_right = (jI p_right)
    let p_bottom = (jI p_bottom)
    let p_top = (jI p_top)
    let p_zNear = (jI p_zNear)
    let p_zFar = (jI p_zFar)
    local l_left : i64 = p_left
    local l_right : i64 = p_right
    local l_bottom : i64 = p_bottom
    local l_top : i64 = p_top
    local l_zNear : i64 = p_zNear
    local l_zFar : i64 = p_zFar
    return 0:i64
# jsig NullGL10__m_glOrthox_6__pIIIIII i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glOrthox_6__pIIIIII (this p_left p_right p_bottom p_top p_zNear p_zFar)
    returning i64
    let this = (jI this)
    let p_left = (jI p_left)
    let p_right = (jI p_right)
    let p_bottom = (jI p_bottom)
    let p_top = (jI p_top)
    let p_zNear = (jI p_zNear)
    let p_zFar = (jI p_zFar)
    local l_left : i64 = p_left
    local l_right : i64 = p_right
    local l_bottom : i64 = p_bottom
    local l_top : i64 = p_top
    local l_zNear : i64 = p_zNear
    local l_zFar : i64 = p_zFar
    return 0:i64
# jsig NullGL10__m_glPixelStorei_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glPixelStorei_2__pII (this p_pname p_param)
    returning i64
    let this = (jI this)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glPointSize_1__pD i64 i64 -> i64
fn NullGL10__m_glPointSize_1__pD (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    return 0:i64
# jsig NullGL10__m_glPointSizex_1__pI i64 i64 -> i64
fn NullGL10__m_glPointSizex_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    return 0:i64
# jsig NullGL10__m_glPolygonOffset_2__pDD i64 i64 i64 -> i64
fn NullGL10__m_glPolygonOffset_2__pDD (this p_factor p_units)
    returning i64
    let this = (jI this)
    let p_factor = (jI p_factor)
    let p_units = (jI p_units)
    local l_factor : i64 = p_factor
    local l_units : i64 = p_units
    return 0:i64
# jsig NullGL10__m_glPolygonOffsetx_2__pII i64 i64 i64 -> i64
fn NullGL10__m_glPolygonOffsetx_2__pII (this p_factor p_units)
    returning i64
    let this = (jI this)
    let p_factor = (jI p_factor)
    let p_units = (jI p_units)
    local l_factor : i64 = p_factor
    local l_units : i64 = p_units
    return 0:i64
# jsig NullGL10__m_glPopMatrix_0 i64 -> i64
fn NullGL10__m_glPopMatrix_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__m_glPushMatrix_0 i64 -> i64
fn NullGL10__m_glPushMatrix_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__m_glReadPixels_7__pIIIIIIO__xint_int_int_int_int_int_Buffer i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glReadPixels_7__pIIIIIIO__xint_int_int_int_int_int_Buffer (this p_x p_y p_width p_height p_format p_type p_pixels)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_format = (jI p_format)
    let p_type = (jI p_type)
    let p_pixels = (jI p_pixels)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_format : i64 = p_format
    local l_type : i64 = p_type
    local l_pixels : i64 = p_pixels
    return 0:i64
# jsig NullGL10__m_glRotatef_4__pDDDD i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glRotatef_4__pDDDD (this p_angle p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_angle : i64 = p_angle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig NullGL10__m_glRotatex_4__pIIII i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glRotatex_4__pIIII (this p_angle p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_angle : i64 = p_angle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig NullGL10__m_glSampleCoverage_2__pDZ i64 i64 i64 -> i64
fn NullGL10__m_glSampleCoverage_2__pDZ (this p_value p_invert)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_invert = (jI p_invert)
    local l_value : i64 = p_value
    local l_invert : i64 = p_invert
    return 0:i64
# jsig NullGL10__m_glSampleCoveragex_2__pIZ i64 i64 i64 -> i64
fn NullGL10__m_glSampleCoveragex_2__pIZ (this p_value p_invert)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_invert = (jI p_invert)
    local l_value : i64 = p_value
    local l_invert : i64 = p_invert
    return 0:i64
# jsig NullGL10__m_glScalef_3__pDDD i64 i64 i64 i64 -> i64
fn NullGL10__m_glScalef_3__pDDD (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig NullGL10__m_glScalex_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glScalex_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig NullGL10__m_glScissor_4__pIIII i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glScissor_4__pIIII (this p_x p_y p_width p_height)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return 0:i64
# jsig NullGL10__m_glShadeModel_1__pI i64 i64 -> i64
fn NullGL10__m_glShadeModel_1__pI (this p_mode)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    local l_mode : i64 = p_mode
    return 0:i64
# jsig NullGL10__m_glStencilFunc_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glStencilFunc_3__pIII (this p_func p_ref p_mask)
    returning i64
    let this = (jI this)
    let p_func = (jI p_func)
    let p_ref = (jI p_ref)
    let p_mask = (jI p_mask)
    local l_func : i64 = p_func
    local l_ref : i64 = p_ref
    local l_mask : i64 = p_mask
    return 0:i64
# jsig NullGL10__m_glStencilMask_1__pI i64 i64 -> i64
fn NullGL10__m_glStencilMask_1__pI (this p_mask)
    returning i64
    let this = (jI this)
    let p_mask = (jI p_mask)
    local l_mask : i64 = p_mask
    return 0:i64
# jsig NullGL10__m_glStencilOp_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glStencilOp_3__pIII (this p_fail p_zfail p_zpass)
    returning i64
    let this = (jI this)
    let p_fail = (jI p_fail)
    let p_zfail = (jI p_zfail)
    let p_zpass = (jI p_zpass)
    local l_fail : i64 = p_fail
    local l_zfail : i64 = p_zfail
    local l_zpass : i64 = p_zpass
    return 0:i64
# jsig NullGL10__m_glTexCoordPointer_4__pIIIO__xint_int_int_Buffer i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexCoordPointer_4__pIIIO__xint_int_int_Buffer (this p_size p_type p_stride p_pointer)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_pointer = (jI p_pointer)
    local l_size : i64 = p_size
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_pointer : i64 = p_pointer
    return 0:i64
# jsig NullGL10__m_glTexEnvf_3__pIID i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexEnvf_3__pIID (this p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glTexEnvfv_4__pIIAI__xint_int_floatA_int i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexEnvfv_4__pIIAI__xint_int_floatA_int (this p_target p_pname p_params p_offset)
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
    return 0:i64
# jsig NullGL10__m_glTexEnvfv_3__pIIO__xint_int_FloatBuffer i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexEnvfv_3__pIIO__xint_int_FloatBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glTexEnvx_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexEnvx_3__pIII (this p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glTexEnvxv_4__pIIAI__xint_int_intA_int i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexEnvxv_4__pIIAI__xint_int_intA_int (this p_target p_pname p_params p_offset)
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
    return 0:i64
# jsig NullGL10__m_glTexEnvxv_3__pIIO__xint_int_IntBuffer i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexEnvxv_3__pIIO__xint_int_IntBuffer (this p_target p_pname p_params)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_params = (jI p_params)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_params : i64 = p_params
    return 0:i64
# jsig NullGL10__m_glTexImage2D_9__pIIIIIIIIO__xint_int_int_int_int_int_int_int_Buffer i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexImage2D_9__pIIIIIIIIO__xint_int_int_int_int_int_int_int_Buffer (this p_target p_level p_internalformat p_width p_height p_border p_format p_type p_pixels)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_internalformat = (jI p_internalformat)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_border = (jI p_border)
    let p_format = (jI p_format)
    let p_type = (jI p_type)
    let p_pixels = (jI p_pixels)
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_internalformat : i64 = p_internalformat
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_border : i64 = p_border
    local l_format : i64 = p_format
    local l_type : i64 = p_type
    local l_pixels : i64 = p_pixels
    return 0:i64
# jsig NullGL10__m_glTexParameterf_3__pIID i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexParameterf_3__pIID (this p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glTexParameterx_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexParameterx_3__pIII (this p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig NullGL10__m_glTexSubImage2D_9__pIIIIIIIIO__xint_int_int_int_int_int_int_int_Buffer i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glTexSubImage2D_9__pIIIIIIIIO__xint_int_int_int_int_int_int_int_Buffer (this p_target p_level p_xoffset p_yoffset p_width p_height p_format p_type p_pixels)
    returning i64
    let this = (jI this)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_xoffset = (jI p_xoffset)
    let p_yoffset = (jI p_yoffset)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_format = (jI p_format)
    let p_type = (jI p_type)
    let p_pixels = (jI p_pixels)
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_xoffset : i64 = p_xoffset
    local l_yoffset : i64 = p_yoffset
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_format : i64 = p_format
    local l_type : i64 = p_type
    local l_pixels : i64 = p_pixels
    return 0:i64
# jsig NullGL10__m_glTranslatef_3__pDDD i64 i64 i64 i64 -> i64
fn NullGL10__m_glTranslatef_3__pDDD (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig NullGL10__m_glTranslatex_3__pIII i64 i64 i64 i64 -> i64
fn NullGL10__m_glTranslatex_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig NullGL10__m_glVertexPointer_4__pIIIO__xint_int_int_Buffer i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glVertexPointer_4__pIIIO__xint_int_int_Buffer (this p_size p_type p_stride p_pointer)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    let p_type = (jI p_type)
    let p_stride = (jI p_stride)
    let p_pointer = (jI p_pointer)
    local l_size : i64 = p_size
    local l_type : i64 = p_type
    local l_stride : i64 = p_stride
    local l_pointer : i64 = p_pointer
    return 0:i64
# jsig NullGL10__m_glViewport_4__pIIII i64 i64 i64 i64 i64 -> i64
fn NullGL10__m_glViewport_4__pIIII (this p_x p_y p_width p_height)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return 0:i64

