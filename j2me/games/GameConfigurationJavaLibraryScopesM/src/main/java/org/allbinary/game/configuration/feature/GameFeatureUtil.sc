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
# jpackage org.allbinary.game.configuration.feature
# jclass GameFeatureUtil extends Object
# jfield GameFeatureUtil logUtil tsUtil enumerationUtil ON_GAME_FEATURE_CHANGE GAME_FEATURE_CHANGED
global GameFeatureUtil__sinit = 0:i64
global GameFeatureUtil__sv_instance = 0:i64
# jsig GameFeatureUtil__sget_instance -> i64
fn GameFeatureUtil__sget_instance ()
    returning i64
    (GameFeatureUtil__clinit)
    return (deref GameFeatureUtil__sv_instance)
# jsig GameFeatureUtil__sset_instance i64 -> i64
fn GameFeatureUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameFeatureUtil__clinit)
    GameFeatureUtil__sv_instance = v
    return v
# jsig GameFeatureUtil__clinit -> i64
fn GameFeatureUtil__clinit ()
    returning i64
    if ((deref GameFeatureUtil__sinit) != 0:i64)
        return 0:i64
    GameFeatureUtil__sinit = 1:i64
    (Object__clinit)
    GameFeatureUtil__sv_instance = (GameFeatureUtil__new_0)
    return 0:i64
# jsig GameFeatureUtil__initFields i64 -> i64
fn GameFeatureUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GameFeatureUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureUtil__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureUtil__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureUtil__uset_ON_GAME_FEATURE_CHANGE this (jr_str "onGameFeatureChange"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureUtil__uset_GAME_FEATURE_CHANGED this (jr_str "Game Feature Changed: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureUtil__init_0 i64 -> i64
fn GameFeatureUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameFeatureUtil__initFields this)
# jsig GameFeatureUtil__new_0 -> i64
fn GameFeatureUtil__new_0 ()
    returning i64
    (GameFeatureUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureUtil) (deref jsize_GameFeatureUtil))
    (GameFeatureUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureUtil__s_getInstance_0 -> i64
fn GameFeatureUtil__s_getInstance_0 ()
    returning i64
    (GameFeatureUtil__clinit)
    return (GameFeatureUtil__sget_instance)
# jsig GameFeatureUtil__m_setDefault_1__pO__xChoiceGroup i64 i64 -> i64
fn GameFeatureUtil__m_setDefault_1__pO__xChoiceGroup (this p_choiceGroup)
    returning i64
    let this = (jI this)
    let p_choiceGroup = (jI p_choiceGroup)
    local l_choiceGroup : i64 = p_choiceGroup
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_METHOD_NAME : i64 = (jr_str "setDefault")
    local l_SELECTED_ARRAY_RETURN : i64 = (jr_str "selectedArray_return[")
    local l_SELECTED_SEP : i64 = (jr_str "] = ")
    local l_selectedArray_return : i64 = (jr_newArray (jm_size_0 (deref l_choiceGroup)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = (jm_getSelectedFlags_1__hA__xbooleanA (deref l_choiceGroup) (deref l_selectedArray_return))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Multiple Total Choices: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameFeatureUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75258 : bool = true
    loop ()
        if (not (deref jfirst_N75258))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75258 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_selectedArray_return))))))
            break;
        local l_isSelected : i64 = (jr_aget (deref l_selectedArray_return) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SELECTED_ARRAY_RETURN))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SELECTED_SEP))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isSelected))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameFeatureUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_selectedChoiceLabel : i64 = (jm_getString_1__hI (deref l_choiceGroup) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameFeature : i64 = (Feature__s_getInstance_1__hS (deref l_selectedChoiceLabel))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isDefault_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            (jm_add_1__hO__xFeature (deref l_features) (deref l_gameFeature))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setSelectedIndex_2__hIZ (deref l_choiceGroup) (deref l_index) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_remove_1__hO__xFeature (deref l_features) (deref l_gameFeature))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setSelectedIndex_2__hIZ (deref l_choiceGroup) (deref l_index) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureUtil__m_updateMultiple_1__pO__xChoiceGroup i64 i64 -> i64
fn GameFeatureUtil__m_updateMultiple_1__pO__xChoiceGroup (this p_choiceGroup)
    returning i64
    let this = (jI this)
    let p_choiceGroup = (jI p_choiceGroup)
    local l_choiceGroup : i64 = p_choiceGroup
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_METHOD_NAME : i64 = (jr_str "updateMultiple")
    local l_SELECTED_ARRAY_RETURN : i64 = (jr_str "selectedArray_return[")
    local l_SELECTED_SEP : i64 = (jr_str "] = ")
    local l_selectedArray_return : i64 = (jr_newArray (jm_size_0 (deref l_choiceGroup)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = (jm_getSelectedFlags_1__hA__xbooleanA (deref l_choiceGroup) (deref l_selectedArray_return))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Multiple Total Choices: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameFeatureUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76360 : bool = true
    loop ()
        if (not (deref jfirst_N76360))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76360 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_selectedArray_return))))))
            break;
        local l_isSelected : i64 = (jr_aget (deref l_selectedArray_return) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SELECTED_ARRAY_RETURN))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SELECTED_SEP))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isSelected))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameFeatureUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_selectedChoiceLabel : i64 = (jm_getString_1__hI (deref l_choiceGroup) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameFeature : i64 = (Feature__s_getInstance_1__hS (deref l_selectedChoiceLabel))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jnot (deref l_isSelected))) and (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature))))))
            (jm_remove_1__hO__xFeature (deref l_features) (deref l_gameFeature))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jt (deref l_isSelected)) and (jt (jnot (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))))))
                (jm_add_1__hO__xFeature (deref l_features) (deref l_gameFeature))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureUtil__m_updateExclusiveForChoiceGroup_1__pO__xChoiceGroup i64 i64 -> i64
fn GameFeatureUtil__m_updateExclusiveForChoiceGroup_1__pO__xChoiceGroup (this p_choiceGroup)
    returning i64
    let this = (jI this)
    let p_choiceGroup = (jI p_choiceGroup)
    local l_choiceGroup : i64 = p_choiceGroup
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_METHOD_NAME : i64 = (jr_str "updateExclusive")
    local l_SELECTED_ARRAY_RETURN : i64 = (jr_str "selectedArray_return[")
    local l_SELECTED_SEP : i64 = (jr_str "] = ")
    local l_selectedArray_return : i64 = (jr_newArray (jm_size_0 (deref l_choiceGroup)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = (jm_getSelectedFlags_1__hA__xbooleanA (deref l_choiceGroup) (deref l_selectedArray_return))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Exclusive Total Choices: 1=="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_total))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameFeatureUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77416 : bool = true
    loop ()
        if (not (deref jfirst_N77416))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77416 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_selectedArray_return))))))
            break;
        local l_isSelected : i64 = (jr_aget (deref l_selectedArray_return) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SELECTED_ARRAY_RETURN))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_SELECTED_SEP))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isSelected))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameFeatureUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (deref l_isSelected))
            local l_selectedChoiceLabel : i64 = (jm_getString_1__hI (deref l_choiceGroup) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_updateExclusive_1__hS this (deref l_selectedChoiceLabel))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureUtil__m_isExclusive_1__pS i64 i64 -> i64
fn GameFeatureUtil__m_isExclusive_1__pS (this p_itemLabel)
    returning i64
    let this = (jI this)
    let p_itemLabel = (jI p_itemLabel)
    local l_itemLabel : i64 = p_itemLabel
    local l_enumeration : i64 = (jm_keys_0 (jm_get_0 (GameFeatureChoiceGroups__s_getExclusiveInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration (GameFeatureUtil__uget_enumerationUtil this) (deref l_enumeration)))
            l_name = (jm_nextElement_1__hO__xEnumeration (GameFeatureUtil__uget_enumerationUtil this) (deref l_enumeration))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_2__hSS (GameFeatureUtil__uget_tsUtil this) (deref l_itemLabel) (deref l_name)) == 0:i64)))
                return 1:i64
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureUtil__m_updateExclusive_1__pS i64 i64 -> i64
fn GameFeatureUtil__m_updateExclusive_1__pS (this p_selectedChoiceLabel)
    returning i64
    let this = (jI this)
    let p_selectedChoiceLabel = (jI p_selectedChoiceLabel)
    local l_selectedChoiceLabel : i64 = p_selectedChoiceLabel
    (jm_putF_3__hSOS (GameFeatureUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_ITEM_LABEL (CommonLabels__s_getInstance_0))) (deref l_selectedChoiceLabel))) this (jr_str "updateExclusive"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameFeature : i64 = (Feature__s_getInstance_1__hS (deref l_selectedChoiceLabel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_get_0 (GameFeatureChoiceGroups__s_getExclusiveInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (HashtableUtil__s_getInstance_0) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicArrayList : i64 = 0:i64
    local l_anyType : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_objectArray))
    local l_index : i64 = 0:i64
    local jfirst_N78641 : bool = true
    loop ()
        if (not (deref jfirst_N78641))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78641 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_anyType = (jr_aget (deref l_objectArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_basicArrayList = (jm_get_1__hO__xAny (deref l_hashtable) (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateExclusiveList_2__hOO__xFeature_BasicArrayList this (deref l_gameFeature) (deref l_basicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureUtil__m_updateExclusiveList_2__pOO__xFeature_BasicArrayList i64 i64 i64 -> i64
fn GameFeatureUtil__m_updateExclusiveList_2__pOO__xFeature_BasicArrayList (this p_gameFeature p_list)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    let p_list = (jI p_list)
    local l_gameFeature : i64 = p_gameFeature
    local l_list : i64 = p_list
    if (jt (jm_contains_1__hO__xFeature (deref l_list) (deref l_gameFeature)))
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_addIndex : i64 = (jm_indexOf_1__hO__xFeature (deref l_list) (deref l_gameFeature))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N79084 : bool = true
        loop ()
            if (not (deref jfirst_N79084))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N79084 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            if (jt (jb ((deref l_addIndex) != (deref l_index))))
                (jm_remove_1__hO__xFeature (deref l_features) (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_add_1__hO__xFeature (deref l_features) (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

