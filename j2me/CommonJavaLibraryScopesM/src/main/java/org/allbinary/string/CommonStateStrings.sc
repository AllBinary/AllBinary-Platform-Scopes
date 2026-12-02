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
# jpackage org.allbinary.string
# jclass CommonStateStrings extends Object
# jfield CommonStateStrings CONTEXT FINISH CREATE START RESTART RESUME PAUSE STOP DESTROY BIND ON_SAVE_INSTANCE_STATE ON_START_COMMAND
global CommonStateStrings__sinit = 0:i64
global CommonStateStrings__sv_instance = 0:i64
# jsig CommonStateStrings__sget_instance -> i64
fn CommonStateStrings__sget_instance ()
    returning i64
    (CommonStateStrings__clinit)
    return (deref CommonStateStrings__sv_instance)
# jsig CommonStateStrings__sset_instance i64 -> i64
fn CommonStateStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommonStateStrings__clinit)
    CommonStateStrings__sv_instance = v
    return v
# jsig CommonStateStrings__clinit -> i64
fn CommonStateStrings__clinit ()
    returning i64
    if ((deref CommonStateStrings__sinit) != 0:i64)
        return 0:i64
    CommonStateStrings__sinit = 1:i64
    (Object__clinit)
    CommonStateStrings__sv_instance = (CommonStateStrings__new_0)
    return 0:i64
# jsig CommonStateStrings__initFields i64 -> i64
fn CommonStateStrings__initFields (this)
    returning i64
    let this = (jI this)
    (CommonStateStrings__uset_CONTEXT this (jr_str "Context: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_FINISH this (jr_str "finish"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_CREATE this (jr_str "onCreate"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_START this (jr_str "onStart"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_RESTART this (jr_str "onRestart"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_RESUME this (jr_str "onResume"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_PAUSE this (jr_str "onPause"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_STOP this (jr_str "onStop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_DESTROY this (jr_str "onDestroy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_BIND this (jr_str "onBind"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_ON_SAVE_INSTANCE_STATE this (jr_str "onSaveInstanceState"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStateStrings__uset_ON_START_COMMAND this (jr_str "onStartCommand"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonStateStrings__init_0 i64 -> i64
fn CommonStateStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommonStateStrings__initFields this)
# jsig CommonStateStrings__new_0 -> i64
fn CommonStateStrings__new_0 ()
    returning i64
    (CommonStateStrings__clinit)
    local this : i64 = (jnew (deref jcid_CommonStateStrings) (deref jsize_CommonStateStrings))
    (CommonStateStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommonStateStrings__s_getInstance_0 -> i64
fn CommonStateStrings__s_getInstance_0 ()
    returning i64
    (CommonStateStrings__clinit)
    return (CommonStateStrings__sget_instance)

