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
# jpackage org.allbinary.input.automation
# jclass ImageOutputData extends Object
global ImageOutputData__sinit = 0:i64
global ImageOutputData__sv_SAVE_PATH = 0:i64
# jsig ImageOutputData__sget_SAVE_PATH -> i64
fn ImageOutputData__sget_SAVE_PATH ()
    returning i64
    (ImageOutputData__clinit)
    return (deref ImageOutputData__sv_SAVE_PATH)
# jsig ImageOutputData__sset_SAVE_PATH i64 -> i64
fn ImageOutputData__sset_SAVE_PATH (v)
    returning i64
    let v = (jI v)
    (ImageOutputData__clinit)
    ImageOutputData__sv_SAVE_PATH = v
    return v
# jsig ImageOutputData__clinit -> i64
fn ImageOutputData__clinit ()
    returning i64
    if ((deref ImageOutputData__sinit) != 0:i64)
        return 0:i64
    ImageOutputData__sinit = 1:i64
    (Object__clinit)
    ImageOutputData__sv_SAVE_PATH = (jm_toString_0 (jm_appendchar_1__hC (jm_append_1__hS (jm_appendchar_1__hC (jm_append_1__hS (StringMaker__new_0) (System__s_getProperty_1__hS (jr_str "user.dir"))) (jgetf_SEPARATORCHAR (FilePathData__s_getInstance_0))) (jr_str "saves")) (jgetf_SEPARATORCHAR (FilePathData__s_getInstance_0))))
    return 0:i64
# jsig ImageOutputData__initFields i64 -> i64
fn ImageOutputData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageOutputData__init_0 i64 -> i64
fn ImageOutputData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageOutputData__initFields this)
    return 0:i64
# jsig ImageOutputData__new_0 -> i64
fn ImageOutputData__new_0 ()
    returning i64
    (ImageOutputData__clinit)
    local this : i64 = (jnew (deref jcid_ImageOutputData) (deref jsize_ImageOutputData))
    (ImageOutputData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

