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
# jpackage org.allbinary.android.view
# jclass AllBinaryRenderer extends Object
global AllBinaryRenderer__sinit = 0:i64
global AllBinaryRenderer__sv_instance = 0:i64
# jsig AllBinaryRenderer__sget_instance -> i64
fn AllBinaryRenderer__sget_instance ()
    returning i64
    (AllBinaryRenderer__clinit)
    return (deref AllBinaryRenderer__sv_instance)
# jsig AllBinaryRenderer__sset_instance i64 -> i64
fn AllBinaryRenderer__sset_instance (v)
    returning i64
    let v = (jI v)
    (AllBinaryRenderer__clinit)
    AllBinaryRenderer__sv_instance = v
    return v
# jsig AllBinaryRenderer__clinit -> i64
fn AllBinaryRenderer__clinit ()
    returning i64
    if ((deref AllBinaryRenderer__sinit) != 0:i64)
        return 0:i64
    AllBinaryRenderer__sinit = 1:i64
    (Object__clinit)
    AllBinaryRenderer__sv_instance = (AllBinaryRenderer__new_0)
    return 0:i64
# jsig AllBinaryRenderer__initFields i64 -> i64
fn AllBinaryRenderer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryRenderer__init_0 i64 -> i64
fn AllBinaryRenderer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryRenderer__initFields this)
# jsig AllBinaryRenderer__new_0 -> i64
fn AllBinaryRenderer__new_0 ()
    returning i64
    (AllBinaryRenderer__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryRenderer) (deref jsize_AllBinaryRenderer))
    (AllBinaryRenderer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryRenderer__s_getInstance_0 -> i64
fn AllBinaryRenderer__s_getInstance_0 ()
    returning i64
    (AllBinaryRenderer__clinit)
    return (AllBinaryRenderer__sget_instance)
# jsig AllBinaryRenderer__m_setRunnable_1__pO__xRunnable i64 i64 -> i64
fn AllBinaryRenderer__m_setRunnable_1__pO__xRunnable (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    return 0:i64
# jsig AllBinaryRenderer__m_clearRunnable_0 i64 -> i64
fn AllBinaryRenderer__m_clearRunnable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

