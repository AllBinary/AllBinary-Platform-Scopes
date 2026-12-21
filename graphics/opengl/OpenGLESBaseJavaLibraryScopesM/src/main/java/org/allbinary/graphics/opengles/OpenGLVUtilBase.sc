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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLVUtilBase extends Object
global OpenGLVUtilBase__sinit = 0:i64
# jsig OpenGLVUtilBase__clinit -> i64
fn OpenGLVUtilBase__clinit ()
    returning i64
    if ((deref OpenGLVUtilBase__sinit) != 0:i64)
        return 0:i64
    OpenGLVUtilBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLVUtilBase__initFields i64 -> i64
fn OpenGLVUtilBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLVUtilBase__init_0 i64 -> i64
fn OpenGLVUtilBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLVUtilBase__initFields this)
# jsig OpenGLVUtilBase__new_0 -> i64
fn OpenGLVUtilBase__new_0 ()
    returning i64
    (OpenGLVUtilBase__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLVUtilBase) (deref jsize_OpenGLVUtilBase))
    (OpenGLVUtilBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLVUtilBase__m_glTexEnvix_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLVUtilBase__m_glTexEnvix_4__pOIII__xGL10_int_int_int (this p_gl p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_gl : i64 = p_gl
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig OpenGLVUtilBase__m_glTexParameterix_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLVUtilBase__m_glTexParameterix_4__pOIII__xGL10_int_int_int (this p_gl p_target p_pname p_param)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_target = (jI p_target)
    let p_pname = (jI p_pname)
    let p_param = (jI p_param)
    local l_gl : i64 = p_gl
    local l_target : i64 = p_target
    local l_pname : i64 = p_pname
    local l_param : i64 = p_param
    return 0:i64
# jsig OpenGLVUtilBase__m_glGenerateMipmap_4__pOIIZ__xGL10_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn OpenGLVUtilBase__m_glGenerateMipmap_4__pOIIZ__xGL10_int_int_boolean (this p_gl p_textureId p_target p_generateMipMap)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_textureId = (jI p_textureId)
    let p_target = (jI p_target)
    let p_generateMipMap = (jI p_generateMipMap)
    local l_gl : i64 = p_gl
    local l_textureId : i64 = p_textureId
    local l_target : i64 = p_target
    local l_generateMipMap : i64 = p_generateMipMap
    return 0:i64

