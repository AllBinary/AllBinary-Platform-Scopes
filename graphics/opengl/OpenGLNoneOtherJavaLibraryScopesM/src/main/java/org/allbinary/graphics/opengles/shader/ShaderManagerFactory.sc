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
# jclass ShaderManagerFactory extends Object
global ShaderManagerFactory__sinit = 0:i64
global ShaderManagerFactory__sv_instance = 0:i64
# jsig ShaderManagerFactory__sget_instance -> i64
fn ShaderManagerFactory__sget_instance ()
    returning i64
    (ShaderManagerFactory__clinit)
    return (deref ShaderManagerFactory__sv_instance)
# jsig ShaderManagerFactory__sset_instance i64 -> i64
fn ShaderManagerFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShaderManagerFactory__clinit)
    ShaderManagerFactory__sv_instance = v
    return v
# jsig ShaderManagerFactory__clinit -> i64
fn ShaderManagerFactory__clinit ()
    returning i64
    if ((deref ShaderManagerFactory__sinit) != 0:i64)
        return 0:i64
    ShaderManagerFactory__sinit = 1:i64
    (Object__clinit)
    ShaderManagerFactory__sv_instance = (ShaderManagerFactory__new_0)
    return 0:i64
# jsig ShaderManagerFactory__initFields i64 -> i64
fn ShaderManagerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShaderManagerFactory__init_0 i64 -> i64
fn ShaderManagerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShaderManagerFactory__initFields this)
# jsig ShaderManagerFactory__new_0 -> i64
fn ShaderManagerFactory__new_0 ()
    returning i64
    (ShaderManagerFactory__clinit)
    local this : i64 = (jnew (deref jcid_ShaderManagerFactory) (deref jsize_ShaderManagerFactory))
    (ShaderManagerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShaderManagerFactory__s_getInstance_0 -> i64
fn ShaderManagerFactory__s_getInstance_0 ()
    returning i64
    (ShaderManagerFactory__clinit)
    return (ShaderManagerFactory__sget_instance)
# jsig ShaderManagerFactory__m_create_0 i64 -> i64
fn ShaderManagerFactory__m_create_0 (this)
    returning i64
    let this = (jI this)
    return (ShaderManager__s_getInstance_0)

