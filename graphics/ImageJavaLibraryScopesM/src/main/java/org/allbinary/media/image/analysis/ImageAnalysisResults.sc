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
# jclass ImageAnalysisResults extends Object
# jfield ImageAnalysisResults imageColorRangeResults imageColorResults averageAmbientLevel
global ImageAnalysisResults__sinit = 0:i64
# jsig ImageAnalysisResults__clinit -> i64
fn ImageAnalysisResults__clinit ()
    returning i64
    if ((deref ImageAnalysisResults__sinit) != 0:i64)
        return 0:i64
    ImageAnalysisResults__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageAnalysisResults__initFields i64 -> i64
fn ImageAnalysisResults__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageAnalysisResults__init_0 i64 -> i64
fn ImageAnalysisResults__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResults__initFields this)
    (ImageAnalysisResults__uset_imageColorRangeResults this (ImageColorRangeResults__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnalysisResults__uset_imageColorResults this (ImageColorResults__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnalysisResults__new_0 -> i64
fn ImageAnalysisResults__new_0 ()
    returning i64
    (ImageAnalysisResults__clinit)
    local this : i64 = (jnew (deref jcid_ImageAnalysisResults) (deref jsize_ImageAnalysisResults))
    (ImageAnalysisResults__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageAnalysisResults__m_getImageColorRangeResults_0 i64 -> i64
fn ImageAnalysisResults__m_getImageColorRangeResults_0 (this)
    returning i64
    let this = (jI this)
    return (ImageAnalysisResults__uget_imageColorRangeResults this)
# jsig ImageAnalysisResults__m_setImageColorRangeResults_1__pO__xImageColorRangeResults i64 i64 -> i64
fn ImageAnalysisResults__m_setImageColorRangeResults_1__pO__xImageColorRangeResults (this p_imageColorRangeResults)
    returning i64
    let this = (jI this)
    let p_imageColorRangeResults = (jI p_imageColorRangeResults)
    local l_imageColorRangeResults : i64 = p_imageColorRangeResults
    (ImageAnalysisResults__uset_imageColorRangeResults this (deref l_imageColorRangeResults))
    return 0:i64
# jsig ImageAnalysisResults__m_getAverageAmbientLevel_0 i64 -> i64
fn ImageAnalysisResults__m_getAverageAmbientLevel_0 (this)
    returning i64
    let this = (jI this)
    return (ImageAnalysisResults__uget_averageAmbientLevel this)
# jsig ImageAnalysisResults__m_setAverageAmbientLevel_1__pD i64 i64 -> i64
fn ImageAnalysisResults__m_setAverageAmbientLevel_1__pD (this p_averageAmbientLevel)
    returning i64
    let this = (jI this)
    let p_averageAmbientLevel = (jI p_averageAmbientLevel)
    local l_averageAmbientLevel : i64 = p_averageAmbientLevel
    (ImageAnalysisResults__uset_averageAmbientLevel this (deref l_averageAmbientLevel))
    return 0:i64
# jsig ImageAnalysisResults__m_getImageColorResults_0 i64 -> i64
fn ImageAnalysisResults__m_getImageColorResults_0 (this)
    returning i64
    let this = (jI this)
    return (ImageAnalysisResults__uget_imageColorResults this)
# jsig ImageAnalysisResults__m_setImageColorResults_1__pO__xImageColorResults i64 i64 -> i64
fn ImageAnalysisResults__m_setImageColorResults_1__pO__xImageColorResults (this p_imageColorResults)
    returning i64
    let this = (jI this)
    let p_imageColorResults = (jI p_imageColorResults)
    local l_imageColorResults : i64 = p_imageColorResults
    (ImageAnalysisResults__uset_imageColorResults this (deref l_imageColorResults))
    return 0:i64

