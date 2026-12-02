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
# jpackage tags.admin.customizers
# jclass ViewCustomizersTag extends StoreValidationTransformTag
global ViewCustomizersTag__sinit = 0:i64
# jsig ViewCustomizersTag__clinit -> i64
fn ViewCustomizersTag__clinit ()
    returning i64
    if ((deref ViewCustomizersTag__sinit) != 0:i64)
        return 0:i64
    ViewCustomizersTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig ViewCustomizersTag__initFields i64 -> i64
fn ViewCustomizersTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ViewCustomizersTag__init_0 i64 -> i64
fn ViewCustomizersTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewCustomizersTag__initFields this)
    return 0:i64
# jsig ViewCustomizersTag__new_0 -> i64
fn ViewCustomizersTag__new_0 ()
    returning i64
    (ViewCustomizersTag__clinit)
    local this : i64 = (jnew (deref jcid_ViewCustomizersTag) (deref jsize_ViewCustomizersTag))
    (ViewCustomizersTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewCustomizersTag__m_doStartTag_0 i64 -> i64
fn ViewCustomizersTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setName_1__hS this (jr_str "Add Validation Customizers View"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setObjectFile_1__hS this (jr_str "views.admin.customizers.CustomizersValidationView"))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreValidationTransformTag__m_doStartTag_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (ViewCustomizersTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (ViewCustomizersTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

