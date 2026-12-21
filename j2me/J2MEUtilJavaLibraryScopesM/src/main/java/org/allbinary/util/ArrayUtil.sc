# Generated Code Do Not Modify
# jpackage org.allbinary.util
# jclass ArrayUtil extends Object
# jfield ArrayUtil mathUtil
global ArrayUtil__sinit = 0:i64
global ArrayUtil__sv_instance = 0:i64
# jsig ArrayUtil__sget_instance -> i64
fn ArrayUtil__sget_instance ()
    returning i64
    (ArrayUtil__clinit)
    return (deref ArrayUtil__sv_instance)
# jsig ArrayUtil__sset_instance i64 -> i64
fn ArrayUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ArrayUtil__clinit)
    ArrayUtil__sv_instance = v
    return v
# jsig ArrayUtil__clinit -> i64
fn ArrayUtil__clinit ()
    returning i64
    if ((deref ArrayUtil__sinit) != 0:i64)
        return 0:i64
    ArrayUtil__sinit = 1:i64
    (Object__clinit)
    ArrayUtil__sv_instance = (ArrayUtil__new_0)
    return 0:i64
# jsig ArrayUtil__initFields i64 -> i64
fn ArrayUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ArrayUtil__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ArrayUtil__init_0 i64 -> i64
fn ArrayUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ArrayUtil__initFields this)
# jsig ArrayUtil__new_0 -> i64
fn ArrayUtil__new_0 ()
    returning i64
    (ArrayUtil__clinit)
    local this : i64 = (jnew (deref jcid_ArrayUtil) (deref jsize_ArrayUtil))
    (ArrayUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ArrayUtil__s_getInstance_0 -> i64
fn ArrayUtil__s_getInstance_0 ()
    returning i64
    (ArrayUtil__clinit)
    return (ArrayUtil__sget_instance)
# jsig ArrayUtil__m_copyOf_2__pAI__xAnyA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOf_2__pAI__xAnyA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    return (jm_copyOfType_3__hAIU this (deref l_original) (deref l_newLength) (jr_classNameOf (deref l_original)))
# jsig ArrayUtil__m_copyOfType_3__pAIO__xAnyA_int_Class i64 i64 i64 i64 -> i64
fn ArrayUtil__m_copyOfType_3__pAIO__xAnyA_int_Class (this p_original p_newLength p_newType)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    let p_newType = (jI p_newType)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_newType : i64 = p_newType
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOfbyte_2__pAI__xbyteA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOfbyte_2__pAI__xbyteA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOfshort_2__pAI__xshortA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOfshort_2__pAI__xshortA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOfint_2__pAI__xintA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOfint_2__pAI__xintA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOflong_2__pAI__xlongA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOflong_2__pAI__xlongA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOfchar_2__pAI__xcharA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOfchar_2__pAI__xcharA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOffloat_2__pAI__xfloatA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOffloat_2__pAI__xfloatA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOfdouble_2__pAI__xdoubleA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOfdouble_2__pAI__xdoubleA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_copyOfboolean_2__pAI__xbooleanA_int i64 i64 i64 -> i64
fn ArrayUtil__m_copyOfboolean_2__pAI__xbooleanA_int (this p_original p_newLength)
    returning i64
    let this = (jI this)
    let p_original = (jI p_original)
    let p_newLength = (jI p_newLength)
    local l_original : i64 = p_original
    local l_newLength : i64 = p_newLength
    local l_copy : i64 = (jr_newArray (deref l_newLength))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_original) 0:i64 (deref l_copy) 0:i64 (jm_min_2__hII (ArrayUtil__uget_mathUtil this) (jr_alen (deref l_original)) (deref l_newLength)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_copy)
# jsig ArrayUtil__m_reverse_1__pA__xintA i64 i64 -> i64
fn ArrayUtil__m_reverse_1__pA__xintA (this p_intArray)
    returning i64
    let this = (jI this)
    let p_intArray = (jI p_intArray)
    local l_intArray : i64 = p_intArray
    local l_length : i64 = (ji ((jr_alen (deref l_intArray)) - 1:i64))
    local l_temp : i64 = 0:i64
    local l_size : i64 = (jidiv (deref l_length) 2:i64)
    local l_index : i64 = 0:i64
    local jfirst_N70021 : bool = true
    loop ()
        if (not (deref jfirst_N70021))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70021 = false
        if (not (jt (jb ((deref l_index) <= (deref l_size)))))
            break;
        l_temp = (jr_aget (deref l_intArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray) (deref l_index) (jr_aget (deref l_intArray) (ji ((deref l_length) - (deref l_index)))))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_intArray) (ji ((deref l_length) - (deref l_index))) (deref l_temp))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ArrayUtil__m_flip_3__pAII__xintA_int_int i64 i64 i64 i64 -> i64
fn ArrayUtil__m_flip_3__pAII__xintA_int_int (this p_intArray p_width p_height)
    returning i64
    let this = (jI this)
    let p_intArray = (jI p_intArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_intArray : i64 = p_intArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_length : i64 = (ji ((deref l_height) - 1:i64))
    local l_temp : i64 = 0:i64
    local l_index : i64 = 0:i64
    local l_rowIndex : i64 = 0:i64
    local l_y : i64 = 0:i64
    local jfirst_N70424 : bool = true
    loop ()
        if (not (deref jfirst_N70424))
            l_y = (ji ((deref l_y) + 1:i64))
            _;
        jfirst_N70424 = false
        if (not (jt (jb ((deref l_y) <= (jidiv (deref l_length) 2:i64)))))
            break;
        local l_x : i64 = 0:i64
        local jfirst_N70432 : bool = true
        loop ()
            if (not (deref jfirst_N70432))
                l_x = (ji ((deref l_x) + 1:i64))
                _;
            jfirst_N70432 = false
            if (not (jt (jb ((deref l_x) < (deref l_width)))))
                break;
            l_rowIndex = (ji ((ji ((deref l_length) - (deref l_y))) * (deref l_width)))
            l_index = (ji ((deref l_x) + (ji ((deref l_y) * (deref l_width)))))
            l_temp = (jr_aget (deref l_intArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_intArray) (deref l_index) (jr_aget (deref l_intArray) (ji ((deref l_rowIndex) + (deref l_x)))))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_intArray) (ji ((deref l_rowIndex) + (deref l_x))) (deref l_temp))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ArrayUtil__m_toStringFromTwoDimensionaArray_1__pA__xintAA i64 i64 -> i64
fn ArrayUtil__m_toStringFromTwoDimensionaArray_1__pA__xintAA (this p_twoDimensionalIntArray)
    returning i64
    let this = (jI this)
    let p_twoDimensionalIntArray = (jI p_twoDimensionalIntArray)
    local l_twoDimensionalIntArray : i64 = p_twoDimensionalIntArray
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_endIndex : i64 = (jr_alen (deref l_twoDimensionalIntArray))
    local l_endIndex2 : i64 = (jr_alen (jr_aget (deref l_twoDimensionalIntArray) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71144 : bool = true
    loop ()
        if (not (deref jfirst_N71144))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71144 = false
        if (not (jt (jb ((deref l_index) < (deref l_endIndex)))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BRACE_OPEN (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N71191 : bool = true
        loop ()
            if (not (deref jfirst_N71191))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N71191 = false
            if (not (jt (jb ((deref l_index2) < (deref l_endIndex2)))))
                break;
            (jm_appendint_1__hU (deref l_stringBuffer) (ji (jr_aget (jr_aget (deref l_twoDimensionalIntArray) (deref l_index)) (deref l_index2))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BRACE_CLOSE (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig ArrayUtil__m_toStringFromObjectArray_1__pA__xAnyA i64 i64 -> i64
fn ArrayUtil__m_toStringFromObjectArray_1__pA__xAnyA (this p_objectArray)
    returning i64
    let this = (jI this)
    let p_objectArray = (jI p_objectArray)
    local l_objectArray : i64 = p_objectArray
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71693 : bool = true
    loop ()
        if (not (deref jfirst_N71693))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71693 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_objectArray))))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jr_aget (deref l_objectArray) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig ArrayUtil__m_toStringFromByteArray_1__pA__xbyteA i64 i64 -> i64
fn ArrayUtil__m_toStringFromByteArray_1__pA__xbyteA (this p_byteArray)
    returning i64
    let this = (jI this)
    let p_byteArray = (jI p_byteArray)
    local l_byteArray : i64 = p_byteArray
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72073 : bool = true
    loop ()
        if (not (deref jfirst_N72073))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72073 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_byteArray))))))
            break;
        (jm_appendbyte_1__hI (deref l_stringBuffer) (jr_aget (deref l_byteArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

