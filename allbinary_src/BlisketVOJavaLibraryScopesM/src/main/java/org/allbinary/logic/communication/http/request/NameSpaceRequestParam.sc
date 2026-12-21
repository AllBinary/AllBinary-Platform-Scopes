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
# jpackage org.allbinary.logic.communication.http.request
# jclass NameSpaceRequestParam extends Object
# jfield NameSpaceRequestParam logUtil nameSpaceVector nameSpacePropertiesHashMap value
global NameSpaceRequestParam__sinit = 0:i64
# jsig NameSpaceRequestParam__clinit -> i64
fn NameSpaceRequestParam__clinit ()
    returning i64
    if ((deref NameSpaceRequestParam__sinit) != 0:i64)
        return 0:i64
    NameSpaceRequestParam__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NameSpaceRequestParam__initFields i64 -> i64
fn NameSpaceRequestParam__initFields (this)
    returning i64
    let this = (jI this)
    (NameSpaceRequestParam__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NameSpaceRequestParam__init_2 i64 i64 i64 -> i64
fn NameSpaceRequestParam__init_2 (this p_nameSpace p_value)
    returning i64
    let this = (jI this)
    let p_nameSpace = (jI p_nameSpace)
    let p_value = (jI p_value)
    local l_nameSpace : i64 = p_nameSpace
    local l_value : i64 = p_value
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NameSpaceRequestParam__initFields this)
    (NameSpaceRequestParam__uset_nameSpaceVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NameSpaceRequestParam__uset_nameSpacePropertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NameSpaceRequestParam__uset_value this (deref l_value))
    local l_beginIndex : i64 = (jm_indexOf_1__hS (deref l_nameSpace) (NameSpaceRequestParamData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_beginIndex) < 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Not a NameSpaceRequest")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_packages : i64 = (jm_substring_1__hI (deref l_nameSpace) (ji ((ji ((deref l_beginIndex) + (jm_length_0 (NameSpaceRequestParamData__sget_NAME)))) + (jm_length_0 (NameSpaceRequestParamData__sget_SEP)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sepTokenizer : i64 = (Tokenizer__new_1 (NameSpaceRequestParamData__sget_SEP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameSpaceWithPropertiesVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_sepTokenizer) (deref l_packages) (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParam__uget_logUtil this) (jr_concat (jr_str "\x0ASep Tokens: ") (jm_toString_0 (deref l_nameSpaceWithPropertiesVector))) this (jr_str "NameSpaceRequestParam()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_nameSpaceAndPropertiesTokenizer : i64 = (Tokenizer__new_1 (NameSpaceRequestParamData__sget_PROPERTIES))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_packageIndex : i64 = 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_nameSpaceWithPropertiesVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (deref l_size))))
            local l_nameSpaceWithProperties : i64 = (jm_get_1__hI (deref l_nameSpaceWithPropertiesVector) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1))
            if ((deref jexc) != 0:i64)
                break;
            (jm_clear_0 (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            local l_nameSpaceAndPropertiesVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayList (deref l_nameSpaceAndPropertiesTokenizer) (deref l_nameSpaceWithProperties) (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (NameSpaceRequestParam__uget_logUtil this) (jr_concat (jr_str "\x0APackageName and PackageName Properties Tokens: ") (jm_toString_0 (deref l_nameSpaceAndPropertiesVector))) this (jr_str "NameSpaceRequestParam()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jm_size_0 (deref l_nameSpaceAndPropertiesVector)) > 0:i64)))
                local l_packageName : i64 = (jm_get_1__hI (deref l_nameSpaceAndPropertiesVector) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_packageName) == 0:i64)))
                    (jthrow (Exception__new_1 (jr_str "Package Name Is Null")))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hS (NameSpaceRequestParam__uget_nameSpaceVector this) (deref l_packageName))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_size_0 (deref l_nameSpaceAndPropertiesVector)) > 1:i64)))
                    local l_properties : i64 = (jm_get_1__hI (deref l_nameSpaceAndPropertiesVector) 1:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_packagePropertiesHashMap : i64 = (jm_generatePackagePropertiesHashMap_1__hS this (deref l_properties))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSO__xString_HashMap (NameSpaceRequestParam__uget_nameSpacePropertiesHashMap this) (jr_strOfLong (deref l_packageIndex)) (deref l_packagePropertiesHashMap))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                l_packageIndex = (ji ((deref l_packageIndex) + 1:i64))
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParam__uget_logUtil this) (jr_concat (jr_str "NameSpace: ") (jm_toString_0 (NameSpaceRequestParam__uget_nameSpaceVector this))) this (jr_str "NameSpaceRequestParam()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig NameSpaceRequestParam__new_2 i64 i64 -> i64
fn NameSpaceRequestParam__new_2 (p_nameSpace p_value)
    returning i64
    let p_nameSpace = (jI p_nameSpace)
    let p_value = (jI p_value)
    (NameSpaceRequestParam__clinit)
    local this : i64 = (jnew (deref jcid_NameSpaceRequestParam) (deref jsize_NameSpaceRequestParam))
    (NameSpaceRequestParam__init_2 (deref this) p_nameSpace p_value)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NameSpaceRequestParam__m_getPackages_0 i64 -> i64
fn NameSpaceRequestParam__m_getPackages_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParam__uget_logUtil this) (jr_concat (jr_str "NameSpace: ") (jm_toString_0 (NameSpaceRequestParam__uget_nameSpaceVector this))) this (jr_str "getPackages()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (NameSpaceRequestParam__uget_nameSpaceVector this)
# jsig NameSpaceRequestParam__m_getPackageProperties_1__pI i64 i64 -> i64
fn NameSpaceRequestParam__m_getPackageProperties_1__pI (this p_packageIndex)
    returning i64
    let this = (jI this)
    let p_packageIndex = (jI p_packageIndex)
    local l_packageIndex : i64 = p_packageIndex
    local l_packagePropertiesHashMap : i64 = (jm_get_1__hS (NameSpaceRequestParam__uget_nameSpacePropertiesHashMap this) (jr_strOfLong (deref l_packageIndex)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_packagePropertiesHashMap) == 0:i64)))
        l_packagePropertiesHashMap = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParam__uget_logUtil this) (jr_concat (jr_str "Package Properties: ") (jm_toString_0 (deref l_packagePropertiesHashMap))) this (jr_str "getPackagesProperties()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_packagePropertiesHashMap)
# jsig NameSpaceRequestParam__m_getValue_0 i64 -> i64
fn NameSpaceRequestParam__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NameSpaceRequestParam__uget_logUtil this) (jr_concat (jr_str "\x0AValue: ") (NameSpaceRequestParam__uget_value this)) this (jr_str "getValue()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (NameSpaceRequestParam__uget_value this)
# jsig NameSpaceRequestParam__m_generatePackagePropertiesHashMap_1__pS i64 i64 -> i64
fn NameSpaceRequestParam__m_generatePackagePropertiesHashMap_1__pS (this p_properties)
    returning i64
    let this = (jI this)
    let p_properties = (jI p_properties)
    local l_properties : i64 = p_properties
    local l_propertiesTokenizer : i64 = (Tokenizer__new_1 (NameSpaceRequestParamData__sget_PROPERTIESSEPARATOR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_packagePropertiesHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertyVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_propertiesTokenizer) (deref l_properties) (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertyTokenizer : i64 = (Tokenizer__new_1 (jgetf_EQUALS (HtmlNameMathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_propertyVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (deref l_size))))
            local l_property : i64 = (jm_get_1__hI (deref l_propertyVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_clear_0 (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            local l_propertyNameValueVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayList (deref l_propertyTokenizer) (deref l_property) (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            local l_index2 : i64 = 0:i64
            loop ()
                if (jt (jb ((deref l_index2) < (jm_size_0 (deref l_propertyNameValueVector)))))
                    local l_propertyName : i64 = (jm_get_1__hI (deref l_propertyNameValueVector) (do (let jo1 = (deref l_index2)) (l_index2 = (ji (jo1 + 1:i64))) jo1))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((jm_size_0 (deref l_propertyNameValueVector)) > 1:i64)))
                        local l_propertyValue : i64 = (jm_get_1__hI (deref l_propertyNameValueVector) (do (let jo2 = (deref l_index2)) (l_index2 = (ji (jo2 + 1:i64))) jo2))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (NameSpaceRequestParam__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "\x0AProperty Name: ") (deref l_propertyName)) (jr_str "\x0AProperty Value: ")) (deref l_propertyValue)) this (jr_str "generatePackagePropertiesHashMap()"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        (jm_put_2__hSS (deref l_packagePropertiesHashMap) (deref l_propertyName) (deref l_propertyValue))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (jm_put_2__hSS (deref l_packagePropertiesHashMap) (deref l_propertyName) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_packagePropertiesHashMap)

