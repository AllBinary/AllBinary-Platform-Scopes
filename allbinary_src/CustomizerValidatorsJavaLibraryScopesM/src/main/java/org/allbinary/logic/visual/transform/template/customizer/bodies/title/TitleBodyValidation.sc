#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 leIIgal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.visual.transform.template.customizer.bodies.title
# jclass TitleBodyValidation extends Validation implements DomNodeInterface
# jfield TitleBodyValidation logUtil body titleValidation
global TitleBodyValidation__sinit = 0:i64
# jsig TitleBodyValidation__clinit -> i64
fn TitleBodyValidation__clinit ()
    returning i64
    if ((deref TitleBodyValidation__sinit) != 0:i64)
        return 0:i64
    TitleBodyValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig TitleBodyValidation__initFields i64 -> i64
fn TitleBodyValidation__initFields (this)
    returning i64
    let this = (jI this)
    (TitleBodyValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyValidation__init_0 i64 -> i64
fn TitleBodyValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleBodyValidation__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TitleBodyValidation__uget_logUtil this) (jgetf_START (TitleBodyValidation__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TitleBodyValidation__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleBodyValidation__uset_body this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    (TitleBodyValidation__uset_titleValidation this (TitleNotRequiredValidation__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyValidation__new_0 -> i64
fn TitleBodyValidation__new_0 ()
    returning i64
    (TitleBodyValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleBodyValidation) (deref jsize_TitleBodyValidation))
    (TitleBodyValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleBodyValidation__init_1 i64 i64 -> i64
fn TitleBodyValidation__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleBodyValidation__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TitleBodyValidation__uget_logUtil this) (jgetf_CONSTRUCTOR (TitleBodyValidation__uget_commonStrings this)) this (jr_str "Constructor(document)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (BodyData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71918 : bool = true
    loop ()
        if (not (deref jfirst_N71918))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71918 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_aBodyNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_aBodyValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_aBodyNode)))
        if ((deref jexc) != 0:i64)
            break;
        (TitleBodyValidation__uset_body this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_aBodyValueNode)))
        if ((deref jexc) != 0:i64)
            break;
        local l_titleNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (TitleData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_aBodyNode)))
        if ((deref jexc) != 0:i64)
            break;
        (TitleBodyValidation__uset_titleValidation this (TitleNotRequiredValidation__new_1 (deref l_titleNode)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) > 1:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (TitleBodyValidation__uget_logUtil this) (jr_str "To Many Body Nodes") this (jgetf_CONSTRUCTOR (TitleBodyValidation__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyValidation__new_1 i64 -> i64
fn TitleBodyValidation__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (TitleBodyValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleBodyValidation) (deref jsize_TitleBodyValidation))
    (TitleBodyValidation__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleBodyValidation__init_b_1 i64 i64 -> i64
fn TitleBodyValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleBodyValidation__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TitleBodyValidation__uget_logUtil this) (jgetf_START (TitleBodyValidation__uget_commonStrings this)) this (jr_str "Constructor(hashmap)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyValidation__new_b_1 i64 -> i64
fn TitleBodyValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (TitleBodyValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleBodyValidation) (deref jsize_TitleBodyValidation))
    (TitleBodyValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleBodyValidation__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn TitleBodyValidation__m_getFormData_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (TitleBodyValidation__uset_body this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (BodyData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleBodyValidation__uset_titleValidation this (TitleNotRequiredValidation__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyValidation__m_isValid_0 i64 -> i64
fn TitleBodyValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TitleBodyValidation__uget_logUtil this) (jr_str "TitleBodyValidation") this (jgetf_IS_VALID (TitleBodyValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidNotRequired_3__hSII (StringValidationUtil__s_getInstance_0) (TitleBodyValidation__uget_body this) (jgetf_MIN (BodyData__s_getInstance_0)) (AbSqlData__sget_MAXBLOB))))
            l_isValid = 0:i64
            _;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (TitleBodyValidation__uget_titleValidation this)))))
            l_isValid = 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TitleBodyValidation__uget_logUtil this) (jr_concat (jr_str "TitleBodyValidation: ") (jr_strOf (deref l_isValid))) this (jgetf_IS_VALID (TitleBodyValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TitleBodyValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (TitleBodyValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyValidation__m_validationInfo_0 i64 -> i64
fn TitleBodyValidation__m_validationInfo_0 (this)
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
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TitleBodyValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyValidation__m_toValidationInfoDoc_0 i64 -> i64
fn TitleBodyValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TitleBodyValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn TitleBodyValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig TitleBodyValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TitleBodyValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TitleBodyValidation__uget_logUtil this) (jr_concat (jr_str "Title Body: ") (TitleBodyValidation__uget_body this)) this (jr_str "toXmlNode(document)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (BodyData__s_getInstance_0)) (TitleBodyValidation__uget_body this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (TitleBodyValidation__uget_titleValidation this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

