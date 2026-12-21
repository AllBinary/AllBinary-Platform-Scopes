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
# jpackage org.allbinary.graphics.j2me.workarea.tools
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
# jsig PointsUtil__m_doTransforms_3__pOOO__xBasicArrayList_Double_GPoint i64 i64 i64 i64 -> i64
fn PointsUtil__m_doTransforms_3__pOOO__xBasicArrayList_Double_GPoint (this p_pointVector p_angle p_fulcrumPoint)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    let p_angle = (jI p_angle)
    let p_fulcrumPoint = (jI p_fulcrumPoint)
    local l_pointVector : i64 = p_pointVector
    local l_angle : i64 = p_angle
    local l_fulcrumPoint : i64 = p_fulcrumPoint
    return (jm_getListAtAngle_4__hIIOU (VectorRotationGenerator__s_getInstance_0) (jm_getX_0 (deref l_fulcrumPoint)) (jm_getY_0 (deref l_fulcrumPoint)) (deref l_pointVector) (jm_getAt_1__hI (AngleFactory__s_getInstance_0) (jm_intValue_0 (deref l_angle))))

