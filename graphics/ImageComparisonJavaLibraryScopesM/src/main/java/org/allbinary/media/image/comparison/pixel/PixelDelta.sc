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
# jpackage org.allbinary.media.image.comparison.pixel
# jclass PixelDelta extends Object implements CacheableInterface
# jfield PixelDelta point colorDelta key
global PixelDelta__sinit = 0:i64
# jsig PixelDelta__clinit -> i64
fn PixelDelta__clinit ()
    returning i64
    if ((deref PixelDelta__sinit) != 0:i64)
        return 0:i64
    PixelDelta__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PixelDelta__initFields i64 -> i64
fn PixelDelta__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PixelDelta__init_2 i64 i64 i64 -> i64
fn PixelDelta__init_2 (this p_point p_colorDelta)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    let p_colorDelta = (jI p_colorDelta)
    local l_point : i64 = p_point
    local l_colorDelta : i64 = p_colorDelta
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PixelDelta__initFields this)
    (jm_setPoint_1__hO__xGPoint this (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColorDelta_1__hO__xColorDelta this (deref l_colorDelta))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PixelDelta__uset_key this (PixelDelta__s_getKey_2__hOO (jm_getPoint_0 this) (jm_getColorDelta_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PixelDelta__new_2 i64 i64 -> i64
fn PixelDelta__new_2 (p_point p_colorDelta)
    returning i64
    let p_point = (jI p_point)
    let p_colorDelta = (jI p_colorDelta)
    (PixelDelta__clinit)
    local this : i64 = (jnew (deref jcid_PixelDelta) (deref jsize_PixelDelta))
    (PixelDelta__init_2 (deref this) p_point p_colorDelta)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PixelDelta__m_getKey_0 i64 -> i64
fn PixelDelta__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (PixelDelta__uget_key this)
# jsig PixelDelta__s_getKey_2__pOO i64 i64 -> i64
fn PixelDelta__s_getKey_2__pOO (p_point p_colorDelta)
    returning i64
    let p_point = (jI p_point)
    let p_colorDelta = (jI p_colorDelta)
    (PixelDelta__clinit)
    local l_point : i64 = p_point
    local l_colorDelta : i64 = p_colorDelta
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (StringMaker__new_0) (jm_hashCode_1__hO__xGPoint (TsUtil__s_getInstance_0) (deref l_point))) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (jm_toString_0 (jm_getKey_0 (deref l_colorDelta)))))
# jsig PixelDelta__m_getPoint_0 i64 -> i64
fn PixelDelta__m_getPoint_0 (this)
    returning i64
    let this = (jI this)
    return (PixelDelta__uget_point this)
# jsig PixelDelta__m_setPoint_1__pO__xGPoint i64 i64 -> i64
fn PixelDelta__m_setPoint_1__pO__xGPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (PixelDelta__uset_point this (deref l_point))
    return 0:i64
# jsig PixelDelta__m_getColorDelta_0 i64 -> i64
fn PixelDelta__m_getColorDelta_0 (this)
    returning i64
    let this = (jI this)
    return (PixelDelta__uget_colorDelta this)
# jsig PixelDelta__m_setColorDelta_1__pO__xColorDelta i64 i64 -> i64
fn PixelDelta__m_setColorDelta_1__pO__xColorDelta (this p_colorDelta)
    returning i64
    let this = (jI this)
    let p_colorDelta = (jI p_colorDelta)
    local l_colorDelta : i64 = p_colorDelta
    (PixelDelta__uset_colorDelta this (deref l_colorDelta))
    return 0:i64
# jsig PixelDelta__m_toString_0 i64 -> i64
fn PixelDelta__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "PixelDelta: Point: ")) (jm_toString_0 (PixelDelta__uget_point this))) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jm_toString_0 (PixelDelta__uget_colorDelta this))))

