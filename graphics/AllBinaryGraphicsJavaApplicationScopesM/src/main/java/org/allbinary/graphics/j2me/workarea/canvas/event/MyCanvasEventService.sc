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
# jpackage org.allbinary.graphics.j2me.workarea.canvas.event
# jclass MyCanvasEventService extends Object
global MyCanvasEventService__sinit = 0:i64
global MyCanvasEventService__sv_listenerList = 0:i64
# jsig MyCanvasEventService__sget_listenerList -> i64
fn MyCanvasEventService__sget_listenerList ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_listenerList)
# jsig MyCanvasEventService__sset_listenerList i64 -> i64
fn MyCanvasEventService__sset_listenerList (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_listenerList = v
    return v
global MyCanvasEventService__sv_DELETE = 0:i64
# jsig MyCanvasEventService__sget_DELETE -> i64
fn MyCanvasEventService__sget_DELETE ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_DELETE)
# jsig MyCanvasEventService__sset_DELETE i64 -> i64
fn MyCanvasEventService__sset_DELETE (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_DELETE = v
    return v
global MyCanvasEventService__sv_DUPLICATE = 0:i64
# jsig MyCanvasEventService__sget_DUPLICATE -> i64
fn MyCanvasEventService__sget_DUPLICATE ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_DUPLICATE)
# jsig MyCanvasEventService__sset_DUPLICATE i64 -> i64
fn MyCanvasEventService__sset_DUPLICATE (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_DUPLICATE = v
    return v
global MyCanvasEventService__sv_SELECT = 0:i64
# jsig MyCanvasEventService__sget_SELECT -> i64
fn MyCanvasEventService__sget_SELECT ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_SELECT)
# jsig MyCanvasEventService__sset_SELECT i64 -> i64
fn MyCanvasEventService__sset_SELECT (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_SELECT = v
    return v
global MyCanvasEventService__sv_ROTATE = 0:i64
# jsig MyCanvasEventService__sget_ROTATE -> i64
fn MyCanvasEventService__sget_ROTATE ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_ROTATE)
# jsig MyCanvasEventService__sset_ROTATE i64 -> i64
fn MyCanvasEventService__sset_ROTATE (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_ROTATE = v
    return v
global MyCanvasEventService__sv_EXPLODE = 0:i64
# jsig MyCanvasEventService__sget_EXPLODE -> i64
fn MyCanvasEventService__sget_EXPLODE ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_EXPLODE)
# jsig MyCanvasEventService__sset_EXPLODE i64 -> i64
fn MyCanvasEventService__sset_EXPLODE (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_EXPLODE = v
    return v
global MyCanvasEventService__sv_AUTOEXPLODE = 0:i64
# jsig MyCanvasEventService__sget_AUTOEXPLODE -> i64
fn MyCanvasEventService__sget_AUTOEXPLODE ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_AUTOEXPLODE)
# jsig MyCanvasEventService__sset_AUTOEXPLODE i64 -> i64
fn MyCanvasEventService__sset_AUTOEXPLODE (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_AUTOEXPLODE = v
    return v
global MyCanvasEventService__sv_CENTER = 0:i64
# jsig MyCanvasEventService__sget_CENTER -> i64
fn MyCanvasEventService__sget_CENTER ()
    returning i64
    (MyCanvasEventService__clinit)
    return (deref MyCanvasEventService__sv_CENTER)
# jsig MyCanvasEventService__sset_CENTER i64 -> i64
fn MyCanvasEventService__sset_CENTER (v)
    returning i64
    let v = (jI v)
    (MyCanvasEventService__clinit)
    MyCanvasEventService__sv_CENTER = v
    return v
# jsig MyCanvasEventService__clinit -> i64
fn MyCanvasEventService__clinit ()
    returning i64
    if ((deref MyCanvasEventService__sinit) != 0:i64)
        return 0:i64
    MyCanvasEventService__sinit = 1:i64
    (Object__clinit)
    MyCanvasEventService__sv_listenerList = (EventListenerList__new_0)
    MyCanvasEventService__sv_DELETE = (jr_str "delete")
    MyCanvasEventService__sv_DUPLICATE = (jr_str "duplicate")
    MyCanvasEventService__sv_SELECT = (jr_str "select")
    MyCanvasEventService__sv_ROTATE = (jr_str "rotate")
    MyCanvasEventService__sv_EXPLODE = (jr_str "explode")
    MyCanvasEventService__sv_AUTOEXPLODE = (jr_str "autoExplode")
    MyCanvasEventService__sv_CENTER = (jr_str "center")
    return 0:i64
# jsig MyCanvasEventService__initFields i64 -> i64
fn MyCanvasEventService__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyCanvasEventService__init_0 i64 -> i64
fn MyCanvasEventService__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvasEventService__initFields this)
    return 0:i64
# jsig MyCanvasEventService__new_0 -> i64
fn MyCanvasEventService__new_0 ()
    returning i64
    (MyCanvasEventService__clinit)
    local this : i64 = (jnew (deref jcid_MyCanvasEventService) (deref jsize_MyCanvasEventService))
    (MyCanvasEventService__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyCanvasEventService__s_addListener_1__pO i64 -> i64
fn MyCanvasEventService__s_addListener_1__pO (p_listener)
    returning i64
    let p_listener = (jI p_listener)
    (MyCanvasEventService__clinit)
    local l_listener : i64 = p_listener
    (jm_add_2__hOO__xClass_EventListener (MyCanvasEventService__sget_listenerList) (jr_classNameOf (deref l_listener)) (deref l_listener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvasEventService__s_removeListener_1__pO i64 -> i64
fn MyCanvasEventService__s_removeListener_1__pO (p_listener)
    returning i64
    let p_listener = (jI p_listener)
    (MyCanvasEventService__clinit)
    local l_listener : i64 = p_listener
    (jm_remove_2__hOO__xClass_EventListener (MyCanvasEventService__sget_listenerList) (jr_classNameOf (deref l_listener)) (deref l_listener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvasEventService__s_fire_1__pO i64 -> i64
fn MyCanvasEventService__s_fire_1__pO (p_evt)
    returning i64
    let p_evt = (jI p_evt)
    (MyCanvasEventService__clinit)
    local l_evt : i64 = p_evt
    local l_listeners : i64 = (jm_getListenerList_0 (MyCanvasEventService__uget_listenerList 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N67262 : bool = true
    loop ()
        if (not (deref jfirst_N67262))
            l_i = (ji ((deref l_i) + 2:i64))
            _;
        jfirst_N67262 = false
        if (not (jt (jb ((deref l_i) < (jr_alen (deref l_listeners))))))
            break;
        if (jt (jb ((jr_aget (deref l_listeners) (deref l_i)) == (jr_classNameOf (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64)))))))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyCanvasEventService__sget_DELETE)) == 0:i64)))
                (jm_delete_1__hO__xMyCanvasEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyCanvasEventService__sget_DUPLICATE)) == 0:i64)))
                    (jm_duplicate_1__hO__xMyCanvasEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyCanvasEventService__sget_SELECT)) == 0:i64)))
                        (jm_select_1__hO__xMyCanvasEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyCanvasEventService__sget_ROTATE)) == 0:i64)))
                            (jm_rotate_1__hO__xMyCanvasEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyCanvasEventService__sget_EXPLODE)) == 0:i64)))
                                (jm_explode_1__hO__xMyCanvasEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyCanvasEventService__sget_AUTOEXPLODE)) == 0:i64)))
                                    (jm_autoExplode_1__hO__xMyCanvasEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 (deref l_evt)) (MyCanvasEventService__sget_CENTER)) == 0:i64)))
                                        (jm_center_1__hO__xMyCanvasEvent (jr_aget (deref l_listeners) (ji ((deref l_i) + 1:i64))) (deref l_evt))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    _;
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

