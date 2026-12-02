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
# jpackage org.allbinary.logic.visual.dhtml.html
# jclass HtmlPostForm extends HtmlForm
global HtmlPostForm__sinit = 0:i64
# jsig HtmlPostForm__clinit -> i64
fn HtmlPostForm__clinit ()
    returning i64
    if ((deref HtmlPostForm__sinit) != 0:i64)
        return 0:i64
    HtmlPostForm__sinit = 1:i64
    (HtmlForm__clinit)
    return 0:i64
# jsig HtmlPostForm__initFields i64 -> i64
fn HtmlPostForm__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HtmlPostForm__init_1 i64 i64 -> i64
fn HtmlPostForm__init_1 (this p_action)
    returning i64
    let this = (jI this)
    let p_action = (jI p_action)
    local l_action : i64 = p_action
    (HtmlForm__init_1 this (deref l_action))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlPostForm__initFields this)
    (HtmlPostForm__u_setPost_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlPostForm__new_1 i64 -> i64
fn HtmlPostForm__new_1 (p_action)
    returning i64
    let p_action = (jI p_action)
    (HtmlPostForm__clinit)
    local this : i64 = (jnew (deref jcid_HtmlPostForm) (deref jsize_HtmlPostForm))
    (HtmlPostForm__init_1 (deref this) p_action)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

