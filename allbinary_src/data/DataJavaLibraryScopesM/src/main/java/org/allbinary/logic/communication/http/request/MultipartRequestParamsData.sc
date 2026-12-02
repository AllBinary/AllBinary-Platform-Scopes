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
# jpackage org.allbinary.logic.communication.http.request
# jclass MultipartRequestParamsData extends Object
global MultipartRequestParamsData__sinit = 0:i64
global MultipartRequestParamsData__sv_HASHMAP = 0:i64
# jsig MultipartRequestParamsData__sget_HASHMAP -> i64
fn MultipartRequestParamsData__sget_HASHMAP ()
    returning i64
    (MultipartRequestParamsData__clinit)
    return (deref MultipartRequestParamsData__sv_HASHMAP)
# jsig MultipartRequestParamsData__sset_HASHMAP i64 -> i64
fn MultipartRequestParamsData__sset_HASHMAP (v)
    returning i64
    let v = (jI v)
    (MultipartRequestParamsData__clinit)
    MultipartRequestParamsData__sv_HASHMAP = v
    return v
# jsig MultipartRequestParamsData__clinit -> i64
fn MultipartRequestParamsData__clinit ()
    returning i64
    if ((deref MultipartRequestParamsData__sinit) != 0:i64)
        return 0:i64
    MultipartRequestParamsData__sinit = 1:i64
    (Object__clinit)
    MultipartRequestParamsData__sv_HASHMAP = (jr_str "MULTIPART_REQUEST_HASHMAP")
    return 0:i64
# jsig MultipartRequestParamsData__initFields i64 -> i64
fn MultipartRequestParamsData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipartRequestParamsData__init_0 i64 -> i64
fn MultipartRequestParamsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipartRequestParamsData__initFields this)
    return 0:i64
# jsig MultipartRequestParamsData__new_0 -> i64
fn MultipartRequestParamsData__new_0 ()
    returning i64
    (MultipartRequestParamsData__clinit)
    local this : i64 = (jnew (deref jcid_MultipartRequestParamsData) (deref jsize_MultipartRequestParamsData))
    (MultipartRequestParamsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

