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
# jpackage org.allbinary.layer
# jclass LayerManagerNoDebug extends LayerManagerLoggingBase
global LayerManagerNoDebug__sinit = 0:i64
global LayerManagerNoDebug__sv_instance = 0:i64
# jsig LayerManagerNoDebug__sget_instance -> i64
fn LayerManagerNoDebug__sget_instance ()
    returning i64
    (LayerManagerNoDebug__clinit)
    return (deref LayerManagerNoDebug__sv_instance)
# jsig LayerManagerNoDebug__sset_instance i64 -> i64
fn LayerManagerNoDebug__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerManagerNoDebug__clinit)
    LayerManagerNoDebug__sv_instance = v
    return v
# jsig LayerManagerNoDebug__clinit -> i64
fn LayerManagerNoDebug__clinit ()
    returning i64
    if ((deref LayerManagerNoDebug__sinit) != 0:i64)
        return 0:i64
    LayerManagerNoDebug__sinit = 1:i64
    (LayerManagerLoggingBase__clinit)
    LayerManagerNoDebug__sv_instance = (LayerManagerNoDebug__new_0)
    return 0:i64
# jsig LayerManagerNoDebug__initFields i64 -> i64
fn LayerManagerNoDebug__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerManagerNoDebug__init_0 i64 -> i64
fn LayerManagerNoDebug__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerManagerLoggingBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerManagerNoDebug__initFields this)
# jsig LayerManagerNoDebug__new_0 -> i64
fn LayerManagerNoDebug__new_0 ()
    returning i64
    (LayerManagerNoDebug__clinit)
    local this : i64 = (jnew (deref jcid_LayerManagerNoDebug) (deref jsize_LayerManagerNoDebug))
    (LayerManagerNoDebug__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerManagerNoDebug__s_getInstance_0 -> i64
fn LayerManagerNoDebug__s_getInstance_0 ()
    returning i64
    (LayerManagerNoDebug__clinit)
    return (LayerManagerNoDebug__sget_instance)

