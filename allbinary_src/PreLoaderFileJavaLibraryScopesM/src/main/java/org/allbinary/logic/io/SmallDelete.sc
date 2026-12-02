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
# jclass SmallDelete extends Object
# jfield SmallDelete logUtil commonStrings fileName string
global SmallDelete__sinit = 0:i64
# jsig SmallDelete__clinit -> i64
fn SmallDelete__clinit ()
    returning i64
    if ((deref SmallDelete__sinit) != 0:i64)
        return 0:i64
    SmallDelete__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SmallDelete__initFields i64 -> i64
fn SmallDelete__initFields (this)
    returning i64
    let this = (jI this)
    (SmallDelete__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallDelete__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallDelete__init_1 i64 i64 -> i64
fn SmallDelete__init_1 (this p_fileName)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    local l_fileName : i64 = p_fileName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallDelete__initFields this)
    (SmallDelete__uset_fileName this (deref l_fileName))
    (SmallDelete__uset_string this (jm_readAsString_1__hS (AbFileSystem__s_getInstance_0) (deref l_fileName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallDelete__new_1 i64 -> i64
fn SmallDelete__new_1 (p_fileName)
    returning i64
    let p_fileName = (jI p_fileName)
    (SmallDelete__clinit)
    local this : i64 = (jnew (deref jcid_SmallDelete) (deref jsize_SmallDelete))
    (SmallDelete__init_1 (deref this) p_fileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SmallDelete__m_deleteAtStart_2__pSS i64 i64 i64 -> i64
fn SmallDelete__m_deleteAtStart_2__pSS (this p_start p_end)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_end = (jI p_end)
    local l_start : i64 = p_start
    local l_end : i64 = p_end
    loop ()
        local l_beginIndex : i64 = 0:i64
        local l_endIndex : i64 = 0:i64
        l_beginIndex = (jm_indexOf_1__hS (SmallDelete__uget_string this) (deref l_start))
        if ((deref jexc) != 0:i64)
            break;
        l_endIndex = (jm_indexOf_1__hS (SmallDelete__uget_string this) (deref l_end))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_endIndex) > (deref l_beginIndex)))) and (jt (jb ((deref l_beginIndex) >= 0:i64)))))) and (jt (jb ((deref l_endIndex) >= 0:i64)))))) and (jt (jb ((deref l_beginIndex) < 10:i64)))))) and (jt (jb ((deref l_endIndex) < 525:i64))))))
            local l_text : i64 = (jm_substring_2__hII (SmallDelete__uget_string this) (deref l_endIndex) (jm_length_0 (SmallDelete__uget_string this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_idFile : i64 = (FileOutputStream__new_1 (SmallDelete__uget_fileName this))
            if ((deref jexc) != 0:i64)
                break;
            local l_idOutData : i64 = (DataOutputStream__new_1 (deref l_idFile))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeBytes_1__hS (deref l_idOutData) (deref l_text))
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_IDLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (SmallDelete__uget_logUtil this) (jgetf_EXCEPTION (SmallDelete__uget_commonStrings this)) this (jr_str "deleteAtStart") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallDelete__m_deleteBetween_3__pSSS i64 i64 i64 i64 -> i64
fn SmallDelete__m_deleteBetween_3__pSSS (this p_start p_end p_newText)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_end = (jI p_end)
    let p_newText = (jI p_newText)
    local l_start : i64 = p_start
    local l_end : i64 = p_end
    local l_newText : i64 = p_newText
    loop ()
        local l_beginIndex : i64 = 0:i64
        local l_endIndex : i64 = 0:i64
        l_beginIndex = (jm_indexOf_1__hS (SmallDelete__uget_string this) (deref l_start))
        if ((deref jexc) != 0:i64)
            break;
        l_endIndex = (jm_indexOf_1__hS (SmallDelete__uget_string this) (deref l_end))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_endIndex) > (deref l_beginIndex)))) and (jt (jb ((deref l_beginIndex) >= 0:i64)))))) and (jt (jb ((deref l_endIndex) >= 0:i64)))))) and (jt (jb ((deref l_beginIndex) < 50:i64)))))) and (jt (jb ((deref l_endIndex) < 425:i64))))))
            local l_newStart : i64 = (jm_substring_2__hII (SmallDelete__uget_string this) 0:i64 (deref l_beginIndex))
            if ((deref jexc) != 0:i64)
                break;
            local l_text : i64 = (jm_substring_2__hII (SmallDelete__uget_string this) (ji ((deref l_endIndex) + (jm_length_0 (deref l_end)))) (jm_length_0 (SmallDelete__uget_string this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_idFile : i64 = (FileOutputStream__new_1 (SmallDelete__uget_fileName this))
            if ((deref jexc) != 0:i64)
                break;
            local l_idOutData : i64 = (DataOutputStream__new_1 (deref l_idFile))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeBytes_1__hS (deref l_idOutData) (jr_concat (jr_concat (deref l_newStart) (deref l_newText)) (deref l_text)))
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_IDLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (SmallDelete__uget_logUtil this) (jgetf_EXCEPTION (SmallDelete__uget_commonStrings this)) this (jr_str "deleteAtStart") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

