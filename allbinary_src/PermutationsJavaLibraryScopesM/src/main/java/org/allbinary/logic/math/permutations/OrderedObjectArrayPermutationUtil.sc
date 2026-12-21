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
# jpackage org.allbinary.logic.math.permutations
# jclass OrderedObjectArrayPermutationUtil extends Object
# jfield OrderedObjectArrayPermutationUtil TOTAL_ITERATIONS_TABLE FINISHED
global OrderedObjectArrayPermutationUtil__sinit = 0:i64
global OrderedObjectArrayPermutationUtil__sv_instance = 0:i64
# jsig OrderedObjectArrayPermutationUtil__sget_instance -> i64
fn OrderedObjectArrayPermutationUtil__sget_instance ()
    returning i64
    (OrderedObjectArrayPermutationUtil__clinit)
    return (deref OrderedObjectArrayPermutationUtil__sv_instance)
# jsig OrderedObjectArrayPermutationUtil__sset_instance i64 -> i64
fn OrderedObjectArrayPermutationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OrderedObjectArrayPermutationUtil__clinit)
    OrderedObjectArrayPermutationUtil__sv_instance = v
    return v
# jsig OrderedObjectArrayPermutationUtil__clinit -> i64
fn OrderedObjectArrayPermutationUtil__clinit ()
    returning i64
    if ((deref OrderedObjectArrayPermutationUtil__sinit) != 0:i64)
        return 0:i64
    OrderedObjectArrayPermutationUtil__sinit = 1:i64
    (Object__clinit)
    OrderedObjectArrayPermutationUtil__sv_instance = (OrderedObjectArrayPermutationUtil__new_0)
    return 0:i64
# jsig OrderedObjectArrayPermutationUtil__initFields i64 -> i64
fn OrderedObjectArrayPermutationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (OrderedObjectArrayPermutationUtil__uset_TOTAL_ITERATIONS_TABLE this (jr_str "Total Iterations: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderedObjectArrayPermutationUtil__uset_FINISHED this (jr_str "\x0AFINISHED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderedObjectArrayPermutationUtil__s_getInstance_0 -> i64
fn OrderedObjectArrayPermutationUtil__s_getInstance_0 ()
    returning i64
    (OrderedObjectArrayPermutationUtil__clinit)
    return (OrderedObjectArrayPermutationUtil__sget_instance)
# jsig OrderedObjectArrayPermutationUtil__init_0 i64 -> i64
fn OrderedObjectArrayPermutationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderedObjectArrayPermutationUtil__initFields this)
    return 0:i64
# jsig OrderedObjectArrayPermutationUtil__new_0 -> i64
fn OrderedObjectArrayPermutationUtil__new_0 ()
    returning i64
    (OrderedObjectArrayPermutationUtil__clinit)
    local this : i64 = (jnew (deref jcid_OrderedObjectArrayPermutationUtil) (deref jsize_OrderedObjectArrayPermutationUtil))
    (OrderedObjectArrayPermutationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderedObjectArrayPermutationUtil__m_getNext_1__pA__xAnyA i64 i64 -> i64
fn OrderedObjectArrayPermutationUtil__m_getNext_1__pA__xAnyA (this p_data)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    local l_data : i64 = p_data
    local l_length : i64 = (jr_alen (deref l_data))
    local l_i : i64 = (ji ((deref l_length) - 1:i64))
    local l_tsUtil : i64 = (TsUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((jm_hashCode_1__hO (deref l_tsUtil) (jr_aget (deref l_data) (ji ((deref l_i) - 1:i64)))) >= (jm_hashCode_1__hO (deref l_tsUtil) (jr_aget (deref l_data) (deref l_i))))))
            l_i = (ji ((deref l_i) - 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_j : i64 = (deref l_length)
    loop ()
        if (jt (jb ((jm_hashCode_1__hO (deref l_tsUtil) (jr_aget (deref l_data) (ji ((deref l_j) - 1:i64)))) <= (jm_hashCode_1__hO (deref l_tsUtil) (jr_aget (deref l_data) (ji ((deref l_i) - 1:i64)))))))
            l_j = (ji ((deref l_j) - 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_swap_3__hAII__xAnyA_int_int this (deref l_data) (ji ((deref l_i) - 1:i64)) (ji ((deref l_j) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_i = (ji ((deref l_i) + 1:i64))
    l_j = (deref l_length)
    loop ()
        if (jt (jb ((deref l_i) < (deref l_j))))
            (jm_swap_3__hAII__xAnyA_int_int this (deref l_data) (ji ((deref l_i) - 1:i64)) (ji ((deref l_j) - 1:i64)))
            if ((deref jexc) != 0:i64)
                break;
            l_i = (ji ((deref l_i) + 1:i64))
            l_j = (ji ((deref l_j) - 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderedObjectArrayPermutationUtil__m_swap_3__pAII__xAnyA_int_int i64 i64 i64 i64 -> i64
fn OrderedObjectArrayPermutationUtil__m_swap_3__pAII__xAnyA_int_int (this p_data p_a p_b)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    let p_a = (jI p_a)
    let p_b = (jI p_b)
    local l_data : i64 = p_data
    local l_a : i64 = p_a
    local l_b : i64 = p_b
    local l_temp : i64 = (jr_aget (deref l_data) (deref l_a))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_data) (deref l_a) (jr_aget (deref l_data) (deref l_b)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_data) (deref l_b) (deref l_temp))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderedObjectArrayPermutationUtil__m_factorial_1__pI i64 i64 -> i64
fn OrderedObjectArrayPermutationUtil__m_factorial_1__pI (this p_dataLength)
    returning i64
    let this = (jI this)
    let p_dataLength = (jI p_dataLength)
    local l_dataLength : i64 = p_dataLength
    local l_temp : i64 = 1:i64
    if (jt (jb ((deref l_dataLength) > 1:i64)))
        local l_i : i64 = 1:i64
        local jfirst_N68028 : bool = true
        loop ()
            if (not (deref jfirst_N68028))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N68028 = false
            if (not (jt (jb ((deref l_i) <= (deref l_dataLength)))))
                break;
            l_temp = (jlmul (deref l_temp) (deref l_i))
            repeat;
        _;
    return (deref l_temp)
# jsig OrderedObjectArrayPermutationUtil__m_generate_2__pAO__xAnyA_Visitor i64 i64 i64 -> i64
fn OrderedObjectArrayPermutationUtil__m_generate_2__pAO__xAnyA_Visitor (this p_data p_visitor)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    let p_visitor = (jI p_visitor)
    local l_data : i64 = p_data
    local l_visitor : i64 = p_visitor
    local l_iterations : i64 = (jm_factorial_1__hI this (jr_alen (deref l_data)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_print (OrderedObjectArrayPermutationUtil__uget_TOTAL_ITERATIONS_TABLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jr_strOfLong (deref l_iterations)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_count : i64 = 0:i64
    local jfirst_N68318 : bool = true
    loop ()
        if (not (deref jfirst_N68318))
            l_count = (jladd (deref l_count) 1:i64)
            _;
        jfirst_N68318 = false
        if (not (jt (jb ((deref l_count) < (jlsub (deref l_iterations) 1:i64)))))
            break;
        (jm_getNext_1__hA__xAnyA this (deref l_data))
        if ((deref jexc) != 0:i64)
            break;
        (jm_visit_1__hO (deref l_visitor) this)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (OrderedObjectArrayPermutationUtil__uget_FINISHED this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderedObjectArrayPermutationUtil__s_main_1__pA i64 -> i64
fn OrderedObjectArrayPermutationUtil__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (OrderedObjectArrayPermutationUtil__clinit)
    local l_args : i64 = p_args
    local l_TOTAL : i64 = 7:i64
    local l_data : i64 = (jr_newArray (deref l_TOTAL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N68670 : bool = true
    loop ()
        if (not (deref jfirst_N68670))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N68670 = false
        if (not (jt (jb ((deref l_i) < (deref l_TOTAL)))))
            break;
        (jr_aset (deref l_data) (deref l_i) (ComparableObject__new_0))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Arrays__s_sortObjects_1 (deref l_data))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_permutationVisitor : i64 = (ObjectPermutationVisitor__new_1 (deref l_data))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ORIGINAL_DATA_LABEL : i64 = (jr_str "Original Data: ")
    (jr_print (deref l_ORIGINAL_DATA_LABEL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_visit_1__hA__xAnyA (deref l_permutationVisitor) (deref l_data))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_generate_2__hAO__xAnyA_ObjectPermutationVisitor (OrderedObjectArrayPermutationUtil__s_getInstance_0) (deref l_data) (deref l_permutationVisitor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

