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
# jpackage org.allbinary.media.image.search
# jclass ImageComparisonSearchResultsEvent extends AllBinaryEventObject
# jfield ImageComparisonSearchResultsEvent imageComparisonSearch
global ImageComparisonSearchResultsEvent__sinit = 0:i64
# jsig ImageComparisonSearchResultsEvent__clinit -> i64
fn ImageComparisonSearchResultsEvent__clinit ()
    returning i64
    if ((deref ImageComparisonSearchResultsEvent__sinit) != 0:i64)
        return 0:i64
    ImageComparisonSearchResultsEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig ImageComparisonSearchResultsEvent__initFields i64 -> i64
fn ImageComparisonSearchResultsEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageComparisonSearchResultsEvent__init_2 i64 i64 i64 -> i64
fn ImageComparisonSearchResultsEvent__init_2 (this p_anyType p_imageComparisonSearch)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_imageComparisonSearch = (jI p_imageComparisonSearch)
    local l_anyType : i64 = p_anyType
    local l_imageComparisonSearch : i64 = p_imageComparisonSearch
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonSearchResultsEvent__initFields this)
    (jm_setImageComparisonSearch_1__hO__xImageComparisonSearch this (deref l_imageComparisonSearch))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageComparisonSearchResultsEvent__new_2 i64 i64 -> i64
fn ImageComparisonSearchResultsEvent__new_2 (p_anyType p_imageComparisonSearch)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_imageComparisonSearch = (jI p_imageComparisonSearch)
    (ImageComparisonSearchResultsEvent__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparisonSearchResultsEvent) (deref jsize_ImageComparisonSearchResultsEvent))
    (ImageComparisonSearchResultsEvent__init_2 (deref this) p_anyType p_imageComparisonSearch)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparisonSearchResultsEvent__m_getImageComparisonSearch_0 i64 -> i64
fn ImageComparisonSearchResultsEvent__m_getImageComparisonSearch_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonSearchResultsEvent__uget_imageComparisonSearch this)
# jsig ImageComparisonSearchResultsEvent__m_setImageComparisonSearch_1__pO__xImageComparisonSearch i64 i64 -> i64
fn ImageComparisonSearchResultsEvent__m_setImageComparisonSearch_1__pO__xImageComparisonSearch (this p_imageComparisonSearch)
    returning i64
    let this = (jI this)
    let p_imageComparisonSearch = (jI p_imageComparisonSearch)
    local l_imageComparisonSearch : i64 = p_imageComparisonSearch
    (ImageComparisonSearchResultsEvent__uset_imageComparisonSearch this (deref l_imageComparisonSearch))
    return 0:i64

