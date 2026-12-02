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
# jclass BasicViewData extends Object
# jfield BasicViewData GENERICDIR USERDIR ADDRESSDIR BILLINGADDRESSDIR SHIPPINGADDRESSDIR COMMERCEDIR INVENTORYDIR BASKETDIR ITEMDIR MONEYDIR SHIPPINGDIR ORDERDIR ORDEREMAILDIR ORDERHISTORYDIR ORDERREVIEWDIR PAYMENTDIR GENERATIONDIR PRODUCTSDIR IGNOREXMLXSL REVIEWORDERVIEWXSL ORDERVIEWXSL INVENTORYXSL BASKETXSL CHECKOUTBASKETXSL MINIBASKETXSL BILLINGADDRESSCHANGEFORMXSL BILLINGADDRESSINPUTFORMXSL BILLINGADDRESSVIEWXSL SHIPPINGADDRESSCHANGEFORMXSL SHIPPINGADDRESSINPUTFORMXSL SHIPPINGADDRESSVIEWXSL NEWTAXADDRESSXSL EDITTAXADDRESSXSL SHIPPINGMETHODSXSL ORDERCUSTOMEREMAILVIEWXSL ORDERMANAGEREMAILVIEWXSL EDITCUSTOMERXSL ORDERHISTORYXSL PAYMENTVIEWXSL SUMMARYXSL PAYMENTGATEWAYOPTIONSXSL MAKEPAYMENTVIEWXSL
global BasicViewData__sinit = 0:i64
global BasicViewData__sv_instance = 0:i64
# jsig BasicViewData__sget_instance -> i64
fn BasicViewData__sget_instance ()
    returning i64
    (BasicViewData__clinit)
    return (deref BasicViewData__sv_instance)
# jsig BasicViewData__sset_instance i64 -> i64
fn BasicViewData__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicViewData__clinit)
    BasicViewData__sv_instance = v
    return v
# jsig BasicViewData__clinit -> i64
fn BasicViewData__clinit ()
    returning i64
    if ((deref BasicViewData__sinit) != 0:i64)
        return 0:i64
    BasicViewData__sinit = 1:i64
    (Object__clinit)
    BasicViewData__sv_instance = (BasicViewData__new_0)
    return 0:i64
# jsig BasicViewData__initFields i64 -> i64
fn BasicViewData__initFields (this)
    returning i64
    let this = (jI this)
    (BasicViewData__uset_GENERICDIR this (jr_str "generic/"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_USERDIR this (jr_concat (BasicViewData__uget_GENERICDIR this) (jr_str "user/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ADDRESSDIR this (jr_concat (BasicViewData__uget_USERDIR this) (jr_str "address/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_BILLINGADDRESSDIR this (jr_concat (BasicViewData__uget_ADDRESSDIR this) (jr_str "billing/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_SHIPPINGADDRESSDIR this (jr_concat (BasicViewData__uget_ADDRESSDIR this) (jr_str "shipping/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_COMMERCEDIR this (jr_concat (BasicViewData__uget_USERDIR this) (jr_str "commerce/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_INVENTORYDIR this (jr_concat (BasicViewData__uget_COMMERCEDIR this) (jr_str "inventory/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_BASKETDIR this (jr_concat (BasicViewData__uget_INVENTORYDIR this) (jr_str "basket/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ITEMDIR this (jr_concat (BasicViewData__uget_INVENTORYDIR this) (jr_str "item/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_MONEYDIR this (jr_concat (BasicViewData__uget_COMMERCEDIR this) (jr_str "money/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_SHIPPINGDIR this (jr_concat (BasicViewData__uget_COMMERCEDIR this) (jr_str "shipping/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDERDIR this (jr_concat (BasicViewData__uget_INVENTORYDIR this) (jr_str "order/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDEREMAILDIR this (jr_concat (BasicViewData__uget_ORDERDIR this) (jr_str "email/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDERHISTORYDIR this (jr_concat (BasicViewData__uget_ORDERDIR this) (jr_str "history/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDERREVIEWDIR this (jr_concat (BasicViewData__uget_ORDERDIR this) (jr_str "review/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_PAYMENTDIR this (jr_concat (BasicViewData__uget_MONEYDIR this) (jr_str "payment/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_GENERATIONDIR this (jr_concat (BasicViewData__uget_GENERICDIR this) (jr_str "generation/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_PRODUCTSDIR this (jr_concat (BasicViewData__uget_GENERICDIR this) (jr_str "products/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_IGNOREXMLXSL this (jr_concat (BasicViewData__uget_GENERICDIR this) (jr_str "ignoreXmlView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_REVIEWORDERVIEWXSL this (jr_concat (BasicViewData__uget_ORDERREVIEWDIR this) (jr_str "reviewOrderView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDERVIEWXSL this (BasicViewData__uget_REVIEWORDERVIEWXSL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_INVENTORYXSL this (jr_concat (BasicViewData__uget_INVENTORYDIR this) (jr_str "inventory.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_BASKETXSL this (jr_concat (BasicViewData__uget_BASKETDIR this) (jr_str "basket.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_CHECKOUTBASKETXSL this (jr_concat (BasicViewData__uget_BASKETDIR this) (jr_str "staticBasket.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_MINIBASKETXSL this (jr_concat (BasicViewData__uget_BASKETDIR this) (jr_str "miniBasket.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_BILLINGADDRESSCHANGEFORMXSL this (jr_concat (BasicViewData__uget_BILLINGADDRESSDIR this) (jr_str "billingAddressChangeForm.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_BILLINGADDRESSINPUTFORMXSL this (jr_concat (BasicViewData__uget_BILLINGADDRESSDIR this) (jr_str "billingAddressInputForm.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_BILLINGADDRESSVIEWXSL this (jr_concat (BasicViewData__uget_BILLINGADDRESSDIR this) (jr_str "billingAddressView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_SHIPPINGADDRESSCHANGEFORMXSL this (jr_concat (BasicViewData__uget_SHIPPINGADDRESSDIR this) (jr_str "shippingAddressChangeForm.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_SHIPPINGADDRESSINPUTFORMXSL this (jr_concat (BasicViewData__uget_SHIPPINGADDRESSDIR this) (jr_str "shippingAddressInputForm.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_SHIPPINGADDRESSVIEWXSL this (jr_concat (BasicViewData__uget_SHIPPINGADDRESSDIR this) (jr_str "shippingAddressView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_NEWTAXADDRESSXSL this (jr_concat (BasicViewData__uget_SHIPPINGADDRESSDIR this) (jr_str "newTaxAddressView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_EDITTAXADDRESSXSL this (jr_concat (BasicViewData__uget_SHIPPINGADDRESSDIR this) (jr_str "editTaxAddressView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_SHIPPINGMETHODSXSL this (jr_concat (BasicViewData__uget_SHIPPINGDIR this) (jr_str "shippingMethods.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDERCUSTOMEREMAILVIEWXSL this (jr_concat (BasicViewData__uget_ORDEREMAILDIR this) (jr_str "orderCustomerEmailView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDERMANAGEREMAILVIEWXSL this (jr_concat (BasicViewData__uget_ORDEREMAILDIR this) (jr_str "orderManagerEmailView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_EDITCUSTOMERXSL this (jr_concat (BasicViewData__uget_USERDIR this) (jr_str "editCustomerInputForm.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_ORDERHISTORYXSL this (jr_concat (BasicViewData__uget_ORDERHISTORYDIR this) (jr_str "orderHistory.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_PAYMENTVIEWXSL this (jr_concat (BasicViewData__uget_PAYMENTDIR this) (jr_str "paymentView.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_SUMMARYXSL this (jr_concat (BasicViewData__uget_ITEMDIR this) (jr_str "summary/summary.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_PAYMENTGATEWAYOPTIONSXSL this (jr_concat (BasicViewData__uget_PAYMENTDIR this) (jr_str "paymentGatewayOptions.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__uset_MAKEPAYMENTVIEWXSL this (jr_concat (jr_concat (BasicViewData__uget_PAYMENTDIR this) (jr_str "invoice/")) (jr_str "makePayment.xsl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicViewData__s_getInstance_0 -> i64
fn BasicViewData__s_getInstance_0 ()
    returning i64
    (BasicViewData__clinit)
    return (BasicViewData__sget_instance)
# jsig BasicViewData__init_0 i64 -> i64
fn BasicViewData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicViewData__initFields this)
    return 0:i64
# jsig BasicViewData__new_0 -> i64
fn BasicViewData__new_0 ()
    returning i64
    (BasicViewData__clinit)
    local this : i64 = (jnew (deref jcid_BasicViewData) (deref jsize_BasicViewData))
    (BasicViewData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

