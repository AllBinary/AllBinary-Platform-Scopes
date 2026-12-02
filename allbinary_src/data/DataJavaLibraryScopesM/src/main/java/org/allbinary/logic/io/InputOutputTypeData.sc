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
# jpackage org.allbinary.logic.io
# jclass InputOutputTypeData extends Object
# jfield InputOutputTypeData NAME FILE RESPONSE DB JSP JSP_FRAGMENT PHP ASP PL DEFAULT DEFAULT_FRAGMENT
global InputOutputTypeData__sinit = 0:i64
global InputOutputTypeData__sv_instance = 0:i64
# jsig InputOutputTypeData__sget_instance -> i64
fn InputOutputTypeData__sget_instance ()
    returning i64
    (InputOutputTypeData__clinit)
    return (deref InputOutputTypeData__sv_instance)
# jsig InputOutputTypeData__sset_instance i64 -> i64
fn InputOutputTypeData__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputOutputTypeData__clinit)
    InputOutputTypeData__sv_instance = v
    return v
# jsig InputOutputTypeData__clinit -> i64
fn InputOutputTypeData__clinit ()
    returning i64
    if ((deref InputOutputTypeData__sinit) != 0:i64)
        return 0:i64
    InputOutputTypeData__sinit = 1:i64
    (Object__clinit)
    InputOutputTypeData__sv_instance = (InputOutputTypeData__new_0)
    return 0:i64
# jsig InputOutputTypeData__initFields i64 -> i64
fn InputOutputTypeData__initFields (this)
    returning i64
    let this = (jI this)
    (InputOutputTypeData__uset_NAME this (jr_str "INPUT_OUTPUT_TYPE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_FILE this (jr_str "INPUT_OUTPUT_TYPE_FILE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_RESPONSE this (jr_str "INPUT_OUTPUT_TYPE_RESPONSE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_DB this (jr_str "INPUT_OUTPUT_TYPE_DB"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_JSP this (jr_str "jsp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_JSP_FRAGMENT this (jr_str "jspf"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_PHP this (jr_str "php"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_ASP this (jr_str "asp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_PL this (jr_str "pl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_DEFAULT this (InputOutputTypeData__uget_JSP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__uset_DEFAULT_FRAGMENT this (InputOutputTypeData__uget_JSP_FRAGMENT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputOutputTypeData__s_getInstance_0 -> i64
fn InputOutputTypeData__s_getInstance_0 ()
    returning i64
    (InputOutputTypeData__clinit)
    return (InputOutputTypeData__sget_instance)
# jsig InputOutputTypeData__init_0 i64 -> i64
fn InputOutputTypeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputOutputTypeData__initFields this)
    return 0:i64
# jsig InputOutputTypeData__new_0 -> i64
fn InputOutputTypeData__new_0 ()
    returning i64
    (InputOutputTypeData__clinit)
    local this : i64 = (jnew (deref jcid_InputOutputTypeData) (deref jsize_InputOutputTypeData))
    (InputOutputTypeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

