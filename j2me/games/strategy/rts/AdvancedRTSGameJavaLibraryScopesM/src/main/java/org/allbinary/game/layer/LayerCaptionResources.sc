#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass LayerCaptionResources extends Object
# jfield LayerCaptionResources RESOURCE
global LayerCaptionResources__sinit = 0:i64
global LayerCaptionResources__sv_instance = 0:i64
# jsig LayerCaptionResources__sget_instance -> i64
fn LayerCaptionResources__sget_instance ()
    returning i64
    (LayerCaptionResources__clinit)
    return (deref LayerCaptionResources__sv_instance)
# jsig LayerCaptionResources__sset_instance i64 -> i64
fn LayerCaptionResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerCaptionResources__clinit)
    LayerCaptionResources__sv_instance = v
    return v
# jsig LayerCaptionResources__clinit -> i64
fn LayerCaptionResources__clinit ()
    returning i64
    if ((deref LayerCaptionResources__sinit) != 0:i64)
        return 0:i64
    LayerCaptionResources__sinit = 1:i64
    (Object__clinit)
    LayerCaptionResources__sv_instance = (LayerCaptionResources__new_0)
    return 0:i64
# jsig LayerCaptionResources__initFields i64 -> i64
fn LayerCaptionResources__initFields (this)
    returning i64
    let this = (jI this)
    (LayerCaptionResources__uset_RESOURCE this (jr_str "/unit_message_bubbled_box.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerCaptionResources__s_getInstance_0 -> i64
fn LayerCaptionResources__s_getInstance_0 ()
    returning i64
    (LayerCaptionResources__clinit)
    return (LayerCaptionResources__sget_instance)
# jsig LayerCaptionResources__init_0 i64 -> i64
fn LayerCaptionResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerCaptionResources__initFields this)
    return 0:i64
# jsig LayerCaptionResources__new_0 -> i64
fn LayerCaptionResources__new_0 ()
    returning i64
    (LayerCaptionResources__clinit)
    local this : i64 = (jnew (deref jcid_LayerCaptionResources) (deref jsize_LayerCaptionResources))
    (LayerCaptionResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

