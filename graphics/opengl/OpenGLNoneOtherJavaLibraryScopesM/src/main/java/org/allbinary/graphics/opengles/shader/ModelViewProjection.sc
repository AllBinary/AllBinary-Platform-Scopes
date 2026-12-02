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
# jclass ModelViewProjection extends Object
global ModelViewProjection__sinit = 0:i64
global ModelViewProjection__sv_instance = 0:i64
# jsig ModelViewProjection__sget_instance -> i64
fn ModelViewProjection__sget_instance ()
    returning i64
    (ModelViewProjection__clinit)
    return (deref ModelViewProjection__sv_instance)
# jsig ModelViewProjection__sset_instance i64 -> i64
fn ModelViewProjection__sset_instance (v)
    returning i64
    let v = (jI v)
    (ModelViewProjection__clinit)
    ModelViewProjection__sv_instance = v
    return v
# jsig ModelViewProjection__clinit -> i64
fn ModelViewProjection__clinit ()
    returning i64
    if ((deref ModelViewProjection__sinit) != 0:i64)
        return 0:i64
    ModelViewProjection__sinit = 1:i64
    (Object__clinit)
    ModelViewProjection__sv_instance = (ModelViewProjection__new_0)
    return 0:i64
# jsig ModelViewProjection__initFields i64 -> i64
fn ModelViewProjection__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ModelViewProjection__init_0 i64 -> i64
fn ModelViewProjection__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModelViewProjection__initFields this)
# jsig ModelViewProjection__new_0 -> i64
fn ModelViewProjection__new_0 ()
    returning i64
    (ModelViewProjection__clinit)
    local this : i64 = (jnew (deref jcid_ModelViewProjection) (deref jsize_ModelViewProjection))
    (ModelViewProjection__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ModelViewProjection__s_getInstance_0 -> i64
fn ModelViewProjection__s_getInstance_0 ()
    returning i64
    (ModelViewProjection__clinit)
    return (ModelViewProjection__sget_instance)
# jsig ModelViewProjection__m_get_0 i64 -> i64
fn ModelViewProjection__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_FLOAT_ARRAY (NullUtil__s_getInstance_0))

