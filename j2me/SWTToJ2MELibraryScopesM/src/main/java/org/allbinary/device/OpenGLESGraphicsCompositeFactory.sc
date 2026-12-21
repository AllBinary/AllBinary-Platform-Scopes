#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass OpenGLESGraphicsCompositeFactory extends Object
# jfield OpenGLESGraphicsCompositeFactory openGLESGraphicsFactory
global OpenGLESGraphicsCompositeFactory__sinit = 0:i64
global OpenGLESGraphicsCompositeFactory__sv_instance = 0:i64
# jsig OpenGLESGraphicsCompositeFactory__sget_instance -> i64
fn OpenGLESGraphicsCompositeFactory__sget_instance ()
    returning i64
    (OpenGLESGraphicsCompositeFactory__clinit)
    return (deref OpenGLESGraphicsCompositeFactory__sv_instance)
# jsig OpenGLESGraphicsCompositeFactory__sset_instance i64 -> i64
fn OpenGLESGraphicsCompositeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLESGraphicsCompositeFactory__clinit)
    OpenGLESGraphicsCompositeFactory__sv_instance = v
    return v
# jsig OpenGLESGraphicsCompositeFactory__clinit -> i64
fn OpenGLESGraphicsCompositeFactory__clinit ()
    returning i64
    if ((deref OpenGLESGraphicsCompositeFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLESGraphicsCompositeFactory__sinit = 1:i64
    (Object__clinit)
    OpenGLESGraphicsCompositeFactory__sv_instance = (OpenGLESGraphicsCompositeFactory__new_0)
    return 0:i64
# jsig OpenGLESGraphicsCompositeFactory__initFields i64 -> i64
fn OpenGLESGraphicsCompositeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESGraphicsCompositeFactory__uset_openGLESGraphicsFactory this (OpenGLESGraphicsFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGraphicsCompositeFactory__init_0 i64 -> i64
fn OpenGLESGraphicsCompositeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESGraphicsCompositeFactory__initFields this)
# jsig OpenGLESGraphicsCompositeFactory__new_0 -> i64
fn OpenGLESGraphicsCompositeFactory__new_0 ()
    returning i64
    (OpenGLESGraphicsCompositeFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESGraphicsCompositeFactory) (deref jsize_OpenGLESGraphicsCompositeFactory))
    (OpenGLESGraphicsCompositeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGraphicsCompositeFactory__s_getInstance_0 -> i64
fn OpenGLESGraphicsCompositeFactory__s_getInstance_0 ()
    returning i64
    (OpenGLESGraphicsCompositeFactory__clinit)
    return (OpenGLESGraphicsCompositeFactory__sget_instance)
# jsig OpenGLESGraphicsCompositeFactory__m_set_1__pO__xOpenGLESGraphicsFactory i64 i64 -> i64
fn OpenGLESGraphicsCompositeFactory__m_set_1__pO__xOpenGLESGraphicsFactory (this p_openGLESGraphicsFactory)
    returning i64
    let this = (jI this)
    let p_openGLESGraphicsFactory = (jI p_openGLESGraphicsFactory)
    local l_openGLESGraphicsFactory : i64 = p_openGLESGraphicsFactory
    (OpenGLESGraphicsCompositeFactory__uset_openGLESGraphicsFactory this (deref l_openGLESGraphicsFactory))
    return 0:i64
# jsig OpenGLESGraphicsCompositeFactory__m_get_0 i64 -> i64
fn OpenGLESGraphicsCompositeFactory__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLESGraphicsCompositeFactory__uget_openGLESGraphicsFactory this)

