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
# jpackage org.allbinary.logic.io.file
# jclass SimpleFileUtil extends Object
# jfield SimpleFileUtil logUtil NULL_WRITER NULL_READER commonStrings nullUtil streamUtil
global SimpleFileUtil__sinit = 0:i64
global SimpleFileUtil__sv_instance = 0:i64
# jsig SimpleFileUtil__sget_instance -> i64
fn SimpleFileUtil__sget_instance ()
    returning i64
    (SimpleFileUtil__clinit)
    return (deref SimpleFileUtil__sv_instance)
# jsig SimpleFileUtil__sset_instance i64 -> i64
fn SimpleFileUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (SimpleFileUtil__clinit)
    SimpleFileUtil__sv_instance = v
    return v
# jsig SimpleFileUtil__clinit -> i64
fn SimpleFileUtil__clinit ()
    returning i64
    if ((deref SimpleFileUtil__sinit) != 0:i64)
        return 0:i64
    SimpleFileUtil__sinit = 1:i64
    (Object__clinit)
    SimpleFileUtil__sv_instance = (SimpleFileUtil__new_0)
    return 0:i64
# jsig SimpleFileUtil__initFields i64 -> i64
fn SimpleFileUtil__initFields (this)
    returning i64
    let this = (jI this)
    (SimpleFileUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleFileUtil__uset_NULL_WRITER this (SimpleFileUtil__s_nullWriter_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleFileUtil__uset_NULL_READER this (SimpleFileUtil__s_nullReader_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleFileUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleFileUtil__uset_nullUtil this (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleFileUtil__uset_streamUtil this (StreamUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleFileUtil__init_0 i64 -> i64
fn SimpleFileUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SimpleFileUtil__initFields this)
# jsig SimpleFileUtil__new_0 -> i64
fn SimpleFileUtil__new_0 ()
    returning i64
    (SimpleFileUtil__clinit)
    local this : i64 = (jnew (deref jcid_SimpleFileUtil) (deref jsize_SimpleFileUtil))
    (SimpleFileUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleFileUtil__s_getInstance_0 -> i64
fn SimpleFileUtil__s_getInstance_0 ()
    returning i64
    (SimpleFileUtil__clinit)
    return (SimpleFileUtil__sget_instance)
# jsig SimpleFileUtil__s_nullOutputStream_0 -> i64
fn SimpleFileUtil__s_nullOutputStream_0 ()
    returning i64
    (SimpleFileUtil__clinit)
    return (NullOutputStream__sget_NULL_OUTPUT_STREAM)
# jsig SimpleFileUtil__s_nullWriter_0 -> i64
fn SimpleFileUtil__s_nullWriter_0 ()
    returning i64
    (SimpleFileUtil__clinit)
    return (NullWriter__sget_NULL_WRITER)
# jsig SimpleFileUtil__s_nullReader_0 -> i64
fn SimpleFileUtil__s_nullReader_0 ()
    returning i64
    (SimpleFileUtil__clinit)
    return (NullReader__sget_NULL_READER)
# jsig SimpleFileUtil__m_loadFileAsList_3__pOIA__xInputStream_int_byteA i64 i64 i64 i64 -> i64
fn SimpleFileUtil__m_loadFileAsList_3__pOIA__xInputStream_int_byteA (this p_inputStream p_max p_byteArray1)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_max = (jI p_max)
    let p_byteArray1 = (jI p_byteArray1)
    local l_inputStream : i64 = p_inputStream
    local l_max : i64 = p_max
    local l_byteArray1 : i64 = p_byteArray1
    return (jm_loadFileAsListReturnLine_4__hOIAI__xInputStream_int_byteA_int this (deref l_inputStream) (deref l_max) (deref l_byteArray1) 0:i64)
# jsig SimpleFileUtil__m_loadFileAsListReturnLine_4__pOIAI__xInputStream_int_byteA_int i64 i64 i64 i64 i64 -> i64
fn SimpleFileUtil__m_loadFileAsListReturnLine_4__pOIAI__xInputStream_int_byteA_int (this p_inputStream p_max p_byteArray1 p_includeReturnLine)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_max = (jI p_max)
    let p_byteArray1 = (jI p_byteArray1)
    let p_includeReturnLine = (jI p_includeReturnLine)
    local l_inputStream : i64 = p_inputStream
    local l_max : i64 = p_max
    local l_byteArray1 : i64 = p_byteArray1
    local l_includeReturnLine : i64 = p_includeReturnLine
    local l_stringList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_inputStream) == 0:i64)))
        return (deref l_stringList)
    local l_byteArray : i64 = (jgetf_NULL_BYTE_ARRAY (SimpleFileUtil__uget_nullUtil this))
    loop ()
        local l_outputStream2 : i64 = (ByteArrayOutputStream__new_1 (deref l_max))
        if ((deref jexc) != 0:i64)
            break;
        l_byteArray = (jm_getByteArray_3__hOOA__xInputStream_ByteArrayOutputStream_byteA (SimpleFileUtil__uget_streamUtil this) (deref l_inputStream) (deref l_outputStream2) (deref l_byteArray1))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_1__hO__xInputStream (SimpleFileUtil__uget_streamUtil this) (deref l_inputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_close_1__hO__xInputStream (SimpleFileUtil__uget_streamUtil this) (deref l_inputStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (SimpleFileUtil__uget_logUtil this) (jgetf_EXCEPTION (SimpleFileUtil__uget_commonStrings this)) this (jgetf_ADD (SimpleFileUtil__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_byteArray) == 0:i64)))
        return (deref l_stringList)
    local l_size : i64 = (jr_alen (deref l_byteArray))
    local l_index : i64 = 0:i64
    local l_startIndex : i64 = 0:i64
    local l_returnLine : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (deref l_size))))
            l_startIndex = (deref l_index)
            loop ()
                if (jt (jb ((jt (jb ((deref l_index) < (ji ((deref l_size) - 1:i64))))) and (jt (jb ((jr_aget (deref l_byteArray) (deref l_index)) != (jr_i8 10:i64)))))))
                    l_index = (ji ((deref l_index) + 1:i64))
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_includeReturnLine) == 0:i64)))
                if (jt (jb ((jt (jb ((deref l_index) > 0:i64))) and (jt (jb ((jr_aget (deref l_byteArray) (ji ((deref l_index) - 1:i64))) == (jr_i8 13:i64)))))))
                    l_returnLine = 1:i64
                    _;
                else
                    l_returnLine = 0:i64
                    _;
                _;
            local l_s : i64 = (jr_newString3 (deref l_byteArray) (deref l_startIndex) (ji ((ji ((ji ((deref l_index) + (deref l_includeReturnLine))) - (deref l_returnLine))) - (deref l_startIndex))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_stringList) (deref l_s))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_stringList)
# jsig SimpleFileUtil__m_createStringFromArrayOfStrings_1__pA__xStringA i64 i64 -> i64
fn SimpleFileUtil__m_createStringFromArrayOfStrings_1__pA__xStringA (this p_stringArray)
    returning i64
    let this = (jI this)
    let p_stringArray = (jI p_stringArray)
    local l_stringArray : i64 = p_stringArray
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_stringArray))
    local l_index : i64 = 0:i64
    local jfirst_N73413 : bool = true
    loop ()
        if (not (deref jfirst_N73413))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73413 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_append_1__hS (deref l_stringMaker) (jr_aget (deref l_stringArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringMaker))

