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
# jpackage org.allbinary.graphics.opengles.vbo
# jclass TextureAttributePointerVBOOpenGLProcessor extends ObjectThreedOpenGLProcessor
global TextureAttributePointerVBOOpenGLProcessor__sinit = 0:i64
global TextureAttributePointerVBOOpenGLProcessor__sv_instance = 0:i64
# jsig TextureAttributePointerVBOOpenGLProcessor__sget_instance -> i64
fn TextureAttributePointerVBOOpenGLProcessor__sget_instance ()
    returning i64
    (TextureAttributePointerVBOOpenGLProcessor__clinit)
    return (deref TextureAttributePointerVBOOpenGLProcessor__sv_instance)
# jsig TextureAttributePointerVBOOpenGLProcessor__sset_instance i64 -> i64
fn TextureAttributePointerVBOOpenGLProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (TextureAttributePointerVBOOpenGLProcessor__clinit)
    TextureAttributePointerVBOOpenGLProcessor__sv_instance = v
    return v
# jsig TextureAttributePointerVBOOpenGLProcessor__clinit -> i64
fn TextureAttributePointerVBOOpenGLProcessor__clinit ()
    returning i64
    if ((deref TextureAttributePointerVBOOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    TextureAttributePointerVBOOpenGLProcessor__sinit = 1:i64
    (ObjectThreedOpenGLProcessor__clinit)
    TextureAttributePointerVBOOpenGLProcessor__sv_instance = (TextureAttributePointerVBOOpenGLProcessor__new_0)
    return 0:i64
# jsig TextureAttributePointerVBOOpenGLProcessor__initFields i64 -> i64
fn TextureAttributePointerVBOOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TextureAttributePointerVBOOpenGLProcessor__s_getInstance_0 -> i64
fn TextureAttributePointerVBOOpenGLProcessor__s_getInstance_0 ()
    returning i64
    (TextureAttributePointerVBOOpenGLProcessor__clinit)
    return (TextureAttributePointerVBOOpenGLProcessor__sget_instance)
# jsig TextureAttributePointerVBOOpenGLProcessor__init_0 i64 -> i64
fn TextureAttributePointerVBOOpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ObjectThreedOpenGLProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextureAttributePointerVBOOpenGLProcessor__initFields this)
    return 0:i64
# jsig TextureAttributePointerVBOOpenGLProcessor__new_0 -> i64
fn TextureAttributePointerVBOOpenGLProcessor__new_0 ()
    returning i64
    (TextureAttributePointerVBOOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_TextureAttributePointerVBOOpenGLProcessor) (deref jsize_TextureAttributePointerVBOOpenGLProcessor))
    (TextureAttributePointerVBOOpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextureAttributePointerVBOOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn TextureAttributePointerVBOOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_anyType)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_anyType = (jI p_anyType)
    local l_gl : i64 = p_gl
    local l_anyType : i64 = p_anyType
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

