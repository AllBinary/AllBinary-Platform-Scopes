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
# jclass ImageUnifierProperties extends Object
# jfield ImageUnifierProperties rows columns imageUnifierCell
global ImageUnifierProperties__sinit = 0:i64
# jsig ImageUnifierProperties__clinit -> i64
fn ImageUnifierProperties__clinit ()
    returning i64
    if ((deref ImageUnifierProperties__sinit) != 0:i64)
        return 0:i64
    ImageUnifierProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageUnifierProperties__initFields i64 -> i64
fn ImageUnifierProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierProperties__init_0 i64 -> i64
fn ImageUnifierProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierProperties__initFields this)
    return 0:i64
# jsig ImageUnifierProperties__new_0 -> i64
fn ImageUnifierProperties__new_0 ()
    returning i64
    (ImageUnifierProperties__clinit)
    local this : i64 = (jnew (deref jcid_ImageUnifierProperties) (deref jsize_ImageUnifierProperties))
    (ImageUnifierProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierProperties__m_getWidth_0 i64 -> i64
fn ImageUnifierProperties__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_intValue_0 (jm_getColumns_0 this)) * (jm_intValue_0 (jm_getWidth_0 (jm_getImageUnifierCell_0 this)))))
# jsig ImageUnifierProperties__m_getHeight_0 i64 -> i64
fn ImageUnifierProperties__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_intValue_0 (jm_getRows_0 this)) * (jm_intValue_0 (jm_getHeight_0 (jm_getImageUnifierCell_0 this)))))
# jsig ImageUnifierProperties__m_getRows_0 i64 -> i64
fn ImageUnifierProperties__m_getRows_0 (this)
    returning i64
    let this = (jI this)
    return (ImageUnifierProperties__uget_rows this)
# jsig ImageUnifierProperties__m_setRows_1__pO__xInteger i64 i64 -> i64
fn ImageUnifierProperties__m_setRows_1__pO__xInteger (this p_rows)
    returning i64
    let this = (jI this)
    let p_rows = (jI p_rows)
    local l_rows : i64 = p_rows
    (ImageUnifierProperties__uset_rows this (deref l_rows))
    return 0:i64
# jsig ImageUnifierProperties__m_getColumns_0 i64 -> i64
fn ImageUnifierProperties__m_getColumns_0 (this)
    returning i64
    let this = (jI this)
    return (ImageUnifierProperties__uget_columns this)
# jsig ImageUnifierProperties__m_setColumns_1__pO__xInteger i64 i64 -> i64
fn ImageUnifierProperties__m_setColumns_1__pO__xInteger (this p_columns)
    returning i64
    let this = (jI this)
    let p_columns = (jI p_columns)
    local l_columns : i64 = p_columns
    (ImageUnifierProperties__uset_columns this (deref l_columns))
    return 0:i64
# jsig ImageUnifierProperties__m_getImageUnifierCell_0 i64 -> i64
fn ImageUnifierProperties__m_getImageUnifierCell_0 (this)
    returning i64
    let this = (jI this)
    return (ImageUnifierProperties__uget_imageUnifierCell this)
# jsig ImageUnifierProperties__m_setImageUnifierCell_1__pO__xImageUnifierCell i64 i64 -> i64
fn ImageUnifierProperties__m_setImageUnifierCell_1__pO__xImageUnifierCell (this p_imageUnifierCell)
    returning i64
    let this = (jI this)
    let p_imageUnifierCell = (jI p_imageUnifierCell)
    local l_imageUnifierCell : i64 = p_imageUnifierCell
    (ImageUnifierProperties__uset_imageUnifierCell this (deref l_imageUnifierCell))
    return 0:i64

