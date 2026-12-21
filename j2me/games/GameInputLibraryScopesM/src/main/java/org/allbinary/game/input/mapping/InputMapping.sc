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
# jpackage org.allbinary.game.input.mapping
# jclass InputMapping extends Object
# jfield InputMapping logUtil commonStrings hashtable mappedList
global InputMapping__sinit = 0:i64
# jsig InputMapping__clinit -> i64
fn InputMapping__clinit ()
    returning i64
    if ((deref InputMapping__sinit) != 0:i64)
        return 0:i64
    InputMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputMapping__initFields i64 -> i64
fn InputMapping__initFields (this)
    returning i64
    let this = (jI this)
    (InputMapping__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMapping__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMapping__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMapping__uset_mappedList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputMapping__init_0 i64 -> i64
fn InputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMapping__initFields this)
    return 0:i64
# jsig InputMapping__new_0 -> i64
fn InputMapping__new_0 ()
    returning i64
    (InputMapping__clinit)
    local this : i64 = (jnew (deref jcid_InputMapping) (deref jsize_InputMapping))
    (InputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputMapping__m_getTotalMapped_0 i64 -> i64
fn InputMapping__m_getTotalMapped_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (InputMapping__uget_hashtable this))
# jsig InputMapping__m_isDefaultNew_0 i64 -> i64
fn InputMapping__m_isDefaultNew_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputMapping__m_getDefault_0 i64 -> i64
fn InputMapping__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    return (InputToGameKeyMapping__s_getNullInstance_0)
# jsig InputMapping__m_removeAll_0 i64 -> i64
fn InputMapping__m_removeAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (InputMapping__uget_hashtable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (InputMapping__uget_mappedList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputMapping__m_remove_2__pOO__xInput_Input i64 i64 i64 -> i64
fn InputMapping__m_remove_2__pOO__xInput_Input (this p_input p_mappedToInput)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    let p_mappedToInput = (jI p_mappedToInput)
    local l_input : i64 = p_input
    local l_mappedToInput : i64 = p_mappedToInput
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START_LABEL (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xInput (deref l_stringUtil) (deref l_input)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " == "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xInput (deref l_stringUtil) (deref l_mappedToInput)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputMapping__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "InputMapping::remove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getMappedInput_1__hO__xInput this (deref l_input))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hO__xInput (deref l_list) (deref l_mappedToInput)))
        (jm_remove_1__hO__xInput (deref l_list) (deref l_mappedToInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hO__xInput (InputMapping__uget_mappedList this) (deref l_mappedToInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Removed: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xInput (deref l_stringUtil) (deref l_input)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " == "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xInput (deref l_stringUtil) (deref l_mappedToInput)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (InputMapping__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "InputMapping::remove"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Not Deleted: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xInput (deref l_stringUtil) (deref l_input)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " == "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xInput (deref l_stringUtil) (deref l_mappedToInput)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (InputMapping__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "InputMapping::remove"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputMapping__m_addMapping_1__pO__xInputToGameKeyMapping i64 i64 -> i64
fn InputMapping__m_addMapping_1__pO__xInputToGameKeyMapping (this p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (InputMapping__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputMapping__m_add_2__pOO__xInput_Input i64 i64 i64 -> i64
fn InputMapping__m_add_2__pOO__xInput_Input (this p_input p_mappedToInput)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    let p_mappedToInput = (jI p_mappedToInput)
    local l_input : i64 = p_input
    local l_mappedToInput : i64 = p_mappedToInput
    local l_list : i64 = (jm_getMappedInput_1__hO__xInput this (deref l_input))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_contains_1__hO__xInput (deref l_list) (deref l_mappedToInput))))
        (jm_add_1__hO__xInput (deref l_list) (deref l_mappedToInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xInput (InputMapping__uget_mappedList this) (deref l_mappedToInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputMapping__m_isMapped_1__pO__xInput i64 i64 -> i64
fn InputMapping__m_isMapped_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return (jm_contains_1__hO__xInput (InputMapping__uget_mappedList this) (deref l_input))
# jsig InputMapping__m_getMappedInput_1__pO__xInput i64 i64 -> i64
fn InputMapping__m_getMappedInput_1__pO__xInput (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_mappingInputCanBeNullList : i64 = (jm_get_1__hO__xInput (InputMapping__uget_hashtable this) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_mappingInputCanBeNullList) == 0:i64)))
        local l_list : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hOO__xInput_BasicArrayList (InputMapping__uget_hashtable this) (deref l_id) (deref l_list))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_list)
    return (deref l_mappingInputCanBeNullList)
# jsig InputMapping__m_getHashtable_0 i64 -> i64
fn InputMapping__m_getHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (InputMapping__uget_hashtable this)

