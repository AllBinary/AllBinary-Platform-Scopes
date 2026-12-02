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
# jpackage org.allbinary.animation.caption
# jclass CaptionResources extends Object
global CaptionResources__sinit = 0:i64
global CaptionResources__sv_RESOURCE = 0:i64
# jsig CaptionResources__sget_RESOURCE -> i64
fn CaptionResources__sget_RESOURCE ()
    returning i64
    (CaptionResources__clinit)
    return (deref CaptionResources__sv_RESOURCE)
# jsig CaptionResources__sset_RESOURCE i64 -> i64
fn CaptionResources__sset_RESOURCE (v)
    returning i64
    let v = (jI v)
    (CaptionResources__clinit)
    CaptionResources__sv_RESOURCE = v
    return v
# jsig CaptionResources__clinit -> i64
fn CaptionResources__clinit ()
    returning i64
    if ((deref CaptionResources__sinit) != 0:i64)
        return 0:i64
    CaptionResources__sinit = 1:i64
    (Object__clinit)
    CaptionResources__sv_RESOURCE = (jr_str "/character_message_bubbled_box.png")
    return 0:i64
# jsig CaptionResources__initFields i64 -> i64
fn CaptionResources__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CaptionResources__init_0 i64 -> i64
fn CaptionResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CaptionResources__initFields this)
# jsig CaptionResources__new_0 -> i64
fn CaptionResources__new_0 ()
    returning i64
    (CaptionResources__clinit)
    local this : i64 = (jnew (deref jcid_CaptionResources) (deref jsize_CaptionResources))
    (CaptionResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

