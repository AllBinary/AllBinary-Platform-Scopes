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
# jpackage org.allbinary.vector
# jclass PointsUtil extends Object
global PointsUtil__sinit = 0:i64
global PointsUtil__sv_instance = 0:i64
# jsig PointsUtil__sget_instance -> i64
fn PointsUtil__sget_instance ()
    returning i64
    (PointsUtil__clinit)
    return (deref PointsUtil__sv_instance)
# jsig PointsUtil__sset_instance i64 -> i64
fn PointsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PointsUtil__clinit)
    PointsUtil__sv_instance = v
    return v
# jsig PointsUtil__clinit -> i64
fn PointsUtil__clinit ()
    returning i64
    if ((deref PointsUtil__sinit) != 0:i64)
        return 0:i64
    PointsUtil__sinit = 1:i64
    (Object__clinit)
    PointsUtil__sv_instance = (PointsUtil__new_0)
    return 0:i64
# jsig PointsUtil__initFields i64 -> i64
fn PointsUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PointsUtil__init_0 i64 -> i64
fn PointsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PointsUtil__initFields this)
# jsig PointsUtil__new_0 -> i64
fn PointsUtil__new_0 ()
    returning i64
    (PointsUtil__clinit)
    local this : i64 = (jnew (deref jcid_PointsUtil) (deref jsize_PointsUtil))
    (PointsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointsUtil__s_getInstance_0 -> i64
fn PointsUtil__s_getInstance_0 ()
    returning i64
    (PointsUtil__clinit)
    return (PointsUtil__sget_instance)
# jsig PointsUtil__m_adjustXY_3__pAII__xintAAA_int_int i64 i64 i64 i64 -> i64
fn PointsUtil__m_adjustXY_3__pAII__xintAAA_int_int (this p_points p_x p_y)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_points : i64 = p_points
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_size : i64 = (jr_alen (deref l_points))
    local l_newPoints : i64 = (jr_newArray3 (deref l_size) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66026 : bool = true
    loop ()
        if (not (deref jfirst_N66026))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66026 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_size2 : i64 = (jr_alen (jr_aget (deref l_points) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_newPoints) (deref l_index) (jr_newArray2 (deref l_size2) 2:i64))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N66152 : bool = true
        loop ()
            if (not (deref jfirst_N66152))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N66152 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            if (jt (jb ((jr_aget (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_index2)) 0:i64) != 1000:i64)))
                (jr_aset (jr_aget (jr_aget (deref l_newPoints) (deref l_index)) (deref l_index2)) 0:i64 (ji ((jr_aget (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_index2)) 0:i64) + (deref l_x))))
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (jr_aget (jr_aget (deref l_newPoints) (deref l_index)) (deref l_index2)) 1:i64 (ji ((jr_aget (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_index2)) 1:i64) + (deref l_y))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jr_aset (jr_aget (jr_aget (deref l_newPoints) (deref l_index)) (deref l_index2)) 0:i64 1000:i64)
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (jr_aget (jr_aget (deref l_newPoints) (deref l_index)) (deref l_index2)) 1:i64 1000:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newPoints)
# jsig PointsUtil__m_adjust_2__pAI__xintAA_int i64 i64 i64 -> i64
fn PointsUtil__m_adjust_2__pAI__xintAA_int (this p_points p_both)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    let p_both = (jI p_both)
    local l_points : i64 = p_points
    local l_both : i64 = p_both
    return (jm_adjust_3__hAII__xintAA_int_int this (deref l_points) (deref l_both) (deref l_both))
# jsig PointsUtil__m_adjust_3__pAII__xintAA_int_int i64 i64 i64 i64 -> i64
fn PointsUtil__m_adjust_3__pAII__xintAA_int_int (this p_points p_x p_y)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_points : i64 = p_points
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_newPoints : i64 = (jr_newArray2 (jr_alen (deref l_points)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index2 : i64 = 0:i64
    local jfirst_N67001 : bool = true
    loop ()
        if (not (deref jfirst_N67001))
            l_index2 = (ji ((deref l_index2) + 1:i64))
            _;
        jfirst_N67001 = false
        if (not (jt (jb ((deref l_index2) < (jr_alen (deref l_points))))))
            break;
        if (jt (jb ((jr_aget (jr_aget (deref l_points) (deref l_index2)) 0:i64) != 1000:i64)))
            (jr_aset (jr_aget (deref l_newPoints) (deref l_index2)) 0:i64 (ji ((jr_aget (jr_aget (deref l_points) (deref l_index2)) 0:i64) + (deref l_x))))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_newPoints) (deref l_index2)) 1:i64 (ji ((jr_aget (jr_aget (deref l_points) (deref l_index2)) 1:i64) + (deref l_y))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jr_aset (jr_aget (deref l_newPoints) (deref l_index2)) 0:i64 1000:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_newPoints) (deref l_index2)) 1:i64 1000:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newPoints)

