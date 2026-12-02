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
# jclass TextFieldItemValidator extends ValidatorBase
# jfield TextFieldItemValidator textFieldItem min max allowOnEmpty
global TextFieldItemValidator__sinit = 0:i64
# jsig TextFieldItemValidator__clinit -> i64
fn TextFieldItemValidator__clinit ()
    returning i64
    if ((deref TextFieldItemValidator__sinit) != 0:i64)
        return 0:i64
    TextFieldItemValidator__sinit = 1:i64
    (ValidatorBase__clinit)
    return 0:i64
# jsig TextFieldItemValidator__initFields i64 -> i64
fn TextFieldItemValidator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TextFieldItemValidator__init_4 i64 i64 i64 i64 i64 -> i64
fn TextFieldItemValidator__init_4 (this p_textFieldItem p_min p_max p_allowOnEmpty)
    returning i64
    let this = (jI this)
    let p_textFieldItem = (jI p_textFieldItem)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    let p_allowOnEmpty = (jI p_allowOnEmpty)
    local l_textFieldItem : i64 = p_textFieldItem
    local l_min : i64 = p_min
    local l_max : i64 = p_max
    local l_allowOnEmpty : i64 = p_allowOnEmpty
    (ValidatorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextFieldItemValidator__initFields this)
    (TextFieldItemValidator__uset_textFieldItem this (deref l_textFieldItem))
    (TextFieldItemValidator__uset_min this (deref l_min))
    (TextFieldItemValidator__uset_max this (deref l_max))
    (TextFieldItemValidator__uset_allowOnEmpty this (deref l_allowOnEmpty))
    return 0:i64
# jsig TextFieldItemValidator__new_4 i64 i64 i64 i64 -> i64
fn TextFieldItemValidator__new_4 (p_textFieldItem p_min p_max p_allowOnEmpty)
    returning i64
    let p_textFieldItem = (jI p_textFieldItem)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    let p_allowOnEmpty = (jI p_allowOnEmpty)
    (TextFieldItemValidator__clinit)
    local this : i64 = (jnew (deref jcid_TextFieldItemValidator) (deref jsize_TextFieldItemValidator))
    (TextFieldItemValidator__init_4 (deref this) p_textFieldItem p_min p_max p_allowOnEmpty)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextFieldItemValidator__m_isValid_0 i64 -> i64
fn TextFieldItemValidator__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_booleanFactory : i64 = (BooleanFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jgetf_TRUE (deref l_booleanFactory))
    local l_string : i64 = (jm_getString_0 (TextFieldItemValidator__uget_textFieldItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textLength : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((deref l_textLength) == 0:i64))) and (jt (TextFieldItemValidator__uget_allowOnEmpty this))))) or (jt (jb ((jt (jb ((deref l_textLength) > (TextFieldItemValidator__uget_min this)))) and (jt (jb ((deref l_textLength) < (TextFieldItemValidator__uget_max this))))))))))
        _;
    else
        if (jt (jb ((deref l_textLength) < (TextFieldItemValidator__uget_min this))))
            l_result = (jgetf_FALSE (deref l_booleanFactory))
            _;
        else
            if (jt (jb ((deref l_textLength) > (TextFieldItemValidator__uget_max this))))
                l_result = (jgetf_FALSE (deref l_booleanFactory))
                _;
            _;
        _;
    return (deref l_result)
# jsig TextFieldItemValidator__m_toList_0 i64 -> i64
fn TextFieldItemValidator__m_toList_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jm_getString_0 (TextFieldItemValidator__uget_textFieldItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textLength : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_textLength) > (TextFieldItemValidator__uget_min this)))) and (jt (jb ((deref l_textLength) < (TextFieldItemValidator__uget_max this)))))))
        _;
    else
        local l_label : i64 = (jm_getLabel_0 (TextFieldItemValidator__uget_textFieldItem this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_name : i64 = (jm_substring_2__hII (deref l_label) 0:i64 (ji ((jm_length_0 (deref l_label)) - 2:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_textLength) < (TextFieldItemValidator__uget_min this))))
            (jm_add_1__hS (deref l_list) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_name)) (jr_str " is to short"))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_textLength) > (TextFieldItemValidator__uget_max this))))
                (jm_add_1__hS (deref l_list) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_name)) (jr_str " is to long"))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (deref l_list)

