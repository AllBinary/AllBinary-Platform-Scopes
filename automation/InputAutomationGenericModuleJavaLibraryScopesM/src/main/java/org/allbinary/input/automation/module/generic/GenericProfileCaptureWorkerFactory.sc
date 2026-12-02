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
# jpackage org.allbinary.input.automation.module.generic
# jclass GenericProfileCaptureWorkerFactory extends Object
global GenericProfileCaptureWorkerFactory__sinit = 0:i64
# jsig GenericProfileCaptureWorkerFactory__clinit -> i64
fn GenericProfileCaptureWorkerFactory__clinit ()
    returning i64
    if ((deref GenericProfileCaptureWorkerFactory__sinit) != 0:i64)
        return 0:i64
    GenericProfileCaptureWorkerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GenericProfileCaptureWorkerFactory__initFields i64 -> i64
fn GenericProfileCaptureWorkerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileCaptureWorkerFactory__init_0 i64 -> i64
fn GenericProfileCaptureWorkerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileCaptureWorkerFactory__initFields this)
    return 0:i64
# jsig GenericProfileCaptureWorkerFactory__new_0 -> i64
fn GenericProfileCaptureWorkerFactory__new_0 ()
    returning i64
    (GenericProfileCaptureWorkerFactory__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileCaptureWorkerFactory) (deref jsize_GenericProfileCaptureWorkerFactory))
    (GenericProfileCaptureWorkerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericProfileCaptureWorkerFactory__s_getInstance_1__pO i64 -> i64
fn GenericProfileCaptureWorkerFactory__s_getInstance_1__pO (p_genericProfile)
    returning i64
    let p_genericProfile = (jI p_genericProfile)
    (GenericProfileCaptureWorkerFactory__clinit)
    local l_genericProfile : i64 = p_genericProfile
    local l_vector : i64 = (jm_getGenericProfileDataWorkerTypeVector_0 (deref l_genericProfile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68048 : bool = true
    loop ()
        if (not (deref jfirst_N68048))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68048 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_genericProfileDataWorkerType : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_genericProfileDataWorkerType) == (GenericProfileDataWorkerType__sget_SCREEN_CAPTURE))))
            return (ScreenCaptureImagesWorker__new_0)
        else
            if (jt (jb ((deref l_genericProfileDataWorkerType) == (GenericProfileDataWorkerType__sget_SAVED_CAPTURE))))
                return (SavedCaptureImagesWorker__new_1 (deref l_genericProfileDataWorkerType))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_str "No CaptureWorkerInterface specified in GenericProfile")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

