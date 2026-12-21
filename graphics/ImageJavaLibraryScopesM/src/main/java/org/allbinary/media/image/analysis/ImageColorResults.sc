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
# jclass ImageColorResults extends Object
# jfield ImageColorResults colorRange colorAverage
global ImageColorResults__sinit = 0:i64
# jsig ImageColorResults__clinit -> i64
fn ImageColorResults__clinit ()
    returning i64
    if ((deref ImageColorResults__sinit) != 0:i64)
        return 0:i64
    ImageColorResults__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageColorResults__initFields i64 -> i64
fn ImageColorResults__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageColorResults__init_0 i64 -> i64
fn ImageColorResults__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageColorResults__initFields this)
    (jm_setColorRange_1__hO__xColorRange this (ColorRange__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxRed_1__hI (jm_getColorRange_0 this) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxGreen_1__hI (jm_getColorRange_0 this) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxBlue_1__hI (jm_getColorRange_0 this) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinRed_1__hI (jm_getColorRange_0 this) 256:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinGreen_1__hI (jm_getColorRange_0 this) 256:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinBlue_1__hI (jm_getColorRange_0 this) 256:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColorAverage_1__hO__xColorAverage this (ColorAverage__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageColorResults__new_0 -> i64
fn ImageColorResults__new_0 ()
    returning i64
    (ImageColorResults__clinit)
    local this : i64 = (jnew (deref jcid_ImageColorResults) (deref jsize_ImageColorResults))
    (ImageColorResults__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageColorResults__m_getColorRange_0 i64 -> i64
fn ImageColorResults__m_getColorRange_0 (this)
    returning i64
    let this = (jI this)
    return (ImageColorResults__uget_colorRange this)
# jsig ImageColorResults__m_setColorRange_1__pO__xColorRange i64 i64 -> i64
fn ImageColorResults__m_setColorRange_1__pO__xColorRange (this p_colorRange)
    returning i64
    let this = (jI this)
    let p_colorRange = (jI p_colorRange)
    local l_colorRange : i64 = p_colorRange
    (ImageColorResults__uset_colorRange this (deref l_colorRange))
    return 0:i64
# jsig ImageColorResults__m_getColorAverage_0 i64 -> i64
fn ImageColorResults__m_getColorAverage_0 (this)
    returning i64
    let this = (jI this)
    return (ImageColorResults__uget_colorAverage this)
# jsig ImageColorResults__m_setColorAverage_1__pO__xColorAverage i64 i64 -> i64
fn ImageColorResults__m_setColorAverage_1__pO__xColorAverage (this p_colorAverage)
    returning i64
    let this = (jI this)
    let p_colorAverage = (jI p_colorAverage)
    local l_colorAverage : i64 = p_colorAverage
    (ImageColorResults__uset_colorAverage this (deref l_colorAverage))
    return 0:i64

