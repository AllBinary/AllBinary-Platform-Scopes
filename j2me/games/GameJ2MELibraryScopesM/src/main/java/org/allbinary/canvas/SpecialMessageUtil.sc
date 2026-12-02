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
# jpackage org.allbinary.canvas
# jclass SpecialMessageUtil extends Object
global SpecialMessageUtil__sinit = 0:i64
global SpecialMessageUtil__sv_SINGLETON = 0:i64
# jsig SpecialMessageUtil__sget_SINGLETON -> i64
fn SpecialMessageUtil__sget_SINGLETON ()
    returning i64
    (SpecialMessageUtil__clinit)
    return (deref SpecialMessageUtil__sv_SINGLETON)
# jsig SpecialMessageUtil__sset_SINGLETON i64 -> i64
fn SpecialMessageUtil__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (SpecialMessageUtil__clinit)
    SpecialMessageUtil__sv_SINGLETON = v
    return v
# jsig SpecialMessageUtil__clinit -> i64
fn SpecialMessageUtil__clinit ()
    returning i64
    if ((deref SpecialMessageUtil__sinit) != 0:i64)
        return 0:i64
    SpecialMessageUtil__sinit = 1:i64
    (Object__clinit)
    SpecialMessageUtil__sv_SINGLETON = (SpecialMessageUtil__new_0)
    return 0:i64
# jsig SpecialMessageUtil__initFields i64 -> i64
fn SpecialMessageUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialMessageUtil__init_0 i64 -> i64
fn SpecialMessageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpecialMessageUtil__initFields this)
# jsig SpecialMessageUtil__new_0 -> i64
fn SpecialMessageUtil__new_0 ()
    returning i64
    (SpecialMessageUtil__clinit)
    local this : i64 = (jnew (deref jcid_SpecialMessageUtil) (deref jsize_SpecialMessageUtil))
    (SpecialMessageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialMessageUtil__s_getInstance_0 -> i64
fn SpecialMessageUtil__s_getInstance_0 ()
    returning i64
    (SpecialMessageUtil__clinit)
    return (SpecialMessageUtil__sget_SINGLETON)
# jsig SpecialMessageUtil__m_get_0 i64 -> i64
fn SpecialMessageUtil__m_get_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Memory__s_getInfo_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (GameStatisticsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Option: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDefault_1__hU (Features__s_getInstance_0) (jgetf_OPENGL_AUTO_SELECT (OpenGLFeatureFactory__s_getInstance_0))))
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jgetf_OPENGL_AUTO_SELECT (OpenGLFeatureFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jgetf_OPENGL_MINIMUM (OpenGLFeatureFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))

