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
# jclass LineReader extends Object
# jfield LineReader logUtil commonStrings fileName string index idFile idData
global LineReader__sinit = 0:i64
# jsig LineReader__clinit -> i64
fn LineReader__clinit ()
    returning i64
    if ((deref LineReader__sinit) != 0:i64)
        return 0:i64
    LineReader__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LineReader__initFields i64 -> i64
fn LineReader__initFields (this)
    returning i64
    let this = (jI this)
    (LineReader__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineReader__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineReader__uset_index this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LineReader__init_1 i64 i64 -> i64
fn LineReader__init_1 (this p_fileName)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    local l_fileName : i64 = p_fileName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineReader__initFields this)
    loop ()
        local l_bytes : i64 = (jr_newArray 100000:i64)
        if ((deref jexc) != 0:i64)
            break;
        (LineReader__uset_fileName this (deref l_fileName))
        (LineReader__uset_idFile this (AbFileInputStream__new_1 (deref l_fileName)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_read_1__hA__xbyteA (LineReader__uget_idFile this) (deref l_bytes))
        if ((deref jexc) != 0:i64)
            break;
        (LineReader__uset_string this (jr_newString1 (deref l_bytes)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LineReader__uget_logUtil this) (jr_concat (jr_str "File: ") (deref l_fileName)) this (jr_str "LineReader") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LineReader__new_1 i64 -> i64
fn LineReader__new_1 (p_fileName)
    returning i64
    let p_fileName = (jI p_fileName)
    (LineReader__clinit)
    local this : i64 = (jnew (deref jcid_LineReader) (deref jsize_LineReader))
    (LineReader__init_1 (deref this) p_fileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LineReader__m_hasNext_0 i64 -> i64
fn LineReader__m_hasNext_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_nextIndex : i64 = (jm_indexOf_2__hSI (LineReader__uget_string this) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)) (LineReader__uget_index this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_nextIndex) == -1:i64)))
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LineReader__uget_logUtil this) (jgetf_EXCEPTION (LineReader__uget_commonStrings this)) this (jr_str "hasNext") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LineReader__m_next_0 i64 -> i64
fn LineReader__m_next_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_nextIndex : i64 = (jm_indexOf_2__hSI (LineReader__uget_string this) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)) (LineReader__uget_index this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_nextIndex) == -1:i64)))
            (jthrow (Exception__new_1 (jr_str "next() should have been called first")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_temp : i64 = (jm_substring_2__hII (LineReader__uget_string this) (LineReader__uget_index this) (deref l_nextIndex))
        if ((deref jexc) != 0:i64)
            break;
        (LineReader__uset_index this (ji ((deref l_nextIndex) + 1:i64)))
        return (deref l_temp)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LineReader__uget_logUtil this) (jgetf_EXCEPTION (LineReader__uget_commonStrings this)) this (jr_str "next") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

