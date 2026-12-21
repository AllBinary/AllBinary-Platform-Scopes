# Generated Code Do Not Modify
# jpackage org.allbinary.logic.string
# jclass StringMaker extends Object
# jfield StringMaker charArray currentLength
global StringMaker__sinit = 0:i64
# jsig StringMaker__clinit -> i64
fn StringMaker__clinit ()
    returning i64
    if ((deref StringMaker__sinit) != 0:i64)
        return 0:i64
    StringMaker__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StringMaker__initFields i64 -> i64
fn StringMaker__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StringMaker__init_0 i64 -> i64
fn StringMaker__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringMaker__initFields this)
    (StringMaker__uset_charArray this (jr_newArray 20:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StringMaker__new_0 -> i64
fn StringMaker__new_0 ()
    returning i64
    (StringMaker__clinit)
    local this : i64 = (jnew (deref jcid_StringMaker) (deref jsize_StringMaker))
    (StringMaker__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StringMaker__m_append_1__pS i64 i64 -> i64
fn StringMaker__m_append_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    local l_stringLength : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_ensureCapacity_1__hI this (ji ((StringMaker__uget_currentLength this) + (deref l_stringLength))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getChars_4__hIIAI (deref l_string) 0:i64 (deref l_stringLength) (StringMaker__uget_charArray this) (StringMaker__uget_currentLength this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + (deref l_stringLength))))
    return this
# jsig StringMaker__m_appendchar_1__pC i64 i64 -> i64
fn StringMaker__m_appendchar_1__pC (this p_c)
    returning i64
    let this = (jI this)
    let p_c = (jI p_c)
    local l_c : i64 = p_c
    (jm_ensureCapacity_1__hI this (ji ((StringMaker__uget_currentLength this) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) (deref l_c))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return this
# jsig StringMaker__m_appendCharArray_3__pAII__xcharA_int_int i64 i64 i64 i64 -> i64
fn StringMaker__m_appendCharArray_3__pAII__xcharA_int_int (this p_charArray p_start p_end)
    returning i64
    let this = (jI this)
    let p_charArray = (jI p_charArray)
    let p_start = (jI p_start)
    let p_end = (jI p_end)
    local l_charArray : i64 = p_charArray
    local l_start : i64 = p_start
    local l_end : i64 = p_end
    (jm_ensureCapacity_1__hI this (ji ((StringMaker__uget_currentLength this) + (ji ((deref l_end) - (deref l_start))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (deref l_start)
    local jfirst_N67312 : bool = true
    loop ()
        if (not (deref jfirst_N67312))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67312 = false
        if (not (jt (jb ((deref l_index) < (deref l_end)))))
            break;
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) (jr_aget (deref l_charArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return this
# jsig StringMaker__m_appendbyte_1__pI i64 i64 -> i64
fn StringMaker__m_appendbyte_1__pI (this p_b)
    returning i64
    let this = (jI this)
    let p_b = (jI p_b)
    local l_b : i64 = p_b
    (jm_append_1__hS this (jr_strOfLong (deref l_b)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return this
# jsig StringMaker__m_appendshort_1__pI i64 i64 -> i64
fn StringMaker__m_appendshort_1__pI (this p_b)
    returning i64
    let this = (jI this)
    let p_b = (jI p_b)
    local l_b : i64 = p_b
    (jm_append_1__hS this (jr_strOfLong (deref l_b)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return this
# jsig StringMaker__m_appendint_1__pI i64 i64 -> i64
fn StringMaker__m_appendint_1__pI (this p_i)
    returning i64
    let this = (jI this)
    let p_i = (jI p_i)
    local l_i : i64 = p_i
    (jm_append_1__hS this (jr_strOfLong (deref l_i)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return this
# jsig StringMaker__m_appendlong_1__pL i64 i64 -> i64
fn StringMaker__m_appendlong_1__pL (this p_l)
    returning i64
    let this = (jI this)
    let p_l = (jI p_l)
    local l_l : i64 = p_l
    (jm_append_1__hS this (jr_strOfLong (deref l_l)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return this
# jsig StringMaker__m_appendfloat_1__pD i64 i64 -> i64
fn StringMaker__m_appendfloat_1__pD (this p_f)
    returning i64
    let this = (jI this)
    let p_f = (jI p_f)
    local l_f : i64 = p_f
    (jm_append_1__hS this (jr_strOfFloat (deref l_f)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return this
# jsig StringMaker__m_appendboolean_1__pZ i64 i64 -> i64
fn StringMaker__m_appendboolean_1__pZ (this p_bool)
    returning i64
    let this = (jI this)
    let p_bool = (jI p_bool)
    local l_bool : i64 = p_bool
    if (jt (deref l_bool))
        (jm_ensureCapacity_1__hI this (ji ((StringMaker__uget_currentLength this) + 4:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 116:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 114:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 117:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 101:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_ensureCapacity_1__hI this (ji ((StringMaker__uget_currentLength this) + 5:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 102:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 97:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 108:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 115:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (StringMaker__uget_charArray this) (ji ((StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) + 1:i64))) - 1:i64)) 101:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return this
# jsig StringMaker__m_ensureCapacity_1__pI i64 i64 -> i64
fn StringMaker__m_ensureCapacity_1__pI (this p_minSize)
    returning i64
    let this = (jI this)
    let p_minSize = (jI p_minSize)
    local l_minSize : i64 = p_minSize
    local l_oldCapacity : i64 = (jr_alen (StringMaker__uget_charArray this))
    if (jt (jb ((deref l_minSize) > (deref l_oldCapacity))))
        local l_newCapacity : i64 = (ji ((deref l_oldCapacity) * 3:i64))
        if (jt (jb ((deref l_newCapacity) < (deref l_minSize))))
            l_newCapacity = (deref l_minSize)
            _;
        local l_copy : i64 = (jr_newArray (deref l_newCapacity))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_min : i64 = (jm_min_2__hII this (jr_alen (StringMaker__uget_charArray this)) (deref l_newCapacity))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_arraycopy (StringMaker__uget_charArray this) 0:i64 (deref l_copy) 0:i64 (deref l_min))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (StringMaker__uset_charArray this (deref l_copy))
        _;
    return 0:i64
# jsig StringMaker__m_min_2__pII i64 i64 i64 -> i64
fn StringMaker__m_min_2__pII (this p_value p_value2)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_value2 = (jI p_value2)
    local l_value : i64 = p_value
    local l_value2 : i64 = p_value2
    return (do (if (jt (jb ((deref l_value) <= (deref l_value2)))) (deref l_value)) (else (deref l_value2)))
# jsig StringMaker__m_delete_2__pII i64 i64 i64 -> i64
fn StringMaker__m_delete_2__pII (this p_start p_end)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_end = (jI p_end)
    local l_start : i64 = p_start
    local l_end : i64 = p_end
    (StringMaker__uset_currentLength this (ji ((StringMaker__uget_currentLength this) - (ji ((deref l_end) - (deref l_start))))))
    return this
# jsig StringMaker__m_length_0 i64 -> i64
fn StringMaker__m_length_0 (this)
    returning i64
    let this = (jI this)
    return (StringMaker__uget_currentLength this)
# jsig StringMaker__m_toString_0 i64 -> i64
fn StringMaker__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newString3 (StringMaker__uget_charArray this) 0:i64 (StringMaker__uget_currentLength this))

