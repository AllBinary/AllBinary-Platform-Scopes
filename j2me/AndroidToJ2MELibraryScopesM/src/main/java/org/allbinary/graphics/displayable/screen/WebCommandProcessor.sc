#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2022 AllBinary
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
# jpackage org.allbinary.graphics.displayable.screen
# jclass WebCommandProcessor extends Object
# jfield WebCommandProcessor logUtil aboutCommandProcessor WEB_VIEW_ACTIVITY list
global WebCommandProcessor__sinit = 0:i64
global WebCommandProcessor__sv_instance = 0:i64
# jsig WebCommandProcessor__sget_instance -> i64
fn WebCommandProcessor__sget_instance ()
    returning i64
    (WebCommandProcessor__clinit)
    return (deref WebCommandProcessor__sv_instance)
# jsig WebCommandProcessor__sset_instance i64 -> i64
fn WebCommandProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (WebCommandProcessor__clinit)
    WebCommandProcessor__sv_instance = v
    return v
# jsig WebCommandProcessor__clinit -> i64
fn WebCommandProcessor__clinit ()
    returning i64
    if ((deref WebCommandProcessor__sinit) != 0:i64)
        return 0:i64
    WebCommandProcessor__sinit = 1:i64
    (Object__clinit)
    WebCommandProcessor__sv_instance = (WebCommandProcessor__new_0)
    return 0:i64
# jsig WebCommandProcessor__initFields i64 -> i64
fn WebCommandProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (WebCommandProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebCommandProcessor__uset_aboutCommandProcessor this (AboutCommandProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebCommandProcessor__uset_WEB_VIEW_ACTIVITY this (jr_str "org.allbinary.android.activity.WebViewActivity"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebCommandProcessor__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WebCommandProcessor__init_0 i64 -> i64
fn WebCommandProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WebCommandProcessor__initFields this)
# jsig WebCommandProcessor__new_0 -> i64
fn WebCommandProcessor__new_0 ()
    returning i64
    (WebCommandProcessor__clinit)
    local this : i64 = (jnew (deref jcid_WebCommandProcessor) (deref jsize_WebCommandProcessor))
    (WebCommandProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WebCommandProcessor__s_getInstance_0 -> i64
fn WebCommandProcessor__s_getInstance_0 ()
    returning i64
    (WebCommandProcessor__clinit)
    return (WebCommandProcessor__sget_instance)
# jsig WebCommandProcessor__m_process_3__pOOO__xCommandListener_Command_Canvas i64 i64 i64 i64 -> i64
fn WebCommandProcessor__m_process_3__pOOO__xCommandListener_Command_Canvas (this p_midletCommandListener p_command p_canvas)
    returning i64
    let this = (jI this)
    let p_midletCommandListener = (jI p_midletCommandListener)
    let p_command = (jI p_command)
    let p_canvas = (jI p_canvas)
    local l_midletCommandListener : i64 = p_midletCommandListener
    local l_command : i64 = p_command
    local l_canvas : i64 = p_canvas
    loop ()
        local l_context : i64 = (jm_getContext_0 (WebCommandProcessor__uget_aboutCommandProcessor this))
        if ((deref jexc) != 0:i64)
            break;
        local l_intent : i64 = (Intent__new_2 (deref l_context) (jm_loadClass_1__hS (jm_getClassClassLoader_1__hO (TsUtil__s_getInstance_0) this) (WebCommandProcessor__uget_WEB_VIEW_ACTIVITY this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putExtra_2__hSO__xString_String (deref l_intent) (jgetf_URL (WebCommandProcessor__uget_aboutCommandProcessor this)) (jm_removeAt_1__hI (WebCommandProcessor__uget_list this) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setFlags_1__hU (deref l_intent) (Intent__sget_FLAG_ACTIVITY_NEW_TASK))
        if ((deref jexc) != 0:i64)
            break;
        (jm_startActivity_1__hO__xIntent (deref l_context) (deref l_intent))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_ClassNotFoundException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (WebCommandProcessor__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "process") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

