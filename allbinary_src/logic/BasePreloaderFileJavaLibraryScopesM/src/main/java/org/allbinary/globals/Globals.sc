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
# jpackage org.allbinary.globals
# jclass Globals extends Object
# jfield Globals logUtil
global Globals__sinit = 0:i64
global Globals__sv_instance = 0:i64
# jsig Globals__sget_instance -> i64
fn Globals__sget_instance ()
    returning i64
    (Globals__clinit)
    return (deref Globals__sv_instance)
# jsig Globals__sset_instance i64 -> i64
fn Globals__sset_instance (v)
    returning i64
    let v = (jI v)
    (Globals__clinit)
    Globals__sv_instance = v
    return v
# jsig Globals__clinit -> i64
fn Globals__clinit ()
    returning i64
    if ((deref Globals__sinit) != 0:i64)
        return 0:i64
    Globals__sinit = 1:i64
    (Object__clinit)
    Globals__sv_instance = (Globals__new_0)
    return 0:i64
# jsig Globals__initFields i64 -> i64
fn Globals__initFields (this)
    returning i64
    let this = (jI this)
    (Globals__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Globals__s_getInstance_0 -> i64
fn Globals__s_getInstance_0 ()
    returning i64
    (Globals__clinit)
    return (Globals__sget_instance)
# jsig Globals__init_0 i64 -> i64
fn Globals__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Globals__initFields this)
    return 0:i64
# jsig Globals__new_0 -> i64
fn Globals__new_0 ()
    returning i64
    (Globals__clinit)
    local this : i64 = (jnew (deref jcid_Globals) (deref jsize_Globals))
    (Globals__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Globals__m_init_2__pOS__xClassLoader_String i64 i64 i64 -> i64
fn Globals__m_init_2__pOS__xClassLoader_String (this p_classLoader p_pathString)
    returning i64
    let this = (jI this)
    let p_classLoader = (jI p_classLoader)
    let p_pathString = (jI p_pathString)
    local l_classLoader : i64 = p_classLoader
    local l_pathString : i64 = p_pathString
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_appUrlGlobals : i64 = (AppUrlGlobals__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWebappPath_1__hS (deref l_appUrlGlobals) (deref l_pathString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URLGLOBALS__s_init_1__hO__xAppUrlGlobals (deref l_appUrlGlobals))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebappClassLoaderInfo__s_setLoader_1__hO__xClassLoader (deref l_classLoader))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Setting Up AllBinary System Configuration Args: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_pathString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " ClassLoader: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (deref l_classLoader)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Globals__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_pathString)))
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "No Path Provided. Using Process Path: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_pathString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (Globals__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Webapp Path Set To: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Globals__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

