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
# jpackage org.allbinary.logic.math
# jclass SmallLongFactory extends Object
# jfield SmallLongFactory NEGATIVE_MAX POSITIVE_MAX INTEGER_ARRAY STRING_ARRAY MIN lastMin lastNegativeMin
global SmallLongFactory__sinit = 0:i64
global SmallLongFactory__sv_instance = 0:i64
# jsig SmallLongFactory__sget_instance -> i64
fn SmallLongFactory__sget_instance ()
    returning i64
    (SmallLongFactory__clinit)
    return (deref SmallLongFactory__sv_instance)
# jsig SmallLongFactory__sset_instance i64 -> i64
fn SmallLongFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SmallLongFactory__clinit)
    SmallLongFactory__sv_instance = v
    return v
# jsig SmallLongFactory__clinit -> i64
fn SmallLongFactory__clinit ()
    returning i64
    if ((deref SmallLongFactory__sinit) != 0:i64)
        return 0:i64
    SmallLongFactory__sinit = 1:i64
    (Object__clinit)
    SmallLongFactory__sv_instance = (SmallLongFactory__new_0)
    return 0:i64
# jsig SmallLongFactory__initFields i64 -> i64
fn SmallLongFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SmallLongFactory__uset_NEGATIVE_MAX this 500:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallLongFactory__uset_POSITIVE_MAX this 721:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallLongFactory__uset_INTEGER_ARRAY this (jr_newArray (ji ((SmallLongFactory__uget_NEGATIVE_MAX this) + (SmallLongFactory__uget_POSITIVE_MAX this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallLongFactory__uset_STRING_ARRAY this (jr_newArray (ji ((SmallLongFactory__uget_NEGATIVE_MAX this) + (SmallLongFactory__uget_POSITIVE_MAX this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallLongFactory__uset_MIN this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallLongFactory__uset_lastMin this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallLongFactory__uset_lastNegativeMin this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallLongFactory__s_getInstance_0 -> i64
fn SmallLongFactory__s_getInstance_0 ()
    returning i64
    (SmallLongFactory__clinit)
    return (SmallLongFactory__sget_instance)
# jsig SmallLongFactory__m_initWithRange_2__pII i64 i64 i64 -> i64
fn SmallLongFactory__m_initWithRange_2__pII (this p_value p_negativeValue)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_negativeValue = (jI p_negativeValue)
    local l_value : i64 = p_value
    local l_negativeValue : i64 = p_negativeValue
    local l_index : i64 = (ji ((deref l_value) - 1:i64))
    local jfirst_N66454 : bool = true
    loop ()
        if (not (deref jfirst_N66454))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N66454 = false
        if (not (jt (jb ((deref l_index) >= (SmallLongFactory__uget_lastMin this)))))
            break;
        (jr_aset (SmallLongFactory__uget_INTEGER_ARRAY this) (ji ((deref l_index) + (SmallLongFactory__uget_NEGATIVE_MAX this))) (Long__new_1 (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_negativeValue) - 1:i64))
    local jfirst_N66615 : bool = true
    loop ()
        if (not (deref jfirst_N66615))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N66615 = false
        if (not (jt (jb ((deref l_index) >= (SmallLongFactory__uget_lastNegativeMin this)))))
            break;
        (jr_aset (SmallLongFactory__uget_INTEGER_ARRAY this) (deref l_index) (Long__new_1 (ji (0:i64 - (deref l_index)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((SmallLongFactory__uget_lastMin this) < (deref l_value))))
        (SmallLongFactory__uset_lastMin this (deref l_value))
        (SmallLongFactory__uset_MIN this (deref l_value))
        _;
    if (jt (jb ((SmallLongFactory__uget_lastNegativeMin this) < (deref l_negativeValue))))
        (SmallLongFactory__uset_lastNegativeMin this (deref l_negativeValue))
        _;
    return 0:i64
# jsig SmallLongFactory__m_init_0 i64 -> i64
fn SmallLongFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jr_aget (SmallLongFactory__uget_INTEGER_ARRAY this) 0:i64) == 0:i64)))
        if (jt (jb ((jt (jb ((SmallLongFactory__uget_lastMin this) < (SmallLongFactory__uget_POSITIVE_MAX this)))) or (jt (jb ((SmallLongFactory__uget_lastNegativeMin this) < (SmallLongFactory__uget_NEGATIVE_MAX this)))))))
            local l_index : i64 = (ji ((SmallLongFactory__uget_POSITIVE_MAX this) - 1:i64))
            local jfirst_N67075 : bool = true
            loop ()
                if (not (deref jfirst_N67075))
                    l_index = (ji ((deref l_index) - 1:i64))
                    _;
                jfirst_N67075 = false
                if (not (jt (jb ((deref l_index) >= (SmallLongFactory__uget_lastMin this)))))
                    break;
                (jr_aset (SmallLongFactory__uget_INTEGER_ARRAY this) (ji ((deref l_index) + (SmallLongFactory__uget_NEGATIVE_MAX this))) (Long__new_1 (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_index : i64 = (ji ((SmallLongFactory__uget_NEGATIVE_MAX this) - 1:i64))
            local jfirst_N67239 : bool = true
            loop ()
                if (not (deref jfirst_N67239))
                    l_index = (ji ((deref l_index) - 1:i64))
                    _;
                jfirst_N67239 = false
                if (not (jt (jb ((deref l_index) >= (SmallLongFactory__uget_lastNegativeMin this)))))
                    break;
                (jr_aset (SmallLongFactory__uget_INTEGER_ARRAY this) (deref l_index) (Long__new_1 (ji (0:i64 - (deref l_index)))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                return 0:i64
            (SmallLongFactory__uset_lastMin this (SmallLongFactory__uget_POSITIVE_MAX this))
            (SmallLongFactory__uset_lastNegativeMin this (SmallLongFactory__uget_NEGATIVE_MAX this))
            _;
        _;
    return 0:i64
# jsig SmallLongFactory__init_0 i64 -> i64
fn SmallLongFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallLongFactory__initFields this)
    return 0:i64
# jsig SmallLongFactory__new_0 -> i64
fn SmallLongFactory__new_0 ()
    returning i64
    (SmallLongFactory__clinit)
    local this : i64 = (jnew (deref jcid_SmallLongFactory) (deref jsize_SmallLongFactory))
    (SmallLongFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SmallLongFactory__m_getInstanceNoThrow_1__pL i64 i64 -> i64
fn SmallLongFactory__m_getInstanceNoThrow_1__pL (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    if (jt (jb ((jladd (deref l_index) (SmallLongFactory__uget_NEGATIVE_MAX this)) > (ji ((jr_alen (SmallLongFactory__uget_INTEGER_ARRAY this)) - 1:i64)))))
        return (jr_aget (SmallLongFactory__uget_INTEGER_ARRAY this) (ji (-1:i64 + (SmallLongFactory__uget_NEGATIVE_MAX this))))
    return (jr_aget (SmallLongFactory__uget_INTEGER_ARRAY this) (ji ((ji (deref l_index)) + (SmallLongFactory__uget_NEGATIVE_MAX this))))
# jsig SmallLongFactory__m_getString_1__pI i64 i64 -> i64
fn SmallLongFactory__m_getString_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_i : i64 = (ji ((deref l_index) + (SmallLongFactory__uget_NEGATIVE_MAX this)))
    if (jt (jb ((jr_aget (SmallLongFactory__uget_STRING_ARRAY this) (deref l_i)) == 0:i64)))
        (jr_aset (SmallLongFactory__uget_STRING_ARRAY this) (deref l_i) (jm_toString_0 (jr_aget (SmallLongFactory__uget_INTEGER_ARRAY this) (deref l_i))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jr_aget (SmallLongFactory__uget_STRING_ARRAY this) (deref l_i))

