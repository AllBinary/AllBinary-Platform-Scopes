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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLFeatureUtil extends Object
# jfield OpenGLFeatureUtil anyThreed
global OpenGLFeatureUtil__sinit = 0:i64
global OpenGLFeatureUtil__sv_instance = 0:i64
# jsig OpenGLFeatureUtil__sget_instance -> i64
fn OpenGLFeatureUtil__sget_instance ()
    returning i64
    (OpenGLFeatureUtil__clinit)
    return (deref OpenGLFeatureUtil__sv_instance)
# jsig OpenGLFeatureUtil__sset_instance i64 -> i64
fn OpenGLFeatureUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLFeatureUtil__clinit)
    OpenGLFeatureUtil__sv_instance = v
    return v
# jsig OpenGLFeatureUtil__clinit -> i64
fn OpenGLFeatureUtil__clinit ()
    returning i64
    if ((deref OpenGLFeatureUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLFeatureUtil__sinit = 1:i64
    (Object__clinit)
    OpenGLFeatureUtil__sv_instance = (OpenGLFeatureUtil__new_0)
    return 0:i64
# jsig OpenGLFeatureUtil__initFields i64 -> i64
fn OpenGLFeatureUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLFeatureUtil__s_getInstance_0 -> i64
fn OpenGLFeatureUtil__s_getInstance_0 ()
    returning i64
    (OpenGLFeatureUtil__clinit)
    return (OpenGLFeatureUtil__sget_instance)
# jsig OpenGLFeatureUtil__init_0 i64 -> i64
fn OpenGLFeatureUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLFeatureUtil__initFields this)
    local l_openGLConfiguration : i64 = (OpenGLConfiguration__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLFeatureUtil__uset_anyThreed this (jb ((jt (jm_isOpenGL_0 (deref l_openGLConfiguration))) and (jt (jb ((jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL_2D_AND_3D (deref l_openGLFeatureFactory)))) or (jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL_3D (deref l_openGLFeatureFactory))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLFeatureUtil__new_0 -> i64
fn OpenGLFeatureUtil__new_0 ()
    returning i64
    (OpenGLFeatureUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLFeatureUtil) (deref jsize_OpenGLFeatureUtil))
    (OpenGLFeatureUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLFeatureUtil__m_isAnyThreed_0 i64 -> i64
fn OpenGLFeatureUtil__m_isAnyThreed_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLFeatureUtil__uget_anyThreed this)

