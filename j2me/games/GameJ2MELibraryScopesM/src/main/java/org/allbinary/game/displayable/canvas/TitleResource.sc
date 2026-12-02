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
# jpackage org.allbinary.game.displayable.canvas
# jclass TitleResource extends Object
global TitleResource__sinit = 0:i64
global TitleResource__sv_RESOURCE_TITLE = 0:i64
# jsig TitleResource__sget_RESOURCE_TITLE -> i64
fn TitleResource__sget_RESOURCE_TITLE ()
    returning i64
    (TitleResource__clinit)
    return (deref TitleResource__sv_RESOURCE_TITLE)
# jsig TitleResource__sset_RESOURCE_TITLE i64 -> i64
fn TitleResource__sset_RESOURCE_TITLE (v)
    returning i64
    let v = (jI v)
    (TitleResource__clinit)
    TitleResource__sv_RESOURCE_TITLE = v
    return v
# jsig TitleResource__clinit -> i64
fn TitleResource__clinit ()
    returning i64
    if ((deref TitleResource__sinit) != 0:i64)
        return 0:i64
    TitleResource__sinit = 1:i64
    (Object__clinit)
    TitleResource__sv_RESOURCE_TITLE = (jr_str "/title_sprite_100_by_100.png")
    return 0:i64
# jsig TitleResource__initFields i64 -> i64
fn TitleResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TitleResource__init_0 i64 -> i64
fn TitleResource__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TitleResource__initFields this)
# jsig TitleResource__new_0 -> i64
fn TitleResource__new_0 ()
    returning i64
    (TitleResource__clinit)
    local this : i64 = (jnew (deref jcid_TitleResource) (deref jsize_TitleResource))
    (TitleResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

