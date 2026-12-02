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
# jpackage org.allbinary.business.user.commerce.inventory.item.custom
# jclass CustomItemData extends Object
global CustomItemData__sinit = 0:i64
global CustomItemData__sv_PACKAGE = 0:i64
# jsig CustomItemData__sget_PACKAGE -> i64
fn CustomItemData__sget_PACKAGE ()
    returning i64
    (CustomItemData__clinit)
    return (deref CustomItemData__sv_PACKAGE)
# jsig CustomItemData__sset_PACKAGE i64 -> i64
fn CustomItemData__sset_PACKAGE (v)
    returning i64
    let v = (jI v)
    (CustomItemData__clinit)
    CustomItemData__sv_PACKAGE = v
    return v
# jsig CustomItemData__clinit -> i64
fn CustomItemData__clinit ()
    returning i64
    if ((deref CustomItemData__sinit) != 0:i64)
        return 0:i64
    CustomItemData__sinit = 1:i64
    (Object__clinit)
    CustomItemData__sv_PACKAGE = (jr_str "CUSTOMITEM_PACKAGE")
    return 0:i64
# jsig CustomItemData__initFields i64 -> i64
fn CustomItemData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomItemData__init_0 i64 -> i64
fn CustomItemData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomItemData__initFields this)
# jsig CustomItemData__new_0 -> i64
fn CustomItemData__new_0 ()
    returning i64
    (CustomItemData__clinit)
    local this : i64 = (jnew (deref jcid_CustomItemData) (deref jsize_CustomItemData))
    (CustomItemData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

