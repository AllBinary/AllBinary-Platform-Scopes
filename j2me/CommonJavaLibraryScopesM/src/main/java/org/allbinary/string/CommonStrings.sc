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
# jpackage org.allbinary.string
# jclass CommonStrings extends Object
# jfield CommonStrings EMPTY CREATE_IMAGE PLEASE_WAIT PLEASE_WAIT_FOR_SERVER PERIODS LOADING CONSTRUCTOR START END EXCEPTION EXCEPTION_LABEL CLEANUP INIT CLOSE UP DOWN LEFT RIGHT DIRECTION_NAME CREATE REMOVE UPDATE DELETE delete LOAD SAVE ADD DROP INSERT VISIT START_METHOD_NAME END_METHOD_NAME GET PROCESS GET_INSTANCE GET_LIST RUN START_RUNNABLE RUNNING END_RUNNABLE DISABLE ENABLE SUCCESS FAILURE NOT_IMPLEMENTED UNKNOWN ON_EVENT IS_VALID TOSTRING ADD_LISTENER REMOVE_LISTENER SIZE
global CommonStrings__sinit = 0:i64
global CommonStrings__sv_instance = 0:i64
# jsig CommonStrings__sget_instance -> i64
fn CommonStrings__sget_instance ()
    returning i64
    (CommonStrings__clinit)
    return (deref CommonStrings__sv_instance)
# jsig CommonStrings__sset_instance i64 -> i64
fn CommonStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommonStrings__clinit)
    CommonStrings__sv_instance = v
    return v
# jsig CommonStrings__clinit -> i64
fn CommonStrings__clinit ()
    returning i64
    if ((deref CommonStrings__sinit) != 0:i64)
        return 0:i64
    CommonStrings__sinit = 1:i64
    (Object__clinit)
    CommonStrings__sv_instance = (CommonStrings__new_0)
    return 0:i64
# jsig CommonStrings__initFields i64 -> i64
fn CommonStrings__initFields (this)
    returning i64
    let this = (jI this)
    (CommonStrings__uset_EMPTY this (jr_str "Empty"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_CREATE_IMAGE this (jr_str "createImage"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_PLEASE_WAIT this (jr_str "Please Wait"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_PLEASE_WAIT_FOR_SERVER this (jr_str "Please Wait Getting Data From Server..."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_PERIODS this (jr_str "..."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_LOADING this (jr_str "Loading..."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_CONSTRUCTOR this (jr_str "Constructor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_START this (jr_str "Start"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_END this (jr_str "End"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_EXCEPTION this (jr_str "Exception"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_EXCEPTION_LABEL this (jr_str "Exception: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_CLEANUP this (jr_str "cleanup"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_INIT this (jr_str "init"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_CLOSE this (jr_str "close"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_UP this (jr_str "up"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_DOWN this (jr_str "down"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_LEFT this (jr_str "left"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_RIGHT this (jr_str "right"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_DIRECTION_NAME this (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (CommonStrings__uget_DOWN this)) (jr_aput ja1 1:i64 (CommonStrings__uget_LEFT this)) (jr_aput ja1 2:i64 (CommonStrings__uget_RIGHT this)) (jr_aput ja1 3:i64 (CommonStrings__uget_UP this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_CREATE this (jr_str "Create"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_REMOVE this (jr_str "Remove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_UPDATE this (jr_str "Update"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_DELETE this (jr_str "Delete"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_delete this (jr_str "delete"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_LOAD this (jr_str "load"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_SAVE this (jr_str "save"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_ADD this (jr_str "Add"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_DROP this (jr_str "Drop"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_INSERT this (jr_str "Insert"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_VISIT this (jr_str "visit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_START_METHOD_NAME this (CommonStrings__uget_START this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_END_METHOD_NAME this (jr_str "end"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_GET this (jr_str "get"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_PROCESS this (jr_str "process"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_GET_INSTANCE this (jr_str "getInstance"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_GET_LIST this (jr_str "getList"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_RUN this (jr_str "run"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_START_RUNNABLE this (jr_str "Start Runnable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_RUNNING this (jr_str "Running"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_END_RUNNABLE this (jr_str "End Runnable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_DISABLE this (jr_str "disable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_ENABLE this (jr_str "enable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_SUCCESS this (jr_str "Command Success"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_FAILURE this (jr_str "Command Failed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_NOT_IMPLEMENTED this (jr_str "Not Implemented"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_UNKNOWN this (jr_str "Unknown"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_ON_EVENT this (jr_str "onEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_IS_VALID this (jr_str "isValid"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_TOSTRING this (jr_str "toString"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_ADD_LISTENER this (jr_str "addListener"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_REMOVE_LISTENER this (jr_str "removeListener"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonStrings__uset_SIZE this (jr_str "size"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonStrings__init_0 i64 -> i64
fn CommonStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommonStrings__initFields this)
# jsig CommonStrings__new_0 -> i64
fn CommonStrings__new_0 ()
    returning i64
    (CommonStrings__clinit)
    local this : i64 = (jnew (deref jcid_CommonStrings) (deref jsize_CommonStrings))
    (CommonStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommonStrings__s_getInstance_0 -> i64
fn CommonStrings__s_getInstance_0 ()
    returning i64
    (CommonStrings__clinit)
    return (CommonStrings__sget_instance)

