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
# jpackage org.allbinary.graphics
# jclass GPoint extends Object
# jfield GPoint x y z
global GPoint__sinit = 0:i64
global GPoint__sv_POINT_LABEL = 0:i64
# jsig GPoint__sget_POINT_LABEL -> i64
fn GPoint__sget_POINT_LABEL ()
    returning i64
    (GPoint__clinit)
    return (deref GPoint__sv_POINT_LABEL)
# jsig GPoint__sset_POINT_LABEL i64 -> i64
fn GPoint__sset_POINT_LABEL (v)
    returning i64
    let v = (jI v)
    (GPoint__clinit)
    GPoint__sv_POINT_LABEL = v
    return v
# jsig GPoint__clinit -> i64
fn GPoint__clinit ()
    returning i64
    if ((deref GPoint__sinit) != 0:i64)
        return 0:i64
    GPoint__sinit = 1:i64
    (Object__clinit)
    GPoint__sv_POINT_LABEL = (jr_str "Point: ")
    return 0:i64
# jsig GPoint__initFields i64 -> i64
fn GPoint__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GPoint__s_getInstance_1__pO i64 -> i64
fn GPoint__s_getInstance_1__pO (p_point)
    returning i64
    let p_point = (jI p_point)
    (GPoint__clinit)
    local l_point : i64 = p_point
    return (GPoint__new_3 (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)) (jm_getZ_0 (deref l_point)))
# jsig GPoint__init_3 i64 i64 i64 i64 -> i64
fn GPoint__init_3 (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GPoint__initFields this)
    (GPoint__uset_x this (deref l_x))
    (GPoint__uset_y this (deref l_y))
    (GPoint__uset_z this (deref l_z))
    return 0:i64
# jsig GPoint__new_3 i64 i64 i64 -> i64
fn GPoint__new_3 (p_x p_y p_z)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    (GPoint__clinit)
    local this : i64 = (jnew (deref jcid_GPoint) (deref jsize_GPoint))
    (GPoint__init_3 (deref this) p_x p_y p_z)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GPoint__m_getX_0 i64 -> i64
fn GPoint__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (GPoint__uget_x this)
# jsig GPoint__m_getY_0 i64 -> i64
fn GPoint__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (GPoint__uget_y this)
# jsig GPoint__m_getZ_0 i64 -> i64
fn GPoint__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (GPoint__uget_z this)
# jsig GPoint__m_getRawX_0 i64 -> i64
fn GPoint__m_getRawX_0 (this)
    returning i64
    let this = (jI this)
    return (GPoint__uget_x this)
# jsig GPoint__m_getRawY_0 i64 -> i64
fn GPoint__m_getRawY_0 (this)
    returning i64
    let this = (jI this)
    return (GPoint__uget_y this)
# jsig GPoint__m_getRawZ_0 i64 -> i64
fn GPoint__m_getRawZ_0 (this)
    returning i64
    let this = (jI this)
    return (GPoint__uget_z this)
# jsig GPoint__m_toString_0 i64 -> i64
fn GPoint__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (GPoint__s_toStringStatic_3__hIII (jm_getX_0 this) (jm_getY_0 this) (jm_getZ_0 this))
# jsig GPoint__s_toStringStatic_3__pIII i64 i64 i64 -> i64
fn GPoint__s_toStringStatic_3__pIII (p_x p_y p_z)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    (GPoint__clinit)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_positionStrings : i64 = (PositionStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GPoint__sget_POINT_LABEL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_X_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Y_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Z_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

