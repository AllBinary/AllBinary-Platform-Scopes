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
# jpackage org.allbinary.media.image.comparison
# jclass ImageComparisonResultsEvent extends AllBinaryEventObject
# jfield ImageComparisonResultsEvent imageComparisonResult
global ImageComparisonResultsEvent__sinit = 0:i64
# jsig ImageComparisonResultsEvent__clinit -> i64
fn ImageComparisonResultsEvent__clinit ()
    returning i64
    if ((deref ImageComparisonResultsEvent__sinit) != 0:i64)
        return 0:i64
    ImageComparisonResultsEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig ImageComparisonResultsEvent__initFields i64 -> i64
fn ImageComparisonResultsEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageComparisonResultsEvent__init_2 i64 i64 i64 -> i64
fn ImageComparisonResultsEvent__init_2 (this p_anyType p_imageComparisonInfo)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_imageComparisonInfo = (jI p_imageComparisonInfo)
    local l_anyType : i64 = p_anyType
    local l_imageComparisonInfo : i64 = p_imageComparisonInfo
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResultsEvent__initFields this)
    (jm_setImageComparisonResult_1__hO__xImageComparisonResult this (deref l_imageComparisonInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonResultsEvent__new_2 i64 i64 -> i64
fn ImageComparisonResultsEvent__new_2 (p_anyType p_imageComparisonInfo)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_imageComparisonInfo = (jI p_imageComparisonInfo)
    (ImageComparisonResultsEvent__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparisonResultsEvent) (deref jsize_ImageComparisonResultsEvent))
    (ImageComparisonResultsEvent__init_2 (deref this) p_anyType p_imageComparisonInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparisonResultsEvent__m_getImageComparisonResult_0 i64 -> i64
fn ImageComparisonResultsEvent__m_getImageComparisonResult_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResultsEvent__uget_imageComparisonResult this)
# jsig ImageComparisonResultsEvent__m_setImageComparisonResult_1__pO__xImageComparisonResult i64 i64 -> i64
fn ImageComparisonResultsEvent__m_setImageComparisonResult_1__pO__xImageComparisonResult (this p_imageComparisonResult)
    returning i64
    let this = (jI this)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    local l_imageComparisonResult : i64 = p_imageComparisonResult
    (ImageComparisonResultsEvent__uset_imageComparisonResult this (deref l_imageComparisonResult))
    return 0:i64

