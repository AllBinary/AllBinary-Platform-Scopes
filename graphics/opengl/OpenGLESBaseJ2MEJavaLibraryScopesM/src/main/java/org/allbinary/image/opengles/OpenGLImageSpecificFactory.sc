#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jpackage org.allbinary.image.opengles
# jclass OpenGLImageSpecificFactory extends Object
# jfield OpenGLImageSpecificFactory imageFactory updating
global OpenGLImageSpecificFactory__sinit = 0:i64
global OpenGLImageSpecificFactory__sv_instance = 0:i64
# jsig OpenGLImageSpecificFactory__sget_instance -> i64
fn OpenGLImageSpecificFactory__sget_instance ()
    returning i64
    (OpenGLImageSpecificFactory__clinit)
    return (deref OpenGLImageSpecificFactory__sv_instance)
# jsig OpenGLImageSpecificFactory__sset_instance i64 -> i64
fn OpenGLImageSpecificFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLImageSpecificFactory__clinit)
    OpenGLImageSpecificFactory__sv_instance = v
    return v
# jsig OpenGLImageSpecificFactory__clinit -> i64
fn OpenGLImageSpecificFactory__clinit ()
    returning i64
    if ((deref OpenGLImageSpecificFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLImageSpecificFactory__sinit = 1:i64
    (Object__clinit)
    OpenGLImageSpecificFactory__sv_instance = (OpenGLImageSpecificFactory__new_0)
    return 0:i64
# jsig OpenGLImageSpecificFactory__initFields i64 -> i64
fn OpenGLImageSpecificFactory__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLImageSpecificFactory__uset_imageFactory this (OpenGLImageFactory__sget_NULL_OPENGL_IMAGE_FACTORY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLImageSpecificFactory__uset_updating this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLImageSpecificFactory__init_0 i64 -> i64
fn OpenGLImageSpecificFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLImageSpecificFactory__initFields this)
# jsig OpenGLImageSpecificFactory__new_0 -> i64
fn OpenGLImageSpecificFactory__new_0 ()
    returning i64
    (OpenGLImageSpecificFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLImageSpecificFactory) (deref jsize_OpenGLImageSpecificFactory))
    (OpenGLImageSpecificFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLImageSpecificFactory__s_getInstance_0 -> i64
fn OpenGLImageSpecificFactory__s_getInstance_0 ()
    returning i64
    (OpenGLImageSpecificFactory__clinit)
    return (OpenGLImageSpecificFactory__sget_instance)
# jsig OpenGLImageSpecificFactory__m_setImageFactory_1__pO__xOpenGLImageFactory i64 i64 -> i64
fn OpenGLImageSpecificFactory__m_setImageFactory_1__pO__xOpenGLImageFactory (this p_imageFactory)
    returning i64
    let this = (jI this)
    let p_imageFactory = (jI p_imageFactory)
    local l_imageFactory : i64 = p_imageFactory
    (OpenGLImageSpecificFactory__uset_imageFactory this (deref l_imageFactory))
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Selected Image Factory: ")) (jm_toString_1__hO (StringUtil__s_getInstance_0) (OpenGLImageSpecificFactory__uget_imageFactory this)))) this (jr_str "setImageFactory"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLImageSpecificFactory__m_getImageFactory_0 i64 -> i64
fn OpenGLImageSpecificFactory__m_getImageFactory_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLImageSpecificFactory__uget_imageFactory this)

