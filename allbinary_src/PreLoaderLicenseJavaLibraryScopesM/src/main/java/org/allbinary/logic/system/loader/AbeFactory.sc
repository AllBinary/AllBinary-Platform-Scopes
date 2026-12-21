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
# jpackage org.allbinary.logic.system.loader
# jclass AbeFactory extends Object
# jfield AbeFactory logUtil useCustomLoader
global AbeFactory__sinit = 0:i64
global AbeFactory__sv_instance = 0:i64
# jsig AbeFactory__sget_instance -> i64
fn AbeFactory__sget_instance ()
    returning i64
    (AbeFactory__clinit)
    return (deref AbeFactory__sv_instance)
# jsig AbeFactory__sset_instance i64 -> i64
fn AbeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbeFactory__clinit)
    AbeFactory__sv_instance = v
    return v
# jsig AbeFactory__clinit -> i64
fn AbeFactory__clinit ()
    returning i64
    if ((deref AbeFactory__sinit) != 0:i64)
        return 0:i64
    AbeFactory__sinit = 1:i64
    (Object__clinit)
    AbeFactory__sv_instance = (AbeFactory__new_0)
    return 0:i64
# jsig AbeFactory__initFields i64 -> i64
fn AbeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AbeFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeFactory__uset_useCustomLoader this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeFactory__s_getInstance_0 -> i64
fn AbeFactory__s_getInstance_0 ()
    returning i64
    (AbeFactory__clinit)
    return (AbeFactory__sget_instance)
# jsig AbeFactory__init_0 i64 -> i64
fn AbeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeFactory__initFields this)
    return 0:i64
# jsig AbeFactory__new_0 -> i64
fn AbeFactory__new_0 ()
    returning i64
    (AbeFactory__clinit)
    local this : i64 = (jnew (deref jcid_AbeFactory) (deref jsize_AbeFactory))
    (AbeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeFactory__m_getInstance_2__pOS__xAbeClientInformationInterface_String i64 i64 i64 -> i64
fn AbeFactory__m_getInstance_2__pOS__xAbeClientInformationInterface_String (this p_abeClientInformation p_className)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_className = (jI p_className)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_className : i64 = p_className
    loop ()
        return (jm_newInstance_0 (jm_getClass_2__hOS__xAbeClientInformationInterface_String this (deref l_abeClientInformation) (deref l_className)))
# jsig AbeFactory__m_getInstance_4__pOSAA__xAbeClientInformationInterface_String_ClassA_AnyA i64 i64 i64 i64 i64 -> i64
fn AbeFactory__m_getInstance_4__pOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (this p_abeClientInformation p_className p_classes p_params)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_className = (jI p_className)
    let p_classes = (jI p_classes)
    let p_params = (jI p_params)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_className : i64 = p_className
    local l_classes : i64 = p_classes
    local l_params : i64 = p_params
    local l_constructor : i64 = 0:i64
    loop ()
        local l_parent : i64 = (WebappClassLoaderInfo__s_getLoader_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (AbeFactory__uget_useCustomLoader this))
            local l_loader : i64 = (AbeClassLoader__new_2 (deref l_parent) (jm_getKey_2__hOS__xAbeClientInformationInterface_String (AbKeys__s_getInstance_0) (deref l_abeClientInformation) (deref l_className)))
            if ((deref jexc) != 0:i64)
                break;
            local l_myClass : i64 = (jm_loadClass_1__hS (deref l_loader) (deref l_className))
            if ((deref jexc) != 0:i64)
                break;
            l_constructor = (jm_getConstructor_1__hA__xClassA (deref l_myClass) (deref l_classes))
            if ((deref jexc) != 0:i64)
                break;
            return (jm_newInstance_1__hA__xAnyA (deref l_constructor) (deref l_params))
        else
            local l_myClass : i64 = (jm_loadClass_1__hS (deref l_parent) (deref l_className))
            if ((deref jexc) != 0:i64)
                break;
            l_constructor = (jm_getConstructor_1__hA__xClassA (deref l_myClass) (deref l_classes))
            if ((deref jexc) != 0:i64)
                break;
            return (jm_newInstance_1__hA__xAnyA (deref l_constructor) (deref l_params))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Failure for: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (deref l_className))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (ConstructorUtil__s_view_2__hOS__xConstructor_String (deref l_constructor) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (AbeFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getInstance(className,params)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Failure for: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (deref l_className))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (ConstructorUtil__s_view_2__hOS__xConstructor_String (deref l_constructor) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSOSU (AbeFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getInstance(className,params)") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeFactory__m_getClass_2__pOS__xAbeClientInformationInterface_String i64 i64 i64 -> i64
fn AbeFactory__m_getClass_2__pOS__xAbeClientInformationInterface_String (this p_abeClientInformation p_className)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_className = (jI p_className)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_className : i64 = p_className
    loop ()
        local l_parent : i64 = (WebappClassLoaderInfo__s_getLoader_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (AbeFactory__uget_useCustomLoader this))
            local l_loader : i64 = (AbeClassLoader__new_2 (deref l_parent) (jm_getKey_2__hOS__xAbeClientInformationInterface_String (AbKeys__s_getInstance_0) (deref l_abeClientInformation) (deref l_className)))
            if ((deref jexc) != 0:i64)
                break;
            local l_c : i64 = (jm_loadClass_1__hS (deref l_loader) (deref l_className))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_c)
        else
            local l_c : i64 = (jm_loadClass_1__hS (deref l_parent) (deref l_className))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_c)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbeFactory__uget_logUtil this) (jr_concat (jr_str "Failure for: ") (deref l_className)) this (jr_str "getClass(className)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (AbeFactory__uget_logUtil this) (jr_concat (jr_str "Failure for: ") (deref l_className)) this (jr_str "getClass(className)") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

