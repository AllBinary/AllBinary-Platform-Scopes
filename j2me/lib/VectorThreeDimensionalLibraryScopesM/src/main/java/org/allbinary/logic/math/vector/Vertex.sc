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
# jpackage org.allbinary.logic.math.vector
# jclass Vertex extends Object
# jfield Vertex x y z
global Vertex__sinit = 0:i64
# jsig Vertex__clinit -> i64
fn Vertex__clinit ()
    returning i64
    if ((deref Vertex__sinit) != 0:i64)
        return 0:i64
    Vertex__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Vertex__initFields i64 -> i64
fn Vertex__initFields (this)
    returning i64
    let this = (jI this)
    (Vertex__uset_x this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Vertex__uset_y this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Vertex__uset_z this (BasicDecimal__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Vertex__init_0 i64 -> i64
fn Vertex__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Vertex__initFields this)
    return 0:i64
# jsig Vertex__new_0 -> i64
fn Vertex__new_0 ()
    returning i64
    (Vertex__clinit)
    local this : i64 = (jnew (deref jcid_Vertex) (deref jsize_Vertex))
    (Vertex__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Vertex__m_toString_0 i64 -> i64
fn Vertex__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_positionStrings : i64 = (PositionStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_X_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Vertex__uget_x this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Y_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Vertex__uget_y this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Z_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Vertex__uget_z this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

