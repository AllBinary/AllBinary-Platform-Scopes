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
# jclass OpenGLOptions extends Object
global OpenGLOptions__sinit = 0:i64
# jsig OpenGLOptions__clinit -> i64
fn OpenGLOptions__clinit ()
    returning i64
    if ((deref OpenGLOptions__sinit) != 0:i64)
        return 0:i64
    OpenGLOptions__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLOptions__initFields i64 -> i64
fn OpenGLOptions__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLOptions__init_0 i64 -> i64
fn OpenGLOptions__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLOptions__initFields this)
# jsig OpenGLOptions__new_0 -> i64
fn OpenGLOptions__new_0 ()
    returning i64
    (OpenGLOptions__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLOptions) (deref jsize_OpenGLOptions))
    (OpenGLOptions__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLOptions__m_init_0 i64 -> i64
fn OpenGLOptions__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_OPENGL_OPTIONS (deref l_openGLFeatureFactory))))
        local l_openGLMultipleList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_openGLMultipleList) (jgetf_OPENGL (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_2__hSO__xString_BasicArrayList (GameFeatureChoiceGroups__s_getMultipleInstance_0) (jr_str "OpenGL (Complete Restart)") (deref l_openGLMultipleList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_openGLVersionSelectorMultipleList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_openGLVersionSelectorMultipleList) (jgetf_OPENGL_AUTO_SELECT (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_openGLVersionSelectorMultipleList) (jgetf_OPENGL_MINIMUM (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_2__hSO__xString_BasicArrayList (GameFeatureChoiceGroups__s_getExclusiveInstance_0) (jr_str "OpenGL Version Selector") (deref l_openGLVersionSelectorMultipleList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_openGLImageColorMultipleList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_openGLImageColorMultipleList) (jgetf_IMAGE_COLOR_DEPTH_4444 (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_openGLImageColorMultipleList) (jgetf_IMAGE_COLOR_DEPTH_8888 (deref l_openGLFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_2__hSO__xString_BasicArrayList (GameFeatureChoiceGroups__s_getExclusiveInstance_0) (jr_str "OpenGL Image Color RGBA") (deref l_openGLImageColorMultipleList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

