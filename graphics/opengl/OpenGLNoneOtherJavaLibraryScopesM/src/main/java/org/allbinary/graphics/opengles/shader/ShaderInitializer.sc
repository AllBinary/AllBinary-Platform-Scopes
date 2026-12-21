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
# jclass ShaderInitializer extends Object
# jfield ShaderInitializer commonStrings
global ShaderInitializer__sinit = 0:i64
global ShaderInitializer__sv_instance = 0:i64
# jsig ShaderInitializer__sget_instance -> i64
fn ShaderInitializer__sget_instance ()
    returning i64
    (ShaderInitializer__clinit)
    return (deref ShaderInitializer__sv_instance)
# jsig ShaderInitializer__sset_instance i64 -> i64
fn ShaderInitializer__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShaderInitializer__clinit)
    ShaderInitializer__sv_instance = v
    return v
# jsig ShaderInitializer__clinit -> i64
fn ShaderInitializer__clinit ()
    returning i64
    if ((deref ShaderInitializer__sinit) != 0:i64)
        return 0:i64
    ShaderInitializer__sinit = 1:i64
    (Object__clinit)
    ShaderInitializer__sv_instance = (ShaderInitializer__new_0)
    return 0:i64
# jsig ShaderInitializer__initFields i64 -> i64
fn ShaderInitializer__initFields (this)
    returning i64
    let this = (jI this)
    (ShaderInitializer__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShaderInitializer__init_0 i64 -> i64
fn ShaderInitializer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShaderInitializer__initFields this)
# jsig ShaderInitializer__new_0 -> i64
fn ShaderInitializer__new_0 ()
    returning i64
    (ShaderInitializer__clinit)
    local this : i64 = (jnew (deref jcid_ShaderInitializer) (deref jsize_ShaderInitializer))
    (ShaderInitializer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShaderInitializer__s_getInstance_0 -> i64
fn ShaderInitializer__s_getInstance_0 ()
    returning i64
    (ShaderInitializer__clinit)
    return (ShaderInitializer__sget_instance)
# jsig ShaderInitializer__m_init_3__pOAA__xGL10_ShaderA_StringA i64 i64 i64 i64 -> i64
fn ShaderInitializer__m_init_3__pOAA__xGL10_ShaderA_StringA (this p_gl p_shader p_attributeArray)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_shader = (jI p_shader)
    let p_attributeArray = (jI p_attributeArray)
    local l_gl : i64 = p_gl
    local l_shader : i64 = p_shader
    local l_attributeArray : i64 = p_attributeArray
    return -1:i64

