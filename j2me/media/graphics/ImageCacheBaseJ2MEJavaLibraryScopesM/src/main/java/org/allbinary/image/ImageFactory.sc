#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.image
# jclass ImageFactory extends Object
global ImageFactory__sinit = 0:i64
global ImageFactory__sv_instance = 0:i64
# jsig ImageFactory__sget_instance -> i64
fn ImageFactory__sget_instance ()
    returning i64
    (ImageFactory__clinit)
    return (deref ImageFactory__sv_instance)
# jsig ImageFactory__sset_instance i64 -> i64
fn ImageFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageFactory__clinit)
    ImageFactory__sv_instance = v
    return v
# jsig ImageFactory__clinit -> i64
fn ImageFactory__clinit ()
    returning i64
    if ((deref ImageFactory__sinit) != 0:i64)
        return 0:i64
    ImageFactory__sinit = 1:i64
    (Object__clinit)
    ImageFactory__sv_instance = (ImageFactory__new_0)
    return 0:i64
# jsig ImageFactory__initFields i64 -> i64
fn ImageFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageFactory__init_0 i64 -> i64
fn ImageFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageFactory__initFields this)
# jsig ImageFactory__new_0 -> i64
fn ImageFactory__new_0 ()
    returning i64
    (ImageFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageFactory) (deref jsize_ImageFactory))
    (ImageFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageFactory__s_getInstance_0 -> i64
fn ImageFactory__s_getInstance_0 ()
    returning i64
    (ImageFactory__clinit)
    return (ImageFactory__sget_instance)
# jsig ImageFactory__m_createImageUrl_1__pS i64 i64 -> i64
fn ImageFactory__m_createImageUrl_1__pS (this p_url)
    returning i64
    let this = (jI this)
    let p_url = (jI p_url)
    local l_url : i64 = p_url
    return (Image__s_createImage_1 (deref l_url))
# jsig ImageFactory__m_createImage_3__pSII i64 i64 i64 i64 -> i64
fn ImageFactory__m_createImage_3__pSII (this p_caller p_width p_height)
    returning i64
    let this = (jI this)
    let p_caller = (jI p_caller)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_caller : i64 = p_caller
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return (jm_createImageWH_2__hII (MIDPUtil__s_getInstance_0) (deref l_width) (deref l_height))
# jsig ImageFactory__m_createImageFromInputStream_2__pOO__xAny_InputStream i64 i64 i64 -> i64
fn ImageFactory__m_createImageFromInputStream_2__pOO__xAny_InputStream (this p_key p_inputStream)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_inputStream = (jI p_inputStream)
    local l_key : i64 = p_key
    local l_inputStream : i64 = p_inputStream
    local l_image : i64 = (jm_createImageFromInputStream_1__hO__xInputStream (MIDPUtil__s_getInstance_0) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig ImageFactory__m_createImageFromInputStream_1__pO__xInputStream i64 i64 -> i64
fn ImageFactory__m_createImageFromInputStream_1__pO__xInputStream (this p_inputStream)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    local l_inputStream : i64 = p_inputStream
    return (jm_createImageFromInputStream_1__hO__xInputStream (MIDPUtil__s_getInstance_0) (deref l_inputStream))

