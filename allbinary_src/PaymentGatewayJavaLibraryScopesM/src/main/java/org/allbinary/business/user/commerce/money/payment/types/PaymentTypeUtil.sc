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
# jpackage org.allbinary.business.user.commerce.money.payment.types
# jclass PaymentTypeUtil extends Object
# jfield PaymentTypeUtil logUtil commonStrings PAYMENTGATEWAYFILEPATHSTRING SHIPPINGMETHODSFILENAME defaultName paymentTypeVector
global PaymentTypeUtil__sinit = 0:i64
global PaymentTypeUtil__sv_instance = 0:i64
# jsig PaymentTypeUtil__sget_instance -> i64
fn PaymentTypeUtil__sget_instance ()
    returning i64
    (PaymentTypeUtil__clinit)
    return (deref PaymentTypeUtil__sv_instance)
# jsig PaymentTypeUtil__sset_instance i64 -> i64
fn PaymentTypeUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PaymentTypeUtil__clinit)
    PaymentTypeUtil__sv_instance = v
    return v
# jsig PaymentTypeUtil__clinit -> i64
fn PaymentTypeUtil__clinit ()
    returning i64
    if ((deref PaymentTypeUtil__sinit) != 0:i64)
        return 0:i64
    PaymentTypeUtil__sinit = 1:i64
    (Object__clinit)
    PaymentTypeUtil__sv_instance = (PaymentTypeUtil__new_0)
    return 0:i64
# jsig PaymentTypeUtil__initFields i64 -> i64
fn PaymentTypeUtil__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentTypeUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTypeUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTypeUtil__uset_SHIPPINGMETHODSFILENAME this (jr_str "paymentGatewayTypes.xml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTypeUtil__uset_defaultName this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTypeUtil__uset_paymentTypeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTypeUtil__s_getInstance_0 -> i64
fn PaymentTypeUtil__s_getInstance_0 ()
    returning i64
    (PaymentTypeUtil__clinit)
    return (PaymentTypeUtil__sget_instance)
# jsig PaymentTypeUtil__init_0 i64 -> i64
fn PaymentTypeUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTypeUtil__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sep : i64 = (jgetf_SEPARATOR (AbPathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "generic"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "user"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "commerce"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "money"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "payment"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "gateway"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_sep))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTypeUtil__uset_PAYMENTGATEWAYFILEPATHSTRING this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTypeUtil__new_0 -> i64
fn PaymentTypeUtil__new_0 ()
    returning i64
    (PaymentTypeUtil__clinit)
    local this : i64 = (jnew (deref jcid_PaymentTypeUtil) (deref jsize_PaymentTypeUtil))
    (PaymentTypeUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentTypeUtil__m_add_1__pO__xPaymentType i64 i64 -> i64
fn PaymentTypeUtil__m_add_1__pO__xPaymentType (this p_paymentType)
    returning i64
    let this = (jI this)
    let p_paymentType = (jI p_paymentType)
    local l_paymentType : i64 = p_paymentType
    (jm_add_1__hO__xPaymentType (PaymentTypeUtil__uget_paymentTypeVector this) (deref l_paymentType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTypeUtil__m_get_1__pS i64 i64 -> i64
fn PaymentTypeUtil__m_get_1__pS (this p_paymentTypeString)
    returning i64
    let this = (jI this)
    let p_paymentTypeString = (jI p_paymentTypeString)
    local l_paymentTypeString : i64 = p_paymentTypeString
    local l_size : i64 = (jm_size_0 (PaymentTypeUtil__uget_paymentTypeVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N74245 : bool = true
    loop ()
        if (not (deref jfirst_N74245))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N74245 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_paymentType : i64 = (jm_get_1__hI (PaymentTypeUtil__uget_paymentTypeVector this) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (jm_getBasicPaymentType_0 (deref l_paymentType))) (deref l_paymentTypeString)) == 0:i64)))
            return (deref l_paymentType)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_concat (jr_str "Unknown PaymentType: ") (deref l_paymentTypeString))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTypeUtil__m_initDefault_1__pS i64 i64 -> i64
fn PaymentTypeUtil__m_initDefault_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (PaymentTypeUtil__uget_logUtil this) (jr_concat (jr_str "initDefault Payment: ") (PaymentTypeUtil__uget_defaultName this)) this (jr_str "initDefault"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (PaymentTypeUtil__uget_defaultName this)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (PaymentTypeUtil__uget_PAYMENTGATEWAYFILEPATHSTRING this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_abPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (PaymentTypeUtil__uget_SHIPPINGMETHODSFILENAME this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_data : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0))) (deref l_abPath))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_data))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (PaymentGatewaysData__sget_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N75264 : bool = true
        loop ()
            if (not (deref jfirst_N75264))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75264 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_defaultPaymentGatewayNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
            if ((deref jexc) != 0:i64)
                break;
            local l_defaultPaymentGatewayNodeValue : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_defaultPaymentGatewayNode))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (PaymentTypeUtil__uget_logUtil this) (jr_concat (jr_str "DefaultPaymentGatewayNodeValue: ") (deref l_defaultPaymentGatewayNodeValue)) this (jr_str "initDefault"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_defaultPaymentGatewayNodeValue))))
                (PaymentTypeUtil__uset_defaultName this (deref l_defaultPaymentGatewayNodeValue))
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PaymentTypeUtil__m_getDefault_1__pS i64 i64 -> i64
fn PaymentTypeUtil__m_getDefault_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (PaymentTypeUtil__uget_logUtil this) (jgetf_START (PaymentTypeUtil__uget_commonStrings this)) this (jr_str "getDefault"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_initDefault_1__hS this (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (PaymentTypeUtil__uget_defaultName this))))
        return (jm_get_1__hS this (PaymentTypeUtil__uget_defaultName this))
    (jthrow (Exception__new_1 (jr_concat (jr_str "No Default: ") (PaymentTypeUtil__uget_defaultName this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTypeUtil__m_isContain_1__pO__xPaymentType i64 i64 -> i64
fn PaymentTypeUtil__m_isContain_1__pO__xPaymentType (this p_paymentType)
    returning i64
    let this = (jI this)
    let p_paymentType = (jI p_paymentType)
    local l_paymentType : i64 = p_paymentType
    return (jm_contains_1__hO__xPaymentType (PaymentTypeUtil__uget_paymentTypeVector this) (deref l_paymentType))
# jsig PaymentTypeUtil__m_difference_1__pO__xBasicArrayList i64 i64 -> i64
fn PaymentTypeUtil__m_difference_1__pO__xBasicArrayList (this p_a_PaymentTypeVector)
    returning i64
    let this = (jI this)
    let p_a_PaymentTypeVector = (jI p_a_PaymentTypeVector)
    local l_a_PaymentTypeVector : i64 = p_a_PaymentTypeVector
    local l_diff : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (PaymentTypeUtil__uget_paymentTypeVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N76282 : bool = true
    loop ()
        if (not (deref jfirst_N76282))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N76282 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_paymentType : i64 = (jm_get_1__hI (PaymentTypeUtil__uget_paymentTypeVector this) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_contains_1__hO__xPaymentType (deref l_a_PaymentTypeVector) (deref l_paymentType))))
            (jm_add_1__hO__xPaymentType (deref l_diff) (deref l_paymentType))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_diff)

