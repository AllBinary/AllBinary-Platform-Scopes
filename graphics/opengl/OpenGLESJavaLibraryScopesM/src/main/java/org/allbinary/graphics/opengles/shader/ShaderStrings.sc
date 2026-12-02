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
# jclass ShaderStrings extends Object
# jfield ShaderStrings NO_PROGRAM_HANDLE UNIFORM_BLOCK_HANDLE UNIFORM_HANDLE UNIFORM_ATTRIBUTE_HANDLE
global ShaderStrings__sinit = 0:i64
global ShaderStrings__sv_instance = 0:i64
# jsig ShaderStrings__sget_instance -> i64
fn ShaderStrings__sget_instance ()
    returning i64
    (ShaderStrings__clinit)
    return (deref ShaderStrings__sv_instance)
# jsig ShaderStrings__sset_instance i64 -> i64
fn ShaderStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShaderStrings__clinit)
    ShaderStrings__sv_instance = v
    return v
# jsig ShaderStrings__clinit -> i64
fn ShaderStrings__clinit ()
    returning i64
    if ((deref ShaderStrings__sinit) != 0:i64)
        return 0:i64
    ShaderStrings__sinit = 1:i64
    (Object__clinit)
    ShaderStrings__sv_instance = (ShaderStrings__new_0)
    return 0:i64
# jsig ShaderStrings__initFields i64 -> i64
fn ShaderStrings__initFields (this)
    returning i64
    let this = (jI this)
    (ShaderStrings__uset_NO_PROGRAM_HANDLE this (jr_str "No program handle"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderStrings__uset_UNIFORM_BLOCK_HANDLE this (jr_str "Uniform Block Handle: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderStrings__uset_UNIFORM_HANDLE this (jr_str "Uniform Handle: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderStrings__uset_UNIFORM_ATTRIBUTE_HANDLE this (jr_str "Uniform Attribute Handle: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShaderStrings__init_0 i64 -> i64
fn ShaderStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShaderStrings__initFields this)
# jsig ShaderStrings__new_0 -> i64
fn ShaderStrings__new_0 ()
    returning i64
    (ShaderStrings__clinit)
    local this : i64 = (jnew (deref jcid_ShaderStrings) (deref jsize_ShaderStrings))
    (ShaderStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShaderStrings__s_getInstance_0 -> i64
fn ShaderStrings__s_getInstance_0 ()
    returning i64
    (ShaderStrings__clinit)
    return (ShaderStrings__sget_instance)

