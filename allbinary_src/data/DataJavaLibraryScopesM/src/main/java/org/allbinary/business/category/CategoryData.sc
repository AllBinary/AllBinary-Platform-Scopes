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
# jpackage org.allbinary.business.category
# jclass CategoryData extends Object
# jfield CategoryData PARENT NAME PATH LABEL VIEW LEVEL REQUEST ROOTCATEGORY UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
global CategoryData__sinit = 0:i64
global CategoryData__sv_instance = 0:i64
# jsig CategoryData__sget_instance -> i64
fn CategoryData__sget_instance ()
    returning i64
    (CategoryData__clinit)
    return (deref CategoryData__sv_instance)
# jsig CategoryData__sset_instance i64 -> i64
fn CategoryData__sset_instance (v)
    returning i64
    let v = (jI v)
    (CategoryData__clinit)
    CategoryData__sv_instance = v
    return v
# jsig CategoryData__clinit -> i64
fn CategoryData__clinit ()
    returning i64
    if ((deref CategoryData__sinit) != 0:i64)
        return 0:i64
    CategoryData__sinit = 1:i64
    (Object__clinit)
    CategoryData__sv_instance = (CategoryData__new_0)
    return 0:i64
# jsig CategoryData__initFields i64 -> i64
fn CategoryData__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryData__uset_PARENT this (jr_str "CATEGORY_PARENT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_NAME this (jr_str "CATEGORY_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_PATH this (jr_str "CATEGORY_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_LABEL this (jr_str "CATEGORY_LABEL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_VIEW this (jr_str "CATEGORY_VIEW_CATEGORY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_LEVEL this (jr_str "CATEGORY_LEVEL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_REQUEST this (jr_str "request"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_ROOTCATEGORY this (jr_str "Category"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_UNCRYPTED_EXTENSION this (jgetf_UNCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__uset_ENCRYPTED_EXTENSION this (jgetf_ENCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryData__s_getInstance_0 -> i64
fn CategoryData__s_getInstance_0 ()
    returning i64
    (CategoryData__clinit)
    return (CategoryData__sget_instance)
# jsig CategoryData__init_0 i64 -> i64
fn CategoryData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryData__initFields this)
    return 0:i64
# jsig CategoryData__new_0 -> i64
fn CategoryData__new_0 ()
    returning i64
    (CategoryData__clinit)
    local this : i64 = (jnew (deref jcid_CategoryData) (deref jsize_CategoryData))
    (CategoryData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

