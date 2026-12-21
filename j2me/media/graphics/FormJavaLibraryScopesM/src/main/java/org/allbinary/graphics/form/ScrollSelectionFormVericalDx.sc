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
# jpackage org.allbinary.graphics.form
# jclass ScrollSelectionFormVericalDx extends ItemIndexDx
# jfield ScrollSelectionFormVericalDx scrollSelectionForm
global ScrollSelectionFormVericalDx__sinit = 0:i64
# jsig ScrollSelectionFormVericalDx__clinit -> i64
fn ScrollSelectionFormVericalDx__clinit ()
    returning i64
    if ((deref ScrollSelectionFormVericalDx__sinit) != 0:i64)
        return 0:i64
    ScrollSelectionFormVericalDx__sinit = 1:i64
    (ItemIndexDx__clinit)
    return 0:i64
# jsig ScrollSelectionFormVericalDx__initFields i64 -> i64
fn ScrollSelectionFormVericalDx__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrollSelectionFormVericalDx__init_1 i64 i64 -> i64
fn ScrollSelectionFormVericalDx__init_1 (this p_scrollSelectionForm)
    returning i64
    let this = (jI this)
    let p_scrollSelectionForm = (jI p_scrollSelectionForm)
    local l_scrollSelectionForm : i64 = p_scrollSelectionForm
    (ItemIndexDx__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollSelectionFormVericalDx__initFields this)
    (ScrollSelectionFormVericalDx__uset_scrollSelectionForm this (deref l_scrollSelectionForm))
    return 0:i64
# jsig ScrollSelectionFormVericalDx__new_1 i64 -> i64
fn ScrollSelectionFormVericalDx__new_1 (p_scrollSelectionForm)
    returning i64
    let p_scrollSelectionForm = (jI p_scrollSelectionForm)
    (ScrollSelectionFormVericalDx__clinit)
    local this : i64 = (jnew (deref jcid_ScrollSelectionFormVericalDx) (deref jsize_ScrollSelectionFormVericalDx))
    (ScrollSelectionFormVericalDx__init_1 (deref this) p_scrollSelectionForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollSelectionFormVericalDx__m_getDx_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ScrollSelectionFormVericalDx__m_getDx_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return (jm_getSelectedIndexForPointVerticalDx_4__hIOII__xint_ABCustomItem_int_int (ScrollSelectionFormVericalDx__uget_scrollSelectionForm this) (deref l_index) (deref l_item) (deref l_dx) (deref l_dy))

