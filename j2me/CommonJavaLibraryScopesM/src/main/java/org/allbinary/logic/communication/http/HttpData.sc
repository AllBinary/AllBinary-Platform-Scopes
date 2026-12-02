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
# jpackage org.allbinary.logic.communication.http
# jclass HttpData extends Object
# jfield HttpData EQUALS PARAM_SEP URL_PARAM_SEP URL_LABEL
global HttpData__sinit = 0:i64
global HttpData__sv_instance = 0:i64
# jsig HttpData__sget_instance -> i64
fn HttpData__sget_instance ()
    returning i64
    (HttpData__clinit)
    return (deref HttpData__sv_instance)
# jsig HttpData__sset_instance i64 -> i64
fn HttpData__sset_instance (v)
    returning i64
    let v = (jI v)
    (HttpData__clinit)
    HttpData__sv_instance = v
    return v
# jsig HttpData__clinit -> i64
fn HttpData__clinit ()
    returning i64
    if ((deref HttpData__sinit) != 0:i64)
        return 0:i64
    HttpData__sinit = 1:i64
    (Object__clinit)
    HttpData__sv_instance = (HttpData__new_0)
    return 0:i64
# jsig HttpData__initFields i64 -> i64
fn HttpData__initFields (this)
    returning i64
    let this = (jI this)
    (HttpData__uset_URL_LABEL this (jr_str "Url: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpData__s_getInstance_0 -> i64
fn HttpData__s_getInstance_0 ()
    returning i64
    (HttpData__clinit)
    return (HttpData__sget_instance)
# jsig HttpData__init_0 i64 -> i64
fn HttpData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpData__initFields this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpData__uset_EQUALS this (jgetf_EQUALS (deref l_commonSeps)))
    (HttpData__uset_PARAM_SEP this (jgetf_AMPERSAND (deref l_commonSeps)))
    (HttpData__uset_URL_PARAM_SEP this (jgetf_QUESTION (deref l_commonSeps)))
    return 0:i64
# jsig HttpData__new_0 -> i64
fn HttpData__new_0 ()
    returning i64
    (HttpData__clinit)
    local this : i64 = (jnew (deref jcid_HttpData) (deref jsize_HttpData))
    (HttpData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

