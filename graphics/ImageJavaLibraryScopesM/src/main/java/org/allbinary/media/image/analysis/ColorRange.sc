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
# jpackage org.allbinary.media.image.analysis
# jclass ColorRange extends Object implements ColorRangeInterface
# jfield ColorRange minRed maxRed minGreen maxGreen minBlue maxBlue
global ColorRange__sinit = 0:i64
# jsig ColorRange__clinit -> i64
fn ColorRange__clinit ()
    returning i64
    if ((deref ColorRange__sinit) != 0:i64)
        return 0:i64
    ColorRange__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ColorRange__initFields i64 -> i64
fn ColorRange__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorRange__init_0 i64 -> i64
fn ColorRange__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorRange__initFields this)
    (ColorRange__uset_minRed this 0:i64)
    (ColorRange__uset_maxRed this 0:i64)
    (ColorRange__uset_minGreen this 0:i64)
    (ColorRange__uset_maxGreen this 0:i64)
    (ColorRange__uset_minBlue this 0:i64)
    (ColorRange__uset_maxBlue this 0:i64)
    return 0:i64
# jsig ColorRange__new_0 -> i64
fn ColorRange__new_0 ()
    returning i64
    (ColorRange__clinit)
    local this : i64 = (jnew (deref jcid_ColorRange) (deref jsize_ColorRange))
    (ColorRange__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorRange__m_getMinRed_0 i64 -> i64
fn ColorRange__m_getMinRed_0 (this)
    returning i64
    let this = (jI this)
    return (ColorRange__uget_minRed this)
# jsig ColorRange__m_setMinRed_1__pI i64 i64 -> i64
fn ColorRange__m_setMinRed_1__pI (this p_minRed)
    returning i64
    let this = (jI this)
    let p_minRed = (jI p_minRed)
    local l_minRed : i64 = p_minRed
    (ColorRange__uset_minRed this (deref l_minRed))
    return 0:i64
# jsig ColorRange__m_getMaxRed_0 i64 -> i64
fn ColorRange__m_getMaxRed_0 (this)
    returning i64
    let this = (jI this)
    return (ColorRange__uget_maxRed this)
# jsig ColorRange__m_setMaxRed_1__pI i64 i64 -> i64
fn ColorRange__m_setMaxRed_1__pI (this p_maxRed)
    returning i64
    let this = (jI this)
    let p_maxRed = (jI p_maxRed)
    local l_maxRed : i64 = p_maxRed
    (ColorRange__uset_maxRed this (deref l_maxRed))
    return 0:i64
# jsig ColorRange__m_getMinGreen_0 i64 -> i64
fn ColorRange__m_getMinGreen_0 (this)
    returning i64
    let this = (jI this)
    return (ColorRange__uget_minGreen this)
# jsig ColorRange__m_setMinGreen_1__pI i64 i64 -> i64
fn ColorRange__m_setMinGreen_1__pI (this p_minGreen)
    returning i64
    let this = (jI this)
    let p_minGreen = (jI p_minGreen)
    local l_minGreen : i64 = p_minGreen
    (ColorRange__uset_minGreen this (deref l_minGreen))
    return 0:i64
# jsig ColorRange__m_getMaxGreen_0 i64 -> i64
fn ColorRange__m_getMaxGreen_0 (this)
    returning i64
    let this = (jI this)
    return (ColorRange__uget_maxGreen this)
# jsig ColorRange__m_setMaxGreen_1__pI i64 i64 -> i64
fn ColorRange__m_setMaxGreen_1__pI (this p_maxGreen)
    returning i64
    let this = (jI this)
    let p_maxGreen = (jI p_maxGreen)
    local l_maxGreen : i64 = p_maxGreen
    (ColorRange__uset_maxGreen this (deref l_maxGreen))
    return 0:i64
# jsig ColorRange__m_getMinBlue_0 i64 -> i64
fn ColorRange__m_getMinBlue_0 (this)
    returning i64
    let this = (jI this)
    return (ColorRange__uget_minBlue this)
# jsig ColorRange__m_setMinBlue_1__pI i64 i64 -> i64
fn ColorRange__m_setMinBlue_1__pI (this p_minBlue)
    returning i64
    let this = (jI this)
    let p_minBlue = (jI p_minBlue)
    local l_minBlue : i64 = p_minBlue
    (ColorRange__uset_minBlue this (deref l_minBlue))
    return 0:i64
# jsig ColorRange__m_getMaxBlue_0 i64 -> i64
fn ColorRange__m_getMaxBlue_0 (this)
    returning i64
    let this = (jI this)
    return (ColorRange__uget_maxBlue this)
# jsig ColorRange__m_setMaxBlue_1__pI i64 i64 -> i64
fn ColorRange__m_setMaxBlue_1__pI (this p_maxBlue)
    returning i64
    let this = (jI this)
    let p_maxBlue = (jI p_maxBlue)
    local l_maxBlue : i64 = p_maxBlue
    (ColorRange__uset_maxBlue this (deref l_maxBlue))
    return 0:i64
# jsig ColorRange__m_isInRange_1__pO__xColor i64 i64 -> i64
fn ColorRange__m_isInRange_1__pO__xColor (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getRed_0 (deref l_color)) >= (jm_getMinRed_0 this)))) and (jt (jb ((jm_getRed_0 (deref l_color)) <= (jm_getMaxRed_0 this))))))) and (jt (jb ((jm_getGreen_0 (deref l_color)) >= (jm_getMinGreen_0 this))))))) and (jt (jb ((jm_getGreen_0 (deref l_color)) <= (jm_getMaxGreen_0 this))))))) and (jt (jb ((jm_getBlue_0 (deref l_color)) >= (jm_getMinBlue_0 this))))))) and (jt (jb ((jm_getBlue_0 (deref l_color)) <= (jm_getMaxBlue_0 this)))))))
        return 1:i64
    else
        return 0:i64
# jsig ColorRange__m_toString_0 i64 -> i64
fn ColorRange__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getMinRed(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMinRed_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getMaxRed(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMaxRed_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getMinGreen(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMinGreen_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getMaxGreen(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMaxGreen_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getMinBlue(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMinGreen_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getMaxBlue(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getMaxBlue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

