# Generated Code Do Not Modify
# jpackage org.allbinary.util
# jclass BasicArrayList extends Object
# jfield BasicArrayList arrayUtil objectArray currentIndex
global BasicArrayList__sinit = 0:i64
global BasicArrayList__sv_SIZE = 0:i64
# jsig BasicArrayList__sget_SIZE -> i64
fn BasicArrayList__sget_SIZE ()
    returning i64
    (BasicArrayList__clinit)
    return (deref BasicArrayList__sv_SIZE)
# jsig BasicArrayList__sset_SIZE i64 -> i64
fn BasicArrayList__sset_SIZE (v)
    returning i64
    let v = (jI v)
    (BasicArrayList__clinit)
    BasicArrayList__sv_SIZE = v
    return v
# jsig BasicArrayList__clinit -> i64
fn BasicArrayList__clinit ()
    returning i64
    if ((deref BasicArrayList__sinit) != 0:i64)
        return 0:i64
    BasicArrayList__sinit = 1:i64
    (Object__clinit)
    BasicArrayList__sv_SIZE = (jr_str ", Size: ")
    return 0:i64
# jsig BasicArrayList__initFields i64 -> i64
fn BasicArrayList__initFields (this)
    returning i64
    let this = (jI this)
    (BasicArrayList__uset_arrayUtil this (ArrayUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayList__uset_currentIndex this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicArrayList__init_1 i64 i64 -> i64
fn BasicArrayList__init_1 (this p_objectArray)
    returning i64
    let this = (jI this)
    let p_objectArray = (jI p_objectArray)
    local l_objectArray : i64 = p_objectArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayList__initFields this)
    (BasicArrayList__uset_objectArray this (deref l_objectArray))
    return 0:i64
# jsig BasicArrayList__new_1 i64 -> i64
fn BasicArrayList__new_1 (p_objectArray)
    returning i64
    let p_objectArray = (jI p_objectArray)
    (BasicArrayList__clinit)
    local this : i64 = (jnew (deref jcid_BasicArrayList) (deref jsize_BasicArrayList))
    (BasicArrayList__init_1 (deref this) p_objectArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicArrayList__m_addAt_2__pIO__xint_Any i64 i64 i64 -> i64
fn BasicArrayList__m_addAt_2__pIO__xint_Any (this p_index p_element)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_element = (jI p_element)
    local l_index : i64 = p_index
    local l_element : i64 = p_element
    if (jt (jb ((jt (jb ((deref l_index) > (BasicArrayList__uget_currentIndex this)))) or (jt (jb ((deref l_index) < 0:i64))))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_INDEX_LABEL (CommonLabels__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (BasicArrayList__sget_SIZE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (BasicArrayList__uget_currentIndex this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (IndexOutOfBoundsException__new_1 (jm_toString_0 (deref l_stringBuffer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_ensureCapacity_1__hI this (ji ((BasicArrayList__uget_currentIndex this) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (BasicArrayList__uget_objectArray this) (deref l_index) (BasicArrayList__uget_objectArray this) (ji ((deref l_index) + 1:i64)) (ji ((BasicArrayList__uget_currentIndex this) - (deref l_index))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (BasicArrayList__uget_objectArray this) (deref l_index) (deref l_element))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayList__uset_currentIndex this (ji ((BasicArrayList__uget_currentIndex this) + 1:i64)))
    return 0:i64
# jsig BasicArrayList__m_add_1__pO__xAny i64 i64 -> i64
fn BasicArrayList__m_add_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_ensureCapacity_1__hI this (ji ((BasicArrayList__uget_currentIndex this) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (BasicArrayList__uget_objectArray this) (ji ((BasicArrayList__uset_currentIndex this (ji ((BasicArrayList__uget_currentIndex this) + 1:i64))) - 1:i64)) (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig BasicArrayList__m_removeAt_1__pI i64 i64 -> i64
fn BasicArrayList__m_removeAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    if (jt (jb ((deref l_index) >= (BasicArrayList__uget_currentIndex this))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_INDEX_LABEL (CommonLabels__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (BasicArrayList__sget_SIZE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (BasicArrayList__uget_currentIndex this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (IndexOutOfBoundsException__new_1 (jm_toString_0 (deref l_stringBuffer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_oldValue : i64 = (jr_aget (BasicArrayList__uget_objectArray this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numMoved : i64 = (ji ((ji ((BasicArrayList__uget_currentIndex this) - (deref l_index))) - 1:i64))
    if (jt (jb ((deref l_numMoved) > 0:i64)))
        (jr_arraycopy (BasicArrayList__uget_objectArray this) (ji ((deref l_index) + 1:i64)) (BasicArrayList__uget_objectArray this) (deref l_index) (deref l_numMoved))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jr_aset (BasicArrayList__uget_objectArray this) (BasicArrayList__uset_currentIndex this (ji ((BasicArrayList__uget_currentIndex this) - 1:i64))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_oldValue)
# jsig BasicArrayList__m_remove_1__pO__xAny i64 i64 -> i64
fn BasicArrayList__m_remove_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    if (jt (jb ((deref l_anyType) == 0:i64)))
        local l_index : i64 = 0:i64
        local jfirst_N69308 : bool = true
        loop ()
            if (not (deref jfirst_N69308))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N69308 = false
            if (not (jt (jb ((deref l_index) < (BasicArrayList__uget_currentIndex this)))))
                break;
            if (jt (jb ((jr_aget (BasicArrayList__uget_objectArray this) (deref l_index)) == 0:i64)))
                local l_numMoved : i64 = (ji ((ji ((BasicArrayList__uget_currentIndex this) - (deref l_index))) - 1:i64))
                if (jt (jb ((deref l_numMoved) > 0:i64)))
                    (jr_arraycopy (BasicArrayList__uget_objectArray this) (ji ((deref l_index) + 1:i64)) (BasicArrayList__uget_objectArray this) (deref l_index) (deref l_numMoved))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jr_aset (BasicArrayList__uget_objectArray this) (BasicArrayList__uset_currentIndex this (ji ((BasicArrayList__uget_currentIndex this) - 1:i64))) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                return 1:i64
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_index : i64 = 0:i64
        local jfirst_N68906 : bool = true
        loop ()
            if (not (deref jfirst_N68906))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68906 = false
            if (not (jt (jb ((deref l_index) < (BasicArrayList__uget_currentIndex this)))))
                break;
            if (jt (jb ((jt (jb ((deref l_anyType) == (jr_aget (BasicArrayList__uget_objectArray this) (deref l_index))))) or (jt (jm_equals_1__hO (deref l_anyType) (jr_aget (BasicArrayList__uget_objectArray this) (deref l_index)))))))
                local l_numMoved : i64 = (ji ((ji ((BasicArrayList__uget_currentIndex this) - (deref l_index))) - 1:i64))
                if (jt (jb ((deref l_numMoved) > 0:i64)))
                    (jr_arraycopy (BasicArrayList__uget_objectArray this) (ji ((deref l_index) + 1:i64)) (BasicArrayList__uget_objectArray this) (deref l_index) (deref l_numMoved))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jr_aset (BasicArrayList__uget_objectArray this) (BasicArrayList__uset_currentIndex this (ji ((BasicArrayList__uget_currentIndex this) - 1:i64))) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                return 1:i64
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicArrayList__m_removeAll2_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayList__m_removeAll2_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_result : i64 = 1:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69795 : bool = true
    loop ()
        if (not (deref jfirst_N69795))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69795 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jm_remove_1__hO this (jm_get_1__hI (deref l_list) (deref l_index))))
            _;
        else
            l_result = 0:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_result)
# jsig BasicArrayList__m_addAll2_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayList__m_addAll2_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    (jm_ensureCapacity_1__hU this (ji ((BasicArrayList__uget_currentIndex this) + (jgetf_currentIndex (deref l_list)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_listSize : i64 = (jgetf_currentIndex (deref l_list))
    local l_index : i64 = 0:i64
    local jfirst_N70110 : bool = true
    loop ()
        if (not (deref jfirst_N70110))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70110 = false
        if (not (jt (jb ((deref l_index) < (deref l_listSize)))))
            break;
        (jr_aset (BasicArrayList__uget_objectArray this) (ji ((BasicArrayList__uset_currentIndex this (ji ((BasicArrayList__uget_currentIndex this) + 1:i64))) - 1:i64)) (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig BasicArrayList__m_addAllList_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayList__m_addAllList_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_newObjectArray : i64 = (jm_toArray_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_addAll_1__hA__xAnyA this (deref l_newObjectArray))
# jsig BasicArrayList__m_addAll_1__pA__xAnyA i64 i64 -> i64
fn BasicArrayList__m_addAll_1__pA__xAnyA (this p_newObjectArray)
    returning i64
    let this = (jI this)
    let p_newObjectArray = (jI p_newObjectArray)
    local l_newObjectArray : i64 = p_newObjectArray
    local l_numSize : i64 = (jr_alen (deref l_newObjectArray))
    (jm_ensureCapacity_1__hI this (ji ((BasicArrayList__uget_currentIndex this) + (deref l_numSize))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_arraycopy (deref l_newObjectArray) 0:i64 (BasicArrayList__uget_objectArray this) (BasicArrayList__uget_currentIndex this) (deref l_numSize))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayList__uset_currentIndex this (ji ((BasicArrayList__uget_currentIndex this) + (deref l_numSize))))
    return (jb ((deref l_numSize) != 0:i64))
# jsig BasicArrayList__m_ensureCapacity_1__pI i64 i64 -> i64
fn BasicArrayList__m_ensureCapacity_1__pI (this p_minSize)
    returning i64
    let this = (jI this)
    let p_minSize = (jI p_minSize)
    local l_minSize : i64 = p_minSize
    local l_oldCapacity : i64 = (jr_alen (BasicArrayList__uget_objectArray this))
    if (jt (jb ((deref l_minSize) > (deref l_oldCapacity))))
        local l_newCapacity : i64 = (ji ((jishr (ji ((deref l_oldCapacity) * 3:i64)) 1:i64) + 1:i64))
        if (jt (jb ((deref l_newCapacity) < (deref l_minSize))))
            l_newCapacity = (deref l_minSize)
            _;
        (BasicArrayList__uset_objectArray this (jm_copyOf_2__hAI (BasicArrayList__uget_arrayUtil this) (BasicArrayList__uget_objectArray this) (deref l_newCapacity)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicArrayList__m_trimToSize_0 i64 -> i64
fn BasicArrayList__m_trimToSize_0 (this)
    returning i64
    let this = (jI this)
    local l_oldCapacity : i64 = (jr_alen (BasicArrayList__uget_objectArray this))
    if (jt (jb ((BasicArrayList__uget_currentIndex this) < (deref l_oldCapacity))))
        (BasicArrayList__uset_objectArray this (jm_copyOf_2__hAI (BasicArrayList__uget_arrayUtil this) (BasicArrayList__uget_objectArray this) (BasicArrayList__uget_currentIndex this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicArrayList__m_indexOf_1__pO__xAny i64 i64 -> i64
fn BasicArrayList__m_indexOf_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    if (jt (jb ((deref l_anyType) == 0:i64)))
        local l_i : i64 = 0:i64
        local jfirst_N71421 : bool = true
        loop ()
            if (not (deref jfirst_N71421))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N71421 = false
            if (not (jt (jb ((deref l_i) < (BasicArrayList__uget_currentIndex this)))))
                break;
            if (jt (jb ((jr_aget (BasicArrayList__uget_objectArray this) (deref l_i)) == 0:i64)))
                return (deref l_i)
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_i : i64 = 0:i64
        local jfirst_N71272 : bool = true
        loop ()
            if (not (deref jfirst_N71272))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N71272 = false
            if (not (jt (jb ((deref l_i) < (BasicArrayList__uget_currentIndex this)))))
                break;
            if (jt (jm_equals_1__hO (deref l_anyType) (jr_aget (BasicArrayList__uget_objectArray this) (deref l_i))))
                return (deref l_i)
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return -1:i64
# jsig BasicArrayList__m_lastIndexOf_1__pO__xAny i64 i64 -> i64
fn BasicArrayList__m_lastIndexOf_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    if (jt (jb ((deref l_anyType) == 0:i64)))
        local l_i : i64 = (ji ((BasicArrayList__uget_currentIndex this) - 1:i64))
        local jfirst_N71814 : bool = true
        loop ()
            if (not (deref jfirst_N71814))
                l_i = (ji ((deref l_i) - 1:i64))
                _;
            jfirst_N71814 = false
            if (not (jt (jb ((deref l_i) >= 0:i64))))
                break;
            if (jt (jb ((jr_aget (BasicArrayList__uget_objectArray this) (deref l_i)) == 0:i64)))
                return (deref l_i)
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_i : i64 = (ji ((BasicArrayList__uget_currentIndex this) - 1:i64))
        local jfirst_N71656 : bool = true
        loop ()
            if (not (deref jfirst_N71656))
                l_i = (ji ((deref l_i) - 1:i64))
                _;
            jfirst_N71656 = false
            if (not (jt (jb ((deref l_i) >= 0:i64))))
                break;
            if (jt (jm_equals_1__hO (deref l_anyType) (jr_aget (BasicArrayList__uget_objectArray this) (deref l_i))))
                return (deref l_i)
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return -1:i64
# jsig BasicArrayList__m_get_1__pI i64 i64 -> i64
fn BasicArrayList__m_get_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    if (jt (jb ((deref l_index) >= (BasicArrayList__uget_currentIndex this))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_INDEX_LABEL (CommonLabels__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (BasicArrayList__sget_SIZE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (BasicArrayList__uget_currentIndex this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (IndexOutOfBoundsException__new_1 (jm_toString_0 (deref l_stringBuffer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jr_aget (BasicArrayList__uget_objectArray this) (deref l_index))
# jsig BasicArrayList__m_set_2__pIO__xint_Any i64 i64 i64 -> i64
fn BasicArrayList__m_set_2__pIO__xint_Any (this p_index p_element)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_element = (jI p_element)
    local l_index : i64 = p_index
    local l_element : i64 = p_element
    if (jt (jb ((deref l_index) >= (BasicArrayList__uget_currentIndex this))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_INDEX_LABEL (CommonLabels__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (BasicArrayList__sget_SIZE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (BasicArrayList__uget_currentIndex this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (IndexOutOfBoundsException__new_1 (jm_toString_0 (deref l_stringBuffer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_oldValue : i64 = (jr_aget (BasicArrayList__uget_objectArray this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (BasicArrayList__uget_objectArray this) (deref l_index) (deref l_element))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_oldValue)
# jsig BasicArrayList__m_clear_0 i64 -> i64
fn BasicArrayList__m_clear_0 (this)
    returning i64
    let this = (jI this)
    local l_i : i64 = 0:i64
    local jfirst_N72856 : bool = true
    loop ()
        if (not (deref jfirst_N72856))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N72856 = false
        if (not (jt (jb ((deref l_i) < (BasicArrayList__uget_currentIndex this)))))
            break;
        (jr_aset (BasicArrayList__uget_objectArray this) (deref l_i) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayList__uset_currentIndex this 0:i64)
    return 0:i64
# jsig BasicArrayList__m_size_0 i64 -> i64
fn BasicArrayList__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (BasicArrayList__uget_currentIndex this)
# jsig BasicArrayList__m_isEmpty_0 i64 -> i64
fn BasicArrayList__m_isEmpty_0 (this)
    returning i64
    let this = (jI this)
    return (jb ((BasicArrayList__uget_currentIndex this) == 0:i64))
# jsig BasicArrayList__m_contains_1__pO__xAny i64 i64 -> i64
fn BasicArrayList__m_contains_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jb ((jm_indexOf_1__hO__xAny this (deref l_anyType)) >= 0:i64))
# jsig BasicArrayList__m_toArray_0 i64 -> i64
fn BasicArrayList__m_toArray_0 (this)
    returning i64
    let this = (jI this)
    return (jm_copyOf_2__hAI (BasicArrayList__uget_arrayUtil this) (BasicArrayList__uget_objectArray this) (BasicArrayList__uget_currentIndex this))
# jsig BasicArrayList__m_toArrayType_1__pA__xAnyA i64 i64 -> i64
fn BasicArrayList__m_toArrayType_1__pA__xAnyA (this p_objectArray)
    returning i64
    let this = (jI this)
    let p_objectArray = (jI p_objectArray)
    local l_objectArray : i64 = p_objectArray
    if (jt (jb ((jr_alen (deref l_objectArray)) < (BasicArrayList__uget_currentIndex this))))
        return (jm_copyOfType_3__hAIU (BasicArrayList__uget_arrayUtil this) (BasicArrayList__uget_objectArray this) (BasicArrayList__uget_currentIndex this) (jr_classNameOf (deref l_objectArray)))
    (jr_arraycopy (BasicArrayList__uget_objectArray this) 0:i64 (deref l_objectArray) 0:i64 (BasicArrayList__uget_currentIndex this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_alen (deref l_objectArray)) > (BasicArrayList__uget_currentIndex this))))
        (jr_aset (deref l_objectArray) (BasicArrayList__uget_currentIndex this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_objectArray)
# jsig BasicArrayList__m_clone_0 i64 -> i64
fn BasicArrayList__m_clone_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListS__new_1 (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_anyType : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73795 : bool = true
    loop ()
        if (not (deref jfirst_N73795))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73795 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_anyType = (jr_aget (BasicArrayList__uget_objectArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xAny (deref l_list) (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)
# jsig BasicArrayList__m_toString_0 i64 -> i64
fn BasicArrayList__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_COMMA_SEP : i64 = (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74097 : bool = true
    loop ()
        if (not (deref jfirst_N74097))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74097 = false
        if (not (jt (jb ((deref l_index) < (BasicArrayList__uget_currentIndex this)))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jr_aget (BasicArrayList__uget_objectArray this) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_COMMA_SEP))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

