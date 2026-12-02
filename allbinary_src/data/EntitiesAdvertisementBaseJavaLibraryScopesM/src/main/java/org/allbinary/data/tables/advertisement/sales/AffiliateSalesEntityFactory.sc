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
# jpackage org.allbinary.data.tables.advertisement.sales
# jclass AffiliateSalesEntityFactory extends Object
global AffiliateSalesEntityFactory__sinit = 0:i64
global AffiliateSalesEntityFactory__sv_CLASSNAME = 0:i64
# jsig AffiliateSalesEntityFactory__sget_CLASSNAME -> i64
fn AffiliateSalesEntityFactory__sget_CLASSNAME ()
    returning i64
    (AffiliateSalesEntityFactory__clinit)
    return (deref AffiliateSalesEntityFactory__sv_CLASSNAME)
# jsig AffiliateSalesEntityFactory__sset_CLASSNAME i64 -> i64
fn AffiliateSalesEntityFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (AffiliateSalesEntityFactory__clinit)
    AffiliateSalesEntityFactory__sv_CLASSNAME = v
    return v
# jsig AffiliateSalesEntityFactory__clinit -> i64
fn AffiliateSalesEntityFactory__clinit ()
    returning i64
    if ((deref AffiliateSalesEntityFactory__sinit) != 0:i64)
        return 0:i64
    AffiliateSalesEntityFactory__sinit = 1:i64
    (Object__clinit)
    AffiliateSalesEntityFactory__sv_CLASSNAME = (jr_str "org.allbinary.data.tables.AffiliatesSalesEntity")
    return 0:i64
# jsig AffiliateSalesEntityFactory__initFields i64 -> i64
fn AffiliateSalesEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AffiliateSalesEntityFactory__init_0 i64 -> i64
fn AffiliateSalesEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AffiliateSalesEntityFactory__initFields this)
    return 0:i64
# jsig AffiliateSalesEntityFactory__new_0 -> i64
fn AffiliateSalesEntityFactory__new_0 ()
    returning i64
    (AffiliateSalesEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_AffiliateSalesEntityFactory) (deref jsize_AffiliateSalesEntityFactory))
    (AffiliateSalesEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AffiliateSalesEntityFactory__s_getInstance_0 -> i64
fn AffiliateSalesEntityFactory__s_getInstance_0 ()
    returning i64
    (AffiliateSalesEntityFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (AffiliateSalesEntity__new_0)

