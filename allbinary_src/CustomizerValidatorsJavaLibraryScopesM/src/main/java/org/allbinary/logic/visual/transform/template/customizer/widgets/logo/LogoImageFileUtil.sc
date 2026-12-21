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
# jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.logo
# jclass LogoImageFileUtil extends Object
# jfield LogoImageFileUtil directory fileName imageFileAbPath
global LogoImageFileUtil__sinit = 0:i64
# jsig LogoImageFileUtil__clinit -> i64
fn LogoImageFileUtil__clinit ()
    returning i64
    if ((deref LogoImageFileUtil__sinit) != 0:i64)
        return 0:i64
    LogoImageFileUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LogoImageFileUtil__initFields i64 -> i64
fn LogoImageFileUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LogoImageFileUtil__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogoImageFileUtil__init_2 i64 i64 i64 -> i64
fn LogoImageFileUtil__init_2 (this p_imageAbPath p_imageFile)
    returning i64
    let this = (jI this)
    let p_imageAbPath = (jI p_imageAbPath)
    let p_imageFile = (jI p_imageFile)
    local l_imageAbPath : i64 = p_imageAbPath
    local l_imageFile : i64 = p_imageFile
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoImageFileUtil__initFields this)
    (LogoImageFileUtil__uset_fileName this (deref l_imageFile))
    (LogoImageFileUtil__uset_imageFileAbPath this (deref l_imageAbPath))
    return 0:i64
# jsig LogoImageFileUtil__new_2 i64 i64 -> i64
fn LogoImageFileUtil__new_2 (p_imageAbPath p_imageFile)
    returning i64
    let p_imageAbPath = (jI p_imageAbPath)
    let p_imageFile = (jI p_imageFile)
    (LogoImageFileUtil__clinit)
    local this : i64 = (jnew (deref jcid_LogoImageFileUtil) (deref jsize_LogoImageFileUtil))
    (LogoImageFileUtil__init_2 (deref this) p_imageAbPath p_imageFile)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogoImageFileUtil__m_saveFiles_1__pO__xFileItem i64 i64 -> i64
fn LogoImageFileUtil__m_saveFiles_1__pO__xFileItem (this p_fileItem)
    returning i64
    let this = (jI this)
    let p_fileItem = (jI p_fileItem)
    local l_fileItem : i64 = p_fileItem
    if (jt (jb ((LogoImageFileUtil__uget_fileName this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Image File Name Was Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_create_1__hO (LogoImageFileUtil__uget_directory this) (LogoImageFileUtil__uget_imageFileAbPath this))))
        (jthrow (Exception__new_1 (jr_str "Unable to save file to non creatable directory")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_originalImageFile : i64 = (AbFile__s_createAbFile_1__hS (jr_concat (jm_toString_0 (LogoImageFileUtil__uget_imageFileAbPath this)) (LogoImageFileUtil__uget_fileName this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createNewFile_0 (deref l_originalImageFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_2__hOO__xByteArrayInputStream_AbFile (FileUtil__s_getInstance_0) (ByteArrayInputStream__new_1 (jm_get_0 (deref l_fileItem))) (deref l_originalImageFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

