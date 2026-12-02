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
# jpackage org.allbinary.business.user.commerce.money.tax.components
# jclass TaxData extends Object
global TaxData__sinit = 0:i64
global TaxData__sv_NAME = 0:i64
# jsig TaxData__sget_NAME -> i64
fn TaxData__sget_NAME ()
    returning i64
    (TaxData__clinit)
    return (deref TaxData__sv_NAME)
# jsig TaxData__sset_NAME i64 -> i64
fn TaxData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TaxData__clinit)
    TaxData__sv_NAME = v
    return v
global TaxData__sv_RATE = 0:i64
# jsig TaxData__sget_RATE -> i64
fn TaxData__sget_RATE ()
    returning i64
    (TaxData__clinit)
    return (deref TaxData__sv_RATE)
# jsig TaxData__sset_RATE i64 -> i64
fn TaxData__sset_RATE (v)
    returning i64
    let v = (jI v)
    (TaxData__clinit)
    TaxData__sv_RATE = v
    return v
# jsig TaxData__clinit -> i64
fn TaxData__clinit ()
    returning i64
    if ((deref TaxData__sinit) != 0:i64)
        return 0:i64
    TaxData__sinit = 1:i64
    (Object__clinit)
    TaxData__sv_NAME = (jr_str "TAX_NAME")
    TaxData__sv_RATE = (jr_str "TAX_RATE")
    return 0:i64
# jsig TaxData__initFields i64 -> i64
fn TaxData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TaxData__init_0 i64 -> i64
fn TaxData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TaxData__initFields this)
    return 0:i64
# jsig TaxData__new_0 -> i64
fn TaxData__new_0 ()
    returning i64
    (TaxData__clinit)
    local this : i64 = (jnew (deref jcid_TaxData) (deref jsize_TaxData))
    (TaxData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

