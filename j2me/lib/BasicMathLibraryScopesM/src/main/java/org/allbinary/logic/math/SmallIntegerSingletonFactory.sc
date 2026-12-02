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
# jclass SmallIntegerSingletonFactory extends Object
# jfield SmallIntegerSingletonFactory NEGATIVE_MAX POSITIVE_MAX INTEGER_ARRAY STRING_ARRAY MIN lastMin lastNegativeMin
global SmallIntegerSingletonFactory__sinit = 0:i64
global SmallIntegerSingletonFactory__sv_instance = 0:i64
# jsig SmallIntegerSingletonFactory__sget_instance -> i64
fn SmallIntegerSingletonFactory__sget_instance ()
    returning i64
    (SmallIntegerSingletonFactory__clinit)
    return (deref SmallIntegerSingletonFactory__sv_instance)
# jsig SmallIntegerSingletonFactory__sset_instance i64 -> i64
fn SmallIntegerSingletonFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SmallIntegerSingletonFactory__clinit)
    SmallIntegerSingletonFactory__sv_instance = v
    return v
# jsig SmallIntegerSingletonFactory__clinit -> i64
fn SmallIntegerSingletonFactory__clinit ()
    returning i64
    if ((deref SmallIntegerSingletonFactory__sinit) != 0:i64)
        return 0:i64
    SmallIntegerSingletonFactory__sinit = 1:i64
    (Object__clinit)
    SmallIntegerSingletonFactory__sv_instance = (SmallIntegerSingletonFactory__new_0)
    return 0:i64
# jsig SmallIntegerSingletonFactory__initFields i64 -> i64
fn SmallIntegerSingletonFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SmallIntegerSingletonFactory__uset_NEGATIVE_MAX this 500:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallIntegerSingletonFactory__uset_POSITIVE_MAX this 721:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallIntegerSingletonFactory__uset_INTEGER_ARRAY this (jr_newArray (ji ((SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this) + (SmallIntegerSingletonFactory__uget_POSITIVE_MAX this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallIntegerSingletonFactory__uset_STRING_ARRAY this (jr_newArray (ji ((SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this) + (SmallIntegerSingletonFactory__uget_POSITIVE_MAX this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallIntegerSingletonFactory__uset_MIN this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallIntegerSingletonFactory__uset_lastMin this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallIntegerSingletonFactory__uset_lastNegativeMin this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallIntegerSingletonFactory__s_getInstance_0 -> i64
fn SmallIntegerSingletonFactory__s_getInstance_0 ()
    returning i64
    (SmallIntegerSingletonFactory__clinit)
    return (SmallIntegerSingletonFactory__sget_instance)
# jsig SmallIntegerSingletonFactory__m_getMin_0 i64 -> i64
fn SmallIntegerSingletonFactory__m_getMin_0 (this)
    returning i64
    let this = (jI this)
    local l_minAllowed : i64 = (jm_getMinAllowed_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((SmallIntegerSingletonFactory__uget_MIN this) <= (deref l_minAllowed))))
        if (jt (J2MEUtil__s_isJ2ME_0))
            _;
        else
            if (jt (AndroidUtil__s_isAndroid_0))
                local l_logUtil : i64 = (LogUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Android InputFactory was initialized before GameMidlet: ")) (SmallIntegerSingletonFactory__uget_MIN this))) this (jr_str "getMin"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_initWithRange_2__hII this 657:i64 6:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                local l_logUtil : i64 = (LogUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "InputFactory was initialized before GameMidlet or KeyFactoryInitializer - Currently this is occurs on JS build by TouchMotionGestureFactory constructor: ")) (SmallIntegerSingletonFactory__uget_MIN this))) this (jr_str "getMin"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_initWithRange_2__hII this 720:i64 6:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    if (jt (jb ((SmallIntegerSingletonFactory__uget_MIN this) <= (deref l_minAllowed))))
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSO (deref l_logUtil) (jr_str "This means you loaded the InputFactory before determining the platform input size requirements.") this (jr_str "getMin") (Exception__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (SmallIntegerSingletonFactory__uget_MIN this)
# jsig SmallIntegerSingletonFactory__m_getMinAllowed_0 i64 -> i64
fn SmallIntegerSingletonFactory__m_getMinAllowed_0 (this)
    returning i64
    let this = (jI this)
    if (jt (J2MEUtil__s_isJ2ME_0))
        return 0:i64
    else
        if (jt (AndroidUtil__s_isAndroid_0))
            return 257:i64
        else
            return 23:i64
# jsig SmallIntegerSingletonFactory__m_initWithRange_2__pII i64 i64 i64 -> i64
fn SmallIntegerSingletonFactory__m_initWithRange_2__pII (this p_value p_negativeValue)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_negativeValue = (jI p_negativeValue)
    local l_value : i64 = p_value
    local l_negativeValue : i64 = p_negativeValue
    local l_index : i64 = (ji ((deref l_value) - 1:i64))
    local jfirst_N68466 : bool = true
    loop ()
        if (not (deref jfirst_N68466))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68466 = false
        if (not (jt (jb ((deref l_index) >= (SmallIntegerSingletonFactory__uget_lastMin this)))))
            break;
        (jr_aset (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (ji ((deref l_index) + (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this))) (Integer__new_1 (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_negativeValue) - 1:i64))
    local jfirst_N68627 : bool = true
    loop ()
        if (not (deref jfirst_N68627))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68627 = false
        if (not (jt (jb ((deref l_index) >= (SmallIntegerSingletonFactory__uget_lastNegativeMin this)))))
            break;
        (jr_aset (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (deref l_index) (Integer__new_1 (ji (0:i64 - (deref l_index)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((SmallIntegerSingletonFactory__uget_lastMin this) < (deref l_value))))
        (SmallIntegerSingletonFactory__uset_lastMin this (deref l_value))
        (SmallIntegerSingletonFactory__uset_MIN this (deref l_value))
        _;
    if (jt (jb ((SmallIntegerSingletonFactory__uget_lastNegativeMin this) < (deref l_negativeValue))))
        (SmallIntegerSingletonFactory__uset_lastNegativeMin this (deref l_negativeValue))
        _;
    return 0:i64
# jsig SmallIntegerSingletonFactory__m_init_0 i64 -> i64
fn SmallIntegerSingletonFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((SmallIntegerSingletonFactory__uget_lastMin this) < (SmallIntegerSingletonFactory__uget_POSITIVE_MAX this)))) or (jt (jb ((SmallIntegerSingletonFactory__uget_lastNegativeMin this) < (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this)))))))
        local l_index : i64 = (ji ((SmallIntegerSingletonFactory__uget_POSITIVE_MAX this) - 1:i64))
        local jfirst_N69052 : bool = true
        loop ()
            if (not (deref jfirst_N69052))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N69052 = false
            if (not (jt (jb ((deref l_index) >= (SmallIntegerSingletonFactory__uget_lastMin this)))))
                break;
            (jr_aset (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (ji ((deref l_index) + (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this))) (Integer__new_1 (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = (ji ((SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this) - 1:i64))
        local jfirst_N69216 : bool = true
        loop ()
            if (not (deref jfirst_N69216))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N69216 = false
            if (not (jt (jb ((deref l_index) >= (SmallIntegerSingletonFactory__uget_lastNegativeMin this)))))
                break;
            (jr_aset (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (deref l_index) (Integer__new_1 (ji (0:i64 - (deref l_index)))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (SmallIntegerSingletonFactory__uset_lastMin this (SmallIntegerSingletonFactory__uget_POSITIVE_MAX this))
        (SmallIntegerSingletonFactory__uset_MIN this (SmallIntegerSingletonFactory__uget_lastMin this))
        (SmallIntegerSingletonFactory__uset_lastNegativeMin this (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this))
        _;
    return 0:i64
# jsig SmallIntegerSingletonFactory__init_0 i64 -> i64
fn SmallIntegerSingletonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallIntegerSingletonFactory__initFields this)
    (jm_initWithRange_2__hII this 23:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallIntegerSingletonFactory__new_0 -> i64
fn SmallIntegerSingletonFactory__new_0 ()
    returning i64
    (SmallIntegerSingletonFactory__clinit)
    local this : i64 = (jnew (deref jcid_SmallIntegerSingletonFactory) (deref jsize_SmallIntegerSingletonFactory))
    (SmallIntegerSingletonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SmallIntegerSingletonFactory__m_getAt_1__pI i64 i64 -> i64
fn SmallIntegerSingletonFactory__m_getAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (ji ((deref l_index) + (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this))))
# jsig SmallIntegerSingletonFactory__m_getAtNoThrow_1__pI i64 i64 -> i64
fn SmallIntegerSingletonFactory__m_getAtNoThrow_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    if (jt (jb ((ji ((deref l_index) + (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this))) > (ji ((jr_alen (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this)) - 1:i64)))))
        return (jr_aget (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (ji (-1:i64 + (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this))))
    return (jr_aget (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (ji ((deref l_index) + (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this))))
# jsig SmallIntegerSingletonFactory__m_createInstance_1__pI i64 i64 -> i64
fn SmallIntegerSingletonFactory__m_createInstance_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_integer : i64 = (jm_getAt_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_integer) == 0:i64)))
        l_integer = (Integer__new_1 (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_integer)
# jsig SmallIntegerSingletonFactory__m_getString_1__pI i64 i64 -> i64
fn SmallIntegerSingletonFactory__m_getString_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_i : i64 = (ji ((deref l_index) + (SmallIntegerSingletonFactory__uget_NEGATIVE_MAX this)))
    if (jt (jb ((jr_aget (SmallIntegerSingletonFactory__uget_STRING_ARRAY this) (deref l_i)) == 0:i64)))
        (jr_aset (SmallIntegerSingletonFactory__uget_STRING_ARRAY this) (deref l_i) (jm_toString_0 (jr_aget (SmallIntegerSingletonFactory__uget_INTEGER_ARRAY this) (deref l_i))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jr_aget (SmallIntegerSingletonFactory__uget_STRING_ARRAY this) (deref l_i))

