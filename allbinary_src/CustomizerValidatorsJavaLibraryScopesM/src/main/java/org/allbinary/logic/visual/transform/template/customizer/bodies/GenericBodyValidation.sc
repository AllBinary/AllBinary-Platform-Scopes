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
# jpackage org.allbinary.logic.visual.transform.template.customizer.bodies
# jclass GenericBodyValidation extends Validation implements DomNodeInterface
# jfield GenericBodyValidation logUtil body
global GenericBodyValidation__sinit = 0:i64
# jsig GenericBodyValidation__clinit -> i64
fn GenericBodyValidation__clinit ()
    returning i64
    if ((deref GenericBodyValidation__sinit) != 0:i64)
        return 0:i64
    GenericBodyValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig GenericBodyValidation__initFields i64 -> i64
fn GenericBodyValidation__initFields (this)
    returning i64
    let this = (jI this)
    (GenericBodyValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericBodyValidation__init_0 i64 -> i64
fn GenericBodyValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericBodyValidation__initFields this)
    (GenericBodyValidation__uset_body this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericBodyValidation__new_0 -> i64
fn GenericBodyValidation__new_0 ()
    returning i64
    (GenericBodyValidation__clinit)
    local this : i64 = (jnew (deref jcid_GenericBodyValidation) (deref jsize_GenericBodyValidation))
    (GenericBodyValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericBodyValidation__init_1 i64 i64 -> i64
fn GenericBodyValidation__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericBodyValidation__initFields this)
    local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (BodyData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71252 : bool = true
    loop ()
        if (not (deref jfirst_N71252))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71252 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_aBodyNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_aBodyValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_aBodyNode)))
        if ((deref jexc) != 0:i64)
            break;
        (GenericBodyValidation__uset_body this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_aBodyValueNode)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericBodyValidation__new_1 i64 -> i64
fn GenericBodyValidation__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (GenericBodyValidation__clinit)
    local this : i64 = (jnew (deref jcid_GenericBodyValidation) (deref jsize_GenericBodyValidation))
    (GenericBodyValidation__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericBodyValidation__init_b_1 i64 i64 -> i64
fn GenericBodyValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericBodyValidation__initFields this)
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericBodyValidation__new_b_1 i64 -> i64
fn GenericBodyValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (GenericBodyValidation__clinit)
    local this : i64 = (jnew (deref jcid_GenericBodyValidation) (deref jsize_GenericBodyValidation))
    (GenericBodyValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericBodyValidation__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn GenericBodyValidation__m_getFormData_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (GenericBodyValidation__uset_body this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (BodyData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericBodyValidation__m_isValid_0 i64 -> i64
fn GenericBodyValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (GenericBodyValidation__uget_logUtil this) (jgetf_START (GenericBodyValidation__uget_commonStrings this)) this (jgetf_IS_VALID (GenericBodyValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (StringValidationUtil__s_getInstance_0) (GenericBodyValidation__uget_body this) (jgetf_MIN (BodyData__s_getInstance_0)) (AbSqlData__sget_MAXBLOB))))
            l_isValid = 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (GenericBodyValidation__uget_logUtil this) (jr_concat (jr_str "BodyValidation: ") (jr_strOf (deref l_isValid))) this (jgetf_IS_VALID (GenericBodyValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (GenericBodyValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (GenericBodyValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericBodyValidation__m_validationInfo_0 i64 -> i64
fn GenericBodyValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error: Data submitted is < "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MIN (BodyData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " or > "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXBLOB))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (GenericBodyValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericBodyValidation__m_toValidationInfoDoc_0 i64 -> i64
fn GenericBodyValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericBodyValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn GenericBodyValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig GenericBodyValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericBodyValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (BodyData__s_getInstance_0)) (GenericBodyValidation__uget_body this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

