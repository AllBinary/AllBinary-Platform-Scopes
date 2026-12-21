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
# jpackage org.allbinary.graphics.form.item.validation
# jclass NumberTextFieldItemValidator extends ValidatorBase
# jfield NumberTextFieldItemValidator textFieldItem min max maxChars
global NumberTextFieldItemValidator__sinit = 0:i64
# jsig NumberTextFieldItemValidator__clinit -> i64
fn NumberTextFieldItemValidator__clinit ()
    returning i64
    if ((deref NumberTextFieldItemValidator__sinit) != 0:i64)
        return 0:i64
    NumberTextFieldItemValidator__sinit = 1:i64
    (ValidatorBase__clinit)
    return 0:i64
# jsig NumberTextFieldItemValidator__initFields i64 -> i64
fn NumberTextFieldItemValidator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NumberTextFieldItemValidator__init_4 i64 i64 i64 i64 i64 -> i64
fn NumberTextFieldItemValidator__init_4 (this p_textFieldItem p_maxChars p_min p_max)
    returning i64
    let this = (jI this)
    let p_textFieldItem = (jI p_textFieldItem)
    let p_maxChars = (jI p_maxChars)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    local l_textFieldItem : i64 = p_textFieldItem
    local l_maxChars : i64 = p_maxChars
    local l_min : i64 = p_min
    local l_max : i64 = p_max
    (ValidatorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberTextFieldItemValidator__initFields this)
    (NumberTextFieldItemValidator__uset_textFieldItem this (deref l_textFieldItem))
    (NumberTextFieldItemValidator__uset_min this (deref l_min))
    (NumberTextFieldItemValidator__uset_max this (deref l_max))
    (NumberTextFieldItemValidator__uset_maxChars this (deref l_maxChars))
    return 0:i64
# jsig NumberTextFieldItemValidator__new_4 i64 i64 i64 i64 -> i64
fn NumberTextFieldItemValidator__new_4 (p_textFieldItem p_maxChars p_min p_max)
    returning i64
    let p_textFieldItem = (jI p_textFieldItem)
    let p_maxChars = (jI p_maxChars)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    (NumberTextFieldItemValidator__clinit)
    local this : i64 = (jnew (deref jcid_NumberTextFieldItemValidator) (deref jsize_NumberTextFieldItemValidator))
    (NumberTextFieldItemValidator__init_4 (deref this) p_textFieldItem p_maxChars p_min p_max)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NumberTextFieldItemValidator__m_isNumberValid_1__pO__xInteger i64 i64 -> i64
fn NumberTextFieldItemValidator__m_isNumberValid_1__pO__xInteger (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (jgetf_TRUE (BooleanFactory__s_getInstance_0))
# jsig NumberTextFieldItemValidator__m_toNumberVector_1__pO__xInteger i64 i64 -> i64
fn NumberTextFieldItemValidator__m_toNumberVector_1__pO__xInteger (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (BasicArrayListD__new_0)
# jsig NumberTextFieldItemValidator__m_isValid_0 i64 -> i64
fn NumberTextFieldItemValidator__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_result : i64 = (jgetf_TRUE (BooleanFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jm_getString_0 (NumberTextFieldItemValidator__uget_textFieldItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textLength : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_textLength) > 0:i64))) and (jt (jb ((deref l_textLength) < (NumberTextFieldItemValidator__uget_maxChars this)))))))
        loop ()
            (Integer__s_parseInt_1__hS (jm_getString_0 (NumberTextFieldItemValidator__uget_textFieldItem this)))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_NumberFormatException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            l_result = (jgetf_FALSE (BooleanFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_textLength) < 1:i64)))
            l_result = (jgetf_FALSE (BooleanFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_textLength) > (NumberTextFieldItemValidator__uget_maxChars this))))
                l_result = (jgetf_FALSE (BooleanFactory__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (deref l_result)
# jsig NumberTextFieldItemValidator__m_toList_0 i64 -> i64
fn NumberTextFieldItemValidator__m_toList_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jm_getString_0 (NumberTextFieldItemValidator__uget_textFieldItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textLength : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_label : i64 = (jm_getLabel_0 (NumberTextFieldItemValidator__uget_textFieldItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = (jm_substring_2__hII (deref l_label) 0:i64 (ji ((jm_length_0 (deref l_label)) - 2:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_textLength) > 0:i64))) and (jt (jb ((deref l_textLength) < (NumberTextFieldItemValidator__uget_maxChars this)))))))
        loop ()
            local l_number : i64 = (jm_createInstance_1__hI (deref l_smallIntegerSingletonFactory) (Integer__s_parseInt_1__hS (jm_getString_0 (NumberTextFieldItemValidator__uget_textFieldItem this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_intValue_0 (deref l_number)) > (NumberTextFieldItemValidator__uget_min this))))
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hS (deref l_list) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_name)) (jr_str " is to small"))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_intValue_0 (deref l_number)) > (NumberTextFieldItemValidator__uget_max this))))
                    (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hS (deref l_list) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_name)) (jr_str " is to large"))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_NumberFormatException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hS (deref l_list) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_name)) (jr_str " is not a number"))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_textLength) < 1:i64)))
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hS (deref l_list) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_name)) (jr_str " is to short"))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_textLength) > (NumberTextFieldItemValidator__uget_maxChars this))))
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_add_1__hS (deref l_list) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_name)) (jr_str " is to long"))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (deref l_list)

