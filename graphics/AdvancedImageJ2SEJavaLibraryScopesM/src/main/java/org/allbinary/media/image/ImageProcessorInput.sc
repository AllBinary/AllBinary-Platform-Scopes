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
# jpackage org.allbinary.media.image
# jclass ImageProcessorInput extends Object
# jfield ImageProcessorInput bufferedImageArray files
global ImageProcessorInput__sinit = 0:i64
# jsig ImageProcessorInput__clinit -> i64
fn ImageProcessorInput__clinit ()
    returning i64
    if ((deref ImageProcessorInput__sinit) != 0:i64)
        return 0:i64
    ImageProcessorInput__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageProcessorInput__initFields i64 -> i64
fn ImageProcessorInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageProcessorInput__init_2 i64 i64 i64 -> i64
fn ImageProcessorInput__init_2 (this p_files p_bufferedImageArray)
    returning i64
    let this = (jI this)
    let p_files = (jI p_files)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    local l_files : i64 = p_files
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageProcessorInput__initFields this)
    (ImageProcessorInput__uset_bufferedImageArray this (deref l_bufferedImageArray))
    (ImageProcessorInput__uset_files this (deref l_files))
    return 0:i64
# jsig ImageProcessorInput__new_2 i64 i64 -> i64
fn ImageProcessorInput__new_2 (p_files p_bufferedImageArray)
    returning i64
    let p_files = (jI p_files)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    (ImageProcessorInput__clinit)
    local this : i64 = (jnew (deref jcid_ImageProcessorInput) (deref jsize_ImageProcessorInput))
    (ImageProcessorInput__init_2 (deref this) p_files p_bufferedImageArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageProcessorInput__m_getBufferedImageArray_0 i64 -> i64
fn ImageProcessorInput__m_getBufferedImageArray_0 (this)
    returning i64
    let this = (jI this)
    return (ImageProcessorInput__uget_bufferedImageArray this)
# jsig ImageProcessorInput__m_getFiles_0 i64 -> i64
fn ImageProcessorInput__m_getFiles_0 (this)
    returning i64
    let this = (jI this)
    return (ImageProcessorInput__uget_files this)

