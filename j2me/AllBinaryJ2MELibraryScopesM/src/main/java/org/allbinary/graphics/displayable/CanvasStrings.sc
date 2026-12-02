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
# jpackage org.allbinary.graphics.displayable
# jclass CanvasStrings extends Object
# jfield CanvasStrings CONSTRUCTOR PAUSE UN_PAUSE SET_FULL_SCREEN_MODE SIZE_CHANGED SCALED_IMAGES PAINT ON_DISPLAY_CHANGE_EVENT UPDATE_MEASUREMENT FD_WIDTH FD_HEIGHT EMPTY_CHILD_NAME_LIST ABOUT OPTIONS FONT_ATLAS OBJ_MODEL MD2_MODEL _PNG
global CanvasStrings__sinit = 0:i64
global CanvasStrings__sv_instance = 0:i64
# jsig CanvasStrings__sget_instance -> i64
fn CanvasStrings__sget_instance ()
    returning i64
    (CanvasStrings__clinit)
    return (deref CanvasStrings__sv_instance)
# jsig CanvasStrings__sset_instance i64 -> i64
fn CanvasStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (CanvasStrings__clinit)
    CanvasStrings__sv_instance = v
    return v
# jsig CanvasStrings__clinit -> i64
fn CanvasStrings__clinit ()
    returning i64
    if ((deref CanvasStrings__sinit) != 0:i64)
        return 0:i64
    CanvasStrings__sinit = 1:i64
    (Object__clinit)
    CanvasStrings__sv_instance = (CanvasStrings__new_0)
    return 0:i64
# jsig CanvasStrings__initFields i64 -> i64
fn CanvasStrings__initFields (this)
    returning i64
    let this = (jI this)
    (CanvasStrings__uset_CONSTRUCTOR this (jr_str "MyCanvas::MyCanvas"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_PAUSE this (jr_str "MyCanvas::pause"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_UN_PAUSE this (jr_str "MyCanvas::unPause"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_SET_FULL_SCREEN_MODE this (jr_str "setFullScreenMode"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_SIZE_CHANGED this (jr_str "sizeChanged"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_SCALED_IMAGES this (jr_str "scaledImages"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_PAINT this (jr_str "paint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_ON_DISPLAY_CHANGE_EVENT this (jr_str "onDisplayChangeEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_UPDATE_MEASUREMENT this (jr_str "updateMeasurement"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_FD_WIDTH this (jr_str " font/display width: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_FD_HEIGHT this (jr_str " font/display height: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_EMPTY_CHILD_NAME_LIST this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_ABOUT this (jr_str "About"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_OPTIONS this (jr_str "Options"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_FONT_ATLAS this (jr_str "/font.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_OBJ_MODEL this (jr_str "_obj"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset_MD2_MODEL this (jr_str "_md2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasStrings__uset__PNG this (jr_str ".png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasStrings__init_0 i64 -> i64
fn CanvasStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CanvasStrings__initFields this)
# jsig CanvasStrings__new_0 -> i64
fn CanvasStrings__new_0 ()
    returning i64
    (CanvasStrings__clinit)
    local this : i64 = (jnew (deref jcid_CanvasStrings) (deref jsize_CanvasStrings))
    (CanvasStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasStrings__s_getInstance_0 -> i64
fn CanvasStrings__s_getInstance_0 ()
    returning i64
    (CanvasStrings__clinit)
    return (CanvasStrings__sget_instance)

