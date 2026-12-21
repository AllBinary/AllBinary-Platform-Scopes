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
# jpackage org.allbinary.game.rand
# jclass MyRandomFactory extends Object
# jfield MyRandomFactory mathUtil rand
global MyRandomFactory__sinit = 0:i64
global MyRandomFactory__sv_instance = 0:i64
# jsig MyRandomFactory__sget_instance -> i64
fn MyRandomFactory__sget_instance ()
    returning i64
    (MyRandomFactory__clinit)
    return (deref MyRandomFactory__sv_instance)
# jsig MyRandomFactory__sset_instance i64 -> i64
fn MyRandomFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (MyRandomFactory__clinit)
    MyRandomFactory__sv_instance = v
    return v
# jsig MyRandomFactory__clinit -> i64
fn MyRandomFactory__clinit ()
    returning i64
    if ((deref MyRandomFactory__sinit) != 0:i64)
        return 0:i64
    MyRandomFactory__sinit = 1:i64
    (Object__clinit)
    MyRandomFactory__sv_instance = (MyRandomFactory__new_0)
    return 0:i64
# jsig MyRandomFactory__initFields i64 -> i64
fn MyRandomFactory__initFields (this)
    returning i64
    let this = (jI this)
    (MyRandomFactory__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyRandomFactory__s_getInstance_0 -> i64
fn MyRandomFactory__s_getInstance_0 ()
    returning i64
    (MyRandomFactory__clinit)
    return (MyRandomFactory__sget_instance)
# jsig MyRandomFactory__init_0 i64 -> i64
fn MyRandomFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyRandomFactory__initFields this)
    (MyRandomFactory__uset_rand this (Random__new_1 (System__s_currentTimeMillis_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyRandomFactory__new_0 -> i64
fn MyRandomFactory__new_0 ()
    returning i64
    (MyRandomFactory__clinit)
    local this : i64 = (jnew (deref jcid_MyRandomFactory) (deref jsize_MyRandomFactory))
    (MyRandomFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyRandomFactory__m_setSeed_1__pL i64 i64 -> i64
fn MyRandomFactory__m_setSeed_1__pL (this p_seed)
    returning i64
    let this = (jI this)
    let p_seed = (jI p_seed)
    local l_seed : i64 = p_seed
    (MyRandomFactory__uset_rand this (Random__new_1 (deref l_seed)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyRandomFactory__m_getNextInt_1__pI i64 i64 -> i64
fn MyRandomFactory__m_getNextInt_1__pI (this p_range)
    returning i64
    let this = (jI this)
    let p_range = (jI p_range)
    local l_range : i64 = p_range
    local l_div : i64 = (ji ((jidiv (Integer__sget_MAX_VALUE) (deref l_range)) + 1:i64))
    return (jidiv (jm_nextInt_0 (MyRandomFactory__uget_rand this)) (deref l_div))
# jsig MyRandomFactory__m_getAbsoluteNextInt_1__pI i64 i64 -> i64
fn MyRandomFactory__m_getAbsoluteNextInt_1__pI (this p_range)
    returning i64
    let this = (jI this)
    let p_range = (jI p_range)
    local l_range : i64 = p_range
    return (jm_abs_1__hI (MyRandomFactory__uget_mathUtil this) (jm_getNextInt_1__hI this (deref l_range)))
# jsig MyRandomFactory__m_getAbsoluteNextIntAllowZero_1__pI i64 i64 -> i64
fn MyRandomFactory__m_getAbsoluteNextIntAllowZero_1__pI (this p_range)
    returning i64
    let this = (jI this)
    let p_range = (jI p_range)
    local l_range : i64 = p_range
    if (jt (jb ((deref l_range) == 0:i64)))
        return 0:i64
    else
        return (jm_abs_1__hI (MyRandomFactory__uget_mathUtil this) (jm_getNextInt_1__hI this (deref l_range)))
# jsig MyRandomFactory__m_shuffle_1__pA__xintA i64 i64 -> i64
fn MyRandomFactory__m_shuffle_1__pA__xintA (this p_intArray)
    returning i64
    let this = (jI this)
    let p_intArray = (jI p_intArray)
    local l_intArray : i64 = p_intArray
    (jm_shuffleTotal_2__hAI__xintA_int this (deref l_intArray) (ji ((jr_alen (deref l_intArray)) * 7:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyRandomFactory__m_shuffleTotal_2__pAI__xintA_int i64 i64 i64 -> i64
fn MyRandomFactory__m_shuffleTotal_2__pAI__xintA_int (this p_intArray p_shuffleTotal)
    returning i64
    let this = (jI this)
    let p_intArray = (jI p_intArray)
    let p_shuffleTotal = (jI p_shuffleTotal)
    local l_intArray : i64 = p_intArray
    local l_shuffleTotal : i64 = p_shuffleTotal
    local l_size : i64 = (jr_alen (deref l_intArray))
    local l_randomIndex : i64 = 0:i64
    local l_randomIndex2 : i64 = 0:i64
    local l_value : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68038 : bool = true
    loop ()
        if (not (deref jfirst_N68038))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68038 = false
        if (not (jt (jb ((deref l_index) < (deref l_shuffleTotal)))))
            break;
        l_randomIndex = (jm_getAbsoluteNextIntAllowZero_1__hI this (deref l_size))
        if ((deref jexc) != 0:i64)
            break;
        l_randomIndex2 = (jm_getAbsoluteNextIntAllowZero_1__hI this (deref l_size))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jr_aget (deref l_intArray) (deref l_randomIndex))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray) (deref l_randomIndex) (jr_aget (deref l_intArray) (deref l_randomIndex2)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray) (deref l_randomIndex2) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyRandomFactory__m_shuffle2_2__pAA__xintA_intA i64 i64 i64 -> i64
fn MyRandomFactory__m_shuffle2_2__pAA__xintA_intA (this p_intArray p_intArray2)
    returning i64
    let this = (jI this)
    let p_intArray = (jI p_intArray)
    let p_intArray2 = (jI p_intArray2)
    local l_intArray : i64 = p_intArray
    local l_intArray2 : i64 = p_intArray2
    (jm_shuffle2Total_3__hAAI__xintA_intA_int this (deref l_intArray) (deref l_intArray2) (ji ((jr_alen (deref l_intArray)) * 7:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyRandomFactory__m_shuffle2Total_3__pAAI__xintA_intA_int i64 i64 i64 i64 -> i64
fn MyRandomFactory__m_shuffle2Total_3__pAAI__xintA_intA_int (this p_intArray p_intArray2 p_shuffleTotal)
    returning i64
    let this = (jI this)
    let p_intArray = (jI p_intArray)
    let p_intArray2 = (jI p_intArray2)
    let p_shuffleTotal = (jI p_shuffleTotal)
    local l_intArray : i64 = p_intArray
    local l_intArray2 : i64 = p_intArray2
    local l_shuffleTotal : i64 = p_shuffleTotal
    local l_size : i64 = (jr_alen (deref l_intArray))
    local l_randomIndex : i64 = 0:i64
    local l_randomIndex2 : i64 = 0:i64
    local l_value : i64 = 0:i64
    local l_value2 : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68683 : bool = true
    loop ()
        if (not (deref jfirst_N68683))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68683 = false
        if (not (jt (jb ((deref l_index) < (deref l_shuffleTotal)))))
            break;
        l_randomIndex = (jm_getAbsoluteNextIntAllowZero_1__hI this (deref l_size))
        if ((deref jexc) != 0:i64)
            break;
        l_randomIndex2 = (jm_getAbsoluteNextIntAllowZero_1__hI this (deref l_size))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jr_aget (deref l_intArray) (deref l_randomIndex))
        if ((deref jexc) != 0:i64)
            break;
        l_value2 = (jr_aget (deref l_intArray2) (deref l_randomIndex))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray) (deref l_randomIndex) (jr_aget (deref l_intArray) (deref l_randomIndex2)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray) (deref l_randomIndex2) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray2) (deref l_randomIndex) (jr_aget (deref l_intArray2) (deref l_randomIndex2)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray2) (deref l_randomIndex2) (deref l_value2))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyRandomFactory__s_main_1__pA i64 -> i64
fn MyRandomFactory__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (MyRandomFactory__clinit)
    local l_args : i64 = p_args
    local l_randomFactory : i64 = (MyRandomFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuilder : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = 100:i64
    local l_index : i64 = 0:i64
    local jfirst_N69370 : bool = true
    loop ()
        if (not (deref jfirst_N69370))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69370 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        (jm_append_1__hS (jm_appendint_1__hI (deref l_stringBuilder) (jm_getAbsoluteNextInt_1__hI (deref l_randomFactory) 3:i64)) (jgetf_COMMA (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jm_toString_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuilder) 0:i64 (jm_length_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_intArray : i64 = (jr_newArray 52:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_intArray2 : i64 = (jr_newArray 52:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_intArray))
    local l_index : i64 = 0:i64
    local jfirst_N69761 : bool = true
    loop ()
        if (not (deref jfirst_N69761))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69761 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_intArray) (deref l_index) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray2) (deref l_index) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_shuffle2_2__hAA__xintA_intA (deref l_randomFactory) (deref l_intArray) (deref l_intArray2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69948 : bool = true
    loop ()
        if (not (deref jfirst_N69948))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69948 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_append_1__hS (jm_appendint_1__hI (deref l_stringBuilder) (jr_aget (deref l_intArray) (deref l_index))) (jgetf_COMMA (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jm_toString_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuilder) 0:i64 (jm_length_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70182 : bool = true
    loop ()
        if (not (deref jfirst_N70182))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70182 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_append_1__hS (jm_appendint_1__hI (deref l_stringBuilder) (jr_aget (deref l_intArray2) (deref l_index))) (jgetf_COMMA (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jm_toString_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_found : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70400 : bool = true
    loop ()
        if (not (deref jfirst_N70400))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70400 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_found = 0:i64
        local l_index2 : i64 = 0:i64
        local jfirst_N70429 : bool = true
        loop ()
            if (not (deref jfirst_N70429))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N70429 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size)))))
                break;
            if (jt (jb ((jr_aget (deref l_intArray) (deref l_index2)) == (deref l_index))))
                l_found = 1:i64
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (deref l_found)))
            (jthrow (RuntimeException__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

