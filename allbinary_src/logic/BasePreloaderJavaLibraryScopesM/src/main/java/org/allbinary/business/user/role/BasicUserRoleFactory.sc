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
# jpackage org.allbinary.business.user.role
# jclass BasicUserRoleFactory extends Object
# jfield BasicUserRoleFactory INACTIVITYTIMEOUT CUSTOMERTIMEOUT CUSTOMERMAXSESSIONTIME MAXSESSIONTIME INSTALLER ADMINISTRATOR CUSTOMER SUBSCRIBERCUSTOMER WHOLESALECUSTOMER STOREMANAGER PRODUCTMANAGER CUSTOMERMANAGER PAYMENTMANAGER ORDERMANAGER WEBMANAGER REVIEWER SHIPPING ADJUSTER WORKFLOWEDITOR WIZARD VIEWEDITOR
global BasicUserRoleFactory__sinit = 0:i64
global BasicUserRoleFactory__sv_instance = 0:i64
# jsig BasicUserRoleFactory__sget_instance -> i64
fn BasicUserRoleFactory__sget_instance ()
    returning i64
    (BasicUserRoleFactory__clinit)
    return (deref BasicUserRoleFactory__sv_instance)
# jsig BasicUserRoleFactory__sset_instance i64 -> i64
fn BasicUserRoleFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicUserRoleFactory__clinit)
    BasicUserRoleFactory__sv_instance = v
    return v
# jsig BasicUserRoleFactory__clinit -> i64
fn BasicUserRoleFactory__clinit ()
    returning i64
    if ((deref BasicUserRoleFactory__sinit) != 0:i64)
        return 0:i64
    BasicUserRoleFactory__sinit = 1:i64
    (Object__clinit)
    BasicUserRoleFactory__sv_instance = (BasicUserRoleFactory__new_0)
    return 0:i64
# jsig BasicUserRoleFactory__initFields i64 -> i64
fn BasicUserRoleFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicUserRoleFactory__uset_INACTIVITYTIMEOUT this 360000000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_CUSTOMERTIMEOUT this 360000000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_CUSTOMERMAXSESSIONTIME this 360000000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_MAXSESSIONTIME this 360000000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_INSTALLER this (BasicUserRole__new_4 (jr_str "Installer") 16:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_ADMINISTRATOR this (BasicUserRole__new_4 (jr_str "Administrator") 0:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_CUSTOMER this (BasicUserRole__new_5 (jr_str "CustomerUser") (jr_str "Customer User") 1:i64 (BasicUserRoleFactory__uget_CUSTOMERTIMEOUT this) (BasicUserRoleFactory__uget_CUSTOMERMAXSESSIONTIME this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_SUBSCRIBERCUSTOMER this (BasicUserRole__new_5 (jr_str "SubscriberUser") (jr_str "Subscriber User") 2:i64 (BasicUserRoleFactory__uget_CUSTOMERTIMEOUT this) (BasicUserRoleFactory__uget_CUSTOMERMAXSESSIONTIME this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_WHOLESALECUSTOMER this (BasicUserRole__new_5 (jr_str "WholesaleUser") (jr_str "Wholesale User") 3:i64 (BasicUserRoleFactory__uget_CUSTOMERTIMEOUT this) (BasicUserRoleFactory__uget_CUSTOMERMAXSESSIONTIME this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_STOREMANAGER this (BasicUserRole__new_5 (jr_str "StoreManager") (jr_str "Store Manager") 4:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_PRODUCTMANAGER this (BasicUserRole__new_5 (jr_str "ProductManager") (jr_str "Product Manager") 5:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_CUSTOMERMANAGER this (BasicUserRole__new_5 (jr_str "UserManager") (jr_str "User Manager") 6:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_PAYMENTMANAGER this (BasicUserRole__new_5 (jr_str "PaymentManager") (jr_str "Payment Manager") 7:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_ORDERMANAGER this (BasicUserRole__new_5 (jr_str "OrderManager") (jr_str "Order Manager") 8:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_WEBMANAGER this (BasicUserRole__new_5 (jr_str "WebManager") (jr_str "Web Manager") 9:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_REVIEWER this (BasicUserRole__new_4 (jr_str "Reviewer") 10:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_SHIPPING this (BasicUserRole__new_4 (jr_str "Shipping") 11:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_ADJUSTER this (BasicUserRole__new_4 (jr_str "Adjuster") 12:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_WORKFLOWEDITOR this (BasicUserRole__new_5 (jr_str "WorkFlowEditor") (jr_str "WorkFlow Editor") 13:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_WIZARD this (BasicUserRole__new_5 (jr_str "WizardUser") (jr_str "Wizard User") 14:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRoleFactory__uset_VIEWEDITOR this (BasicUserRole__new_5 (jr_str "ViewEditor") (jr_str "View Editor") 15:i64 (BasicUserRoleFactory__uget_MAXSESSIONTIME this) (BasicUserRoleFactory__uget_INACTIVITYTIMEOUT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicUserRoleFactory__init_0 i64 -> i64
fn BasicUserRoleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicUserRoleFactory__initFields this)
# jsig BasicUserRoleFactory__new_0 -> i64
fn BasicUserRoleFactory__new_0 ()
    returning i64
    (BasicUserRoleFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicUserRoleFactory) (deref jsize_BasicUserRoleFactory))
    (BasicUserRoleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicUserRoleFactory__s_getInstance_0 -> i64
fn BasicUserRoleFactory__s_getInstance_0 ()
    returning i64
    (BasicUserRoleFactory__clinit)
    return (BasicUserRoleFactory__sget_instance)

