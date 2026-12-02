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
# jpackage org.allbinary.business.advertisement.affiliate.sales
# jclass AffiliateSales extends Object
global AffiliateSales__sinit = 0:i64
# jsig AffiliateSales__clinit -> i64
fn AffiliateSales__clinit ()
    returning i64
    if ((deref AffiliateSales__sinit) != 0:i64)
        return 0:i64
    AffiliateSales__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AffiliateSales__initFields i64 -> i64
fn AffiliateSales__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AffiliateSales__init_0 i64 -> i64
fn AffiliateSales__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AffiliateSales__initFields this)
    return 0:i64
# jsig AffiliateSales__new_0 -> i64
fn AffiliateSales__new_0 ()
    returning i64
    (AffiliateSales__clinit)
    local this : i64 = (jnew (deref jcid_AffiliateSales) (deref jsize_AffiliateSales))
    (AffiliateSales__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AffiliateSales__m_isValid_0 i64 -> i64
fn AffiliateSales__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64

