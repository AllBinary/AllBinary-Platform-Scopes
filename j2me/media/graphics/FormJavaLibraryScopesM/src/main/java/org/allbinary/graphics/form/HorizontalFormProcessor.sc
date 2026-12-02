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
# jclass HorizontalFormProcessor extends Processor
# jfield HorizontalFormProcessor scrollCurrentSelectionForm
global HorizontalFormProcessor__sinit = 0:i64
# jsig HorizontalFormProcessor__clinit -> i64
fn HorizontalFormProcessor__clinit ()
    returning i64
    if ((deref HorizontalFormProcessor__sinit) != 0:i64)
        return 0:i64
    HorizontalFormProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig HorizontalFormProcessor__initFields i64 -> i64
fn HorizontalFormProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HorizontalFormProcessor__init_1 i64 i64 -> i64
fn HorizontalFormProcessor__init_1 (this p_scrollCurrentSelectionForm)
    returning i64
    let this = (jI this)
    let p_scrollCurrentSelectionForm = (jI p_scrollCurrentSelectionForm)
    local l_scrollCurrentSelectionForm : i64 = p_scrollCurrentSelectionForm
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HorizontalFormProcessor__initFields this)
    (HorizontalFormProcessor__uset_scrollCurrentSelectionForm this (deref l_scrollCurrentSelectionForm))
    return 0:i64
# jsig HorizontalFormProcessor__new_1 i64 -> i64
fn HorizontalFormProcessor__new_1 (p_scrollCurrentSelectionForm)
    returning i64
    let p_scrollCurrentSelectionForm = (jI p_scrollCurrentSelectionForm)
    (HorizontalFormProcessor__clinit)
    local this : i64 = (jnew (deref jcid_HorizontalFormProcessor) (deref jsize_HorizontalFormProcessor))
    (HorizontalFormProcessor__init_1 (deref this) p_scrollCurrentSelectionForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HorizontalFormProcessor__m_process_0 i64 -> i64
fn HorizontalFormProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_processHorizontalForm_0 (HorizontalFormProcessor__uget_scrollCurrentSelectionForm this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_processor (HorizontalFormProcessor__uget_scrollCurrentSelectionForm this) (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

