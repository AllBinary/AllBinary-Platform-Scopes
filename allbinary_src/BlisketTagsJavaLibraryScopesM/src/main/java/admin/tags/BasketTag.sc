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
# jpackage admin.tags
# jclass BasketTag extends CustomTagSupport
# jfield BasketTag logUtil command storeName propertiesHashMap
global BasketTag__sinit = 0:i64
# jsig BasketTag__clinit -> i64
fn BasketTag__clinit ()
    returning i64
    if ((deref BasketTag__sinit) != 0:i64)
        return 0:i64
    BasketTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig BasketTag__initFields i64 -> i64
fn BasketTag__initFields (this)
    returning i64
    let this = (jI this)
    (BasketTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketTag__init_0 i64 -> i64
fn BasketTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketTag__initFields this)
    return 0:i64
# jsig BasketTag__new_0 -> i64
fn BasketTag__new_0 ()
    returning i64
    (BasketTag__clinit)
    local this : i64 = (jnew (deref jcid_BasketTag) (deref jsize_BasketTag))
    (BasketTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasketTag__m_setCommand_1__pS i64 i64 -> i64
fn BasketTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (BasketTag__uset_command this (deref l_command))
    return 0:i64
# jsig BasketTag__m_setStoreName_1__pS i64 i64 -> i64
fn BasketTag__m_setStoreName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasketTag__uset_storeName this (deref l_value))
    return 0:i64
# jsig BasketTag__m_isBasketEmpty_0 i64 -> i64
fn BasketTag__m_isBasketEmpty_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (BasketHelperFactory__new_0) (BasketTag__uget_propertiesHashMap this) (BasketTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "isBasketEmpty") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_emptyBoolean : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_emptyBoolean))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (BasketTag__uget_logUtil this) (jgetf_EXCEPTION (BasketTag__uget_commonStrings this)) this (jr_str "isBasketEmpty()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 1:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketTag__m_addItemToBasket_0 i64 -> i64
fn BasketTag__m_addItemToBasket_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (BasketRequestHelperFactory__new_0) (BasketTag__uget_propertiesHashMap this) (BasketTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "addItemToBasket") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_emptyBoolean : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_emptyBoolean))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to add item from Basket")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (BasketTag__uget_logUtil this) (jgetf_EXCEPTION (BasketTag__uget_commonStrings this)) this (jr_str "addItemToBasket()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketTag__m_removeItemFromBasket_0 i64 -> i64
fn BasketTag__m_removeItemFromBasket_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (BasketRequestHelperFactory__new_0) (BasketTag__uget_propertiesHashMap this) (BasketTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "removeItemFromBasket") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_emptyBoolean : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_emptyBoolean))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to remove item from Basket")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (BasketTag__uget_logUtil this) (jgetf_EXCEPTION (BasketTag__uget_commonStrings this)) this (jr_str "removeItemFromBasket()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketTag__m_adjustBasket_0 i64 -> i64
fn BasketTag__m_adjustBasket_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hOU (BasketRequestHelperFactory__new_0) (BasketTag__uget_propertiesHashMap this) (BasketTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (deref l_anyType)) (jr_str "adjustBasket") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_emptyBoolean : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_emptyBoolean))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_error : i64 = (jr_str "Failed to Adjust Basket")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (BasketTag__uget_logUtil this) (jgetf_EXCEPTION (BasketTag__uget_commonStrings this)) this (jr_str "adjustBasket()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketTag__m_doStartTag_0 i64 -> i64
fn BasketTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((BasketTag__uget_command this) != 0:i64)))
            (BasketTag__uset_propertiesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSS (BasketTag__uget_propertiesHashMap this) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (BasketTag__uget_storeName this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (BasketTag__uget_command this) (BasketData__sget_INSERT)) == 0:i64)))
                if (jt (jnot (jm_addItemToBasket_0 this)))
                    (jm_println_1__hS (jm_getOut_0 (BasketTag__uget_pageContext this)) (jr_str "Item is not currently being sold.<p/>"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (BasketTag__uget_command this) (BasketData__sget_DELETE)) == 0:i64)))
                    (jm_removeItemFromBasket_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (BasketTag__uget_command this) (BasketData__sget_ADJUST)) == 0:i64)))
                        (jm_adjustBasket_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (BasketTag__uget_command this) (BasketData__sget_ISEMPTY)) == 0:i64)))
                            if (jt (jm_isBasketEmpty_0 this))
                                return (BasketTag__uget_EVAL_BODY_INCLUDE this)
                            else
                                return (BasketTag__uget_SKIP_BODY this)
                        _;
                    _;
                _;
            _;
        return (BasketTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (BasketTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (BasketTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (BasketTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (BasketTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

