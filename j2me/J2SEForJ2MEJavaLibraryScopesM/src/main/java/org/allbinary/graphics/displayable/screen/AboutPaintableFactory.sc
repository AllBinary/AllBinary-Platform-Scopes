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
# jclass AboutPaintableFactory extends Object
# jfield AboutPaintableFactory paintableArray
global AboutPaintableFactory__sinit = 0:i64
global AboutPaintableFactory__sv_instance = 0:i64
# jsig AboutPaintableFactory__sget_instance -> i64
fn AboutPaintableFactory__sget_instance ()
    returning i64
    (AboutPaintableFactory__clinit)
    return (deref AboutPaintableFactory__sv_instance)
# jsig AboutPaintableFactory__sset_instance i64 -> i64
fn AboutPaintableFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AboutPaintableFactory__clinit)
    AboutPaintableFactory__sv_instance = v
    return v
# jsig AboutPaintableFactory__clinit -> i64
fn AboutPaintableFactory__clinit ()
    returning i64
    if ((deref AboutPaintableFactory__sinit) != 0:i64)
        return 0:i64
    AboutPaintableFactory__sinit = 1:i64
    (Object__clinit)
    AboutPaintableFactory__sv_instance = (AboutPaintableFactory__new_0)
    return 0:i64
# jsig AboutPaintableFactory__initFields i64 -> i64
fn AboutPaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AboutPaintableFactory__uset_paintableArray this (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (NullPaintable__s_getInstance_0)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AboutPaintableFactory__s_getInstance_0 -> i64
fn AboutPaintableFactory__s_getInstance_0 ()
    returning i64
    (AboutPaintableFactory__clinit)
    return (AboutPaintableFactory__sget_instance)
# jsig AboutPaintableFactory__init_0 i64 -> i64
fn AboutPaintableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintableFactory__initFields this)
    local l_INFO : i64 = (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 (jr_str "Built with the")) (jr_aput ja1 1:i64 (jr_str "AllBinary Platform")) (jr_aput ja1 2:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) (jr_aput ja1 3:i64 (jr_str "Comments or Questions:")) (jr_aput ja1 4:i64 (jr_str "support@allbinary.com")) ja1)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_DEVELOPERS : i64 = (do (let ja2 = (jr_newArray 2:i64)) (jr_aput ja2 0:i64 (jr_str "Developed By:")) (jr_aput ja2 1:i64 (jr_str "Travis Berthelot")) ja2)
    (AboutPaintableFactory__uset_paintableArray this (jm_getPaintableArrayInstance_0 (AboutPaintable__s_getInstance_2__hAA__xStringA_StringA (deref l_INFO) (deref l_DEVELOPERS))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AboutPaintableFactory__new_0 -> i64
fn AboutPaintableFactory__new_0 ()
    returning i64
    (AboutPaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_AboutPaintableFactory) (deref jsize_AboutPaintableFactory))
    (AboutPaintableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

