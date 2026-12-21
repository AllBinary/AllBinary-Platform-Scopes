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
# jclass TempHorizontalItemIndexDx extends ItemIndexDx
# jfield TempHorizontalItemIndexDx scrollCurrentSelectionForm
global TempHorizontalItemIndexDx__sinit = 0:i64
# jsig TempHorizontalItemIndexDx__clinit -> i64
fn TempHorizontalItemIndexDx__clinit ()
    returning i64
    if ((deref TempHorizontalItemIndexDx__sinit) != 0:i64)
        return 0:i64
    TempHorizontalItemIndexDx__sinit = 1:i64
    (ItemIndexDx__clinit)
    return 0:i64
# jsig TempHorizontalItemIndexDx__initFields i64 -> i64
fn TempHorizontalItemIndexDx__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TempHorizontalItemIndexDx__init_1 i64 i64 -> i64
fn TempHorizontalItemIndexDx__init_1 (this p_scrollCurrentSelectionForm)
    returning i64
    let this = (jI this)
    let p_scrollCurrentSelectionForm = (jI p_scrollCurrentSelectionForm)
    local l_scrollCurrentSelectionForm : i64 = p_scrollCurrentSelectionForm
    (ItemIndexDx__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TempHorizontalItemIndexDx__initFields this)
    (TempHorizontalItemIndexDx__uset_scrollCurrentSelectionForm this (deref l_scrollCurrentSelectionForm))
    return 0:i64
# jsig TempHorizontalItemIndexDx__new_1 i64 -> i64
fn TempHorizontalItemIndexDx__new_1 (p_scrollCurrentSelectionForm)
    returning i64
    let p_scrollCurrentSelectionForm = (jI p_scrollCurrentSelectionForm)
    (TempHorizontalItemIndexDx__clinit)
    local this : i64 = (jnew (deref jcid_TempHorizontalItemIndexDx) (deref jsize_TempHorizontalItemIndexDx))
    (TempHorizontalItemIndexDx__init_1 (deref this) p_scrollCurrentSelectionForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TempHorizontalItemIndexDx__m_getDx_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn TempHorizontalItemIndexDx__m_getDx_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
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
    return (jm_getXTempHorizontalForm_4__hIOII__xint_ABCustomItem_int_int (TempHorizontalItemIndexDx__uget_scrollCurrentSelectionForm this) (deref l_index) (deref l_item) (deref l_dx) (deref l_dy))

