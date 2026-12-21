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
# jclass ColorAttributePointerVBOOpenGLProcessor extends ObjectThreedOpenGLProcessor
global ColorAttributePointerVBOOpenGLProcessor__sinit = 0:i64
global ColorAttributePointerVBOOpenGLProcessor__sv_instance = 0:i64
# jsig ColorAttributePointerVBOOpenGLProcessor__sget_instance -> i64
fn ColorAttributePointerVBOOpenGLProcessor__sget_instance ()
    returning i64
    (ColorAttributePointerVBOOpenGLProcessor__clinit)
    return (deref ColorAttributePointerVBOOpenGLProcessor__sv_instance)
# jsig ColorAttributePointerVBOOpenGLProcessor__sset_instance i64 -> i64
fn ColorAttributePointerVBOOpenGLProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorAttributePointerVBOOpenGLProcessor__clinit)
    ColorAttributePointerVBOOpenGLProcessor__sv_instance = v
    return v
# jsig ColorAttributePointerVBOOpenGLProcessor__clinit -> i64
fn ColorAttributePointerVBOOpenGLProcessor__clinit ()
    returning i64
    if ((deref ColorAttributePointerVBOOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    ColorAttributePointerVBOOpenGLProcessor__sinit = 1:i64
    (ObjectThreedOpenGLProcessor__clinit)
    ColorAttributePointerVBOOpenGLProcessor__sv_instance = (ColorAttributePointerVBOOpenGLProcessor__new_0)
    return 0:i64
# jsig ColorAttributePointerVBOOpenGLProcessor__initFields i64 -> i64
fn ColorAttributePointerVBOOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorAttributePointerVBOOpenGLProcessor__s_getInstance_0 -> i64
fn ColorAttributePointerVBOOpenGLProcessor__s_getInstance_0 ()
    returning i64
    (ColorAttributePointerVBOOpenGLProcessor__clinit)
    return (ColorAttributePointerVBOOpenGLProcessor__sget_instance)
# jsig ColorAttributePointerVBOOpenGLProcessor__init_0 i64 -> i64
fn ColorAttributePointerVBOOpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ObjectThreedOpenGLProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAttributePointerVBOOpenGLProcessor__initFields this)
    return 0:i64
# jsig ColorAttributePointerVBOOpenGLProcessor__new_0 -> i64
fn ColorAttributePointerVBOOpenGLProcessor__new_0 ()
    returning i64
    (ColorAttributePointerVBOOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ColorAttributePointerVBOOpenGLProcessor) (deref jsize_ColorAttributePointerVBOOpenGLProcessor))
    (ColorAttributePointerVBOOpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAttributePointerVBOOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn ColorAttributePointerVBOOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_anyType)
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

