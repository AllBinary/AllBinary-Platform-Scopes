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
# jpackage org.allbinary.logic.communication.http.file.upload
# jclass AbFileItem extends Object implements FileItem
# jfield AbFileItem logUtil commonStrings name fieldName byteArray
global AbFileItem__sinit = 0:i64
# jsig AbFileItem__clinit -> i64
fn AbFileItem__clinit ()
    returning i64
    if ((deref AbFileItem__sinit) != 0:i64)
        return 0:i64
    AbFileItem__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbFileItem__initFields i64 -> i64
fn AbFileItem__initFields (this)
    returning i64
    let this = (jI this)
    (AbFileItem__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileItem__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileItem__init_3 i64 i64 i64 i64 -> i64
fn AbFileItem__init_3 (this p_name p_fieldName p_byteArray)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_fieldName = (jI p_fieldName)
    let p_byteArray = (jI p_byteArray)
    local l_name : i64 = p_name
    local l_fieldName : i64 = p_fieldName
    local l_byteArray : i64 = p_byteArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileItem__initFields this)
    (AbFileItem__uset_name this (deref l_name))
    (AbFileItem__uset_fieldName this (deref l_fieldName))
    (AbFileItem__uset_byteArray this (deref l_byteArray))
    return 0:i64
# jsig AbFileItem__new_3 i64 i64 i64 -> i64
fn AbFileItem__new_3 (p_name p_fieldName p_byteArray)
    returning i64
    let p_name = (jI p_name)
    let p_fieldName = (jI p_fieldName)
    let p_byteArray = (jI p_byteArray)
    (AbFileItem__clinit)
    local this : i64 = (jnew (deref jcid_AbFileItem) (deref jsize_AbFileItem))
    (AbFileItem__init_3 (deref this) p_name p_fieldName p_byteArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileItem__m_getInputStream_0 i64 -> i64
fn AbFileItem__m_getInputStream_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (IOException__new_1 (jgetf_NOT_IMPLEMENTED (AbFileItem__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileItem__m_getContentType_0 i64 -> i64
fn AbFileItem__m_getContentType_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileItem__m_getName_0 i64 -> i64
fn AbFileItem__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (AbFileItem__uget_name this)
# jsig AbFileItem__m_isInMemory_0 i64 -> i64
fn AbFileItem__m_isInMemory_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig AbFileItem__m_getSize_0 i64 -> i64
fn AbFileItem__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jr_alen (AbFileItem__uget_byteArray this))
# jsig AbFileItem__m_get_0 i64 -> i64
fn AbFileItem__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (AbFileItem__uget_byteArray this)
# jsig AbFileItem__m_getString_1__pS i64 i64 -> i64
fn AbFileItem__m_getString_1__pS (this p_encoding)
    returning i64
    let this = (jI this)
    let p_encoding = (jI p_encoding)
    local l_encoding : i64 = p_encoding
    return (jr_newString1 (AbFileItem__uget_byteArray this))
# jsig AbFileItem__m_getString_0 i64 -> i64
fn AbFileItem__m_getString_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_getString_1__hA (FileItemUtil__s_getInstance_0) (AbFileItem__uget_byteArray this))
# jsig AbFileItem__m_write_1__pO__xFile i64 i64 -> i64
fn AbFileItem__m_write_1__pO__xFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AbFileItem__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileItem__m_write_1__pO__xAbFile i64 i64 -> i64
fn AbFileItem__m_write_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AbFileItem__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileItem__m_delete_0 i64 -> i64
fn AbFileItem__m_delete_0 (this)
    returning i64
    let this = (jI this)
    (ForcedLogUtil__s_log_2__hSS (jgetf_NOT_IMPLEMENTED (AbFileItem__uget_commonStrings this)) (jr_str "delete()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileItem__m_getFieldName_0 i64 -> i64
fn AbFileItem__m_getFieldName_0 (this)
    returning i64
    let this = (jI this)
    return (AbFileItem__uget_fieldName this)
# jsig AbFileItem__m_setFieldName_1__pS i64 i64 -> i64
fn AbFileItem__m_setFieldName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (AbFileItem__uset_fieldName this (deref l_name))
    return 0:i64
# jsig AbFileItem__m_isFormField_0 i64 -> i64
fn AbFileItem__m_isFormField_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (AbFileItem__uget_fieldName this)))
        return 0:i64
    else
        return 1:i64
# jsig AbFileItem__m_setFormField_1__pZ i64 i64 -> i64
fn AbFileItem__m_setFormField_1__pZ (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    return 0:i64
# jsig AbFileItem__m_getOutputStream_0 i64 -> i64
fn AbFileItem__m_getOutputStream_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (IOException__new_1 (jgetf_NOT_IMPLEMENTED (AbFileItem__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileItem__m_getHeaders_0 i64 -> i64
fn AbFileItem__m_getHeaders_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_1 (jgetf_NOT_IMPLEMENTED (AbFileItem__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileItem__m_setHeaders_1__pO__xFileItemHeaders i64 i64 -> i64
fn AbFileItem__m_setHeaders_1__pO__xFileItemHeaders (this p_fih)
    returning i64
    let this = (jI this)
    let p_fih = (jI p_fih)
    local l_fih : i64 = p_fih
    (jthrow (RuntimeException__new_1 (jgetf_NOT_IMPLEMENTED (AbFileItem__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

