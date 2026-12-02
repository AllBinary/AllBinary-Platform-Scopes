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
# jpackage org.allbinary.graphics.canvas.transition.progress
# jclass ProgressCanvasFactory extends Object
global ProgressCanvasFactory__sinit = 0:i64
global ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN = 0:i64
# jsig ProgressCanvasFactory__sget_PROGRESS_FORM_SCREEN -> i64
fn ProgressCanvasFactory__sget_PROGRESS_FORM_SCREEN ()
    returning i64
    (ProgressCanvasFactory__clinit)
    return (deref ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN)
# jsig ProgressCanvasFactory__sset_PROGRESS_FORM_SCREEN i64 -> i64
fn ProgressCanvasFactory__sset_PROGRESS_FORM_SCREEN (v)
    returning i64
    let v = (jI v)
    (ProgressCanvasFactory__clinit)
    ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN = v
    return v
# jsig ProgressCanvasFactory__clinit -> i64
fn ProgressCanvasFactory__clinit ()
    returning i64
    if ((deref ProgressCanvasFactory__sinit) != 0:i64)
        return 0:i64
    ProgressCanvasFactory__sinit = 1:i64
    (Object__clinit)
    ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig ProgressCanvasFactory__initFields i64 -> i64
fn ProgressCanvasFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProgressCanvasFactory__init_0 i64 -> i64
fn ProgressCanvasFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ProgressCanvasFactory__initFields this)
# jsig ProgressCanvasFactory__new_0 -> i64
fn ProgressCanvasFactory__new_0 ()
    returning i64
    (ProgressCanvasFactory__clinit)
    local this : i64 = (jnew (deref jcid_ProgressCanvasFactory) (deref jsize_ProgressCanvasFactory))
    (ProgressCanvasFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProgressCanvasFactory__s_getInstance_0 -> i64
fn ProgressCanvasFactory__s_getInstance_0 ()
    returning i64
    (ProgressCanvasFactory__clinit)
    if (jt (jb ((ProgressCanvasFactory__sget_PROGRESS_FORM_SCREEN) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (ProgressCanvasFactory__sset_PROGRESS_FORM_SCREEN (AndroidBasicTitleProgressBar__new_3 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ProgressCanvasFactory__sget_PROGRESS_FORM_SCREEN)
# jsig ProgressCanvasFactory__s_getLazyInstance_0 -> i64
fn ProgressCanvasFactory__s_getLazyInstance_0 ()
    returning i64
    (ProgressCanvasFactory__clinit)
    return (NullPaintable__s_getInstance_0)

