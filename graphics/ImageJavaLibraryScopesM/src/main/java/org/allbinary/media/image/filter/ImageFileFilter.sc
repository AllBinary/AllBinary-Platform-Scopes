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
# jpackage org.allbinary.media.image.filter
# jclass ImageFileFilter extends FileFilter
global ImageFileFilter__sinit = 0:i64
# jsig ImageFileFilter__clinit -> i64
fn ImageFileFilter__clinit ()
    returning i64
    if ((deref ImageFileFilter__sinit) != 0:i64)
        return 0:i64
    ImageFileFilter__sinit = 1:i64
    (FileFilter__clinit)
    return 0:i64
# jsig ImageFileFilter__initFields i64 -> i64
fn ImageFileFilter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageFileFilter__init_0 i64 -> i64
fn ImageFileFilter__init_0 (this)
    returning i64
    let this = (jI this)
    (FileFilter__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageFileFilter__initFields this)
# jsig ImageFileFilter__new_0 -> i64
fn ImageFileFilter__new_0 ()
    returning i64
    (ImageFileFilter__clinit)
    local this : i64 = (jnew (deref jcid_ImageFileFilter) (deref jsize_ImageFileFilter))
    (ImageFileFilter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageFileFilter__m_accept_1__pO__xFile i64 i64 -> i64
fn ImageFileFilter__m_accept_1__pO__xFile (this p_f)
    returning i64
    let this = (jI this)
    let p_f = (jI p_f)
    local l_f : i64 = p_f
    if (jt (jm_isDirectory_0 (deref l_f)))
        return 1:i64
    local l_s : i64 = (jm_getName_0 (deref l_f))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = (String__m_lastIndexOfChar_1 (deref l_s) 46:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_i) > 0:i64))) and (jt (jb ((deref l_i) < (ji ((jm_length_0 (deref l_s)) - 1:i64))))))))
        local l_ext : i64 = (jm_toLowerCase_0 (jm_substring_1__hI (deref l_s) (ji ((deref l_i) + 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jm_equals_1__hS (deref l_ext) (jr_str "jpg"))) or (jt (jm_equals_1__hS (deref l_ext) (jr_str "jpeg"))))))
            return 1:i64
        _;
    return 0:i64
# jsig ImageFileFilter__m_getDescription_0 i64 -> i64
fn ImageFileFilter__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "Accepts .jpg and .jpeg files")

