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
# jclass ColorAverage extends Object
# jfield ColorAverage avgRed avgGreen avgBlue
global ColorAverage__sinit = 0:i64
# jsig ColorAverage__clinit -> i64
fn ColorAverage__clinit ()
    returning i64
    if ((deref ColorAverage__sinit) != 0:i64)
        return 0:i64
    ColorAverage__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ColorAverage__initFields i64 -> i64
fn ColorAverage__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorAverage__init_0 i64 -> i64
fn ColorAverage__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAverage__initFields this)
    (jm_setAvgRed_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAvgGreen_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAvgBlue_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorAverage__new_0 -> i64
fn ColorAverage__new_0 ()
    returning i64
    (ColorAverage__clinit)
    local this : i64 = (jnew (deref jcid_ColorAverage) (deref jsize_ColorAverage))
    (ColorAverage__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAverage__m_toString_0 i64 -> i64
fn ColorAverage__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getAvgRed(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendfloat_1__hD (deref l_stringBuffer) (jm_getAvgRed_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getAvgRed(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendfloat_1__hD (deref l_stringBuffer) (jm_getAvgRed_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "getAvgGreen(): "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendfloat_1__hD (deref l_stringBuffer) (jm_getAvgGreen_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig ColorAverage__m_getAvgRed_0 i64 -> i64
fn ColorAverage__m_getAvgRed_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAverage__uget_avgRed this)
# jsig ColorAverage__m_setAvgRed_1__pD i64 i64 -> i64
fn ColorAverage__m_setAvgRed_1__pD (this p_avgRed)
    returning i64
    let this = (jI this)
    let p_avgRed = (jI p_avgRed)
    local l_avgRed : i64 = p_avgRed
    (ColorAverage__uset_avgRed this (deref l_avgRed))
    return 0:i64
# jsig ColorAverage__m_getAvgGreen_0 i64 -> i64
fn ColorAverage__m_getAvgGreen_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAverage__uget_avgGreen this)
# jsig ColorAverage__m_setAvgGreen_1__pD i64 i64 -> i64
fn ColorAverage__m_setAvgGreen_1__pD (this p_avgGreen)
    returning i64
    let this = (jI this)
    let p_avgGreen = (jI p_avgGreen)
    local l_avgGreen : i64 = p_avgGreen
    (ColorAverage__uset_avgGreen this (deref l_avgGreen))
    return 0:i64
# jsig ColorAverage__m_getAvgBlue_0 i64 -> i64
fn ColorAverage__m_getAvgBlue_0 (this)
    returning i64
    let this = (jI this)
    return (ColorAverage__uget_avgBlue this)
# jsig ColorAverage__m_setAvgBlue_1__pD i64 i64 -> i64
fn ColorAverage__m_setAvgBlue_1__pD (this p_avgBlue)
    returning i64
    let this = (jI this)
    let p_avgBlue = (jI p_avgBlue)
    local l_avgBlue : i64 = p_avgBlue
    (ColorAverage__uset_avgBlue this (deref l_avgBlue))
    return 0:i64

