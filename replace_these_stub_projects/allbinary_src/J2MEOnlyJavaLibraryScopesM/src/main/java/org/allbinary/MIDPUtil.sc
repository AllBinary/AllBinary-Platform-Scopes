#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2026 AllBinary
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
# jpackage org.allbinary
# jclass MIDPUtil extends Object
global MIDPUtil__sinit = 0:i64
global MIDPUtil__sv_instance = 0:i64
# jsig MIDPUtil__sget_instance -> i64
fn MIDPUtil__sget_instance ()
    returning i64
    (MIDPUtil__clinit)
    return (deref MIDPUtil__sv_instance)
# jsig MIDPUtil__sset_instance i64 -> i64
fn MIDPUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MIDPUtil__clinit)
    MIDPUtil__sv_instance = v
    return v
# jsig MIDPUtil__clinit -> i64
fn MIDPUtil__clinit ()
    returning i64
    if ((deref MIDPUtil__sinit) != 0:i64)
        return 0:i64
    MIDPUtil__sinit = 1:i64
    (Object__clinit)
    MIDPUtil__sv_instance = (MIDPUtil__new_0)
    return 0:i64
# jsig MIDPUtil__initFields i64 -> i64
fn MIDPUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MIDPUtil__init_0 i64 -> i64
fn MIDPUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MIDPUtil__initFields this)
# jsig MIDPUtil__new_0 -> i64
fn MIDPUtil__new_0 ()
    returning i64
    (MIDPUtil__clinit)
    local this : i64 = (jnew (deref jcid_MIDPUtil) (deref jsize_MIDPUtil))
    (MIDPUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MIDPUtil__s_getInstance_0 -> i64
fn MIDPUtil__s_getInstance_0 ()
    returning i64
    (MIDPUtil__clinit)
    return (MIDPUtil__sget_instance)
# jsig MIDPUtil__m_createImageWH_2__pII i64 i64 i64 -> i64
fn MIDPUtil__m_createImageWH_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return (Image__s_createImageWH_2 (deref l_width) (deref l_height))
# jsig MIDPUtil__m_createImageFromByteArray_3__pAII__xbyteA_int_int i64 i64 i64 i64 -> i64
fn MIDPUtil__m_createImageFromByteArray_3__pAII__xbyteA_int_int (this p_imageData p_imageOffset p_imageLength)
    returning i64
    let this = (jI this)
    let p_imageData = (jI p_imageData)
    let p_imageOffset = (jI p_imageOffset)
    let p_imageLength = (jI p_imageLength)
    local l_imageData : i64 = p_imageData
    local l_imageOffset : i64 = p_imageOffset
    local l_imageLength : i64 = p_imageLength
    return (Image__s_createImageFromByteArray_3 (deref l_imageData) (deref l_imageOffset) (deref l_imageLength))
# jsig MIDPUtil__m_createImageFromInputStream_1__pO__xInputStream i64 i64 -> i64
fn MIDPUtil__m_createImageFromInputStream_1__pO__xInputStream (this p_inputStream)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    local l_inputStream : i64 = p_inputStream
    return (Image__s_createImageFromInputStream_1 (deref l_inputStream))
# jsig MIDPUtil__m_createPlayerFromInputStream_2__pOS__xInputStream_String i64 i64 i64 -> i64
fn MIDPUtil__m_createPlayerFromInputStream_2__pOS__xInputStream_String (this p_inputStream p_type)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_type = (jI p_type)
    local l_inputStream : i64 = p_inputStream
    local l_type : i64 = p_type
    return (Manager__s_createPlayerFromInputStream_2 (deref l_inputStream) (deref l_type))
# jsig MIDPUtil__m_appendItem_2__pOO__xForm_LcduiItem i64 i64 i64 -> i64
fn MIDPUtil__m_appendItem_2__pOO__xForm_LcduiItem (this p_form p_item)
    returning i64
    let this = (jI this)
    let p_form = (jI p_form)
    let p_item = (jI p_item)
    local l_form : i64 = p_form
    local l_item : i64 = p_item
    return (jm_appendItem_1 (deref l_form) (deref l_item))

