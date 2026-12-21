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
# jpackage org.allbinary.util
# jclass BasicArrayListUtil extends Object
# jfield BasicArrayListUtil NULL_ARRAY_OF_ARRAY myRandomFactory immutableInstance
global BasicArrayListUtil__sinit = 0:i64
global BasicArrayListUtil__sv_instance = 0:i64
# jsig BasicArrayListUtil__sget_instance -> i64
fn BasicArrayListUtil__sget_instance ()
    returning i64
    (BasicArrayListUtil__clinit)
    return (deref BasicArrayListUtil__sv_instance)
# jsig BasicArrayListUtil__sset_instance i64 -> i64
fn BasicArrayListUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicArrayListUtil__clinit)
    BasicArrayListUtil__sv_instance = v
    return v
# jsig BasicArrayListUtil__clinit -> i64
fn BasicArrayListUtil__clinit ()
    returning i64
    if ((deref BasicArrayListUtil__sinit) != 0:i64)
        return 0:i64
    BasicArrayListUtil__sinit = 1:i64
    (Object__clinit)
    BasicArrayListUtil__sv_instance = (BasicArrayListUtil__new_0)
    return 0:i64
# jsig BasicArrayListUtil__initFields i64 -> i64
fn BasicArrayListUtil__initFields (this)
    returning i64
    let this = (jI this)
    (BasicArrayListUtil__uset_NULL_ARRAY_OF_ARRAY this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayListUtil__uset_myRandomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayListUtil__uset_immutableInstance this (ImmutableBasicArrayList__new_2 (jr_str "Immutable") 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicArrayListUtil__init_0 i64 -> i64
fn BasicArrayListUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicArrayListUtil__initFields this)
# jsig BasicArrayListUtil__new_0 -> i64
fn BasicArrayListUtil__new_0 ()
    returning i64
    (BasicArrayListUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicArrayListUtil) (deref jsize_BasicArrayListUtil))
    (BasicArrayListUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicArrayListUtil__s_getInstance_0 -> i64
fn BasicArrayListUtil__s_getInstance_0 ()
    returning i64
    (BasicArrayListUtil__clinit)
    return (BasicArrayListUtil__sget_instance)
# jsig BasicArrayListUtil__m_getRandom_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayListUtil__m_getRandom_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_i_random : i64 = (jm_getRandomIndex_1__hO__xBasicArrayList this (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_aget (jgetf_objectArray (deref l_list)) (deref l_i_random))
# jsig BasicArrayListUtil__m_getRandomIndex_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayListUtil__m_getRandomIndex_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    return (jm_getAbsoluteNextInt_1__hI (BasicArrayListUtil__uget_myRandomFactory this) (jm_size_0 (deref l_list)))
# jsig BasicArrayListUtil__m_reverse_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayListUtil__m_reverse_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_lastMinusOneIndex : i64 = (ji ((jm_size_0 (deref l_list)) - 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_temp : i64 = 0:i64
    local l_size : i64 = (jidiv (deref l_lastMinusOneIndex) 2:i64)
    local l_secondSwapIndex : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68114 : bool = true
    loop ()
        if (not (deref jfirst_N68114))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68114 = false
        if (not (jt (jb ((deref l_index) <= (deref l_size)))))
            break;
        l_secondSwapIndex = (ji ((deref l_lastMinusOneIndex) - (deref l_index)))
        l_temp = (jm_removeAt_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAt_2__hIU (deref l_list) (deref l_index) (jm_removeAt_1__hI (deref l_list) (deref l_secondSwapIndex)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAt_2__hIO__xint_Any (deref l_list) (ji ((deref l_secondSwapIndex) + 1:i64)) (deref l_temp))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicArrayListUtil__m_log_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayListUtil__m_log_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_S_LABEL : i64 = (jr_str " s: ")
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TOTAL_LABEL (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N68640 : bool = true
    loop ()
        if (not (deref jfirst_N68640))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68640 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_usedList : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_S_LABEL))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_usedList)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig BasicArrayListUtil__m_getImmutableInstance_0 i64 -> i64
fn BasicArrayListUtil__m_getImmutableInstance_0 (this)
    returning i64
    let this = (jI this)
    return (BasicArrayListUtil__uget_immutableInstance this)
# jsig BasicArrayListUtil__s_main_1__pA i64 -> i64
fn BasicArrayListUtil__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (BasicArrayListUtil__clinit)
    local l_args : i64 = p_args
    local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_ONE (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_TWO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_THREE (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_FOUR (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_FIVE (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_SIX (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_SEVEN (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_EIGHT (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_NINE (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_reverse_1__hO__xBasicArrayList (BasicArrayListUtil__s_getInstance_0) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jm_toString_0 (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

