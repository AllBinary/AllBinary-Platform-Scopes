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
# jpackage org.allbinary.logic.visual.transform.template.customizer.hedges.heading
# jclass HeadingData extends Object
global HeadingData__sinit = 0:i64
global HeadingData__sv_NAME = 0:i64
# jsig HeadingData__sget_NAME -> i64
fn HeadingData__sget_NAME ()
    returning i64
    (HeadingData__clinit)
    return (deref HeadingData__sv_NAME)
# jsig HeadingData__sset_NAME i64 -> i64
fn HeadingData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (HeadingData__clinit)
    HeadingData__sv_NAME = v
    return v
# jsig HeadingData__clinit -> i64
fn HeadingData__clinit ()
    returning i64
    if ((deref HeadingData__sinit) != 0:i64)
        return 0:i64
    HeadingData__sinit = 1:i64
    (Object__clinit)
    HeadingData__sv_NAME = (jr_str "HEADER_NAME")
    return 0:i64
# jsig HeadingData__initFields i64 -> i64
fn HeadingData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HeadingData__init_0 i64 -> i64
fn HeadingData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingData__initFields this)
    return 0:i64
# jsig HeadingData__new_0 -> i64
fn HeadingData__new_0 ()
    returning i64
    (HeadingData__clinit)
    local this : i64 = (jnew (deref jcid_HeadingData) (deref jsize_HeadingData))
    (HeadingData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

