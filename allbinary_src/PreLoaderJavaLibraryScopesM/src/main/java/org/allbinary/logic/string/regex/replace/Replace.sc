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
# jpackage org.allbinary.logic.string.regex.replace
# jclass Replace extends Object
# jfield Replace logUtil j2seUtil REPLACERS_ ALL FOUND_KEY hashMap
global Replace__sinit = 0:i64
# jsig Replace__clinit -> i64
fn Replace__clinit ()
    returning i64
    if ((deref Replace__sinit) != 0:i64)
        return 0:i64
    Replace__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Replace__initFields i64 -> i64
fn Replace__initFields (this)
    returning i64
    let this = (jI this)
    (Replace__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Replace__uset_j2seUtil this (J2SEUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Replace__uset_REPLACERS_ this (jr_str "Replacers: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Replace__uset_ALL this (jr_str "all"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Replace__uset_FOUND_KEY this (jr_str "found key total: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Replace__init_2 i64 i64 i64 -> i64
fn Replace__init_2 (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Replace__initFields this)
    (Replace__uset_hashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (Replace__uget_hashMap this) (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (deref l_key)) ja1) (do (let ja2 = (jr_newArray 1:i64)) (jr_aput ja2 0:i64 (deref l_value)) ja2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Replace__new_2 i64 i64 -> i64
fn Replace__new_2 (p_key p_value)
    returning i64
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    (Replace__clinit)
    local this : i64 = (jnew (deref jcid_Replace) (deref jsize_Replace))
    (Replace__init_2 (deref this) p_key p_value)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Replace__init_b_2 i64 i64 i64 -> i64
fn Replace__init_b_2 (this p_keys p_values)
    returning i64
    let this = (jI this)
    let p_keys = (jI p_keys)
    let p_values = (jI p_values)
    local l_keys : i64 = p_keys
    local l_values : i64 = p_values
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Replace__initFields this)
    (Replace__uset_hashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hAA__xStringA_StringA (Replace__uget_hashMap this) (deref l_keys) (deref l_values))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Replace__new_b_2 i64 i64 -> i64
fn Replace__new_b_2 (p_keys p_values)
    returning i64
    let p_keys = (jI p_keys)
    let p_values = (jI p_values)
    (Replace__clinit)
    local this : i64 = (jnew (deref jcid_Replace) (deref jsize_Replace))
    (Replace__init_b_2 (deref this) p_keys p_values)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Replace__init_1 i64 i64 -> i64
fn Replace__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Replace__initFields this)
    (Replace__uset_hashMap this (deref l_hashMap))
    return 0:i64
# jsig Replace__new_1 i64 -> i64
fn Replace__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (Replace__clinit)
    local this : i64 = (jnew (deref jcid_Replace) (deref jsize_Replace))
    (Replace__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Replace__m_all_1__pS i64 i64 -> i64
fn Replace__m_all_1__pS (this p_replace)
    returning i64
    let this = (jI this)
    let p_replace = (jI p_replace)
    local l_replace : i64 = p_replace
    return (jm_upTo_2__hSI this (deref l_replace) (Integer__sget_MIN_VALUE))
# jsig Replace__m_upTo_2__pSI i64 i64 i64 -> i64
fn Replace__m_upTo_2__pSI (this p_replace p_total)
    returning i64
    let this = (jI this)
    let p_replace = (jI p_replace)
    let p_total = (jI p_total)
    local l_replace : i64 = p_replace
    local l_total : i64 = p_total
    local l_newStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalNumberOfReplaces : i64 = 0:i64
    local l_keys : i64 = 0:i64
    local l_values : i64 = 0:i64
    local l_keyArray : i64 = (jm_getHashMapAsArray_1__hO (Replace__uget_j2seUtil this) (Replace__uget_hashMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_index2 : i64 = 0:i64
    local jfirst_N70822 : bool = true
    loop ()
        if (not (deref jfirst_N70822))
            l_index2 = (ji ((deref l_index2) + 1:i64))
            _;
        jfirst_N70822 = false
        if (not (jt (jb ((deref l_index2) < (deref l_size)))))
            break;
        l_keys = (jr_aget (deref l_keyArray) (deref l_index2))
        if ((deref jexc) != 0:i64)
            break;
        l_values = (jm_get_1__hA__xStringA (Replace__uget_hashMap this) (deref l_keys))
        if ((deref jexc) != 0:i64)
            break;
        local l_foundTotal : i64 = 0:i64
        local l_index : i64 = 0:i64
        local l_nextKey : i64 = 0:i64
        local l_end : i64 = 0:i64
        local l_nextSecondKey : i64 = 0:i64
        local l_begin2 : i64 = 0:i64
        loop ()
            if (jt (jb ((deref l_index) < (jm_length_0 (deref l_replace)))))
                local l_begin : i64 = (jm_indexOf_2__hSI (deref l_replace) (jr_aget (deref l_keys) 0:i64) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_begin) != -1:i64)))
                    l_foundTotal = (jladd (deref l_foundTotal) 1:i64)
                    if (jt (jb ((jlrem (deref l_foundTotal) 100:i64) == 0:i64)))
                        (jr_println (jr_concat (Replace__uget_FOUND_KEY this) (jr_strOfLong (deref l_foundTotal))))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    l_nextKey = (jr_aget (deref l_keys) 0:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    l_end = (ji ((deref l_begin) + (jm_length_0 (deref l_nextKey))))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_delete_2__hII (deref l_newStringBuffer) 0:i64 (jm_length_0 (deref l_newStringBuffer)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_newStringBuffer) (jm_substring_2__hII (deref l_replace) 0:i64 (deref l_begin)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_newStringBuffer) (jr_aget (deref l_values) 0:i64))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_index = (jm_length_0 (deref l_newStringBuffer))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_newStringBuffer) (jm_substring_2__hII (deref l_replace) (deref l_end) (jm_length_0 (deref l_replace))))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_replace = (jm_toString_0 (deref l_newStringBuffer))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((jr_alen (deref l_keys)) > 1:i64)))
                        l_nextSecondKey = (jr_aget (deref l_keys) 1:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        l_begin2 = (jm_indexOf_2__hSI (deref l_replace) (deref l_nextSecondKey) (deref l_index))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((deref l_begin2) != -1:i64)))
                            local l_end2 : i64 = (ji ((deref l_begin2) + (jm_length_0 (deref l_nextSecondKey))))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_delete_2__hII (deref l_newStringBuffer) 0:i64 (jm_length_0 (deref l_newStringBuffer)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_append_1__hS (deref l_newStringBuffer) (jm_substring_2__hII (deref l_replace) 0:i64 (deref l_begin2)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_append_1__hS (deref l_newStringBuffer) (jr_aget (deref l_values) 1:i64))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_index = (jm_length_0 (deref l_newStringBuffer))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_append_1__hS (deref l_newStringBuffer) (jm_substring_2__hII (deref l_replace) (deref l_end2) (jm_length_0 (deref l_replace))))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_replace = (jm_toString_0 (deref l_newStringBuffer))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    l_totalNumberOfReplaces = (ji ((deref l_totalNumberOfReplaces) + 1:i64))
                    if (jt (jb ((jt (jb ((deref l_total) != (Integer__sget_MIN_VALUE)))) and (jt (jb ((deref l_totalNumberOfReplaces) >= (deref l_total)))))))
                        break;
                    _;
                else
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_totalNumberOfReplaces) > 0:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_REPLACE (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (Replace__uget_logUtil this) (jr_concat (jr_str "Total Number Of Replaces: ") (jr_strOfLong (deref l_totalNumberOfReplaces))) this (Replace__uget_ALL this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (deref l_replace)
# jsig Replace__m_line_1__pS i64 i64 -> i64
fn Replace__m_line_1__pS (this p_replace)
    returning i64
    let this = (jI this)
    let p_replace = (jI p_replace)
    local l_replace : i64 = p_replace
    local l_newStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalNumberOfReplaces : i64 = 0:i64
    local l_key : i64 = 0:i64
    local l_value : i64 = 0:i64
    local l_keyArray : i64 = (jm_getHashMapAsArray_1__hO (Replace__uget_j2seUtil this) (Replace__uget_hashMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_index2 : i64 = 0:i64
    local jfirst_N72830 : bool = true
    loop ()
        if (not (deref jfirst_N72830))
            l_index2 = (ji ((deref l_index2) + 1:i64))
            _;
        jfirst_N72830 = false
        if (not (jt (jb ((deref l_index2) < (deref l_size)))))
            break;
        l_key = (jr_aget (deref l_keyArray) (deref l_index2))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jm_get_1__hS (Replace__uget_hashMap this) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        loop ()
            if (jt (jb ((deref l_index) < (jm_length_0 (deref l_replace)))))
                (jm_delete_2__hII (deref l_newStringBuffer) 0:i64 (jm_length_0 (deref l_newStringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_begin : i64 = (jm_indexOf_2__hSI (deref l_replace) (deref l_key) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_begin) != -1:i64)))
                    (jr_println (Replace__uget_FOUND_KEY this))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_end : i64 = (ji ((String__m_indexOfChar_2 (deref l_replace) 10:i64 (ji ((deref l_begin) + (jm_length_0 (deref l_key))))) + 1:i64))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((deref l_end) >= 0:i64)))
                        (jm_append_1__hS (deref l_newStringBuffer) (jm_substring_2__hII (deref l_replace) 0:i64 (deref l_begin)))
                        if ((deref jexc) != 0:i64)
                            break;
                        l_index = (jm_length_0 (deref l_newStringBuffer))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_append_1__hS (deref l_newStringBuffer) (jm_substring_2__hII (deref l_replace) (deref l_end) (jm_length_0 (deref l_replace))))
                        if ((deref jexc) != 0:i64)
                            break;
                        l_replace = (jm_toString_0 (deref l_newStringBuffer))
                        if ((deref jexc) != 0:i64)
                            break;
                        l_totalNumberOfReplaces = (ji ((deref l_totalNumberOfReplaces) + 1:i64))
                        _;
                    _;
                else
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_REPLACE (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (Replace__uget_logUtil this) (jr_concat (jr_str "Total Number Of Replaces: ") (jr_strOfLong (deref l_totalNumberOfReplaces))) this (Replace__uget_ALL this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_replace)
# jsig Replace__s_main_1__pA i64 -> i64
fn Replace__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (Replace__clinit)
    local l_args : i64 = p_args
    loop ()
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_appUrlGlobals : i64 = (AppUrlGlobals__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setWebappPath_1__hS (deref l_appUrlGlobals) (jr_str "G:/mnt/bc/mydev/work/allbinary_src/ToolsJavaLibrary/tools"))
        if ((deref jexc) != 0:i64)
            break;
        (URLGLOBALS__s_init_1__hO__xAppUrlGlobals (deref l_appUrlGlobals))
        if ((deref jexc) != 0:i64)
            break;
        local l_testString : i64 = (jr_str "\"super gun\" big tank \"goodgunriflegun")
        local l_replace : i64 = (Replace__new_2 (jr_str "gun") (jr_str "abcdefghijklmnopqrstuxwxyzabcdefghijklmnopqrstuxwxyz"))
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (jr_concat (jr_str "Old String: ") (deref l_testString)))
        if ((deref jexc) != 0:i64)
            break;
        l_testString = (jm_all_1__hS (deref l_replace) (deref l_testString))
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (jr_concat (jr_str "New String: ") (deref l_testString)))
        if ((deref jexc) != 0:i64)
            break;
        local l_replaceCat : i64 = (Replace__new_2 (jr_str "abcdefghijklmnopqrstuxwxyzabcdefghijklmnopqrstuxwxyz") (jgetf_EMPTY_STRING (deref l_stringUtil)))
        if ((deref jexc) != 0:i64)
            break;
        l_testString = (jm_all_1__hS (deref l_replaceCat) (deref l_testString))
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (jr_concat (jr_str "New String: ") (deref l_testString)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

