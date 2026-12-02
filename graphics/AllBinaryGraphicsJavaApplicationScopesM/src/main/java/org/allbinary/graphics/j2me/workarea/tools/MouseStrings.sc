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
# jpackage org.allbinary.graphics.j2me.workarea.tools
# jclass MouseStrings extends Object
# jfield MouseStrings MOUSE_PRESSED MOUSE_RELEASED MOUSE_CLICKED MOUSE_DRAGGED MOUSE_MOVED MOUSE_PRESSED_LABEL MOUSE_RELEASED_LABEL MOUSE_CLICKED_LABEL MOUSE_DRAGGED_LABEL MOUSE_MOVED_LABEL
global MouseStrings__sinit = 0:i64
global MouseStrings__sv_instance = 0:i64
# jsig MouseStrings__sget_instance -> i64
fn MouseStrings__sget_instance ()
    returning i64
    (MouseStrings__clinit)
    return (deref MouseStrings__sv_instance)
# jsig MouseStrings__sset_instance i64 -> i64
fn MouseStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (MouseStrings__clinit)
    MouseStrings__sv_instance = v
    return v
# jsig MouseStrings__clinit -> i64
fn MouseStrings__clinit ()
    returning i64
    if ((deref MouseStrings__sinit) != 0:i64)
        return 0:i64
    MouseStrings__sinit = 1:i64
    (Object__clinit)
    MouseStrings__sv_instance = (MouseStrings__new_0)
    return 0:i64
# jsig MouseStrings__initFields i64 -> i64
fn MouseStrings__initFields (this)
    returning i64
    let this = (jI this)
    (MouseStrings__uset_MOUSE_PRESSED this (jr_str "mousePressed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_RELEASED this (jr_str "mouseReleased"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_CLICKED this (jr_str "mouseClicked"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_DRAGGED this (jr_str "mouseDragged"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_MOVED this (jr_str "mouseMoved"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_PRESSED_LABEL this (jr_concat (jr_str "MousePressed") (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_RELEASED_LABEL this (jr_concat (jr_str "MouseReleased") (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_CLICKED_LABEL this (jr_concat (jr_str "MouseClicked") (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_DRAGGED_LABEL this (jr_concat (jr_str "MouseDragged") (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseStrings__uset_MOUSE_MOVED_LABEL this (jr_concat (jr_str "MouseMoved") (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MouseStrings__init_0 i64 -> i64
fn MouseStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MouseStrings__initFields this)
# jsig MouseStrings__new_0 -> i64
fn MouseStrings__new_0 ()
    returning i64
    (MouseStrings__clinit)
    local this : i64 = (jnew (deref jcid_MouseStrings) (deref jsize_MouseStrings))
    (MouseStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseStrings__s_getInstance_0 -> i64
fn MouseStrings__s_getInstance_0 ()
    returning i64
    (MouseStrings__clinit)
    return (MouseStrings__sget_instance)

