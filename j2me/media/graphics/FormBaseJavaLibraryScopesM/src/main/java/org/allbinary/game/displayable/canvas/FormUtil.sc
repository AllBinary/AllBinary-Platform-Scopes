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
# jpackage org.allbinary.game.displayable.canvas
# jclass FormUtil extends Object
global FormUtil__sinit = 0:i64
global FormUtil__sv_instance = 0:i64
# jsig FormUtil__sget_instance -> i64
fn FormUtil__sget_instance ()
    returning i64
    (FormUtil__clinit)
    return (deref FormUtil__sv_instance)
# jsig FormUtil__sset_instance i64 -> i64
fn FormUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (FormUtil__clinit)
    FormUtil__sv_instance = v
    return v
# jsig FormUtil__clinit -> i64
fn FormUtil__clinit ()
    returning i64
    if ((deref FormUtil__sinit) != 0:i64)
        return 0:i64
    FormUtil__sinit = 1:i64
    (Object__clinit)
    FormUtil__sv_instance = (FormUtil__new_0)
    return 0:i64
# jsig FormUtil__initFields i64 -> i64
fn FormUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FormUtil__init_0 i64 -> i64
fn FormUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FormUtil__initFields this)
# jsig FormUtil__new_0 -> i64
fn FormUtil__new_0 ()
    returning i64
    (FormUtil__clinit)
    local this : i64 = (jnew (deref jcid_FormUtil) (deref jsize_FormUtil))
    (FormUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FormUtil__s_getInstance_0 -> i64
fn FormUtil__s_getInstance_0 ()
    returning i64
    (FormUtil__clinit)
    return (FormUtil__sget_instance)
# jsig FormUtil__m_createFormRectangle_0 i64 -> i64
fn FormUtil__m_createFormRectangle_0 (this)
    returning i64
    let this = (jI this)
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (Rectangle__new_3 (jm_createXY_2__hII (deref l_pointFactory) 30:i64 10:i64) (ji ((jm_getLastWidth_0 (deref l_displayInfo)) - 30:i64)) (ji ((jm_getLastHeight_0 (deref l_displayInfo)) - 35:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_rectangle)

