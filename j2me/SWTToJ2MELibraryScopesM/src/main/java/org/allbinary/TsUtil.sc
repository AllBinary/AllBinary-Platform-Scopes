#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary
# jclass TsUtil extends Object
global TsUtil__sinit = 0:i64
global TsUtil__sv_instance = 0:i64
# jsig TsUtil__sget_instance -> i64
fn TsUtil__sget_instance ()
    returning i64
    (TsUtil__clinit)
    return (deref TsUtil__sv_instance)
# jsig TsUtil__sset_instance i64 -> i64
fn TsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TsUtil__clinit)
    TsUtil__sv_instance = v
    return v
# jsig TsUtil__clinit -> i64
fn TsUtil__clinit ()
    returning i64
    if ((deref TsUtil__sinit) != 0:i64)
        return 0:i64
    TsUtil__sinit = 1:i64
    (Object__clinit)
    TsUtil__sv_instance = (TsUtil__new_0)
    return 0:i64
# jsig TsUtil__initFields i64 -> i64
fn TsUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TsUtil__init_0 i64 -> i64
fn TsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TsUtil__initFields this)
# jsig TsUtil__new_0 -> i64
fn TsUtil__new_0 ()
    returning i64
    (TsUtil__clinit)
    local this : i64 = (jnew (deref jcid_TsUtil) (deref jsize_TsUtil))
    (TsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TsUtil__s_getInstance_0 -> i64
fn TsUtil__s_getInstance_0 ()
    returning i64
    (TsUtil__clinit)
    return (TsUtil__sget_instance)
# jsig TsUtil__m_longBitsToDouble_1__pL i64 i64 -> i64
fn TsUtil__m_longBitsToDouble_1__pL (this p_bits)
    returning i64
    let this = (jI this)
    let p_bits = (jI p_bits)
    local l_bits : i64 = p_bits
    return (Double__s_longBitsToDouble_1__hL (deref l_bits))
# jsig TsUtil__m_intBitsToFloat_1__pI i64 i64 -> i64
fn TsUtil__m_intBitsToFloat_1__pI (this p_bits)
    returning i64
    let this = (jI this)
    let p_bits = (jI p_bits)
    local l_bits : i64 = p_bits
    return (Float__s_intBitsToFloat_1__hI (deref l_bits))
# jsig TsUtil__m_hashCode_1__pO__xAny i64 i64 -> i64
fn TsUtil__m_hashCode_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jm_hashCode_0 (deref l_anyType))
# jsig TsUtil__m_waitFor_2__pOL__xAny_long i64 i64 i64 -> i64
fn TsUtil__m_waitFor_2__pOL__xAny_long (this p_any p_timeoutMillis)
    returning i64
    let this = (jI this)
    let p_any = (jI p_any)
    let p_timeoutMillis = (jI p_timeoutMillis)
    local l_any : i64 = p_any
    local l_timeoutMillis : i64 = p_timeoutMillis
    local l_anyType : i64 = (deref l_any)
    (jm_wait_1__hL (deref l_anyType) (deref l_timeoutMillis))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TsUtil__m_getRecord_2__pOI__xAny_int i64 i64 i64 -> i64
fn TsUtil__m_getRecord_2__pOI__xAny_int (this p_anyType p_recordId)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_recordId = (jI p_recordId)
    local l_anyType : i64 = p_anyType
    local l_recordId : i64 = p_recordId
    local l_recordStore : i64 = (deref l_anyType)
    local l_data : i64 = 0:i64
    l_data = (jr_newArray (jm_getRecordSize_1__hI (deref l_recordStore) (deref l_recordId)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getRecord_3__hIAI__xint_byteA_int (deref l_recordStore) (deref l_recordId) (deref l_data) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (do (if (jt (jb ((jr_alen (deref l_data)) < 1:i64))) (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0))) (else (deref l_data)))
# jsig TsUtil__m_compareTo_2__pSS i64 i64 i64 -> i64
fn TsUtil__m_compareTo_2__pSS (this p_a p_b)
    returning i64
    let this = (jI this)
    let p_a = (jI p_a)
    let p_b = (jI p_b)
    local l_a : i64 = p_a
    local l_b : i64 = p_b
    return (jm_compareTo_1__hS (deref l_a) (deref l_b))
# jsig TsUtil__m_equalIgnoreCase_2__pSS i64 i64 i64 -> i64
fn TsUtil__m_equalIgnoreCase_2__pSS (this p_a p_b)
    returning i64
    let this = (jI this)
    let p_a = (jI p_a)
    let p_b = (jI p_b)
    local l_a : i64 = p_a
    local l_b : i64 = p_b
    return (jm_equalsIgnoreCase_1__hS (deref l_a) (deref l_b))
# jsig TsUtil__m_equalsNotstring_2__pOO__xAny_Any i64 i64 i64 -> i64
fn TsUtil__m_equalsNotstring_2__pOO__xAny_Any (this p_anyType p_object2)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_object2 = (jI p_object2)
    local l_anyType : i64 = p_anyType
    local l_object2 : i64 = p_object2
    return (jm_equals_1__hO__xAny (deref l_anyType) (deref l_object2))
# jsig TsUtil__m_getClassClassLoader_1__pO__xAny i64 i64 -> i64
fn TsUtil__m_getClassClassLoader_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jm_getClassLoader_0 (jr_classNameOf (deref l_anyType)))
# jsig TsUtil__m_toNumberFromChar_1__pC i64 i64 -> i64
fn TsUtil__m_toNumberFromChar_1__pC (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (deref l_value)
# jsig TsUtil__m_toNumber_1__pI i64 i64 -> i64
fn TsUtil__m_toNumber_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (deref l_value)
# jsig TsUtil__m_getByteArray_1__pS i64 i64 -> i64
fn TsUtil__m_getByteArray_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    return (jm_getBytes_0 (deref l_string))
# jsig TsUtil__m_isItemListener_1__pO__xDisplayable i64 i64 -> i64
fn TsUtil__m_isItemListener_1__pO__xDisplayable (this p_owner)
    returning i64
    let this = (jI this)
    let p_owner = (jI p_owner)
    local l_owner : i64 = p_owner
    if (jt (jb (jisa (jclass (deref l_owner)) (deref jcid_Form))))
        return 1:i64
    else
        return 0:i64
# jsig TsUtil__m_gc_0 i64 -> i64
fn TsUtil__m_gc_0 (this)
    returning i64
    let this = (jI this)
    (System__s_gc_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

