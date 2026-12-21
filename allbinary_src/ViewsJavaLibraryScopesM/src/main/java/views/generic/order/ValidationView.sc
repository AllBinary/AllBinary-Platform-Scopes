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
# jpackage views.generic.order
# jclass ValidationView extends OrderView implements ValidationComponentInterface
# jfield ValidationView logUtil
global ValidationView__sinit = 0:i64
# jsig ValidationView__clinit -> i64
fn ValidationView__clinit ()
    returning i64
    if ((deref ValidationView__sinit) != 0:i64)
        return 0:i64
    ValidationView__sinit = 1:i64
    (OrderView__clinit)
    return 0:i64
# jsig ValidationView__initFields i64 -> i64
fn ValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (ValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationView__init_1 i64 i64 -> i64
fn ValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (OrderView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidationView__initFields this)
    return 0:i64
# jsig ValidationView__new_1 i64 -> i64
fn ValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (ValidationView__clinit)
    local this : i64 = (jnew (deref jcid_ValidationView) (deref jsize_ValidationView))
    (ValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ValidationView__m_isValid_0 i64 -> i64
fn ValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        if (jt (jb ((jm_isIdValid_0 (ValidationView__uget_order this)) == 0:i64)))
            return 0:i64
        else
            (ValidationView__uset_orderHistory this (OrderHistoryFactory__s_getInstance_1__hS (jm_getId_0 (ValidationView__uget_order this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((ValidationView__uget_orderHistory this) == 0:i64))) or (jt (jb ((jm_isValid_0 (ValidationView__uget_orderHistory this)) == 0:i64))))))
                return 0:i64
            local l_orderItems : i64 = (OrderItemsEntity__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (ValidationView__uset_basketReview this (jm_getBasketReview_1__hS (deref l_orderItems) (jm_getId_0 (ValidationView__uget_order this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((ValidationView__uget_basketReview this) == 0:i64))) or (jt (jb ((jm_isValid_0 (ValidationView__uget_basketReview this)) == 0:i64))))))
                return 0:i64
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ValidationView__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (ValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationView__m_validationInfo_0 i64 -> i64
fn ValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isIdValid_0 (ValidationView__uget_order this)) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_getIdValidationInfo_0 (ValidationView__uget_order this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (ValidationView__uset_orderHistory this (OrderHistoryFactory__s_getInstance_1__hS (jm_getId_0 (ValidationView__uget_order this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((ValidationView__uget_orderHistory this) == 0:i64))) or (jt (jb ((jm_isValid_0 (ValidationView__uget_orderHistory this)) == 0:i64))))))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Order History data error for: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (ValidationView__uget_order this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_orderItems : i64 = (OrderItemsEntity__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (ValidationView__uset_basketReview this (jm_getBasketReview_1__hS (deref l_orderItems) (jm_getId_0 (ValidationView__uget_order this))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((ValidationView__uget_basketReview this) == 0:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Order Items data error - does not exist for: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (ValidationView__uget_order this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_isValid_0 (ValidationView__uget_basketReview this)) == 0:i64)))
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Order Items data error - not valid for: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (ValidationView__uget_order this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn ValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn ValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig ValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn ValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (OrderView__m_getTransformInfoInterface_0 this)

