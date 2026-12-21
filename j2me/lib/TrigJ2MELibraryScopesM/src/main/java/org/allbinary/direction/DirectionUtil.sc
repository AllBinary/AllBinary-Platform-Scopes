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
# jpackage org.allbinary.direction
# jclass DirectionUtil extends Object
# jfield DirectionUtil directionArray directionArray2
global DirectionUtil__sinit = 0:i64
global DirectionUtil__sv_instance = 0:i64
# jsig DirectionUtil__sget_instance -> i64
fn DirectionUtil__sget_instance ()
    returning i64
    (DirectionUtil__clinit)
    return (deref DirectionUtil__sv_instance)
# jsig DirectionUtil__sset_instance i64 -> i64
fn DirectionUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (DirectionUtil__clinit)
    DirectionUtil__sv_instance = v
    return v
# jsig DirectionUtil__clinit -> i64
fn DirectionUtil__clinit ()
    returning i64
    if ((deref DirectionUtil__sinit) != 0:i64)
        return 0:i64
    DirectionUtil__sinit = 1:i64
    (Object__clinit)
    DirectionUtil__sv_instance = (DirectionUtil__new_0)
    return 0:i64
# jsig DirectionUtil__initFields i64 -> i64
fn DirectionUtil__initFields (this)
    returning i64
    let this = (jI this)
    (DirectionUtil__uset_directionArray this (jr_newArray 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionUtil__uset_directionArray2 this (jr_newArray 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectionUtil__s_getInstance_0 -> i64
fn DirectionUtil__s_getInstance_0 ()
    returning i64
    (DirectionUtil__clinit)
    return (DirectionUtil__sget_instance)
# jsig DirectionUtil__init_0 i64 -> i64
fn DirectionUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionUtil__initFields this)
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_directionFactory : i64 = (DirectionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray this) (jm_getValue_0 (jgetf_LEFT (deref l_directionFactory))) (jgetf_LEFT (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray this) (jm_getValue_0 (jgetf_RIGHT (deref l_directionFactory))) (jgetf_RIGHT (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray this) (jm_getValue_0 (jgetf_UP (deref l_directionFactory))) (jgetf_UP (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray this) (jm_getValue_0 (jgetf_DOWN (deref l_directionFactory))) (jgetf_DOWN (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray2 this) (jm_getValue_0 (jgetf_LEFT (deref l_directionFactory))) (jgetf_LEFT (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray2 this) (jm_getValue_0 (jgetf_RIGHT (deref l_directionFactory))) (jgetf_RIGHT (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray2 this) (jm_getValue_0 (jgetf_UP (deref l_directionFactory))) (jgetf_UP (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DirectionUtil__uget_directionArray2 this) (jm_getValue_0 (jgetf_DOWN (deref l_directionFactory))) (jgetf_DOWN (deref l_angleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectionUtil__new_0 -> i64
fn DirectionUtil__new_0 ()
    returning i64
    (DirectionUtil__clinit)
    local this : i64 = (jnew (deref jcid_DirectionUtil) (deref jsize_DirectionUtil))
    (DirectionUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectionUtil__m_getAngle_1__pO__xDirection i64 i64 -> i64
fn DirectionUtil__m_getAngle_1__pO__xDirection (this p_direction)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    local l_direction : i64 = p_direction
    return (jr_aget (DirectionUtil__uget_directionArray2 this) (jm_getValue_0 (deref l_direction)))
# jsig DirectionUtil__m_getFrameAngle_1__pO__xDirection i64 i64 -> i64
fn DirectionUtil__m_getFrameAngle_1__pO__xDirection (this p_direction)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    local l_direction : i64 = p_direction
    return (jr_aget (DirectionUtil__uget_directionArray this) (jm_getValue_0 (deref l_direction)))

