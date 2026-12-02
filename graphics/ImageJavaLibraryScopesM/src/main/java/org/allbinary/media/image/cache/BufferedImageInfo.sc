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
# jpackage org.allbinary.media.image.cache
# jclass BufferedImageInfo extends Object
# jfield BufferedImageInfo width height type
global BufferedImageInfo__sinit = 0:i64
# jsig BufferedImageInfo__clinit -> i64
fn BufferedImageInfo__clinit ()
    returning i64
    if ((deref BufferedImageInfo__sinit) != 0:i64)
        return 0:i64
    BufferedImageInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BufferedImageInfo__initFields i64 -> i64
fn BufferedImageInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedImageInfo__init_3 i64 i64 i64 i64 -> i64
fn BufferedImageInfo__init_3 (this p_width p_height p_type)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_type = (jI p_type)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_type : i64 = p_type
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedImageInfo__initFields this)
    (BufferedImageInfo__uset_width this (deref l_width))
    (BufferedImageInfo__uset_height this (deref l_height))
    (BufferedImageInfo__uset_type this (deref l_type))
    return 0:i64
# jsig BufferedImageInfo__new_3 i64 i64 i64 -> i64
fn BufferedImageInfo__new_3 (p_width p_height p_type)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_type = (jI p_type)
    (BufferedImageInfo__clinit)
    local this : i64 = (jnew (deref jcid_BufferedImageInfo) (deref jsize_BufferedImageInfo))
    (BufferedImageInfo__init_3 (deref this) p_width p_height p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedImageInfo__m_getWidth_0 i64 -> i64
fn BufferedImageInfo__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageInfo__uget_width this)
# jsig BufferedImageInfo__m_setWidth_1__pI i64 i64 -> i64
fn BufferedImageInfo__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (BufferedImageInfo__uset_width this (deref l_width))
    return 0:i64
# jsig BufferedImageInfo__m_getHeight_0 i64 -> i64
fn BufferedImageInfo__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageInfo__uget_height this)
# jsig BufferedImageInfo__m_setHeight_1__pI i64 i64 -> i64
fn BufferedImageInfo__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (BufferedImageInfo__uset_height this (deref l_height))
    return 0:i64
# jsig BufferedImageInfo__m_getType_0 i64 -> i64
fn BufferedImageInfo__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageInfo__uget_type this)
# jsig BufferedImageInfo__m_setType_1__pI i64 i64 -> i64
fn BufferedImageInfo__m_setType_1__pI (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    (BufferedImageInfo__uset_type this (deref l_type))
    return 0:i64
# jsig BufferedImageInfo__m_toString_0 i64 -> i64
fn BufferedImageInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "BufferedImageInfo -"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getWidth_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getHeight_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Type: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getType_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

