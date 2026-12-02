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
# jclass ScrollSelectionFormNoneFactory extends Object
global ScrollSelectionFormNoneFactory__sinit = 0:i64
# jsig ScrollSelectionFormNoneFactory__clinit -> i64
fn ScrollSelectionFormNoneFactory__clinit ()
    returning i64
    if ((deref ScrollSelectionFormNoneFactory__sinit) != 0:i64)
        return 0:i64
    ScrollSelectionFormNoneFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ScrollSelectionFormNoneFactory__initFields i64 -> i64
fn ScrollSelectionFormNoneFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrollSelectionFormNoneFactory__init_0 i64 -> i64
fn ScrollSelectionFormNoneFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScrollSelectionFormNoneFactory__initFields this)
# jsig ScrollSelectionFormNoneFactory__new_0 -> i64
fn ScrollSelectionFormNoneFactory__new_0 ()
    returning i64
    (ScrollSelectionFormNoneFactory__clinit)
    local this : i64 = (jnew (deref jcid_ScrollSelectionFormNoneFactory) (deref jsize_ScrollSelectionFormNoneFactory))
    (ScrollSelectionFormNoneFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollSelectionFormNoneFactory__s_getInstance_0 -> i64
fn ScrollSelectionFormNoneFactory__s_getInstance_0 ()
    returning i64
    (ScrollSelectionFormNoneFactory__clinit)
    return (ScrollSelectionForm__s_getNullScrollSelectionFormHorizontal_0)

