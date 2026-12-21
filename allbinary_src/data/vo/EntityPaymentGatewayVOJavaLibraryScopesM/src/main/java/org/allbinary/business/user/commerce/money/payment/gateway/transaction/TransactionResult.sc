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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
# jclass TransactionResult extends Object implements TransactionResultInterface
# jfield TransactionResult logUtil commonStrings keyValuePairs result
global TransactionResult__sinit = 0:i64
# jsig TransactionResult__clinit -> i64
fn TransactionResult__clinit ()
    returning i64
    if ((deref TransactionResult__sinit) != 0:i64)
        return 0:i64
    TransactionResult__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransactionResult__initFields i64 -> i64
fn TransactionResult__initFields (this)
    returning i64
    let this = (jI this)
    (TransactionResult__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionResult__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResult__init_1 i64 i64 -> i64
fn TransactionResult__init_1 (this p_result)
    returning i64
    let this = (jI this)
    let p_result = (jI p_result)
    local l_result : i64 = p_result
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionResult__initFields this)
    loop ()
        (TransactionResult__uset_result this (deref l_result))
        local l_tokenizer : i64 = (Tokenizer__new_1 (jgetf_AMPERSAND (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_tokens : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_tokenizer) (deref l_result) (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_tokenizer2 : i64 = (Tokenizer__new_1 (jgetf_EQUALS (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashtable : i64 = (jm_getTokens_1__hO__xBasicArrayList (deref l_tokenizer2) (deref l_tokens))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putAll_1__hO__xABHashtable (TransactionResult__uget_keyValuePairs this) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_exceptionMessage : i64 = (jr_str "TransactionResult Constructor Failed")
        (jm_putF_3__hSOS (TransactionResult__uget_logUtil this) (deref l_exceptionMessage) this (jgetf_CONSTRUCTOR (TransactionResult__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResult__new_1 i64 -> i64
fn TransactionResult__new_1 (p_result)
    returning i64
    let p_result = (jI p_result)
    (TransactionResult__clinit)
    local this : i64 = (jnew (deref jcid_TransactionResult) (deref jsize_TransactionResult))
    (TransactionResult__init_1 (deref this) p_result)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionResult__init_b_1 i64 i64 -> i64
fn TransactionResult__init_b_1 (this p_keyValuePairs)
    returning i64
    let this = (jI this)
    let p_keyValuePairs = (jI p_keyValuePairs)
    local l_keyValuePairs : i64 = p_keyValuePairs
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionResult__initFields this)
    l_keyValuePairs = (deref l_keyValuePairs)
    (TransactionResult__uset_result this (jr_str "Needs to have the hashmap converted to string for other constructor"))
    return 0:i64
# jsig TransactionResult__new_b_1 i64 -> i64
fn TransactionResult__new_b_1 (p_keyValuePairs)
    returning i64
    let p_keyValuePairs = (jI p_keyValuePairs)
    (TransactionResult__clinit)
    local this : i64 = (jnew (deref jcid_TransactionResult) (deref jsize_TransactionResult))
    (TransactionResult__init_b_1 (deref this) p_keyValuePairs)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionResult__m_toString_0 i64 -> i64
fn TransactionResult__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (TransactionResult__uget_result this)
# jsig TransactionResult__m_toHashMap_0 i64 -> i64
fn TransactionResult__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (TransactionResult__uget_keyValuePairs this)
# jsig TransactionResult__m_getAllPossibleKeys_0 i64 -> i64
fn TransactionResult__m_getAllPossibleKeys_0 (this)
    returning i64
    let this = (jI this)
    local l_paymentTransactionKeysFactory : i64 = (PaymentTransactionKeysFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_verisignResponseKeys : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_RESULT (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_PNREF (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_RESPMSG (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_AUTHCODE (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_AVSADDR (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_AVSZIP (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_ORIGRESULT (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_STATUS (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_FRAUDCODE (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_FRAUDMSG (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_ERRCODE (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_SCORE (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_REASON1 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_REASON2 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_REASON3 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_EXCEPTION1 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_EXCEPTION2 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_EXCEPTION3 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_EXCEPTION4 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_EXCEPTION5 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_EXCEPTION6 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_verisignResponseKeys) (jm_toString_0 (jgetf_EXCEPTION7 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_verisignResponseKeys)
# jsig TransactionResult__m_getValues_0 i64 -> i64
fn TransactionResult__m_getValues_0 (this)
    returning i64
    let this = (jI this)
    local l_keyVector : i64 = (jm_getAllPossibleKeys_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_valueVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_keyVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N72777 : bool = true
    loop ()
        if (not (deref jfirst_N72777))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N72777 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_key : i64 = (jm_get_1__hI (deref l_keyVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_containsKey_1__hS (TransactionResult__uget_keyValuePairs this) (deref l_key)))
            (jm_add_1__hU (deref l_valueVector) (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (deref l_key)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_valueVector) (jgetf_EMPTY_STRING (deref l_stringUtil)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_valueVector)
# jsig TransactionResult__m_getPnRef_0 i64 -> i64
fn TransactionResult__m_getPnRef_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_PNREF (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getRespMsg_0 i64 -> i64
fn TransactionResult__m_getRespMsg_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_RESPMSG (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getResult_0 i64 -> i64
fn TransactionResult__m_getResult_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_RESULT (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getScore_0 i64 -> i64
fn TransactionResult__m_getScore_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_SCORE (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getStatus_0 i64 -> i64
fn TransactionResult__m_getStatus_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_STATUS (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getFraudCode_0 i64 -> i64
fn TransactionResult__m_getFraudCode_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_FRAUDCODE (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getFraudMsg_0 i64 -> i64
fn TransactionResult__m_getFraudMsg_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_FRAUDMSG (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getOrigResult_0 i64 -> i64
fn TransactionResult__m_getOrigResult_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_ORIGRESULT (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getAvsAddr_0 i64 -> i64
fn TransactionResult__m_getAvsAddr_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_AVSADDR (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getAvsZip_0 i64 -> i64
fn TransactionResult__m_getAvsZip_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_AVSZIP (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getErrCode_0 i64 -> i64
fn TransactionResult__m_getErrCode_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_ERRCODE (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getException1_0 i64 -> i64
fn TransactionResult__m_getException1_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_EXCEPTION1 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getException2_0 i64 -> i64
fn TransactionResult__m_getException2_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_EXCEPTION2 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getException3_0 i64 -> i64
fn TransactionResult__m_getException3_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_EXCEPTION3 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getException4_0 i64 -> i64
fn TransactionResult__m_getException4_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_EXCEPTION4 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getException5_0 i64 -> i64
fn TransactionResult__m_getException5_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_EXCEPTION5 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getException6_0 i64 -> i64
fn TransactionResult__m_getException6_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_EXCEPTION6 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getException7_0 i64 -> i64
fn TransactionResult__m_getException7_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_EXCEPTION7 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getReason1_0 i64 -> i64
fn TransactionResult__m_getReason1_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_REASON1 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getReason2_0 i64 -> i64
fn TransactionResult__m_getReason2_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_REASON2 (PaymentTransactionKeysFactory__s_getInstance_0))))
# jsig TransactionResult__m_getReason3_0 i64 -> i64
fn TransactionResult__m_getReason3_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (TransactionResult__uget_keyValuePairs this) (jm_toString_0 (jgetf_REASON3 (PaymentTransactionKeysFactory__s_getInstance_0))))

