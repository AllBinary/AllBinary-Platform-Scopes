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
# jclass AngleIncrementInfoFactory extends Object
# jfield AngleIncrementInfoFactory angleIncrementInfo
global AngleIncrementInfoFactory__sinit = 0:i64
global AngleIncrementInfoFactory__sv_instance = 0:i64
# jsig AngleIncrementInfoFactory__sget_instance -> i64
fn AngleIncrementInfoFactory__sget_instance ()
    returning i64
    (AngleIncrementInfoFactory__clinit)
    return (deref AngleIncrementInfoFactory__sv_instance)
# jsig AngleIncrementInfoFactory__sset_instance i64 -> i64
fn AngleIncrementInfoFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AngleIncrementInfoFactory__clinit)
    AngleIncrementInfoFactory__sv_instance = v
    return v
# jsig AngleIncrementInfoFactory__clinit -> i64
fn AngleIncrementInfoFactory__clinit ()
    returning i64
    if ((deref AngleIncrementInfoFactory__sinit) != 0:i64)
        return 0:i64
    AngleIncrementInfoFactory__sinit = 1:i64
    (Object__clinit)
    AngleIncrementInfoFactory__sv_instance = (AngleIncrementInfoFactory__new_0)
    return 0:i64
# jsig AngleIncrementInfoFactory__initFields i64 -> i64
fn AngleIncrementInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AngleIncrementInfoFactory__uset_angleIncrementInfo this (jr_newArray (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleIncrementInfoFactory__init_0 i64 -> i64
fn AngleIncrementInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AngleIncrementInfoFactory__initFields this)
# jsig AngleIncrementInfoFactory__new_0 -> i64
fn AngleIncrementInfoFactory__new_0 ()
    returning i64
    (AngleIncrementInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_AngleIncrementInfoFactory) (deref jsize_AngleIncrementInfoFactory))
    (AngleIncrementInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AngleIncrementInfoFactory__s_getInstance_0 -> i64
fn AngleIncrementInfoFactory__s_getInstance_0 ()
    returning i64
    (AngleIncrementInfoFactory__clinit)
    return (AngleIncrementInfoFactory__sget_instance)
# jsig AngleIncrementInfoFactory__m_getAt_1__pI i64 i64 -> i64
fn AngleIncrementInfoFactory__m_getAt_1__pI (this p_angleIncrement)
    returning i64
    let this = (jI this)
    let p_angleIncrement = (jI p_angleIncrement)
    local l_angleIncrement : i64 = p_angleIncrement
    local l_halfAngleIncrement : i64 = (jishr (deref l_angleIncrement) 1:i64)
    local l_angleIncrementInfo : i64 = 0:i64
    local l_angleIncrementInfoCanBeNull : i64 = (jr_aget (AngleIncrementInfoFactory__uget_angleIncrementInfo this) (deref l_halfAngleIncrement))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_angleIncrementInfoCanBeNull) == 0:i64)))
        l_angleIncrementInfo = (AngleIncrementInfo__new_1 (deref l_angleIncrement))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (AngleIncrementInfoFactory__uget_angleIncrementInfo this) (deref l_halfAngleIncrement) (deref l_angleIncrementInfo))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_angleIncrementInfo)
    else
        l_angleIncrementInfo = (deref l_angleIncrementInfoCanBeNull)
        _;
    return (deref l_angleIncrementInfo)

