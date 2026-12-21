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
# jpackage org.allbinary.business.user.commerce.money.payment
# jclass Payment extends Object implements PaymentInterface DomNodeInterface
# jfield Payment name expiration encryption number id type tenderType transactionType aba account accountType authorizationCode checkNumber checkType driversLicense magneticInkCheckReader isDefault
global Payment__sinit = 0:i64
# jsig Payment__clinit -> i64
fn Payment__clinit ()
    returning i64
    if ((deref Payment__sinit) != 0:i64)
        return 0:i64
    Payment__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Payment__initFields i64 -> i64
fn Payment__initFields (this)
    returning i64
    let this = (jI this)
    (Payment__uset_isDefault this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Payment__init_1 i64 i64 -> i64
fn Payment__init_1 (this p_payment)
    returning i64
    let this = (jI this)
    let p_payment = (jI p_payment)
    local l_payment : i64 = p_payment
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__initFields this)
    (Payment__uset_name this (jm_get_1__hS (deref l_payment) (PaymentData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_type this (jm_get_1__hS (deref l_payment) (PaymentData__sget_TYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_expiration this (jm_get_1__hS (deref l_payment) (PaymentData__sget_EXPIRATION)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_encryption this (jm_get_1__hS (deref l_payment) (jgetf_ENCRYPTION (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_number this (jm_decrypt_1__hO__xString (SuperCrypt__new_1 (jm_intValue_0 (Integer__new_1 (Payment__uget_encryption this)))) (jm_get_1__hS (deref l_payment) (PaymentData__sget_NUMBER))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_id this (jm_get_1__hS (deref l_payment) (PaymentData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_def : i64 = (jm_get_1__hS (deref l_payment) (jgetf_DEFAULT (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_def) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_def) (jgetf_DEFAULT (EntryData__s_getInstance_0))) == 0:i64))))))
        (Payment__uset_isDefault this 1:i64)
        _;
    else
        (Payment__uset_isDefault this 0:i64)
        _;
    (Payment__uset_tenderType this (jm_get_1__hS (deref l_payment) (PaymentData__sget_TENDERTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_transactionType this (jm_get_1__hS (deref l_payment) (PaymentData__sget_TRANSACTIONTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_aba this (jm_get_1__hS (deref l_payment) (PaymentData__sget_ABA)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_account this (jm_get_1__hS (deref l_payment) (PaymentData__sget_ACCOUNT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_accountType this (jm_get_1__hS (deref l_payment) (PaymentData__sget_ACCOUNTTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_authorizationCode this (jm_get_1__hS (deref l_payment) (PaymentData__sget_AUTHORIZATIONCODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_checkNumber this (jm_get_1__hS (deref l_payment) (PaymentData__sget_CHECKNUMBER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_checkType this (jm_get_1__hS (deref l_payment) (PaymentData__sget_CHECKTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_driversLicense this (jm_get_1__hS (deref l_payment) (PaymentData__sget_DRIVERSLICENSE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_magneticInkCheckReader this (jm_get_1__hS (deref l_payment) (PaymentData__sget_MAGNETICINKCHECKREADER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Payment__new_1 i64 -> i64
fn Payment__new_1 (p_payment)
    returning i64
    let p_payment = (jI p_payment)
    (Payment__clinit)
    local this : i64 = (jnew (deref jcid_Payment) (deref jsize_Payment))
    (Payment__init_1 (deref this) p_payment)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Payment__init_b_1 i64 i64 -> i64
fn Payment__init_b_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__initFields this)
    (Payment__uset_name this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_type this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_TYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_expiration this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_EXPIRATION)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_number this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_NUMBER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_tenderType this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_TENDERTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_transactionType this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_TRANSACTIONTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_aba this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_ABA)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_account this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_ACCOUNT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_accountType this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_ACCOUNTTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_authorizationCode this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_AUTHORIZATIONCODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_checkNumber this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_CHECKNUMBER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_checkType this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_CHECKTYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_driversLicense this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_DRIVERSLICENSE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__uset_magneticInkCheckReader this (jm_getParameter_1__hS (deref l_request) (PaymentData__sget_MAGNETICINKCHECKREADER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Payment__new_b_1 i64 -> i64
fn Payment__new_b_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (Payment__clinit)
    local this : i64 = (jnew (deref jcid_Payment) (deref jsize_Payment))
    (Payment__init_b_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Payment__init_0 i64 -> i64
fn Payment__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Payment__initFields this)
    return 0:i64
# jsig Payment__new_0 -> i64
fn Payment__new_0 ()
    returning i64
    (Payment__clinit)
    local this : i64 = (jnew (deref jcid_Payment) (deref jsize_Payment))
    (Payment__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Payment__m_isValid_0 i64 -> i64
fn Payment__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_aFalse : i64 = 0:i64
    if (jt (jb ((jt (jb ((Payment__uget_name this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (Payment__uget_name this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64))))))
        return (deref l_aFalse)
    if (jt (jb ((jt (jb ((Payment__uget_type this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (Payment__uget_type this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64))))))
        return (deref l_aFalse)
    if (jt (jb ((jt (jb ((Payment__uget_expiration this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (Payment__uget_expiration this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64))))))
        return (deref l_aFalse)
    if (jt (jb ((jt (jb ((Payment__uget_number this) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (Payment__uget_number this) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64))))))
        return (deref l_aFalse)
    if (jt (jb ((jm_length_0 (Payment__uget_number this)) > (CreditCardType__sget_MAXLEN))))
        return (deref l_aFalse)
    return 1:i64
# jsig Payment__m_setTenderType_1__pS i64 i64 -> i64
fn Payment__m_setTenderType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_tenderType this (deref l_value))
    return 0:i64
# jsig Payment__m_setTransactionType_1__pS i64 i64 -> i64
fn Payment__m_setTransactionType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_transactionType this (deref l_value))
    return 0:i64
# jsig Payment__m_setAuthorizationCode_1__pS i64 i64 -> i64
fn Payment__m_setAuthorizationCode_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_authorizationCode this (deref l_value))
    return 0:i64
# jsig Payment__m_setCheckType_1__pS i64 i64 -> i64
fn Payment__m_setCheckType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_checkType this (deref l_value))
    return 0:i64
# jsig Payment__m_setCheckNumber_1__pS i64 i64 -> i64
fn Payment__m_setCheckNumber_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_checkNumber this (deref l_value))
    return 0:i64
# jsig Payment__m_setDriversLicense_1__pS i64 i64 -> i64
fn Payment__m_setDriversLicense_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_driversLicense this (deref l_value))
    return 0:i64
# jsig Payment__m_setMagneticInkCheckReader_1__pS i64 i64 -> i64
fn Payment__m_setMagneticInkCheckReader_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_magneticInkCheckReader this (deref l_value))
    return 0:i64
# jsig Payment__m_setAba_1__pS i64 i64 -> i64
fn Payment__m_setAba_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_aba this (deref l_value))
    return 0:i64
# jsig Payment__m_setAccountType_1__pS i64 i64 -> i64
fn Payment__m_setAccountType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_accountType this (deref l_value))
    return 0:i64
# jsig Payment__m_setName_1__pS i64 i64 -> i64
fn Payment__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_name this (deref l_value))
    return 0:i64
# jsig Payment__m_setType_1__pS i64 i64 -> i64
fn Payment__m_setType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_type this (deref l_value))
    return 0:i64
# jsig Payment__m_setExpiration_1__pS i64 i64 -> i64
fn Payment__m_setExpiration_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_expiration this (deref l_value))
    return 0:i64
# jsig Payment__m_setNumber_1__pS i64 i64 -> i64
fn Payment__m_setNumber_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Payment__uset_number this (deref l_value))
    return 0:i64
# jsig Payment__m_getId_0 i64 -> i64
fn Payment__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_id this)
# jsig Payment__m_getName_0 i64 -> i64
fn Payment__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_name this)
# jsig Payment__m_getType_0 i64 -> i64
fn Payment__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_type this)
# jsig Payment__m_getExpiration_0 i64 -> i64
fn Payment__m_getExpiration_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_expiration this)
# jsig Payment__m_getEncryption_0 i64 -> i64
fn Payment__m_getEncryption_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_encryption this)
# jsig Payment__m_getNumber_0 i64 -> i64
fn Payment__m_getNumber_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_number this)
# jsig Payment__m_getTenderType_0 i64 -> i64
fn Payment__m_getTenderType_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_tenderType this)
# jsig Payment__m_getTransactionType_0 i64 -> i64
fn Payment__m_getTransactionType_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_transactionType this)
# jsig Payment__m_getAba_0 i64 -> i64
fn Payment__m_getAba_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_aba this)
# jsig Payment__m_getAccount_0 i64 -> i64
fn Payment__m_getAccount_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_account this)
# jsig Payment__m_getAccountType_0 i64 -> i64
fn Payment__m_getAccountType_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_accountType this)
# jsig Payment__m_getAuthorizationCode_0 i64 -> i64
fn Payment__m_getAuthorizationCode_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_authorizationCode this)
# jsig Payment__m_getCheckNumber_0 i64 -> i64
fn Payment__m_getCheckNumber_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_checkNumber this)
# jsig Payment__m_getCheckType_0 i64 -> i64
fn Payment__m_getCheckType_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_checkType this)
# jsig Payment__m_getDriversLicense_0 i64 -> i64
fn Payment__m_getDriversLicense_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_driversLicense this)
# jsig Payment__m_getMagneticInkCheckReader_0 i64 -> i64
fn Payment__m_getMagneticInkCheckReader_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_magneticInkCheckReader this)
# jsig Payment__m_getLastFour_0 i64 -> i64
fn Payment__m_getLastFour_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((jm_length_0 (Payment__uget_number this)) > (PaymentData__sget_MIN)))) and (jt (jb ((jm_length_0 (Payment__uget_number this)) <= (PaymentData__sget_MAX)))))))
        return (jm_substring_1__hI (Payment__uget_number this) (ji ((jm_length_0 (Payment__uget_number this)) - 4:i64)))
    else
        return (jr_str "Invalid #")
# jsig Payment__m_isDefault_0 i64 -> i64
fn Payment__m_isDefault_0 (this)
    returning i64
    let this = (jI this)
    return (Payment__uget_isDefault this)
# jsig Payment__m_toHashMap_0 i64 -> i64
fn Payment__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_NAME) (Payment__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_TYPE) (Payment__uget_type this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_EXPIRATION) (Payment__uget_expiration this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (PaymentData__sget_NUMBER) (jm_getLastFour_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_TENDERTYPE) (Payment__uget_tenderType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_TRANSACTIONTYPE) (Payment__uget_transactionType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_ABA) (Payment__uget_aba this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_ACCOUNT) (Payment__uget_account this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_ACCOUNTTYPE) (Payment__uget_accountType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_AUTHORIZATIONCODE) (Payment__uget_authorizationCode this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_CHECKNUMBER) (Payment__uget_checkNumber this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_DRIVERSLICENSE) (Payment__uget_driversLicense this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (PaymentData__sget_MAGNETICINKCHECKREADER) (Payment__uget_magneticInkCheckReader this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (Payment__uget_isDefault this))
        (jm_put_2__hSS (deref l_hashMap) (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jgetf_DEFAULT (EntryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_put_2__hSS (deref l_hashMap) (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_hashMap)
# jsig Payment__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn Payment__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (PaymentData__sget_PAYMENT) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig Payment__m_toXmlDoc_0 i64 -> i64
fn Payment__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Payment__m_view_0 i64 -> i64
fn Payment__m_view_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Payment__m_toValidationInfoDoc_0 i64 -> i64
fn Payment__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Payment__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn Payment__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig Payment__m_validationInfo_0 i64 -> i64
fn Payment__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

