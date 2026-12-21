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
# jpackage org.allbinary.business.user.commerce.money.tax.modules
# jclass SimpleStateTaxModule extends Object implements TaxModuleInterface
# jfield SimpleStateTaxModule logUtil commonStrings streetAddress storeFrontInterface ALL STATETAXPATH STATETAXFILE document
global SimpleStateTaxModule__sinit = 0:i64
# jsig SimpleStateTaxModule__clinit -> i64
fn SimpleStateTaxModule__clinit ()
    returning i64
    if ((deref SimpleStateTaxModule__sinit) != 0:i64)
        return 0:i64
    SimpleStateTaxModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SimpleStateTaxModule__initFields i64 -> i64
fn SimpleStateTaxModule__initFields (this)
    returning i64
    let this = (jI this)
    (SimpleStateTaxModule__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleStateTaxModule__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleStateTaxModule__uset_ALL this (jgetf_STAR (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleStateTaxModule__uset_STATETAXPATH this (jr_str "/generic/taxes/"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleStateTaxModule__uset_STATETAXFILE this (jr_str "stateTaxation.xml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleStateTaxModule__init_0 i64 -> i64
fn SimpleStateTaxModule__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleStateTaxModule__initFields this)
    return 0:i64
# jsig SimpleStateTaxModule__new_0 -> i64
fn SimpleStateTaxModule__new_0 ()
    returning i64
    (SimpleStateTaxModule__clinit)
    local this : i64 = (jnew (deref jcid_SimpleStateTaxModule) (deref jsize_SimpleStateTaxModule))
    (SimpleStateTaxModule__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleStateTaxModule__m_getTaxRate_2__pOO__xStreetAddress_StoreFrontInterface i64 i64 i64 -> i64
fn SimpleStateTaxModule__m_getTaxRate_2__pOO__xStreetAddress_StoreFrontInterface (this p_streetAddress p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_streetAddress = (jI p_streetAddress)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_streetAddress : i64 = p_streetAddress
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (SimpleStateTaxModule__uset_streetAddress this (deref l_streetAddress))
    (SimpleStateTaxModule__uset_storeFrontInterface this (deref l_storeFrontInterface))
    local l_fileAbPath : i64 = (AbPath__new_2 (jr_concat (jr_concat (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jm_getName_0 (SimpleStateTaxModule__uget_storeFrontInterface this))) (SimpleStateTaxModule__uget_STATETAXPATH this)) (SimpleStateTaxModule__uget_STATETAXFILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_data : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0))) (deref l_fileAbPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleStateTaxModule__uset_document this (DomDocumentHelper__s_create_1__hS (deref l_data)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAX (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (SimpleStateTaxModule__uget_logUtil this) (jr_concat (jr_str "Tax Doc: ") (XmlDocumentHelper__s_toString_1__hO (SimpleStateTaxModule__uget_document this))) this (jr_str "getTaxRate"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_state : i64 = (jm_getState_0 (SimpleStateTaxModule__uget_streetAddress this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_country : i64 = (jm_getCountry_0 (SimpleStateTaxModule__uget_streetAddress this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_state = (jm_toUpperCase_0 (deref l_state))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (SimpleStateTaxModule__uget_document this) (TaxData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74036 : bool = true
    loop ()
        if (not (deref jfirst_N74036))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74036 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_taxNodeChildren : i64 = (jm_getChildNodes_0 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        local l_streetAddressNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (StreetAddressData__sget_NAME) (deref l_taxNodeChildren))
        if ((deref jexc) != 0:i64)
            break;
        local l_taxableStreetAddress : i64 = (StreetAddress__new_1 (deref l_streetAddressNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_country)))) and (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (jm_getCountry_0 (deref l_taxableStreetAddress)))))))) and (jt (jb ((jm_compareTo_1__hS (deref l_country) (jm_getCountry_0 (deref l_taxableStreetAddress))) == 0:i64))))))
            if (jt (jb ((jt (jb ((jt (jb ((deref l_state) != 0:i64))) and (jt (jb ((jm_getState_0 (deref l_taxableStreetAddress)) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (deref l_state) (jm_getState_0 (deref l_taxableStreetAddress))) == 0:i64))))))
                local l_rateNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (TaxData__sget_RATE) (deref l_taxNodeChildren))
                if ((deref jexc) != 0:i64)
                    break;
                local l_taxRate : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_rateNode))
                if ((deref jexc) != 0:i64)
                    break;
                local l_taxRateFloat : i64 = (Float__new_1 (jd ((jf (jm_floatValue_0 (Float__new_1 (deref l_taxRate)))) * (jf (jd (bitcast 4576918229304087675:i64 f64))))))
                if ((deref jexc) != 0:i64)
                    break;
                return (deref l_taxRateFloat)
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Float__new_1 0:i64)
# jsig SimpleStateTaxModule__m_isValid_2__pOO__xStreetAddress_StoreFrontInterface i64 i64 i64 -> i64
fn SimpleStateTaxModule__m_isValid_2__pOO__xStreetAddress_StoreFrontInterface (this p_streetAddress p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_streetAddress = (jI p_streetAddress)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_streetAddress : i64 = p_streetAddress
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    loop ()
        (SimpleStateTaxModule__uset_streetAddress this (deref l_streetAddress))
        (SimpleStateTaxModule__uset_storeFrontInterface this (deref l_storeFrontInterface))
        local l_fileAbPath : i64 = (AbPath__new_2 (jr_concat (jr_concat (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jm_getName_0 (SimpleStateTaxModule__uget_storeFrontInterface this))) (SimpleStateTaxModule__uget_STATETAXPATH this)) (SimpleStateTaxModule__uget_STATETAXFILE this))
        if ((deref jexc) != 0:i64)
            break;
        local l_data : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0))) (deref l_fileAbPath))
        if ((deref jexc) != 0:i64)
            break;
        (SimpleStateTaxModule__uset_document this (DomDocumentHelper__s_create_1__hS (deref l_data)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAX (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (SimpleStateTaxModule__uget_logUtil this) (jr_concat (jr_str "Tax Doc: ") (XmlDocumentHelper__s_toString_1__hO (SimpleStateTaxModule__uget_document this))) this (jgetf_IS_VALID (SimpleStateTaxModule__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_country : i64 = (jm_getCountry_0 (SimpleStateTaxModule__uget_streetAddress this))
        if ((deref jexc) != 0:i64)
            break;
        local l_rootNode : i64 = (jm_item_1__hI (jm_getElementsByTagName_1__hS (SimpleStateTaxModule__uget_document this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0))) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (SimpleStateTaxModule__uget_document this) (TaxData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N75653 : bool = true
        loop ()
            if (not (deref jfirst_N75653))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75653 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_taxNodeChildren : i64 = (jm_getChildNodes_0 (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            local l_streetAddressNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (StreetAddressData__sget_NAME) (deref l_taxNodeChildren))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAX (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "StreetAddress Node: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hU (deref l_stringBuffer) (jm_getNodeName_0 (deref l_streetAddressNode)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " Value: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hU (deref l_stringBuffer) (jm_getNodeValue_0 (deref l_streetAddressNode)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " Number Of Children: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendint_1__hU (deref l_stringBuffer) (ji (jm_getLength_0 (jm_getChildNodes_0 (deref l_streetAddressNode)))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (SimpleStateTaxModule__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (SimpleStateTaxModule__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_taxableStreetAddress : i64 = (StreetAddress__new_1 (deref l_streetAddressNode))
            if ((deref jexc) != 0:i64)
                break;
            local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_country)))) and (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (jm_getCountry_0 (deref l_taxableStreetAddress)))))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCountry_0 (deref l_taxableStreetAddress)) (SimpleStateTaxModule__uget_ALL this)) == 0:i64))))))
                return 1:i64
            if (jt (jb ((jt (jb ((jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_country)))) and (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (jm_getCountry_0 (deref l_taxableStreetAddress)))))))) and (jt (jb ((jm_compareTo_1__hS (deref l_country) (jm_getCountry_0 (deref l_taxableStreetAddress))) == 0:i64))))))
                local l_state : i64 = (jm_getState_0 (SimpleStateTaxModule__uget_streetAddress this))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_state) != 0:i64)))
                    return 1:i64
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (SimpleStateTaxModule__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (SimpleStateTaxModule__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

