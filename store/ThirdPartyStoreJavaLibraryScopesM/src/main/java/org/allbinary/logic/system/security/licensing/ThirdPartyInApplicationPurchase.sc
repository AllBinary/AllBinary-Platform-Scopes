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
# jclass ThirdPartyInApplicationPurchase extends Object implements ThirdPartyInApplicationPurchaseInterface
global ThirdPartyInApplicationPurchase__sinit = 0:i64
# jsig ThirdPartyInApplicationPurchase__clinit -> i64
fn ThirdPartyInApplicationPurchase__clinit ()
    returning i64
    if ((deref ThirdPartyInApplicationPurchase__sinit) != 0:i64)
        return 0:i64
    ThirdPartyInApplicationPurchase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__initFields i64 -> i64
fn ThirdPartyInApplicationPurchase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__init_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThirdPartyInApplicationPurchase__initFields this)
# jsig ThirdPartyInApplicationPurchase__new_0 -> i64
fn ThirdPartyInApplicationPurchase__new_0 ()
    returning i64
    (ThirdPartyInApplicationPurchase__clinit)
    local this : i64 = (jnew (deref jcid_ThirdPartyInApplicationPurchase) (deref jsize_ThirdPartyInApplicationPurchase))
    (ThirdPartyInApplicationPurchase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThirdPartyInApplicationPurchase__m_isPurchased_1__pO__xLockableFeature i64 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_isPurchased_1__pO__xLockableFeature (this p_lockableFeature)
    returning i64
    let this = (jI this)
    let p_lockableFeature = (jI p_lockableFeature)
    local l_lockableFeature : i64 = p_lockableFeature
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_onCreate_2__pOO__xAny_Any i64 i64 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_onCreate_2__pOO__xAny_Any (this p_anyType p_stateObject)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_stateObject = (jI p_stateObject)
    local l_anyType : i64 = p_anyType
    local l_stateObject : i64 = p_stateObject
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_onDestroy_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_onDestroy_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_onStart_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_onStart_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_onActivityResult_3__pIIO__xint_int_Any i64 i64 i64 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_onActivityResult_3__pIIO__xint_int_Any (this p_requestCode p_resultCode p_dataObject)
    returning i64
    let this = (jI this)
    let p_requestCode = (jI p_requestCode)
    let p_resultCode = (jI p_resultCode)
    let p_dataObject = (jI p_dataObject)
    local l_requestCode : i64 = p_requestCode
    local l_resultCode : i64 = p_resultCode
    local l_dataObject : i64 = p_dataObject
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_onSaveInstanceState_1__pO__xAny i64 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_onSaveInstanceState_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_onStop_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_onStop_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_requestPurchase_1__pO__xLockableFeature i64 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_requestPurchase_1__pO__xLockableFeature (this p_lockableFeature)
    returning i64
    let this = (jI this)
    let p_lockableFeature = (jI p_lockableFeature)
    local l_lockableFeature : i64 = p_lockableFeature
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_requestReceipts_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_requestReceipts_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_add_1__pO__xLockableFeature i64 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_add_1__pO__xLockableFeature (this p_lockableFeature)
    returning i64
    let this = (jI this)
    let p_lockableFeature = (jI p_lockableFeature)
    local l_lockableFeature : i64 = p_lockableFeature
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_getUserName_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig ThirdPartyInApplicationPurchase__m_isEnabled_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThirdPartyInApplicationPurchase__m_requestProducts_0 i64 -> i64
fn ThirdPartyInApplicationPurchase__m_requestProducts_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

