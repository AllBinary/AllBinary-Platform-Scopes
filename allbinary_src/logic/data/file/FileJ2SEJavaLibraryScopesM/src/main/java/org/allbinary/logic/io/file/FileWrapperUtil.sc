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
# jpackage org.allbinary.logic.io.file
# jclass FileWrapperUtil extends Object
global FileWrapperUtil__sinit = 0:i64
# jsig FileWrapperUtil__clinit -> i64
fn FileWrapperUtil__clinit ()
    returning i64
    if ((deref FileWrapperUtil__sinit) != 0:i64)
        return 0:i64
    FileWrapperUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FileWrapperUtil__initFields i64 -> i64
fn FileWrapperUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileWrapperUtil__init_0 i64 -> i64
fn FileWrapperUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FileWrapperUtil__initFields this)
# jsig FileWrapperUtil__new_0 -> i64
fn FileWrapperUtil__new_0 ()
    returning i64
    (FileWrapperUtil__clinit)
    local this : i64 = (jnew (deref jcid_FileWrapperUtil) (deref jsize_FileWrapperUtil))
    (FileWrapperUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileWrapperUtil__s_wrapFiles_1__pA i64 -> i64
fn FileWrapperUtil__s_wrapFiles_1__pA (p_files)
    returning i64
    let p_files = (jI p_files)
    (FileWrapperUtil__clinit)
    local l_files : i64 = p_files
    loop ()
        local l_abFileArray : i64 = (jr_newArray (jr_alen (deref l_files)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = (ji ((jr_alen (deref l_files)) - 1:i64))
        local jfirst_N67319 : bool = true
        loop ()
            if (not (deref jfirst_N67319))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N67319 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            (jr_aset (deref l_abFileArray) (deref l_index) (AbFile__new_1 (jr_aget (deref l_files) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_abFileArray)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putSE_4__hSSSU (jr_str "Exception Wrapping Files") (jr_str "FileWrapperUtil") (jr_str "wrapFiles") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jr_newArray 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileWrapperUtil__s_wrapFile_1__pO i64 -> i64
fn FileWrapperUtil__s_wrapFile_1__pO (p_file)
    returning i64
    let p_file = (jI p_file)
    (FileWrapperUtil__clinit)
    local l_file : i64 = p_file
    loop ()
        return (AbFile__new_1 (deref l_file))

