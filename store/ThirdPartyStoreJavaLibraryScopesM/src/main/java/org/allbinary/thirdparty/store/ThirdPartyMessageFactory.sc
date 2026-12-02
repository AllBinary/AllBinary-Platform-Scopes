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
# jpackage org.allbinary.thirdparty.store
# jclass ThirdPartyMessageFactory extends Object
# jfield ThirdPartyMessageFactory AUTHORIZED NOT_AUTHORIZED LINKAGE_ERROR
global ThirdPartyMessageFactory__sinit = 0:i64
global ThirdPartyMessageFactory__sv_instance = 0:i64
# jsig ThirdPartyMessageFactory__sget_instance -> i64
fn ThirdPartyMessageFactory__sget_instance ()
    returning i64
    (ThirdPartyMessageFactory__clinit)
    return (deref ThirdPartyMessageFactory__sv_instance)
# jsig ThirdPartyMessageFactory__sset_instance i64 -> i64
fn ThirdPartyMessageFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThirdPartyMessageFactory__clinit)
    ThirdPartyMessageFactory__sv_instance = v
    return v
# jsig ThirdPartyMessageFactory__clinit -> i64
fn ThirdPartyMessageFactory__clinit ()
    returning i64
    if ((deref ThirdPartyMessageFactory__sinit) != 0:i64)
        return 0:i64
    ThirdPartyMessageFactory__sinit = 1:i64
    (Object__clinit)
    ThirdPartyMessageFactory__sv_instance = (ThirdPartyMessageFactory__new_0)
    return 0:i64
# jsig ThirdPartyMessageFactory__initFields i64 -> i64
fn ThirdPartyMessageFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ThirdPartyMessageFactory__uset_AUTHORIZED this (jr_str "Authorized"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThirdPartyMessageFactory__uset_NOT_AUTHORIZED this (jr_str "Not Authorized"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThirdPartyMessageFactory__uset_LINKAGE_ERROR this (jr_str "Linkage Error"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThirdPartyMessageFactory__init_0 i64 -> i64
fn ThirdPartyMessageFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThirdPartyMessageFactory__initFields this)
# jsig ThirdPartyMessageFactory__new_0 -> i64
fn ThirdPartyMessageFactory__new_0 ()
    returning i64
    (ThirdPartyMessageFactory__clinit)
    local this : i64 = (jnew (deref jcid_ThirdPartyMessageFactory) (deref jsize_ThirdPartyMessageFactory))
    (ThirdPartyMessageFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThirdPartyMessageFactory__s_getInstance_0 -> i64
fn ThirdPartyMessageFactory__s_getInstance_0 ()
    returning i64
    (ThirdPartyMessageFactory__clinit)
    return (ThirdPartyMessageFactory__sget_instance)

