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
# jpackage org.allbinary.logic.io
# jclass SmallInsert extends Object
# jfield SmallInsert logUtil commonStrings fileName string
global SmallInsert__sinit = 0:i64
# jsig SmallInsert__clinit -> i64
fn SmallInsert__clinit ()
    returning i64
    if ((deref SmallInsert__sinit) != 0:i64)
        return 0:i64
    SmallInsert__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SmallInsert__initFields i64 -> i64
fn SmallInsert__initFields (this)
    returning i64
    let this = (jI this)
    (SmallInsert__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallInsert__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallInsert__init_1 i64 i64 -> i64
fn SmallInsert__init_1 (this p_fileName)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    local l_fileName : i64 = p_fileName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallInsert__initFields this)
    (SmallInsert__uset_fileName this (deref l_fileName))
    (SmallInsert__uset_string this (jm_readAsString_1__hS (AbFileSystem__s_getInstance_0) (deref l_fileName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallInsert__new_1 i64 -> i64
fn SmallInsert__new_1 (p_fileName)
    returning i64
    let p_fileName = (jI p_fileName)
    (SmallInsert__clinit)
    local this : i64 = (jnew (deref jcid_SmallInsert) (deref jsize_SmallInsert))
    (SmallInsert__init_1 (deref this) p_fileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SmallInsert__m_atBeginning_1__pS i64 i64 -> i64
fn SmallInsert__m_atBeginning_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    loop ()
        local l_idFile : i64 = (FileOutputStream__new_1 (SmallInsert__uget_fileName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_idOutData : i64 = (DataOutputStream__new_1 (deref l_idFile))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeBytes_1__hS (deref l_idOutData) (jr_concat (deref l_text) (SmallInsert__uget_string this)))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_IDLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (SmallInsert__uget_logUtil this) (jgetf_EXCEPTION (SmallInsert__uget_commonStrings this)) this (jr_str "insertAtBeginning") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallInsert__m_after_2__pSS i64 i64 i64 -> i64
fn SmallInsert__m_after_2__pSS (this p_text p_after)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_after = (jI p_after)
    local l_text : i64 = p_text
    local l_after : i64 = p_after
    loop ()
        local l_index : i64 = (jm_indexOf_1__hS (SmallInsert__uget_string this) (deref l_after))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < 0:i64)))
            (jr_println (jr_concat (jr_concat (jr_concat (jr_str "No such start: ") (deref l_after)) (jr_str " in: ")) (SmallInsert__uget_string this)))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        l_index = (ji ((deref l_index) + (jm_length_0 (deref l_after))))
        if ((deref jexc) != 0:i64)
            break;
        local l_start : i64 = (jm_substring_2__hII (SmallInsert__uget_string this) 0:i64 (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_end : i64 = (jm_substring_2__hII (SmallInsert__uget_string this) (ji ((deref l_index) + 1:i64)) (jm_length_0 (SmallInsert__uget_string this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_idFile : i64 = (FileOutputStream__new_1 (SmallInsert__uget_fileName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_idOutData : i64 = (DataOutputStream__new_1 (deref l_idFile))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeBytes_1__hS (deref l_idOutData) (jr_concat (jr_concat (deref l_start) (deref l_text)) (deref l_end)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_0 (deref l_idOutData))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_0 (deref l_idFile))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_IDLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (SmallInsert__uget_logUtil this) (jgetf_EXCEPTION (SmallInsert__uget_commonStrings this)) this (jr_str "after") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallInsert__m_atEnd_1__pS i64 i64 -> i64
fn SmallInsert__m_atEnd_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    loop ()
        local l_idFile : i64 = (FileOutputStream__new_1 (SmallInsert__uget_fileName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_idOutData : i64 = (DataOutputStream__new_1 (deref l_idFile))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeBytes_1__hS (deref l_idOutData) (jr_concat (SmallInsert__uget_string this) (deref l_text)))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_IDLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (SmallInsert__uget_logUtil this) (jgetf_EXCEPTION (SmallInsert__uget_commonStrings this)) this (jr_str "insertAtEnd") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

