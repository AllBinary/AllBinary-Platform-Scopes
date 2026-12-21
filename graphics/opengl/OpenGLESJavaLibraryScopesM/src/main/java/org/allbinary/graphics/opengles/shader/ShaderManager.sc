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
# jpackage org.allbinary.graphics.opengles.shader
# jclass ShaderManager extends Object
# jfield ShaderManager commonStrings LOAD_SHADER __VERSION__ GL_VERTEX_SHADER GL_FRAGMENT_SHADER
global ShaderManager__sinit = 0:i64
global ShaderManager__sv_instance = 0:i64
# jsig ShaderManager__sget_instance -> i64
fn ShaderManager__sget_instance ()
    returning i64
    (ShaderManager__clinit)
    return (deref ShaderManager__sv_instance)
# jsig ShaderManager__sset_instance i64 -> i64
fn ShaderManager__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShaderManager__clinit)
    ShaderManager__sv_instance = v
    return v
# jsig ShaderManager__clinit -> i64
fn ShaderManager__clinit ()
    returning i64
    if ((deref ShaderManager__sinit) != 0:i64)
        return 0:i64
    ShaderManager__sinit = 1:i64
    (Object__clinit)
    ShaderManager__sv_instance = (ShaderManager__new_2 -1:i64 -1:i64)
    return 0:i64
# jsig ShaderManager__initFields i64 -> i64
fn ShaderManager__initFields (this)
    returning i64
    let this = (jI this)
    (ShaderManager__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderManager__uset_LOAD_SHADER this (jr_str "loadShader"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderManager__uset___VERSION__ this (jr_str "__VERSION__"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShaderManager__s_getInstance_0 -> i64
fn ShaderManager__s_getInstance_0 ()
    returning i64
    (ShaderManager__clinit)
    return (ShaderManager__sget_instance)
# jsig ShaderManager__init_2 i64 i64 i64 -> i64
fn ShaderManager__init_2 (this p_GL_VERTEX_SHADER p_GL_FRAGMENT_SHADER)
    returning i64
    let this = (jI this)
    let p_GL_VERTEX_SHADER = (jI p_GL_VERTEX_SHADER)
    let p_GL_FRAGMENT_SHADER = (jI p_GL_FRAGMENT_SHADER)
    local l_GL_VERTEX_SHADER : i64 = p_GL_VERTEX_SHADER
    local l_GL_FRAGMENT_SHADER : i64 = p_GL_FRAGMENT_SHADER
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderManager__initFields this)
    (ShaderManager__uset_GL_VERTEX_SHADER this (deref l_GL_VERTEX_SHADER))
    (ShaderManager__uset_GL_FRAGMENT_SHADER this (deref l_GL_FRAGMENT_SHADER))
    return 0:i64
# jsig ShaderManager__new_2 i64 i64 -> i64
fn ShaderManager__new_2 (p_GL_VERTEX_SHADER p_GL_FRAGMENT_SHADER)
    returning i64
    let p_GL_VERTEX_SHADER = (jI p_GL_VERTEX_SHADER)
    let p_GL_FRAGMENT_SHADER = (jI p_GL_FRAGMENT_SHADER)
    (ShaderManager__clinit)
    local this : i64 = (jnew (deref jcid_ShaderManager) (deref jsize_ShaderManager))
    (ShaderManager__init_2 (deref this) p_GL_VERTEX_SHADER p_GL_FRAGMENT_SHADER)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShaderManager__m_load_4__pOSAI__xGL10_String_StringA_int i64 i64 i64 i64 i64 -> i64
fn ShaderManager__m_load_4__pOSAI__xGL10_String_StringA_int (this p_gl p_resource p_shaderAsStringArray p_shaderType)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_resource = (jI p_resource)
    let p_shaderAsStringArray = (jI p_shaderAsStringArray)
    let p_shaderType = (jI p_shaderType)
    local l_gl : i64 = p_gl
    local l_resource : i64 = p_resource
    local l_shaderAsStringArray : i64 = p_shaderAsStringArray
    local l_shaderType : i64 = p_shaderType
    return -1:i64
# jsig ShaderManager__m_loadShader_4__pOSOI__xGL10_String_BasicArrayList_int i64 i64 i64 i64 i64 -> i64
fn ShaderManager__m_loadShader_4__pOSOI__xGL10_String_BasicArrayList_int (this p_gl p_resource p_stringList p_shaderType)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_resource = (jI p_resource)
    let p_stringList = (jI p_stringList)
    let p_shaderType = (jI p_shaderType)
    local l_gl : i64 = p_gl
    local l_resource : i64 = p_resource
    local l_stringList : i64 = p_stringList
    local l_shaderType : i64 = p_shaderType
    return -1:i64

