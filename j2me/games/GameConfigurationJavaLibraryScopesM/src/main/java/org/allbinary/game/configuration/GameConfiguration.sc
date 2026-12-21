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
# jpackage org.allbinary.game.configuration
# jclass GameConfiguration extends Object
# jfield GameConfiguration name defaultValue value minValue maxValue modifiable
global GameConfiguration__sinit = 0:i64
global GameConfiguration__sv_MIN_VALUE = 0:i64
# jsig GameConfiguration__sget_MIN_VALUE -> i64
fn GameConfiguration__sget_MIN_VALUE ()
    returning i64
    (GameConfiguration__clinit)
    return (deref GameConfiguration__sv_MIN_VALUE)
# jsig GameConfiguration__sset_MIN_VALUE i64 -> i64
fn GameConfiguration__sset_MIN_VALUE (v)
    returning i64
    let v = (jI v)
    (GameConfiguration__clinit)
    GameConfiguration__sv_MIN_VALUE = v
    return v
# jsig GameConfiguration__clinit -> i64
fn GameConfiguration__clinit ()
    returning i64
    if ((deref GameConfiguration__sinit) != 0:i64)
        return 0:i64
    GameConfiguration__sinit = 1:i64
    (Object__clinit)
    GameConfiguration__sv_MIN_VALUE = (Integer__new_1 (Integer__sget_MIN_VALUE))
    return 0:i64
# jsig GameConfiguration__initFields i64 -> i64
fn GameConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (GameConfiguration__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfiguration__uset_defaultValue this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfiguration__uset_value this (GameConfiguration__sget_MIN_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfiguration__uset_minValue this (GameConfiguration__uget_defaultValue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfiguration__uset_maxValue this (GameConfiguration__uget_defaultValue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfiguration__uset_modifiable this (jgetf_TRUE (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfiguration__init_4 i64 i64 i64 i64 i64 -> i64
fn GameConfiguration__init_4 (this p_name p_defaultValue p_minValue p_maxValue)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_defaultValue = (jI p_defaultValue)
    let p_minValue = (jI p_minValue)
    let p_maxValue = (jI p_maxValue)
    local l_name : i64 = p_name
    local l_defaultValue : i64 = p_defaultValue
    local l_minValue : i64 = p_minValue
    local l_maxValue : i64 = p_maxValue
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfiguration__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDefaultValue_1__hO__xInteger this (deref l_defaultValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfiguration__uset_value this (jm_getDefaultValue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinValue_1__hO__xInteger this (deref l_minValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxValue_1__hO__xInteger this (deref l_maxValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (jm_getHashtable_0 (GameConfigurationSingleton__s_getInstance_0)) (jm_getName_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfiguration__new_4 i64 i64 i64 i64 -> i64
fn GameConfiguration__new_4 (p_name p_defaultValue p_minValue p_maxValue)
    returning i64
    let p_name = (jI p_name)
    let p_defaultValue = (jI p_defaultValue)
    let p_minValue = (jI p_minValue)
    let p_maxValue = (jI p_maxValue)
    (GameConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_GameConfiguration) (deref jsize_GameConfiguration))
    (GameConfiguration__init_4 (deref this) p_name p_defaultValue p_minValue p_maxValue)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameConfiguration__m_setValue_1__pO__xInteger i64 i64 -> i64
fn GameConfiguration__m_setValue_1__pO__xInteger (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    if (jt (jb ((GameConfiguration__uget_value this) != (deref l_value))))
        local l_oldValue : i64 = (GameConfiguration__uget_value this)
        (GameConfiguration__uset_value this (deref l_value))
        (jm_fireEvent_1__hO__xGameFeatureEvent (GameFeatureEventHandler__s_getInstance_0) (GameFeatureEvent__new_2 this (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (GameConfiguration__uget_name this)) (jr_str " value: from: ")) (jm_intValue_0 (deref l_oldValue))) (jr_str " to ")) (jm_intValue_0 (GameConfiguration__uget_value this))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameConfiguration__m_getValue_0 i64 -> i64
fn GameConfiguration__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfiguration__uget_value this)
# jsig GameConfiguration__m_setMaxValue_1__pO__xInteger i64 i64 -> i64
fn GameConfiguration__m_setMaxValue_1__pO__xInteger (this p_maxValue)
    returning i64
    let this = (jI this)
    let p_maxValue = (jI p_maxValue)
    local l_maxValue : i64 = p_maxValue
    (GameConfiguration__uset_maxValue this (deref l_maxValue))
    return 0:i64
# jsig GameConfiguration__m_getMaxValue_0 i64 -> i64
fn GameConfiguration__m_getMaxValue_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfiguration__uget_maxValue this)
# jsig GameConfiguration__m_setMinValue_1__pO__xInteger i64 i64 -> i64
fn GameConfiguration__m_setMinValue_1__pO__xInteger (this p_minValue)
    returning i64
    let this = (jI this)
    let p_minValue = (jI p_minValue)
    local l_minValue : i64 = p_minValue
    (GameConfiguration__uset_minValue this (deref l_minValue))
    return 0:i64
# jsig GameConfiguration__m_getMinValue_0 i64 -> i64
fn GameConfiguration__m_getMinValue_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfiguration__uget_minValue this)
# jsig GameConfiguration__m_setName_1__pS i64 i64 -> i64
fn GameConfiguration__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GameConfiguration__uset_name this (deref l_name))
    return 0:i64
# jsig GameConfiguration__m_getName_0 i64 -> i64
fn GameConfiguration__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfiguration__uget_name this)
# jsig GameConfiguration__m_setDefaultValue_1__pO__xInteger i64 i64 -> i64
fn GameConfiguration__m_setDefaultValue_1__pO__xInteger (this p_defaultValue)
    returning i64
    let this = (jI this)
    let p_defaultValue = (jI p_defaultValue)
    local l_defaultValue : i64 = p_defaultValue
    (GameConfiguration__uset_defaultValue this (deref l_defaultValue))
    return 0:i64
# jsig GameConfiguration__m_getDefaultValue_0 i64 -> i64
fn GameConfiguration__m_getDefaultValue_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfiguration__uget_defaultValue this)
# jsig GameConfiguration__m_setDefault_0 i64 -> i64
fn GameConfiguration__m_setDefault_0 (this)
    returning i64
    let this = (jI this)
    (jm_setValue_1__hO this (jm_getDefaultValue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfiguration__m_toString_0 i64 -> i64
fn GameConfiguration__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameConfiguration__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Min: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getMinValue_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Max: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getMaxValue_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Default: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getDefaultValue_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Modifiable: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_booleanValue_0 (jm_isModifiable_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig GameConfiguration__m_setModifiable_1__pO__xBoolean i64 i64 -> i64
fn GameConfiguration__m_setModifiable_1__pO__xBoolean (this p_modifiable)
    returning i64
    let this = (jI this)
    let p_modifiable = (jI p_modifiable)
    local l_modifiable : i64 = p_modifiable
    (GameConfiguration__uset_modifiable this (deref l_modifiable))
    return 0:i64
# jsig GameConfiguration__m_isModifiable_0 i64 -> i64
fn GameConfiguration__m_isModifiable_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfiguration__uget_modifiable this)

