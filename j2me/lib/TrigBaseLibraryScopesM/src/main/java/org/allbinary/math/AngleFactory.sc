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
# jpackage org.allbinary.math
# jclass AngleFactory extends Object
# jfield AngleFactory logUtil TOTAL_ANGLE QUARTER_TOTAL_ANGLE angleArray NEGATIVE_ONE NOT_ANGLE DOWN UP LEFT RIGHT frameUtil
global AngleFactory__sinit = 0:i64
global AngleFactory__sv_instance = 0:i64
# jsig AngleFactory__sget_instance -> i64
fn AngleFactory__sget_instance ()
    returning i64
    (AngleFactory__clinit)
    return (deref AngleFactory__sv_instance)
# jsig AngleFactory__sset_instance i64 -> i64
fn AngleFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AngleFactory__clinit)
    AngleFactory__sv_instance = v
    return v
# jsig AngleFactory__clinit -> i64
fn AngleFactory__clinit ()
    returning i64
    if ((deref AngleFactory__sinit) != 0:i64)
        return 0:i64
    AngleFactory__sinit = 1:i64
    (Object__clinit)
    AngleFactory__sv_instance = (AngleFactory__new_0)
    return 0:i64
# jsig AngleFactory__initFields i64 -> i64
fn AngleFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AngleFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_TOTAL_ANGLE this 360:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_QUARTER_TOTAL_ANGLE this 90:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_angleArray this (jr_newArray (AngleFactory__uget_TOTAL_ANGLE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_NEGATIVE_ONE this (jr_i16 -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_NOT_ANGLE this (NamedAngle__new_2 (AngleFactory__uget_NEGATIVE_ONE this) (jgetf_EMPTY (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_frameUtil this (FrameUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleFactory__s_getInstance_0 -> i64
fn AngleFactory__s_getInstance_0 ()
    returning i64
    (AngleFactory__clinit)
    return (AngleFactory__sget_instance)
# jsig AngleFactory__init_0 i64 -> i64
fn AngleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__initFields this)
    local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = (jr_i16 (jr_alen (AngleFactory__uget_angleArray this)))
    (AngleFactory__uset_UP this (NamedAngle__new_2 (jr_i16 0:i64) (jgetf_UP (deref l_commonPhoneStrings))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AngleFactory__uget_angleArray this) 0:i64 (AngleFactory__uget_UP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 1:i64
    local jfirst_N68529 : bool = true
    loop ()
        if (not (deref jfirst_N68529))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68529 = false
        if (not (jt (jb ((deref l_index) < 90:i64))))
            break;
        (jr_aset (AngleFactory__uget_angleArray this) (deref l_index) (Angle__new_1 (jr_i16 (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_RIGHT this (NamedAngle__new_2 (jr_i16 90:i64) (jgetf_RIGHT (deref l_commonPhoneStrings))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AngleFactory__uget_angleArray this) 90:i64 (AngleFactory__uget_RIGHT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 91:i64
    local jfirst_N68764 : bool = true
    loop ()
        if (not (deref jfirst_N68764))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68764 = false
        if (not (jt (jb ((deref l_index) < 180:i64))))
            break;
        (jr_aset (AngleFactory__uget_angleArray this) (deref l_index) (Angle__new_1 (jr_i16 (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_DOWN this (NamedAngle__new_2 (jr_i16 180:i64) (jgetf_DOWN (deref l_commonPhoneStrings))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AngleFactory__uget_angleArray this) 180:i64 (AngleFactory__uget_DOWN this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 181:i64
    local jfirst_N68999 : bool = true
    loop ()
        if (not (deref jfirst_N68999))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68999 = false
        if (not (jt (jb ((deref l_index) < 270:i64))))
            break;
        (jr_aset (AngleFactory__uget_angleArray this) (deref l_index) (Angle__new_1 (jr_i16 (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleFactory__uset_LEFT this (NamedAngle__new_2 (jr_i16 270:i64) (jgetf_LEFT (deref l_commonPhoneStrings))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AngleFactory__uget_angleArray this) 270:i64 (AngleFactory__uget_LEFT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 271:i64
    local jfirst_N69234 : bool = true
    loop ()
        if (not (deref jfirst_N69234))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69234 = false
        if (not (jt (jb ((deref l_index) < (deref l_total)))))
            break;
        (jr_aset (AngleFactory__uget_angleArray this) (deref l_index) (Angle__new_1 (jr_i16 (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleFactory__new_0 -> i64
fn AngleFactory__new_0 ()
    returning i64
    (AngleFactory__clinit)
    local this : i64 = (jnew (deref jcid_AngleFactory) (deref jsize_AngleFactory))
    (AngleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AngleFactory__m_getAt_1__pI i64 i64 -> i64
fn AngleFactory__m_getAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_adjustedIndex : i64 = (jm_adjustAngleToFrameAngle_1__hI (AngleFactory__uget_frameUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_aget (AngleFactory__uget_angleArray this) (deref l_adjustedIndex))
# jsig AngleFactory__m_getClosestDirection_1__pI i64 i64 -> i64
fn AngleFactory__m_getClosestDirection_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    if (jt (jb ((jt (jb ((jt (jb ((deref l_angle) >= 315:i64))) and (jt (jb ((deref l_angle) < 360:i64)))))) or (jt (jb ((jt (jb ((deref l_angle) >= 0:i64))) and (jt (jb ((deref l_angle) < 45:i64)))))))))
        return (AngleFactory__uget_UP this)
    else
        if (jt (jb ((jt (jb ((deref l_angle) >= 45:i64))) and (jt (jb ((deref l_angle) < 135:i64))))))
            return (AngleFactory__uget_RIGHT this)
        else
            if (jt (jb ((jt (jb ((deref l_angle) >= 135:i64))) and (jt (jb ((deref l_angle) < 225:i64))))))
                return (AngleFactory__uget_DOWN this)
            else
                if (jt (jb ((jt (jb ((deref l_angle) >= 225:i64))) and (jt (jb ((deref l_angle) < 315:i64))))))
                    return (AngleFactory__uget_LEFT this)
                _;
            _;
        _;
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleFactory__m_getGeneralDirection_0 i64 -> i64
fn AngleFactory__m_getGeneralDirection_0 (this)
    returning i64
    let this = (jI this)
    return (AngleFactory__uget_NOT_ANGLE this)
# jsig AngleFactory__s_main_1__pA i64 -> i64
fn AngleFactory__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (AngleFactory__clinit)
    local l_args : i64 = p_args
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70150 : bool = true
    loop ()
        if (not (deref jfirst_N70150))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70150 = false
        if (not (jt (jb ((deref l_index) < 360:i64))))
            break;
        (jm_append_1__hS (jm_appendshort_1__hI (jm_append_1__hS (jm_appendint_1__hI (deref l_stringMaker) (deref l_index)) (jgetf_FORWARD_SLASH (CommonSeps__s_getInstance_0))) (jm_getValue_0 (jm_getClosestDirection_1__hI (deref l_angleFactory) (deref l_index)))) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (LogUtil__s_getInstance_0) (jm_toString_0 (deref l_stringMaker)) (jr_str "main") (jr_str "main"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

