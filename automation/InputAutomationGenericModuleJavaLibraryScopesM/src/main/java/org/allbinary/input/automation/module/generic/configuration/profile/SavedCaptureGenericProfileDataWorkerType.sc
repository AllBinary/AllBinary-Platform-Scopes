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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile
# jclass SavedCaptureGenericProfileDataWorkerType extends GenericProfileDataWorkerType
# jfield SavedCaptureGenericProfileDataWorkerType path lastFrame
global SavedCaptureGenericProfileDataWorkerType__sinit = 0:i64
global SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE = 0:i64
# jsig SavedCaptureGenericProfileDataWorkerType__sget_SAVED_CAPTURE -> i64
fn SavedCaptureGenericProfileDataWorkerType__sget_SAVED_CAPTURE ()
    returning i64
    (SavedCaptureGenericProfileDataWorkerType__clinit)
    return (deref SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE)
# jsig SavedCaptureGenericProfileDataWorkerType__sset_SAVED_CAPTURE i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__sset_SAVED_CAPTURE (v)
    returning i64
    let v = (jI v)
    (SavedCaptureGenericProfileDataWorkerType__clinit)
    SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE = v
    return v
# jsig SavedCaptureGenericProfileDataWorkerType__clinit -> i64
fn SavedCaptureGenericProfileDataWorkerType__clinit ()
    returning i64
    if ((deref SavedCaptureGenericProfileDataWorkerType__sinit) != 0:i64)
        return 0:i64
    SavedCaptureGenericProfileDataWorkerType__sinit = 1:i64
    (GenericProfileDataWorkerType__clinit)
    SavedCaptureGenericProfileDataWorkerType__sv_SAVED_CAPTURE = (SavedCaptureGenericProfileDataWorkerType__new_3 (jr_concat (jr_str "Saved ") (jm_getName_0 (InputImageType__sget_CAPTURE))) (jr_str "c:\\share\\captures\\2\\") 100:i64)
    return 0:i64
# jsig SavedCaptureGenericProfileDataWorkerType__initFields i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SavedCaptureGenericProfileDataWorkerType__init_3 i64 i64 i64 i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__init_3 (this p_name p_path p_lastFrame)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_path = (jI p_path)
    let p_lastFrame = (jI p_lastFrame)
    local l_name : i64 = p_name
    local l_path : i64 = p_path
    local l_lastFrame : i64 = p_lastFrame
    (GenericProfileDataWorkerType__init_1 this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SavedCaptureGenericProfileDataWorkerType__initFields this)
    (jm_setPath_1__hS this (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLastFrame_1__hI this (deref l_lastFrame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SavedCaptureGenericProfileDataWorkerType__new_3 i64 i64 i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__new_3 (p_name p_path p_lastFrame)
    returning i64
    let p_name = (jI p_name)
    let p_path = (jI p_path)
    let p_lastFrame = (jI p_lastFrame)
    (SavedCaptureGenericProfileDataWorkerType__clinit)
    local this : i64 = (jnew (deref jcid_SavedCaptureGenericProfileDataWorkerType) (deref jsize_SavedCaptureGenericProfileDataWorkerType))
    (SavedCaptureGenericProfileDataWorkerType__init_3 (deref this) p_name p_path p_lastFrame)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SavedCaptureGenericProfileDataWorkerType__m_getPath_0 i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    return (SavedCaptureGenericProfileDataWorkerType__uget_path this)
# jsig SavedCaptureGenericProfileDataWorkerType__m_setPath_1__pS i64 i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__m_setPath_1__pS (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    (SavedCaptureGenericProfileDataWorkerType__uset_path this (deref l_path))
    return 0:i64
# jsig SavedCaptureGenericProfileDataWorkerType__m_getLastFrame_0 i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__m_getLastFrame_0 (this)
    returning i64
    let this = (jI this)
    return (SavedCaptureGenericProfileDataWorkerType__uget_lastFrame this)
# jsig SavedCaptureGenericProfileDataWorkerType__m_setLastFrame_1__pI i64 i64 -> i64
fn SavedCaptureGenericProfileDataWorkerType__m_setLastFrame_1__pI (this p_lastFrame)
    returning i64
    let this = (jI this)
    let p_lastFrame = (jI p_lastFrame)
    local l_lastFrame : i64 = p_lastFrame
    (SavedCaptureGenericProfileDataWorkerType__uset_lastFrame this (deref l_lastFrame))
    return 0:i64

