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
# jpackage views.compound
# jclass CompoundComponentView extends HttpStoreComponentView
# jfield CompoundComponentView logUtil
global CompoundComponentView__sinit = 0:i64
# jsig CompoundComponentView__clinit -> i64
fn CompoundComponentView__clinit ()
    returning i64
    if ((deref CompoundComponentView__sinit) != 0:i64)
        return 0:i64
    CompoundComponentView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig CompoundComponentView__initFields i64 -> i64
fn CompoundComponentView__initFields (this)
    returning i64
    let this = (jI this)
    (CompoundComponentView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompoundComponentView__init_1 i64 i64 -> i64
fn CompoundComponentView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundComponentView__initFields this)
    return 0:i64
# jsig CompoundComponentView__new_1 i64 -> i64
fn CompoundComponentView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (CompoundComponentView__clinit)
    local this : i64 = (jnew (deref jcid_CompoundComponentView) (deref jsize_CompoundComponentView))
    (CompoundComponentView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompoundComponentView__m_view_0 i64 -> i64
fn CompoundComponentView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (XmlDocumentHelper__s_toString_1__hU (jm_getDoc_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_translate_1__hS (CompoundTransform__new_1 (jm_getTransformInfoInterface_0 this)) (deref l_success))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CompoundComponentView__uget_logUtil this) (jgetf_EXCEPTION (CompoundComponentView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

