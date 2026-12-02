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
# jpackage org.allbinary.logic.communication.http
# jclass AbFileItemFactory extends DefaultFileItemFactory
global AbFileItemFactory__sinit = 0:i64
# jsig AbFileItemFactory__clinit -> i64
fn AbFileItemFactory__clinit ()
    returning i64
    if ((deref AbFileItemFactory__sinit) != 0:i64)
        return 0:i64
    AbFileItemFactory__sinit = 1:i64
    (DefaultFileItemFactory__clinit)
    return 0:i64
# jsig AbFileItemFactory__initFields i64 -> i64
fn AbFileItemFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileItemFactory__init_0 i64 -> i64
fn AbFileItemFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (DefaultFileItemFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileItemFactory__initFields this)
    return 0:i64
# jsig AbFileItemFactory__new_0 -> i64
fn AbFileItemFactory__new_0 ()
    returning i64
    (AbFileItemFactory__clinit)
    local this : i64 = (jnew (deref jcid_AbFileItemFactory) (deref jsize_AbFileItemFactory))
    (AbFileItemFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

