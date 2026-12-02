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
# jpackage org.allbinary.logic.visual.transform.info
# jclass TransformInfoHttpFactory extends Object
global TransformInfoHttpFactory__sinit = 0:i64
# jsig TransformInfoHttpFactory__clinit -> i64
fn TransformInfoHttpFactory__clinit ()
    returning i64
    if ((deref TransformInfoHttpFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttpFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoHttpFactory__initFields i64 -> i64
fn TransformInfoHttpFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoHttpFactory__init_0 i64 -> i64
fn TransformInfoHttpFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpFactory__initFields this)
    return 0:i64
# jsig TransformInfoHttpFactory__new_0 -> i64
fn TransformInfoHttpFactory__new_0 ()
    returning i64
    (TransformInfoHttpFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpFactory) (deref jsize_TransformInfoHttpFactory))
    (TransformInfoHttpFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpFactory__s_getInstance_2__pOO i64 i64 -> i64
fn TransformInfoHttpFactory__s_getInstance_2__pOO (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttpFactory__clinit)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_weblisketSession : i64 = (WeblisketSession__new_2 (deref l_propertiesHashMap) (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (jm_getStoreName_0 (deref l_weblisketSession)))))
            local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (deref l_weblisketSession)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_storeFrontInterface) != 0:i64)))
                return (TransformInfoHttpStore__new_3 (deref l_storeFrontInterface) (deref l_propertiesHashMap) (deref l_pageContext))
            else
                (jthrow (Exception__new_1 (jr_concat (jr_str "No StoreFront with: ") (jm_getStoreName_0 (deref l_weblisketSession)))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            return (TransformInfoHttpContext__new_2 (deref l_propertiesHashMap) (deref l_pageContext))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_str "TransformInfoFactory") (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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

