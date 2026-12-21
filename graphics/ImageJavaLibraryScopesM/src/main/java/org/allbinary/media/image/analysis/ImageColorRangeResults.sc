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
# jclass ImageColorRangeResults extends Object
# jfield ImageColorRangeResults colorRangeInterface matchingPixelsChecked totalPixelsChecked
global ImageColorRangeResults__sinit = 0:i64
# jsig ImageColorRangeResults__clinit -> i64
fn ImageColorRangeResults__clinit ()
    returning i64
    if ((deref ImageColorRangeResults__sinit) != 0:i64)
        return 0:i64
    ImageColorRangeResults__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageColorRangeResults__initFields i64 -> i64
fn ImageColorRangeResults__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageColorRangeResults__init_0 i64 -> i64
fn ImageColorRangeResults__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageColorRangeResults__initFields this)
    (jm_setColorRangeInterface_1__hO__xColorRangeInterface this (ColorRange__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageColorRangeResults__new_0 -> i64
fn ImageColorRangeResults__new_0 ()
    returning i64
    (ImageColorRangeResults__clinit)
    local this : i64 = (jnew (deref jcid_ImageColorRangeResults) (deref jsize_ImageColorRangeResults))
    (ImageColorRangeResults__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageColorRangeResults__m_getColorRangeInterface_0 i64 -> i64
fn ImageColorRangeResults__m_getColorRangeInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ImageColorRangeResults__uget_colorRangeInterface this)
# jsig ImageColorRangeResults__m_setColorRangeInterface_1__pO__xColorRangeInterface i64 i64 -> i64
fn ImageColorRangeResults__m_setColorRangeInterface_1__pO__xColorRangeInterface (this p_colorRangeInterface)
    returning i64
    let this = (jI this)
    let p_colorRangeInterface = (jI p_colorRangeInterface)
    local l_colorRangeInterface : i64 = p_colorRangeInterface
    (ImageColorRangeResults__uset_colorRangeInterface this (deref l_colorRangeInterface))
    return 0:i64
# jsig ImageColorRangeResults__m_getMatchingPixelsChecked_0 i64 -> i64
fn ImageColorRangeResults__m_getMatchingPixelsChecked_0 (this)
    returning i64
    let this = (jI this)
    return (ImageColorRangeResults__uget_matchingPixelsChecked this)
# jsig ImageColorRangeResults__m_setMatchingPixelsChecked_1__pL i64 i64 -> i64
fn ImageColorRangeResults__m_setMatchingPixelsChecked_1__pL (this p_matchingPixelsChecked)
    returning i64
    let this = (jI this)
    let p_matchingPixelsChecked = (jI p_matchingPixelsChecked)
    local l_matchingPixelsChecked : i64 = p_matchingPixelsChecked
    (ImageColorRangeResults__uset_matchingPixelsChecked this (deref l_matchingPixelsChecked))
    return 0:i64
# jsig ImageColorRangeResults__m_addMatchingPixelsChecked_0 i64 -> i64
fn ImageColorRangeResults__m_addMatchingPixelsChecked_0 (this)
    returning i64
    let this = (jI this)
    (ImageColorRangeResults__uset_matchingPixelsChecked this (jladd (ImageColorRangeResults__uget_matchingPixelsChecked this) 1:i64))
    return 0:i64
# jsig ImageColorRangeResults__m_getTotalPixelsChecked_0 i64 -> i64
fn ImageColorRangeResults__m_getTotalPixelsChecked_0 (this)
    returning i64
    let this = (jI this)
    return (ImageColorRangeResults__uget_totalPixelsChecked this)
# jsig ImageColorRangeResults__m_addTotalPixelsChecked_0 i64 -> i64
fn ImageColorRangeResults__m_addTotalPixelsChecked_0 (this)
    returning i64
    let this = (jI this)
    (ImageColorRangeResults__uset_totalPixelsChecked this (jladd (ImageColorRangeResults__uget_totalPixelsChecked this) 1:i64))
    return 0:i64
# jsig ImageColorRangeResults__m_setTotalPixelsChecked_1__pL i64 i64 -> i64
fn ImageColorRangeResults__m_setTotalPixelsChecked_1__pL (this p_totalPixelsChecked)
    returning i64
    let this = (jI this)
    let p_totalPixelsChecked = (jI p_totalPixelsChecked)
    local l_totalPixelsChecked : i64 = p_totalPixelsChecked
    (ImageColorRangeResults__uset_totalPixelsChecked this (deref l_totalPixelsChecked))
    return 0:i64
# jsig ImageColorRangeResults__m_getPercent_0 i64 -> i64
fn ImageColorRangeResults__m_getPercent_0 (this)
    returning i64
    let this = (jI this)
    return (jd2f (jd ((jf (jd2f (jl2d (jm_getMatchingPixelsChecked_0 this)))) / (jf (jd2f (jl2d (jm_getTotalPixelsChecked_0 this)))))))

