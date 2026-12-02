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
# jpackage org.allbinary.input.automation
# jclass PointHelper extends Object
global PointHelper__sinit = 0:i64
global PointHelper__sv_two = 0:i64
# jsig PointHelper__sget_two -> i64
fn PointHelper__sget_two ()
    returning i64
    (PointHelper__clinit)
    return (deref PointHelper__sv_two)
# jsig PointHelper__sset_two i64 -> i64
fn PointHelper__sset_two (v)
    returning i64
    let v = (jI v)
    (PointHelper__clinit)
    PointHelper__sv_two = v
    return v
# jsig PointHelper__clinit -> i64
fn PointHelper__clinit ()
    returning i64
    if ((deref PointHelper__sinit) != 0:i64)
        return 0:i64
    PointHelper__sinit = 1:i64
    (Object__clinit)
    PointHelper__sv_two = (jd 2.0:f64)
    return 0:i64
# jsig PointHelper__initFields i64 -> i64
fn PointHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PointHelper__init_0 i64 -> i64
fn PointHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PointHelper__initFields this)
    return 0:i64
# jsig PointHelper__new_0 -> i64
fn PointHelper__new_0 ()
    returning i64
    (PointHelper__clinit)
    local this : i64 = (jnew (deref jcid_PointHelper) (deref jsize_PointHelper))
    (PointHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PointHelper__s_getCenterPoint_1__pO i64 -> i64
fn PointHelper__s_getCenterPoint_1__pO (p_rectangle)
    returning i64
    let p_rectangle = (jI p_rectangle)
    (PointHelper__clinit)
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = (jd ((jf (jl2d (jm_getX_0 (deref l_rectangle)))) + (jf (jd ((jf (jl2d (jm_getWidth_0 (deref l_rectangle)))) / (jf (PointHelper__sget_two)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jd ((jf (jl2d (jm_getY_0 (deref l_rectangle)))) + (jf (jd ((jf (jl2d (jm_getHeight_0 (deref l_rectangle)))) / (jf (PointHelper__sget_two)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PointFactory__s_getInstance_2__hII (jr_d2i (deref l_x)) (jr_d2i (deref l_y)))

