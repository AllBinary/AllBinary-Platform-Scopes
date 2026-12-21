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
# jpackage org.allbinary.graphics.j2me.workarea.tools.event
# jclass MyGraphicItemEventService extends Object
global MyGraphicItemEventService__sinit = 0:i64
global MyGraphicItemEventService__sv_listenerList = 0:i64
# jsig MyGraphicItemEventService__sget_listenerList -> i64
fn MyGraphicItemEventService__sget_listenerList ()
    returning i64
    (MyGraphicItemEventService__clinit)
    return (deref MyGraphicItemEventService__sv_listenerList)
# jsig MyGraphicItemEventService__sset_listenerList i64 -> i64
fn MyGraphicItemEventService__sset_listenerList (v)
    returning i64
    let v = (jI v)
    (MyGraphicItemEventService__clinit)
    MyGraphicItemEventService__sv_listenerList = v
    return v
global MyGraphicItemEventService__sv_DELETE = 0:i64
# jsig MyGraphicItemEventService__sget_DELETE -> i64
fn MyGraphicItemEventService__sget_DELETE ()
    returning i64
    (MyGraphicItemEventService__clinit)
    return (deref MyGraphicItemEventService__sv_DELETE)
# jsig MyGraphicItemEventService__sset_DELETE i64 -> i64
fn MyGraphicItemEventService__sset_DELETE (v)
    returning i64
    let v = (jI v)
    (MyGraphicItemEventService__clinit)
    MyGraphicItemEventService__sv_DELETE = v
    return v
global MyGraphicItemEventService__sv_DESELECT = 0:i64
# jsig MyGraphicItemEventService__sget_DESELECT -> i64
fn MyGraphicItemEventService__sget_DESELECT ()
    returning i64
    (MyGraphicItemEventService__clinit)
    return (deref MyGraphicItemEventService__sv_DESELECT)
# jsig MyGraphicItemEventService__sset_DESELECT i64 -> i64
fn MyGraphicItemEventService__sset_DESELECT (v)
    returning i64
    let v = (jI v)
    (MyGraphicItemEventService__clinit)
    MyGraphicItemEventService__sv_DESELECT = v
    return v
global MyGraphicItemEventService__sv_SELECT = 0:i64
# jsig MyGraphicItemEventService__sget_SELECT -> i64
fn MyGraphicItemEventService__sget_SELECT ()
    returning i64
    (MyGraphicItemEventService__clinit)
    return (deref MyGraphicItemEventService__sv_SELECT)
# jsig MyGraphicItemEventService__sset_SELECT i64 -> i64
fn MyGraphicItemEventService__sset_SELECT (v)
    returning i64
    let v = (jI v)
    (MyGraphicItemEventService__clinit)
    MyGraphicItemEventService__sv_SELECT = v
    return v
global MyGraphicItemEventService__sv_DUPLICATE = 0:i64
# jsig MyGraphicItemEventService__sget_DUPLICATE -> i64
fn MyGraphicItemEventService__sget_DUPLICATE ()
    returning i64
    (MyGraphicItemEventService__clinit)
    return (deref MyGraphicItemEventService__sv_DUPLICATE)
# jsig MyGraphicItemEventService__sset_DUPLICATE i64 -> i64
fn MyGraphicItemEventService__sset_DUPLICATE (v)
    returning i64
    let v = (jI v)
    (MyGraphicItemEventService__clinit)
    MyGraphicItemEventService__sv_DUPLICATE = v
    return v
global MyGraphicItemEventService__sv_ROTATE = 0:i64
# jsig MyGraphicItemEventService__sget_ROTATE -> i64
fn MyGraphicItemEventService__sget_ROTATE ()
    returning i64
    (MyGraphicItemEventService__clinit)
    return (deref MyGraphicItemEventService__sv_ROTATE)
# jsig MyGraphicItemEventService__sset_ROTATE i64 -> i64
fn MyGraphicItemEventService__sset_ROTATE (v)
    returning i64
    let v = (jI v)
    (MyGraphicItemEventService__clinit)
    MyGraphicItemEventService__sv_ROTATE = v
    return v
# jsig MyGraphicItemEventService__clinit -> i64
fn MyGraphicItemEventService__clinit ()
    returning i64
    if ((deref MyGraphicItemEventService__sinit) != 0:i64)
        return 0:i64
    MyGraphicItemEventService__sinit = 1:i64
    (Object__clinit)
    MyGraphicItemEventService__sv_listenerList = (EventListenerList__new_0)
    MyGraphicItemEventService__sv_DELETE = (jr_str "delete")
    MyGraphicItemEventService__sv_DESELECT = (jr_str "deselect")
    MyGraphicItemEventService__sv_SELECT = (jr_str "select")
    MyGraphicItemEventService__sv_DUPLICATE = (jr_str "duplicate")
    MyGraphicItemEventService__sv_ROTATE = (jr_str "rotate")
    return 0:i64
# jsig MyGraphicItemEventService__initFields i64 -> i64
fn MyGraphicItemEventService__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyGraphicItemEventService__init_0 i64 -> i64
fn MyGraphicItemEventService__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyGraphicItemEventService__initFields this)
    return 0:i64
# jsig MyGraphicItemEventService__new_0 -> i64
fn MyGraphicItemEventService__new_0 ()
    returning i64
    (MyGraphicItemEventService__clinit)
    local this : i64 = (jnew (deref jcid_MyGraphicItemEventService) (deref jsize_MyGraphicItemEventService))
    (MyGraphicItemEventService__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyGraphicItemEventService__s_addListener_1__pO i64 -> i64
fn MyGraphicItemEventService__s_addListener_1__pO (p_listener)
    returning i64
    let p_listener = (jI p_listener)
    (MyGraphicItemEventService__clinit)
    local l_listener : i64 = p_listener
    (jm_add_2__hOO__xClass_EventListener (MyGraphicItemEventService__sget_listenerList) (jr_classNameOf (deref l_listener)) (deref l_listener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyGraphicItemEventService__s_removeListener_1__pO i64 -> i64
fn MyGraphicItemEventService__s_removeListener_1__pO (p_listener)
    returning i64
    let p_listener = (jI p_listener)
    (MyGraphicItemEventService__clinit)
    local l_listener : i64 = p_listener
    (jm_remove_2__hOO__xClass_EventListener (MyGraphicItemEventService__sget_listenerList) (jr_classNameOf (deref l_listener)) (deref l_listener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyGraphicItemEventService__s_fire_1__pO i64 -> i64
fn MyGraphicItemEventService__s_fire_1__pO (p_evt)
    returning i64
    let p_evt = (jI p_evt)
    (MyGraphicItemEventService__clinit)
    local l_evt : i64 = p_evt
    local l_listeners : i64 = (jm_getListenerList_0 (MyGraphicItemEventService__uget_listenerList 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N67172 : bool = true
    loop ()
        if (not (deref jfirst_N67172))
            l_i = (ji ((deref l_i) + 2:i64))
            _;
        jfirst_N67172 = false
        if (not (jt (jb ((deref l_i) < (jr_alen (deref l_listeners))))))
            break;
        if (jt (jb ((jr_aget (deref l_listeners) (deref l_i)) == (jr_classNameOf (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64)))))))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyGraphicItemEventService__sget_SELECT)) == 0:i64)))
                (jm_highlight_1__hO__xMyGraphicItemEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyGraphicItemEventService__sget_DESELECT)) == 0:i64)))
                    (jm_deselect_1__hO__xMyGraphicItemEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyGraphicItemEventService__sget_DELETE)) == 0:i64)))
                        (jm_delete_1__hO__xMyGraphicItemEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyGraphicItemEventService__sget_DUPLICATE)) == 0:i64)))
                            (jm_duplicate_1__hO__xMyGraphicItemEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyGraphicItemEventService__sget_ROTATE)) == 0:i64)))
                                (jm_rotate_1__hO__xMyGraphicItemEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

