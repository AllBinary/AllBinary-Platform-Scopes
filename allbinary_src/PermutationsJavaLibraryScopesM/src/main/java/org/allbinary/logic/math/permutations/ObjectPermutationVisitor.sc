# Generated Code Do Not Modify
# jpackage org.allbinary.logic.math.permutations
# jclass ObjectPermutationVisitor extends Visitor
# jfield ObjectPermutationVisitor data stringBuilder
global ObjectPermutationVisitor__sinit = 0:i64
# jsig ObjectPermutationVisitor__clinit -> i64
fn ObjectPermutationVisitor__clinit ()
    returning i64
    if ((deref ObjectPermutationVisitor__sinit) != 0:i64)
        return 0:i64
    ObjectPermutationVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig ObjectPermutationVisitor__initFields i64 -> i64
fn ObjectPermutationVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (ObjectPermutationVisitor__uset_stringBuilder this (StringMaker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ObjectPermutationVisitor__init_1 i64 i64 -> i64
fn ObjectPermutationVisitor__init_1 (this p_data)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    local l_data : i64 = p_data
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ObjectPermutationVisitor__initFields this)
    (ObjectPermutationVisitor__uset_data this (deref l_data))
    return 0:i64
# jsig ObjectPermutationVisitor__new_1 i64 -> i64
fn ObjectPermutationVisitor__new_1 (p_data)
    returning i64
    let p_data = (jI p_data)
    (ObjectPermutationVisitor__clinit)
    local this : i64 = (jnew (deref jcid_ObjectPermutationVisitor) (deref jsize_ObjectPermutationVisitor))
    (ObjectPermutationVisitor__init_1 (deref this) p_data)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ObjectPermutationVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn ObjectPermutationVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_delete_2__hII (ObjectPermutationVisitor__uget_stringBuilder this) 0:i64 (jm_length_0 (ObjectPermutationVisitor__uget_stringBuilder this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_print_2__hAO this (ObjectPermutationVisitor__uget_data this) (ObjectPermutationVisitor__uget_stringBuilder this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
# jsig ObjectPermutationVisitor__m_print_1__pA__xAnyA i64 i64 -> i64
fn ObjectPermutationVisitor__m_print_1__pA__xAnyA (this p_data)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    local l_data : i64 = p_data
    local l_stringBuilder : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_print_2__hAO__xAnyA_StringMaker this (deref l_data) (deref l_stringBuilder))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ObjectPermutationVisitor__m_print_2__pAO__xAnyA_StringMaker i64 i64 i64 -> i64
fn ObjectPermutationVisitor__m_print_2__pAO__xAnyA_StringMaker (this p_data p_stringBuilder)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    let p_stringBuilder = (jI p_stringBuilder)
    local l_data : i64 = p_data
    local l_stringBuilder : i64 = p_stringBuilder
    local l_tsUtil : i64 = (TsUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_data))
    local l_i : i64 = 0:i64
    local jfirst_N67577 : bool = true
    loop ()
        if (not (deref jfirst_N67577))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N67577 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        (jm_appendint_1__hI (deref l_stringBuilder) (jm_hashCode_1__hO (deref l_tsUtil) (jr_aget (deref l_data) (deref l_i))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuilder) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jm_toString_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

