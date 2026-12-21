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
# jclass Points extends Object implements PointsInterface
# jfield Points pointVector
global Points__sinit = 0:i64
# jsig Points__clinit -> i64
fn Points__clinit ()
    returning i64
    if ((deref Points__sinit) != 0:i64)
        return 0:i64
    Points__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Points__initFields i64 -> i64
fn Points__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Points__init_0 i64 -> i64
fn Points__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Points__initFields this)
    (Points__uset_pointVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Points__new_0 -> i64
fn Points__new_0 ()
    returning i64
    (Points__clinit)
    local this : i64 = (jnew (deref jcid_Points) (deref jsize_Points))
    (Points__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Points__m_init_0 i64 -> i64
fn Points__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (Points__uget_pointVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Points__m_getPoints_0 i64 -> i64
fn Points__m_getPoints_0 (this)
    returning i64
    let this = (jI this)
    return (Points__uget_pointVector this)
# jsig Points__m_addPoints_1__pO__xBasicArrayList i64 i64 -> i64
fn Points__m_addPoints_1__pO__xBasicArrayList (this p_vector)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    local l_vector : i64 = p_vector
    (jm_addAll2_1__hO__xBasicArrayList (Points__uget_pointVector this) (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Points__m_isValid_0 i64 -> i64
fn Points__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_size_0 (Points__uget_pointVector this)) > 1:i64)))
        return 1:i64
    else
        return 0:i64
# jsig Points__m_getSize_0 i64 -> i64
fn Points__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (Points__uget_pointVector this))

