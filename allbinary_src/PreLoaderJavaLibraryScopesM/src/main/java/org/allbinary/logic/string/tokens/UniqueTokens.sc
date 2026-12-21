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
# jpackage org.allbinary.logic.string.tokens
# jclass UniqueTokens extends Object
# jfield UniqueTokens specialCharacters
global UniqueTokens__sinit = 0:i64
# jsig UniqueTokens__clinit -> i64
fn UniqueTokens__clinit ()
    returning i64
    if ((deref UniqueTokens__sinit) != 0:i64)
        return 0:i64
    UniqueTokens__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UniqueTokens__initFields i64 -> i64
fn UniqueTokens__initFields (this)
    returning i64
    let this = (jI this)
    (UniqueTokens__uset_specialCharacters this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UniqueTokens__init_0 i64 -> i64
fn UniqueTokens__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UniqueTokens__initFields this)
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "!"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "@"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jgetf_POUND (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "$"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "%"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "^"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jgetf_AMPERSAND (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jgetf_STAR (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str ")"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "-"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "+"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "\\"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "|"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str ","))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "<"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str ">"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "?"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "/"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "~"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (UniqueTokens__uget_specialCharacters this) (jr_str "`"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UniqueTokens__new_0 -> i64
fn UniqueTokens__new_0 ()
    returning i64
    (UniqueTokens__clinit)
    local this : i64 = (jnew (deref jcid_UniqueTokens) (deref jsize_UniqueTokens))
    (UniqueTokens__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UniqueTokens__m_getWhithoutDashesAndSkipNumberOnlyTokens_1__pO__xBasicArrayList i64 i64 -> i64
fn UniqueTokens__m_getWhithoutDashesAndSkipNumberOnlyTokens_1__pO__xBasicArrayList (this p_stringVector)
    returning i64
    let this = (jI this)
    let p_stringVector = (jI p_stringVector)
    local l_stringVector : i64 = p_stringVector
    loop ()
        local l_hashSet : i64 = (HashSet__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jb ((deref l_index) < (jm_size_0 (deref l_stringVector)))))
                local l_keywords : i64 = (jm_get_1__hI (deref l_stringVector) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                local l_tokenizer : i64 = (Tokenizer__new_1 (jgetf_COMMA (deref l_commonSeps)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_keywordVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_tokenizer) (deref l_keywords) (BasicArrayListD__new_0))
                if ((deref jexc) != 0:i64)
                    break;
                local l_forIndex : i64 = 0:i64
                local jfirst_N69998 : bool = true
                loop ()
                    if (not (deref jfirst_N69998))
                        l_forIndex = (ji ((deref l_forIndex) + 1:i64))
                        _;
                    jfirst_N69998 = false
                    if (not (jt (jb ((deref l_forIndex) < (jm_size_0 (deref l_keywordVector))))))
                        break;
                    local l_cleanString : i64 = (jm_get_1__hI (deref l_keywordVector) (deref l_forIndex))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_cleanString = (jm_trim_0 (deref l_cleanString))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((String__m_indexOfChar_1 (deref l_cleanString) 45:i64) != -1:i64)))
                        l_cleanString = (jm_all_1__hS (Replace__new_2 (jr_str "-") (jgetf_SPACE (deref l_commonSeps))) (deref l_cleanString))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    (jm_add_1__hS (deref l_hashSet) (deref l_cleanString))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((String__m_indexOfChar_1 (deref l_cleanString) 32:i64) != -1:i64)))
                        local l_spaceTokenizer : i64 = (Tokenizer__new_1 (jgetf_SPACE (deref l_commonSeps)))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_subKeywordVector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_spaceTokenizer) (deref l_cleanString) (BasicArrayListD__new_0))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_spaceIndex : i64 = 0:i64
                        local jfirst_N70417 : bool = true
                        loop ()
                            if (not (deref jfirst_N70417))
                                l_spaceIndex = (ji ((deref l_spaceIndex) + 1:i64))
                                _;
                            jfirst_N70417 = false
                            if (not (jt (jb ((deref l_spaceIndex) < (jm_size_0 (deref l_subKeywordVector))))))
                                break;
                            local l_subCleanString : i64 = (jm_get_1__hI (deref l_subKeywordVector) (deref l_spaceIndex))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jt (jnot (UniqueTokens__u_isSpecialCharacter_1__hS this (deref l_subCleanString)))) and (jt (jnot (UniqueTokens__u_numberOnly_1__hS this (deref l_subCleanString)))))))
                                (jm_add_1__hS (deref l_hashSet) (deref l_subCleanString))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            repeat;
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                l_index = (ji ((deref l_index) + 1:i64))
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_hashSet)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UniqueTokens__m_numberOnly_1__pS i64 i64 -> i64
fn UniqueTokens__m_numberOnly_1__pS (this p_subCleaningString)
    returning i64
    let this = (jI this)
    let p_subCleaningString = (jI p_subCleaningString)
    local l_subCleaningString : i64 = p_subCleaningString
    loop ()
        (Integer__s_parseInt_1__hS (deref l_subCleaningString))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_NumberFormatException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UniqueTokens__m_isSpecialCharacter_1__pS i64 i64 -> i64
fn UniqueTokens__m_isSpecialCharacter_1__pS (this p_subCleaningString)
    returning i64
    let this = (jI this)
    let p_subCleaningString = (jI p_subCleaningString)
    local l_subCleaningString : i64 = p_subCleaningString
    local l_index : i64 = 0:i64
    local jfirst_N71047 : bool = true
    loop ()
        if (not (deref jfirst_N71047))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71047 = false
        if (not (jt (jb ((deref l_index) < (jm_size_0 (UniqueTokens__uget_specialCharacters this))))))
            break;
        if (jt (jb ((jm_compareTo_1__hO__xString (deref l_subCleaningString) (jm_get_1__hI (UniqueTokens__uget_specialCharacters this) (deref l_index))) == 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

