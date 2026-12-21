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
# jpackage org.allbinary.logic.visual.transform.template
# jclass TransformTemplateFactory extends Object
# jfield TransformTemplateFactory logUtil
global TransformTemplateFactory__sinit = 0:i64
global TransformTemplateFactory__sv_instance = 0:i64
# jsig TransformTemplateFactory__sget_instance -> i64
fn TransformTemplateFactory__sget_instance ()
    returning i64
    (TransformTemplateFactory__clinit)
    return (deref TransformTemplateFactory__sv_instance)
# jsig TransformTemplateFactory__sset_instance i64 -> i64
fn TransformTemplateFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformTemplateFactory__clinit)
    TransformTemplateFactory__sv_instance = v
    return v
# jsig TransformTemplateFactory__clinit -> i64
fn TransformTemplateFactory__clinit ()
    returning i64
    if ((deref TransformTemplateFactory__sinit) != 0:i64)
        return 0:i64
    TransformTemplateFactory__sinit = 1:i64
    (Object__clinit)
    TransformTemplateFactory__sv_instance = (TransformTemplateFactory__new_0)
    return 0:i64
# jsig TransformTemplateFactory__initFields i64 -> i64
fn TransformTemplateFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransformTemplateFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformTemplateFactory__s_getInstance_0 -> i64
fn TransformTemplateFactory__s_getInstance_0 ()
    returning i64
    (TransformTemplateFactory__clinit)
    return (TransformTemplateFactory__sget_instance)
# jsig TransformTemplateFactory__init_0 i64 -> i64
fn TransformTemplateFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTemplateFactory__initFields this)
    return 0:i64
# jsig TransformTemplateFactory__new_0 -> i64
fn TransformTemplateFactory__new_0 ()
    returning i64
    (TransformTemplateFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformTemplateFactory) (deref jsize_TransformTemplateFactory))
    (TransformTemplateFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformTemplateFactory__m_getInstance_4__pOSOO__xAbeClientInformationInterface_String_HashMap_PageContext i64 i64 i64 i64 i64 -> i64
fn TransformTemplateFactory__m_getInstance_4__pOSOO__xAbeClientInformationInterface_String_HashMap_PageContext (this p_abeClientInformation p_templateName p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_templateName = (jI p_templateName)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_templateName : i64 = p_templateName
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    loop ()
        local l_transformInfoEntity : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfoInterface : i64 = (jm_get_3__hSOO__xString_HashMap_PageContext (deref l_transformInfoEntity) (deref l_templateName) (deref l_propertiesHashMap) (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getInstance_2__hOO__xAbeClientInformationInterface_TransformInfoInterface (TransformInfoObjectFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_transformInfoInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed To Get Instance")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformTemplateFactory__uget_logUtil this) (jr_concat (jr_concat (deref l_error) (deref l_templateName)) (jr_str "->TemplateFactory")) this (jr_str "getInstance(viewName, HashMap, PageContext)") (deref l_e))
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

