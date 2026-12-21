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
# jclass GameFeatureFormUtil extends Object
# jfield GameFeatureFormUtil logUtil meUtil
global GameFeatureFormUtil__sinit = 0:i64
global GameFeatureFormUtil__sv_instance = 0:i64
# jsig GameFeatureFormUtil__sget_instance -> i64
fn GameFeatureFormUtil__sget_instance ()
    returning i64
    (GameFeatureFormUtil__clinit)
    return (deref GameFeatureFormUtil__sv_instance)
# jsig GameFeatureFormUtil__sset_instance i64 -> i64
fn GameFeatureFormUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameFeatureFormUtil__clinit)
    GameFeatureFormUtil__sv_instance = v
    return v
# jsig GameFeatureFormUtil__clinit -> i64
fn GameFeatureFormUtil__clinit ()
    returning i64
    if ((deref GameFeatureFormUtil__sinit) != 0:i64)
        return 0:i64
    GameFeatureFormUtil__sinit = 1:i64
    (Object__clinit)
    GameFeatureFormUtil__sv_instance = (GameFeatureFormUtil__new_0)
    return 0:i64
# jsig GameFeatureFormUtil__initFields i64 -> i64
fn GameFeatureFormUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GameFeatureFormUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureFormUtil__uset_meUtil this (MIDPUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureFormUtil__init_0 i64 -> i64
fn GameFeatureFormUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameFeatureFormUtil__initFields this)
# jsig GameFeatureFormUtil__new_0 -> i64
fn GameFeatureFormUtil__new_0 ()
    returning i64
    (GameFeatureFormUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureFormUtil) (deref jsize_GameFeatureFormUtil))
    (GameFeatureFormUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureFormUtil__s_getInstance_0 -> i64
fn GameFeatureFormUtil__s_getInstance_0 ()
    returning i64
    (GameFeatureFormUtil__clinit)
    return (GameFeatureFormUtil__sget_instance)
# jsig GameFeatureFormUtil__m_getChoiceGroup_3__pOSI__xABHashtable_String_int i64 i64 i64 i64 -> i64
fn GameFeatureFormUtil__m_getChoiceGroup_3__pOSI__xABHashtable_String_int (this p_hashtable p_name p_option)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_name = (jI p_name)
    let p_option = (jI p_option)
    local l_hashtable : i64 = p_hashtable
    local l_name : i64 = p_name
    local l_option : i64 = p_option
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_choiceGroup : i64 = (ChoiceGroup__new_4 (deref l_name) (deref l_option) (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)) (NullImage__sget_NULL_IMAGE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ADD_CHOICE : i64 = (jr_str ": Adding Choice: ")
    local l_GET_CHOICE_GROUP : i64 = (jr_str "getChoiceGroup")
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N81198 : bool = true
    loop ()
        if (not (deref jfirst_N81198))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N81198 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_gameFeature : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameFeatureFormUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_name)) (deref l_ADD_CHOICE)) (jm_toString_0 (deref l_gameFeature)))) this (deref l_GET_CHOICE_GROUP))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_2__hSU (deref l_choiceGroup) (jm_toString_0 (deref l_gameFeature)) (NullImage__sget_NULL_IMAGE))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFeature_1__hO__xFeature (deref l_features) (deref l_gameFeature)))
            (jm_setSelectedIndex_2__hIZ (deref l_choiceGroup) (deref l_index) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_choiceGroup)
# jsig GameFeatureFormUtil__m_addChoiceGroup_3__pOOI__xCommandForm_ABHashtable_int i64 i64 i64 i64 -> i64
fn GameFeatureFormUtil__m_addChoiceGroup_3__pOOI__xCommandForm_ABHashtable_int (this p_form p_hashtable p_option)
    returning i64
    let this = (jI this)
    let p_form = (jI p_form)
    let p_hashtable = (jI p_hashtable)
    let p_option = (jI p_option)
    local l_form : i64 = p_form
    local l_hashtable : i64 = p_hashtable
    local l_option : i64 = p_option
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ADDING_CHOICE_GROUP : i64 = (jr_str "Adding Choice Group: ")
    local l_ADD_CHOICE_GROUP : i64 = (jr_str "addChoiceGroup")
    local l_size : i64 = (jm_size_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (HashtableUtil__s_getInstance_0) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N82015 : bool = true
    loop ()
        if (not (deref jfirst_N82015))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N82015 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_name = (jr_aget (deref l_objectArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameFeatureFormUtil__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_ADDING_CHOICE_GROUP)) (deref l_name))) this (deref l_ADD_CHOICE_GROUP))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendItem_2__hOO (GameFeatureFormUtil__uget_meUtil this) (deref l_form) (jm_getChoiceGroup_3__hOSI__xABHashtable_String_int this (deref l_hashtable) (deref l_name) (deref l_option)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureFormUtil__m_setDefault_1__pO__xCommandForm i64 i64 -> i64
fn GameFeatureFormUtil__m_setDefault_1__pO__xCommandForm (this p_form)
    returning i64
    let this = (jI this)
    let p_form = (jI p_form)
    local l_form : i64 = p_form
    local l_size : i64 = (jm_size_0 (deref l_form))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N82505 : bool = true
    loop ()
        if (not (deref jfirst_N82505))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N82505 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hI (deref l_form) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_GameConfigurationGauge))))
            (jm_setDefault_1__hO__xGameConfigurationGauge (GameConfigurationUtil__s_getInstance_0) (deref l_item))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_ChoiceGroup))))
                (jm_setDefault_1__hO__xChoiceGroup (GameFeatureUtil__s_getInstance_0) (deref l_item))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

