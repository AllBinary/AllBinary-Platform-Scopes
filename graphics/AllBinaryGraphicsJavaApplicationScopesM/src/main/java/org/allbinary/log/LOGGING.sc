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
# jpackage org.allbinary.log
# jclass LOGGING extends Object
# jfield LOGGING name
global LOGGING__sinit = 0:i64
global LOGGING__sv_logging = 0:i64
# jsig LOGGING__sget_logging -> i64
fn LOGGING__sget_logging ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_logging)
# jsig LOGGING__sset_logging i64 -> i64
fn LOGGING__sset_logging (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_logging = v
    return v
global LOGGING__sv_GRAPHICSPAINT = 0:i64
# jsig LOGGING__sget_GRAPHICSPAINT -> i64
fn LOGGING__sget_GRAPHICSPAINT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_GRAPHICSPAINT)
# jsig LOGGING__sset_GRAPHICSPAINT i64 -> i64
fn LOGGING__sset_GRAPHICSPAINT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_GRAPHICSPAINT = v
    return v
global LOGGING__sv_GRAPHICSCREATION = 0:i64
# jsig LOGGING__sget_GRAPHICSCREATION -> i64
fn LOGGING__sget_GRAPHICSCREATION ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_GRAPHICSCREATION)
# jsig LOGGING__sset_GRAPHICSCREATION i64 -> i64
fn LOGGING__sset_GRAPHICSCREATION (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_GRAPHICSCREATION = v
    return v
global LOGGING__sv_GRAPHICSDELETION = 0:i64
# jsig LOGGING__sget_GRAPHICSDELETION -> i64
fn LOGGING__sget_GRAPHICSDELETION ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_GRAPHICSDELETION)
# jsig LOGGING__sset_GRAPHICSDELETION i64 -> i64
fn LOGGING__sset_GRAPHICSDELETION (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_GRAPHICSDELETION = v
    return v
global LOGGING__sv_LOADINGERROR = 0:i64
# jsig LOGGING__sget_LOADINGERROR -> i64
fn LOGGING__sget_LOADINGERROR ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_LOADINGERROR)
# jsig LOGGING__sset_LOADINGERROR i64 -> i64
fn LOGGING__sset_LOADINGERROR (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_LOADINGERROR = v
    return v
global LOGGING__sv_MENUEVENT = 0:i64
# jsig LOGGING__sget_MENUEVENT -> i64
fn LOGGING__sget_MENUEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_MENUEVENT)
# jsig LOGGING__sset_MENUEVENT i64 -> i64
fn LOGGING__sset_MENUEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_MENUEVENT = v
    return v
global LOGGING__sv_MOUSEEVENT = 0:i64
# jsig LOGGING__sget_MOUSEEVENT -> i64
fn LOGGING__sget_MOUSEEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_MOUSEEVENT)
# jsig LOGGING__sset_MOUSEEVENT i64 -> i64
fn LOGGING__sset_MOUSEEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_MOUSEEVENT = v
    return v
global LOGGING__sv_KEYEVENT = 0:i64
# jsig LOGGING__sget_KEYEVENT -> i64
fn LOGGING__sget_KEYEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_KEYEVENT)
# jsig LOGGING__sset_KEYEVENT i64 -> i64
fn LOGGING__sset_KEYEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_KEYEVENT = v
    return v
global LOGGING__sv_ACTIONEVENT = 0:i64
# jsig LOGGING__sget_ACTIONEVENT -> i64
fn LOGGING__sget_ACTIONEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_ACTIONEVENT)
# jsig LOGGING__sset_ACTIONEVENT i64 -> i64
fn LOGGING__sset_ACTIONEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_ACTIONEVENT = v
    return v
global LOGGING__sv_ADJUSTMENTEVENT = 0:i64
# jsig LOGGING__sget_ADJUSTMENTEVENT -> i64
fn LOGGING__sget_ADJUSTMENTEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_ADJUSTMENTEVENT)
# jsig LOGGING__sset_ADJUSTMENTEVENT i64 -> i64
fn LOGGING__sset_ADJUSTMENTEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_ADJUSTMENTEVENT = v
    return v
global LOGGING__sv_COMPONENTEVENT = 0:i64
# jsig LOGGING__sget_COMPONENTEVENT -> i64
fn LOGGING__sget_COMPONENTEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_COMPONENTEVENT)
# jsig LOGGING__sset_COMPONENTEVENT i64 -> i64
fn LOGGING__sset_COMPONENTEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_COMPONENTEVENT = v
    return v
global LOGGING__sv_CONTAINEREVENT = 0:i64
# jsig LOGGING__sget_CONTAINEREVENT -> i64
fn LOGGING__sget_CONTAINEREVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_CONTAINEREVENT)
# jsig LOGGING__sset_CONTAINEREVENT i64 -> i64
fn LOGGING__sset_CONTAINEREVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_CONTAINEREVENT = v
    return v
global LOGGING__sv_FOCUSEVENT = 0:i64
# jsig LOGGING__sget_FOCUSEVENT -> i64
fn LOGGING__sget_FOCUSEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_FOCUSEVENT)
# jsig LOGGING__sset_FOCUSEVENT i64 -> i64
fn LOGGING__sset_FOCUSEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_FOCUSEVENT = v
    return v
global LOGGING__sv_HIERARCHYEVENT = 0:i64
# jsig LOGGING__sget_HIERARCHYEVENT -> i64
fn LOGGING__sget_HIERARCHYEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_HIERARCHYEVENT)
# jsig LOGGING__sset_HIERARCHYEVENT i64 -> i64
fn LOGGING__sset_HIERARCHYEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_HIERARCHYEVENT = v
    return v
global LOGGING__sv_INPUTEVENT = 0:i64
# jsig LOGGING__sget_INPUTEVENT -> i64
fn LOGGING__sget_INPUTEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_INPUTEVENT)
# jsig LOGGING__sset_INPUTEVENT i64 -> i64
fn LOGGING__sset_INPUTEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_INPUTEVENT = v
    return v
global LOGGING__sv_INVOCATIONEVENT = 0:i64
# jsig LOGGING__sget_INVOCATIONEVENT -> i64
fn LOGGING__sget_INVOCATIONEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_INVOCATIONEVENT)
# jsig LOGGING__sset_INVOCATIONEVENT i64 -> i64
fn LOGGING__sset_INVOCATIONEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_INVOCATIONEVENT = v
    return v
global LOGGING__sv_ITEMEVENT = 0:i64
# jsig LOGGING__sget_ITEMEVENT -> i64
fn LOGGING__sget_ITEMEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_ITEMEVENT)
# jsig LOGGING__sset_ITEMEVENT i64 -> i64
fn LOGGING__sset_ITEMEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_ITEMEVENT = v
    return v
global LOGGING__sv_PAINTEVENT = 0:i64
# jsig LOGGING__sget_PAINTEVENT -> i64
fn LOGGING__sget_PAINTEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_PAINTEVENT)
# jsig LOGGING__sset_PAINTEVENT i64 -> i64
fn LOGGING__sset_PAINTEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_PAINTEVENT = v
    return v
global LOGGING__sv_TEXTEVENT = 0:i64
# jsig LOGGING__sget_TEXTEVENT -> i64
fn LOGGING__sget_TEXTEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_TEXTEVENT)
# jsig LOGGING__sset_TEXTEVENT i64 -> i64
fn LOGGING__sset_TEXTEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_TEXTEVENT = v
    return v
global LOGGING__sv_WINDOWEVENT = 0:i64
# jsig LOGGING__sget_WINDOWEVENT -> i64
fn LOGGING__sget_WINDOWEVENT ()
    returning i64
    (LOGGING__clinit)
    return (deref LOGGING__sv_WINDOWEVENT)
# jsig LOGGING__sset_WINDOWEVENT i64 -> i64
fn LOGGING__sset_WINDOWEVENT (v)
    returning i64
    let v = (jI v)
    (LOGGING__clinit)
    LOGGING__sv_WINDOWEVENT = v
    return v
# jsig LOGGING__clinit -> i64
fn LOGGING__clinit ()
    returning i64
    if ((deref LOGGING__sinit) != 0:i64)
        return 0:i64
    LOGGING__sinit = 1:i64
    (Object__clinit)
    LOGGING__sv_logging = (BasicArrayListD__new_0)
    LOGGING__sv_GRAPHICSPAINT = (LOGGING__new_1 (jr_str "Graphics Paint"))
    LOGGING__sv_GRAPHICSCREATION = (LOGGING__new_1 (jr_str "Graphics Creation"))
    LOGGING__sv_GRAPHICSDELETION = (LOGGING__new_1 (jr_str "Graphics Deletion"))
    LOGGING__sv_LOADINGERROR = (LOGGING__new_1 (jr_str "Loading Error"))
    LOGGING__sv_MENUEVENT = (LOGGING__new_1 (jr_str "Menu Action Event"))
    LOGGING__sv_MOUSEEVENT = (LOGGING__new_1 (jr_str "Mouse Action Event"))
    LOGGING__sv_KEYEVENT = (LOGGING__new_1 (jr_str "Keyboard Action Event"))
    LOGGING__sv_ACTIONEVENT = (LOGGING__new_1 (jr_str "Action Event"))
    LOGGING__sv_ADJUSTMENTEVENT = (LOGGING__new_1 (jr_str "Adjustment Action Event"))
    LOGGING__sv_COMPONENTEVENT = (LOGGING__new_1 (jr_str "Component Action Event"))
    LOGGING__sv_CONTAINEREVENT = (LOGGING__new_1 (jr_str "Container Action Event"))
    LOGGING__sv_FOCUSEVENT = (LOGGING__new_1 (jr_str "Focus Action Event"))
    LOGGING__sv_HIERARCHYEVENT = (LOGGING__new_1 (jr_str "Hierarchy Action Event"))
    LOGGING__sv_INPUTEVENT = (LOGGING__new_1 (jr_str "Input Action Event"))
    LOGGING__sv_INVOCATIONEVENT = (LOGGING__new_1 (jr_str "Invocation Action Event"))
    LOGGING__sv_ITEMEVENT = (LOGGING__new_1 (jr_str "Item Action Event"))
    LOGGING__sv_PAINTEVENT = (LOGGING__new_1 (jr_str "Paint Action Event"))
    LOGGING__sv_TEXTEVENT = (LOGGING__new_1 (jr_str "Text Action Event"))
    LOGGING__sv_WINDOWEVENT = (LOGGING__new_1 (jr_str "Window Action Event"))
    return 0:i64
# jsig LOGGING__initFields i64 -> i64
fn LOGGING__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LOGGING__init_1 i64 i64 -> i64
fn LOGGING__init_1 (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LOGGING__initFields this)
    (LOGGING__uset_name this (deref l_value))
    (jm_add_1__hS (LOGGING__sget_logging) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LOGGING__new_1 i64 -> i64
fn LOGGING__new_1 (p_value)
    returning i64
    let p_value = (jI p_value)
    (LOGGING__clinit)
    local this : i64 = (jnew (deref jcid_LOGGING) (deref jsize_LOGGING))
    (LOGGING__init_1 (deref this) p_value)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LOGGING__s_contains_1__pO i64 -> i64
fn LOGGING__s_contains_1__pO (p_logType)
    returning i64
    let p_logType = (jI p_logType)
    (LOGGING__clinit)
    local l_logType : i64 = p_logType
    return (jm_contains_1__hS (LOGGING__sget_logging) (jm_toString_0 (deref l_logType)))
# jsig LOGGING__m_toString_0 i64 -> i64
fn LOGGING__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (LOGGING__uget_name this)

