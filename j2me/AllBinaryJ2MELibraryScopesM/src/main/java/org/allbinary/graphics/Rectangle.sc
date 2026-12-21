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
# jclass Rectangle extends Object
# jfield Rectangle point width height
global Rectangle__sinit = 0:i64
# jsig Rectangle__clinit -> i64
fn Rectangle__clinit ()
    returning i64
    if ((deref Rectangle__sinit) != 0:i64)
        return 0:i64
    Rectangle__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Rectangle__initFields i64 -> i64
fn Rectangle__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Rectangle__init_3 i64 i64 i64 i64 -> i64
fn Rectangle__init_3 (this p_point p_width p_height)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_point : i64 = p_point
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Rectangle__initFields this)
    (Rectangle__uset_point this (deref l_point))
    (Rectangle__uset_width this (deref l_width))
    (Rectangle__uset_height this (deref l_height))
    return 0:i64
# jsig Rectangle__new_3 i64 i64 i64 -> i64
fn Rectangle__new_3 (p_point p_width p_height)
    returning i64
    let p_point = (jI p_point)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (Rectangle__clinit)
    local this : i64 = (jnew (deref jcid_Rectangle) (deref jsize_Rectangle))
    (Rectangle__init_3 (deref this) p_point p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Rectangle__m_getPoint_0 i64 -> i64
fn Rectangle__m_getPoint_0 (this)
    returning i64
    let this = (jI this)
    return (Rectangle__uget_point this)
# jsig Rectangle__m_setPoint_1__pO__xGPoint i64 i64 -> i64
fn Rectangle__m_setPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (Rectangle__uset_point this (deref l_point))
    return 0:i64
# jsig Rectangle__m_getMaxX_0 i64 -> i64
fn Rectangle__m_getMaxX_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getX_0 (Rectangle__uget_point this)) + (Rectangle__uget_width this)))
# jsig Rectangle__m_getMaxY_0 i64 -> i64
fn Rectangle__m_getMaxY_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getY_0 (Rectangle__uget_point this)) + (Rectangle__uget_height this)))
# jsig Rectangle__m_getWidth_0 i64 -> i64
fn Rectangle__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (Rectangle__uget_width this)
# jsig Rectangle__m_setWidth_1__pI i64 i64 -> i64
fn Rectangle__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (Rectangle__uset_width this (deref l_width))
    return 0:i64
# jsig Rectangle__m_getHeight_0 i64 -> i64
fn Rectangle__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (Rectangle__uget_height this)
# jsig Rectangle__m_setHeight_1__pI i64 i64 -> i64
fn Rectangle__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (Rectangle__uset_height this (deref l_height))
    return 0:i64
# jsig Rectangle__m_toString_0 i64 -> i64
fn Rectangle__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getPoint_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getWidth_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getHeight_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " MaxX: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMaxX_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " MaxY: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMaxY_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

