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
# jclass ThirdPartyStoreFactory extends Object
global ThirdPartyStoreFactory__sinit = 0:i64
global ThirdPartyStoreFactory__sv_instance = 0:i64
# jsig ThirdPartyStoreFactory__sget_instance -> i64
fn ThirdPartyStoreFactory__sget_instance ()
    returning i64
    (ThirdPartyStoreFactory__clinit)
    return (deref ThirdPartyStoreFactory__sv_instance)
# jsig ThirdPartyStoreFactory__sset_instance i64 -> i64
fn ThirdPartyStoreFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThirdPartyStoreFactory__clinit)
    ThirdPartyStoreFactory__sv_instance = v
    return v
# jsig ThirdPartyStoreFactory__clinit -> i64
fn ThirdPartyStoreFactory__clinit ()
    returning i64
    if ((deref ThirdPartyStoreFactory__sinit) != 0:i64)
        return 0:i64
    ThirdPartyStoreFactory__sinit = 1:i64
    (Object__clinit)
    ThirdPartyStoreFactory__sv_instance = (NoThirdPartyStore__new_0)
    return 0:i64
# jsig ThirdPartyStoreFactory__initFields i64 -> i64
fn ThirdPartyStoreFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyStoreFactory__s_getInstance_0 -> i64
fn ThirdPartyStoreFactory__s_getInstance_0 ()
    returning i64
    (ThirdPartyStoreFactory__clinit)
    return (ThirdPartyStoreFactory__sget_instance)
# jsig ThirdPartyStoreFactory__init_0 i64 -> i64
fn ThirdPartyStoreFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThirdPartyStoreFactory__initFields this)
    return 0:i64
# jsig ThirdPartyStoreFactory__new_0 -> i64
fn ThirdPartyStoreFactory__new_0 ()
    returning i64
    (ThirdPartyStoreFactory__clinit)
    local this : i64 = (jnew (deref jcid_ThirdPartyStoreFactory) (deref jsize_ThirdPartyStoreFactory))
    (ThirdPartyStoreFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

