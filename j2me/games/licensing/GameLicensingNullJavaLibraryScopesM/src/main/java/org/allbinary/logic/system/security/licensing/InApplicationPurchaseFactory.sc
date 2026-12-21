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
# jpackage org.allbinary.logic.system.security.licensing
# jclass InApplicationPurchaseFactory extends Object
global InApplicationPurchaseFactory__sinit = 0:i64
global InApplicationPurchaseFactory__sv_instance = 0:i64
# jsig InApplicationPurchaseFactory__sget_instance -> i64
fn InApplicationPurchaseFactory__sget_instance ()
    returning i64
    (InApplicationPurchaseFactory__clinit)
    return (deref InApplicationPurchaseFactory__sv_instance)
# jsig InApplicationPurchaseFactory__sset_instance i64 -> i64
fn InApplicationPurchaseFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InApplicationPurchaseFactory__clinit)
    InApplicationPurchaseFactory__sv_instance = v
    return v
# jsig InApplicationPurchaseFactory__clinit -> i64
fn InApplicationPurchaseFactory__clinit ()
    returning i64
    if ((deref InApplicationPurchaseFactory__sinit) != 0:i64)
        return 0:i64
    InApplicationPurchaseFactory__sinit = 1:i64
    (Object__clinit)
    InApplicationPurchaseFactory__sv_instance = (InApplicationPurchaseFactory__new_0)
    return 0:i64
# jsig InApplicationPurchaseFactory__initFields i64 -> i64
fn InApplicationPurchaseFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InApplicationPurchaseFactory__s_getInstance_0 -> i64
fn InApplicationPurchaseFactory__s_getInstance_0 ()
    returning i64
    (InApplicationPurchaseFactory__clinit)
    return (InApplicationPurchaseFactory__sget_instance)
# jsig InApplicationPurchaseFactory__init_0 i64 -> i64
fn InApplicationPurchaseFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InApplicationPurchaseFactory__initFields this)
    return 0:i64
# jsig InApplicationPurchaseFactory__new_0 -> i64
fn InApplicationPurchaseFactory__new_0 ()
    returning i64
    (InApplicationPurchaseFactory__clinit)
    local this : i64 = (jnew (deref jcid_InApplicationPurchaseFactory) (deref jsize_InApplicationPurchaseFactory))
    (InApplicationPurchaseFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InApplicationPurchaseFactory__m_init_2__pOO__xAny_Any i64 i64 i64 -> i64
fn InApplicationPurchaseFactory__m_init_2__pOO__xAny_Any (this p_anyType p_stateObject)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_stateObject = (jI p_stateObject)
    local l_anyType : i64 = p_anyType
    local l_stateObject : i64 = p_stateObject
    return 0:i64
# jsig InApplicationPurchaseFactory__m_onCreate_2__pOO__xAny_Any i64 i64 i64 -> i64
fn InApplicationPurchaseFactory__m_onCreate_2__pOO__xAny_Any (this p_anyType p_stateObject)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_stateObject = (jI p_stateObject)
    local l_anyType : i64 = p_anyType
    local l_stateObject : i64 = p_stateObject
    return 0:i64
# jsig InApplicationPurchaseFactory__m_onStart_0 i64 -> i64
fn InApplicationPurchaseFactory__m_onStart_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InApplicationPurchaseFactory__m_onResult_3__pIIO__xint_int_Any i64 i64 i64 i64 -> i64
fn InApplicationPurchaseFactory__m_onResult_3__pIIO__xint_int_Any (this p_requestCode p_resultCode p_data)
    returning i64
    let this = (jI this)
    let p_requestCode = (jI p_requestCode)
    let p_resultCode = (jI p_resultCode)
    let p_data = (jI p_data)
    local l_requestCode : i64 = p_requestCode
    local l_resultCode : i64 = p_resultCode
    local l_data : i64 = p_data
    return 0:i64
# jsig InApplicationPurchaseFactory__m_onSaveState_1__pO__xAny i64 i64 -> i64
fn InApplicationPurchaseFactory__m_onSaveState_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return 0:i64
# jsig InApplicationPurchaseFactory__m_onStop_0 i64 -> i64
fn InApplicationPurchaseFactory__m_onStop_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InApplicationPurchaseFactory__m_onDestroy_0 i64 -> i64
fn InApplicationPurchaseFactory__m_onDestroy_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InApplicationPurchaseFactory__m_purchase_1__pO__xLockableFeature i64 i64 -> i64
fn InApplicationPurchaseFactory__m_purchase_1__pO__xLockableFeature (this p_lockableFeature)
    returning i64
    let this = (jI this)
    let p_lockableFeature = (jI p_lockableFeature)
    local l_lockableFeature : i64 = p_lockableFeature
    return 0:i64
# jsig InApplicationPurchaseFactory__m_isPurchased_1__pO__xLockableFeature i64 i64 -> i64
fn InApplicationPurchaseFactory__m_isPurchased_1__pO__xLockableFeature (this p_lockableFeature)
    returning i64
    let this = (jI this)
    let p_lockableFeature = (jI p_lockableFeature)
    local l_lockableFeature : i64 = p_lockableFeature
    return 0:i64
# jsig InApplicationPurchaseFactory__m_add_1__pO__xLockableFeature i64 i64 -> i64
fn InApplicationPurchaseFactory__m_add_1__pO__xLockableFeature (this p_lockableFeature)
    returning i64
    let this = (jI this)
    let p_lockableFeature = (jI p_lockableFeature)
    local l_lockableFeature : i64 = p_lockableFeature
    return 0:i64
# jsig InApplicationPurchaseFactory__m_getUserName_0 i64 -> i64
fn InApplicationPurchaseFactory__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig InApplicationPurchaseFactory__m_isEnabled_0 i64 -> i64
fn InApplicationPurchaseFactory__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

