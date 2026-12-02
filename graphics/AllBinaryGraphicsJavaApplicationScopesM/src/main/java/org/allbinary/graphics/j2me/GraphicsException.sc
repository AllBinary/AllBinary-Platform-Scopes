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
# jpackage org.allbinary.graphics.j2me
# jclass GraphicsException extends Exception
# jfield GraphicsException logUtil guiLog
global GraphicsException__sinit = 0:i64
# jsig GraphicsException__clinit -> i64
fn GraphicsException__clinit ()
    returning i64
    if ((deref GraphicsException__sinit) != 0:i64)
        return 0:i64
    GraphicsException__sinit = 1:i64
    (Exception__clinit)
    return 0:i64
# jsig GraphicsException__initFields i64 -> i64
fn GraphicsException__initFields (this)
    returning i64
    let this = (jI this)
    (GraphicsException__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsException__uset_guiLog this (GuiLog__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GraphicsException__init_3 i64 i64 i64 i64 -> i64
fn GraphicsException__init_3 (this p_msg p_obj p_method)
    returning i64
    let this = (jI this)
    let p_msg = (jI p_msg)
    let p_obj = (jI p_obj)
    let p_method = (jI p_method)
    local l_msg : i64 = p_msg
    local l_obj : i64 = p_obj
    local l_method : i64 = p_method
    (Exception__init_1 this (deref l_msg))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsException__initFields this)
    loop ()
        (jm_showDialog_1__hS (GraphicsException__uget_guiLog this) (deref l_msg))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_4__hSOSO (GraphicsException__uget_logUtil this) (deref l_msg) (deref l_obj) (deref l_method) this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GraphicsException__new_3 i64 i64 i64 -> i64
fn GraphicsException__new_3 (p_msg p_obj p_method)
    returning i64
    let p_msg = (jI p_msg)
    let p_obj = (jI p_obj)
    let p_method = (jI p_method)
    (GraphicsException__clinit)
    local this : i64 = (jnew (deref jcid_GraphicsException) (deref jsize_GraphicsException))
    (GraphicsException__init_3 (deref this) p_msg p_obj p_method)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GraphicsException__init_b_3 i64 i64 i64 i64 -> i64
fn GraphicsException__init_b_3 (this p_msg p_className p_method)
    returning i64
    let this = (jI this)
    let p_msg = (jI p_msg)
    let p_className = (jI p_className)
    let p_method = (jI p_method)
    local l_msg : i64 = p_msg
    local l_className : i64 = p_className
    local l_method : i64 = p_method
    (Exception__init_1 this (deref l_msg))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsException__initFields this)
    loop ()
        (jm_showDialog_1__hS (GraphicsException__uget_guiLog this) (deref l_msg))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_4__hSSSO (GraphicsException__uget_logUtil this) (deref l_msg) (deref l_className) (deref l_method) this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GraphicsException__new_b_3 i64 i64 i64 -> i64
fn GraphicsException__new_b_3 (p_msg p_className p_method)
    returning i64
    let p_msg = (jI p_msg)
    let p_className = (jI p_className)
    let p_method = (jI p_method)
    (GraphicsException__clinit)
    local this : i64 = (jnew (deref jcid_GraphicsException) (deref jsize_GraphicsException))
    (GraphicsException__init_b_3 (deref this) p_msg p_className p_method)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

