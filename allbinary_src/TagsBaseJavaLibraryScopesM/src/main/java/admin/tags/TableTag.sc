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
# jclass TableTag extends PropertiesTag
# jfield TableTag logUtil enabled tagHelperFactoryInterface tagRequestHelperFactoryInterface requestObject current total
global TableTag__sinit = 0:i64
# jsig TableTag__clinit -> i64
fn TableTag__clinit ()
    returning i64
    if ((deref TableTag__sinit) != 0:i64)
        return 0:i64
    TableTag__sinit = 1:i64
    (PropertiesTag__clinit)
    return 0:i64
# jsig TableTag__initFields i64 -> i64
fn TableTag__initFields (this)
    returning i64
    let this = (jI this)
    (TableTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__init_0 i64 -> i64
fn TableTag__init_0 (this)
    returning i64
    let this = (jI this)
    (PropertiesTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TableTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TableTag__uget_logUtil this) (jgetf_START (TableTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TableTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TableTag__new_0 -> i64
fn TableTag__new_0 ()
    returning i64
    (TableTag__clinit)
    local this : i64 = (jnew (deref jcid_TableTag) (deref jsize_TableTag))
    (TableTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TableTag__m_setIsSelected_1__pS i64 i64 -> i64
fn TableTag__m_setIsSelected_1__pS (this p_enabled)
    returning i64
    let this = (jI this)
    let p_enabled = (jI p_enabled)
    local l_enabled : i64 = p_enabled
    (TableTag__uset_enabled this (deref l_enabled))
    return 0:i64
# jsig TableTag__m_isEnabled_0 i64 -> i64
fn TableTag__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (TableTag__uget_enabled this))))
        if (jt (jb ((jt (jm_getFromString_1__hS (BooleanUtil__s_getInstance_0) (TableTag__uget_enabled this))) or (jt (jb ((jm_compareTo_1__hS (TableTag__uget_enabled this) (jr_str "on")) == 0:i64))))))
            return 1:i64
        _;
    return 0:i64
# jsig TableTag__m_setTagHelperFactory_1__pO__xTagHelperFactoryInterface i64 i64 -> i64
fn TableTag__m_setTagHelperFactory_1__pO__xTagHelperFactoryInterface (this p_tagHelperFactoryInterface)
    returning i64
    let this = (jI this)
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    local l_tagHelperFactoryInterface : i64 = p_tagHelperFactoryInterface
    (TableTag__uset_tagHelperFactoryInterface this (deref l_tagHelperFactoryInterface))
    return 0:i64
# jsig TableTag__m_getTagHelperFactoryInterface_0 i64 -> i64
fn TableTag__m_getTagHelperFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TableTag__uget_tagHelperFactoryInterface this)
# jsig TableTag__m_setTagRequestHelperFactory_1__pO__xTagHelperFactoryInterface i64 i64 -> i64
fn TableTag__m_setTagRequestHelperFactory_1__pO__xTagHelperFactoryInterface (this p_tagHelperFactoryInterface)
    returning i64
    let this = (jI this)
    let p_tagHelperFactoryInterface = (jI p_tagHelperFactoryInterface)
    local l_tagHelperFactoryInterface : i64 = p_tagHelperFactoryInterface
    (TableTag__uset_tagRequestHelperFactoryInterface this (deref l_tagHelperFactoryInterface))
    return 0:i64
# jsig TableTag__m_getTagRequestHelperFactoryInterface_0 i64 -> i64
fn TableTag__m_getTagRequestHelperFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TableTag__uget_tagRequestHelperFactoryInterface this)
# jsig TableTag__m_setCurrent_1__pO__xInteger i64 i64 -> i64
fn TableTag__m_setCurrent_1__pO__xInteger (this p_current)
    returning i64
    let this = (jI this)
    let p_current = (jI p_current)
    local l_current : i64 = p_current
    (TableTag__uset_current this (deref l_current))
    return 0:i64
# jsig TableTag__m_getCurrent_0 i64 -> i64
fn TableTag__m_getCurrent_0 (this)
    returning i64
    let this = (jI this)
    return (TableTag__uget_current this)
# jsig TableTag__m_setTotal_1__pO__xInteger i64 i64 -> i64
fn TableTag__m_setTotal_1__pO__xInteger (this p_total)
    returning i64
    let this = (jI this)
    let p_total = (jI p_total)
    local l_total : i64 = p_total
    (TableTag__uset_total this (deref l_total))
    return 0:i64
# jsig TableTag__m_getTotal_0 i64 -> i64
fn TableTag__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return (TableTag__uget_total this)
# jsig TableTag__m_drop_0 i64 -> i64
fn TableTag__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (jm_getTagHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (TableTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "drop") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TableTag__uget_logUtil this) (jgetf_EXCEPTION (TableTag__uget_commonStrings this)) this (jgetf_DROP (TableTag__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__m_create_0 i64 -> i64
fn TableTag__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (jm_getTagHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (TableTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "create") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TableTag__uget_logUtil this) (jgetf_EXCEPTION (TableTag__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__m_restore_0 i64 -> i64
fn TableTag__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (jm_getTagHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (TableTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "restore") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TableTag__uget_logUtil this) (jgetf_EXCEPTION (TableTag__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__m_backup_0 i64 -> i64
fn TableTag__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_anyType : i64 = (jm_getInstance_2__hUU (jm_getTagHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (TableTag__uget_pageContext this))
        if ((deref jexc) != 0:i64)
            break;
        local l_addressHelperClass : i64 = (jr_classNameOf (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_addressHelperClass) (jr_str "backup") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (deref l_anyType) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TableTag__uget_logUtil this) (jgetf_EXCEPTION (TableTag__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__m_insert_0 i64 -> i64
fn TableTag__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (TableTag__uget_requestObject this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "insert") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (TableTag__uget_requestObject this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to insert")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TableTag__uget_logUtil this) (jgetf_EXCEPTION (TableTag__uget_commonStrings this)) this (jr_str "insert()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__m_delete_0 i64 -> i64
fn TableTag__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (TableTag__uget_requestObject this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_delete (TableTag__uget_commonStrings this)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (TableTag__uget_requestObject this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TableTag__uget_logUtil this) (jgetf_EXCEPTION (TableTag__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__m_update_0 i64 -> i64
fn TableTag__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (TableTag__uget_requestObject this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "update") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (TableTag__uget_requestObject this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TableTag__uget_logUtil this) (jgetf_EXCEPTION (TableTag__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TableTag__m_doStartTag_0 i64 -> i64
fn TableTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            local l_request : i64 = (jm_getRequest_0 (TableTag__uget_pageContext this))
            if ((deref jexc) != 0:i64)
                break;
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "TableTag Helper: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (jm_getTagHelperFactoryInterface_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Request URI: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getRequestURI_0 (deref l_request)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (TableTag__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_DO_START_TAG (TableTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_getTagRequestHelperFactoryInterface_0 this) != 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (TableTag__uget_logUtil this) (jr_concat (jr_str "TableTag RequestHelper: ") (jr_classNameOf (jm_getTagRequestHelperFactoryInterface_0 this))) this (jgetf_DO_START_TAG (TableTag__uget_tagStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (TableTag__uget_logUtil this) (jr_str "TableTag RequestHelper: null") this (jgetf_DO_START_TAG (TableTag__uget_tagStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TableTag__uget_logUtil this) (jr_concat (jr_str "TableTag this.getCommand(): ") (jr_strOf (jm_getCommand_0 this))) this (jgetf_DO_START_TAG (TableTag__uget_tagStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (TableTag__uget_commonStrings this))) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT_INTO (SqlStrings__s_getInstance_0))) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (TableTag__uget_commonStrings this))) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (TableTag__uget_commonStrings this))) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (SqlStrings__s_getInstance_0))) == 0:i64))))))
                    (TableTag__uset_requestObject this (jm_getInstance_2__hUU (jm_getTagRequestHelperFactoryInterface_0 this) (jm_getPropertiesHashMap_0 this) (TableTag__uget_pageContext this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                if (jt (jb ((jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (TableTag__uget_commonStrings this))) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT_INTO (SqlStrings__s_getInstance_0))) == 0:i64))))))
                    (jm_insert_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (TableTag__uget_commonStrings this))) == 0:i64)))
                        (jm_delete_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (TableTag__uget_commonStrings this))) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (SqlStrings__s_getInstance_0))) == 0:i64))))))
                            (jm_update_0 this)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    _;
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_BACKUP)) == 0:i64)))
                    local l_output : i64 = (jm_backup_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_print_1__hS (jm_getOut_0 (TableTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    return (TableTag__uget_SKIP_BODY this)
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_RESTORE)) == 0:i64)))
                        (jm_put_2__hSO (jm_getPropertiesHashMap_0 this) (jr_str "current") (jm_getCurrent_0 this))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_put_2__hSO (jm_getPropertiesHashMap_0 this) (jr_str "total") (jm_getTotal_0 this))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_output : i64 = (jm_restore_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_print_1__hS (jm_getOut_0 (TableTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        return (TableTag__uget_SKIP_BODY this)
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DROP (TableTag__uget_commonStrings this))) == 0:i64)))
                            local l_output : i64 = (jm_drop_0 this)
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                                (jm_print_1__hS (jm_getOut_0 (TableTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            return (TableTag__uget_SKIP_BODY this)
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_CREATE (TableTag__uget_commonStrings this))) == 0:i64)))
                                local l_output : i64 = (jm_create_0 this)
                                if ((deref jexc) != 0:i64)
                                    break;
                                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                                    (jm_print_1__hS (jm_getOut_0 (TableTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                return (TableTag__uget_SKIP_BODY this)
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (TableTag__uget_commonStrings this))) == 0:i64)))
                                    local l_output : i64 = (jm_insert_0 this)
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                                        (jm_print_1__hS (jm_getOut_0 (TableTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    _;
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (TableTag__uget_commonStrings this))) == 0:i64)))
                                        local l_output : i64 = (jm_delete_0 this)
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                                            (jm_print_1__hS (jm_getOut_0 (TableTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            _;
                                        _;
                                    else
                                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (TableTag__uget_commonStrings this))) == 0:i64)))
                                            local l_output : i64 = (jm_update_0 this)
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
                                                (jm_print_1__hS (jm_getOut_0 (TableTag__uget_pageContext this)) (jr_concat (deref l_output) (jr_str "<br />")))
                                                if ((deref jexc) != 0:i64)
                                                    break;
                                                _;
                                            _;
                                        _;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        return (TableTag__uget_EVAL_BODY_INCLUDE this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (TableTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (TableTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (TableTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (TableTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

