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
# jpackage org.allbinary.business.user.commerce.inventory.item.option
# jclass XmlOptionItemData extends Object
global XmlOptionItemData__sinit = 0:i64
global XmlOptionItemData__sv_XML_FILE_STATUS = 0:i64
# jsig XmlOptionItemData__sget_XML_FILE_STATUS -> i64
fn XmlOptionItemData__sget_XML_FILE_STATUS ()
    returning i64
    (XmlOptionItemData__clinit)
    return (deref XmlOptionItemData__sv_XML_FILE_STATUS)
# jsig XmlOptionItemData__sset_XML_FILE_STATUS i64 -> i64
fn XmlOptionItemData__sset_XML_FILE_STATUS (v)
    returning i64
    let v = (jI v)
    (XmlOptionItemData__clinit)
    XmlOptionItemData__sv_XML_FILE_STATUS = v
    return v
global XmlOptionItemData__sv_OPTION_XML_FILE = 0:i64
# jsig XmlOptionItemData__sget_OPTION_XML_FILE -> i64
fn XmlOptionItemData__sget_OPTION_XML_FILE ()
    returning i64
    (XmlOptionItemData__clinit)
    return (deref XmlOptionItemData__sv_OPTION_XML_FILE)
# jsig XmlOptionItemData__sset_OPTION_XML_FILE i64 -> i64
fn XmlOptionItemData__sset_OPTION_XML_FILE (v)
    returning i64
    let v = (jI v)
    (XmlOptionItemData__clinit)
    XmlOptionItemData__sv_OPTION_XML_FILE = v
    return v
# jsig XmlOptionItemData__clinit -> i64
fn XmlOptionItemData__clinit ()
    returning i64
    if ((deref XmlOptionItemData__sinit) != 0:i64)
        return 0:i64
    XmlOptionItemData__sinit = 1:i64
    (Object__clinit)
    XmlOptionItemData__sv_XML_FILE_STATUS = (jr_str "XMLOPTIONITEM_XML_FILE_STATUS")
    XmlOptionItemData__sv_OPTION_XML_FILE = (jr_str "XMLOPTIONITEM_OPTION_XML_FILE")
    return 0:i64
# jsig XmlOptionItemData__initFields i64 -> i64
fn XmlOptionItemData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XmlOptionItemData__init_0 i64 -> i64
fn XmlOptionItemData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (XmlOptionItemData__initFields this)
# jsig XmlOptionItemData__new_0 -> i64
fn XmlOptionItemData__new_0 ()
    returning i64
    (XmlOptionItemData__clinit)
    local this : i64 = (jnew (deref jcid_XmlOptionItemData) (deref jsize_XmlOptionItemData))
    (XmlOptionItemData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

