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
# jpackage admin.taghelpers
# jclass HelperFactory extends Object
# jfield HelperFactory logUtil
global HelperFactory__sinit = 0:i64
# jsig HelperFactory__clinit -> i64
fn HelperFactory__clinit ()
    returning i64
    if ((deref HelperFactory__sinit) != 0:i64)
        return 0:i64
    HelperFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HelperFactory__initFields i64 -> i64
fn HelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    (HelperFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HelperFactory__init_0 i64 -> i64
fn HelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelperFactory__initFields this)
    return 0:i64
# jsig HelperFactory__new_0 -> i64
fn HelperFactory__new_0 ()
    returning i64
    (HelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_HelperFactory) (deref jsize_HelperFactory))
    (HelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HelperFactory__s_getInstance_5__pOSSOO__xAbeClientInformationInterface_String_String_HashMap_HttpServletRequest i64 i64 i64 i64 i64 -> i64
fn HelperFactory__s_getInstance_5__pOSSOO__xAbeClientInformationInterface_String_String_HashMap_HttpServletRequest (p_abeClientInformation p_factoryName p_className p_hashMap p_httpServletRequest)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_factoryName = (jI p_factoryName)
    let p_className = (jI p_className)
    let p_hashMap = (jI p_hashMap)
    let p_httpServletRequest = (jI p_httpServletRequest)
    (HelperFactory__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_factoryName : i64 = p_factoryName
    local l_className : i64 = p_className
    local l_hashMap : i64 = p_hashMap
    local l_httpServletRequest : i64 = p_httpServletRequest
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_params : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_classes : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_abeFactory : i64 = (AbeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 0:i64 (jr_classNameOf (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 1:i64 (jm_getClass_2__hOS__xAbeClientInformationInterface_String (deref l_abeFactory) (deref l_abeClientInformation) (jr_str "javax.servlet.http.HttpServletRequest")))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 0:i64 (deref l_hashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 1:i64 (deref l_httpServletRequest))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (deref l_abeFactory) (deref l_abeClientInformation) (deref l_className) (deref l_classes) (deref l_params))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_concat (jr_str "Failed To Get Instance Args: HashMap=") (jm_toString_0 (deref l_hashMap))) (jr_str " HttpServletRequest=")) (jr_strOf (deref l_httpServletRequest)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSU (deref l_logUtil) (deref l_error) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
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
            local l_error : i64 = (jr_str "Failed To Get Instance")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSSSU (deref l_logUtil) (deref l_error) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HelperFactory__s_getInstance_5__pOSSOO__xAbeClientInformationInterface_String_String_HashMap_PageContext i64 i64 i64 i64 i64 -> i64
fn HelperFactory__s_getInstance_5__pOSSOO__xAbeClientInformationInterface_String_String_HashMap_PageContext (p_abeClientInformation p_factoryName p_className p_hashMap p_pageContext)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_factoryName = (jI p_factoryName)
    let p_className = (jI p_className)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (HelperFactory__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_factoryName : i64 = p_factoryName
    local l_className : i64 = p_className
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_params : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_classes : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_abeFactory : i64 = (AbeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 0:i64 (jr_classNameOf (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 1:i64 (jm_getClass_2__hOS__xAbeClientInformationInterface_String (deref l_abeFactory) (deref l_abeClientInformation) (jr_str "javax.servlet.jsp.PageContext")))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 0:i64 (deref l_hashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 1:i64 (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (deref l_abeFactory) (deref l_abeClientInformation) (deref l_className) (deref l_classes) (deref l_params))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_error : i64 = (jr_concat (jr_concat (jr_concat (jr_str "Failed To Get Instance Args: HashMap=") (jm_toString_0 (deref l_hashMap))) (jr_str " PageContext=")) (jr_strOf (deref l_pageContext)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSSSU (deref l_logUtil) (deref l_error) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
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
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HelperFactory__s_getInstance_6__pOSSOOO i64 i64 i64 i64 i64 i64 -> i64
fn HelperFactory__s_getInstance_6__pOSSOOO (p_abeClientInformation p_factoryName p_className p_hashMap p_specialhashMap p_pageContext)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_factoryName = (jI p_factoryName)
    let p_className = (jI p_className)
    let p_hashMap = (jI p_hashMap)
    let p_specialhashMap = (jI p_specialhashMap)
    let p_pageContext = (jI p_pageContext)
    (HelperFactory__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_factoryName : i64 = p_factoryName
    local l_className : i64 = p_className
    local l_hashMap : i64 = p_hashMap
    local l_specialhashMap : i64 = p_specialhashMap
    local l_pageContext : i64 = p_pageContext
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_params : i64 = (jr_newArray 3:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_classes : i64 = (jr_newArray 3:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_abeFactory : i64 = (AbeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 0:i64 (jr_classNameOf (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 1:i64 (jr_classNameOf (deref l_specialhashMap)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 2:i64 (jm_getClass_2__hOS__xAbeClientInformationInterface_String (deref l_abeFactory) (deref l_abeClientInformation) (jr_str "javax.servlet.jsp.PageContext")))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 0:i64 (deref l_hashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 1:i64 (deref l_specialhashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 2:i64 (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (deref l_abeFactory) (deref l_abeClientInformation) (deref l_className) (deref l_classes) (deref l_params))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_error : i64 = (jr_concat (jr_concat (jr_concat (jr_str "Failed To Get Instance Args: HashMap=") (jm_toString_0 (deref l_hashMap))) (jr_str " PageContext=")) (jr_strOf (deref l_pageContext)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSSSU (deref l_logUtil) (deref l_error) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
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
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HelperFactory__s_getInstance_3__pOSS i64 i64 i64 -> i64
fn HelperFactory__s_getInstance_3__pOSS (p_abeClientInformation p_factoryName p_className)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_factoryName = (jI p_factoryName)
    let p_className = (jI p_className)
    (HelperFactory__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_factoryName : i64 = p_factoryName
    local l_className : i64 = p_className
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOS__xAbeClientInformationInterface_String (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_className))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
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
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_concat (deref l_factoryName) (jr_str "->HelperFactory")) (jr_str "getInstance(String, String, HashMap, PageContext)") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

