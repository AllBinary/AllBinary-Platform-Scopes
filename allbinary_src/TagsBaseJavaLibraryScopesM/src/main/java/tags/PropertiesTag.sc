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
# jpackage tags
# jclass PropertiesTag extends CommandTag
# jfield PropertiesTag logUtil propertiesHashMap
global PropertiesTag__sinit = 0:i64
# jsig PropertiesTag__clinit -> i64
fn PropertiesTag__clinit ()
    returning i64
    if ((deref PropertiesTag__sinit) != 0:i64)
        return 0:i64
    PropertiesTag__sinit = 1:i64
    (CommandTag__clinit)
    return 0:i64
# jsig PropertiesTag__initFields i64 -> i64
fn PropertiesTag__initFields (this)
    returning i64
    let this = (jI this)
    (PropertiesTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PropertiesTag__init_0 i64 -> i64
fn PropertiesTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CommandTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropertiesTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (PropertiesTag__uget_logUtil this) (jgetf_START (PropertiesTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (PropertiesTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (PropertiesTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PropertiesTag__new_0 -> i64
fn PropertiesTag__new_0 ()
    returning i64
    (PropertiesTag__clinit)
    local this : i64 = (jnew (deref jcid_PropertiesTag) (deref jsize_PropertiesTag))
    (PropertiesTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PropertiesTag__m_getPropertiesHashMap_0 i64 -> i64
fn PropertiesTag__m_getPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (PropertiesTag__uget_propertiesHashMap this)
# jsig PropertiesTag__m_doEndTag_0 i64 -> i64
fn PropertiesTag__m_doEndTag_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (PropertiesTag__uget_logUtil this) (jr_str "Tag Ended") this (jr_str "doEndTag"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (PropertiesTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PropertiesTag__uget_EVAL_PAGE this)

