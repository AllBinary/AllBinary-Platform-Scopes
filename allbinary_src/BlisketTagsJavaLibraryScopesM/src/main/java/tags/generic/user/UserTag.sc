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
# jpackage tags.generic.user
# jclass UserTag extends StoreValidationTransformTag
# jfield UserTag role
global UserTag__sinit = 0:i64
# jsig UserTag__clinit -> i64
fn UserTag__clinit ()
    returning i64
    if ((deref UserTag__sinit) != 0:i64)
        return 0:i64
    UserTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig UserTag__initFields i64 -> i64
fn UserTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserTag__init_0 i64 -> i64
fn UserTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserTag__initFields this)
    return 0:i64
# jsig UserTag__new_0 -> i64
fn UserTag__new_0 ()
    returning i64
    (UserTag__clinit)
    local this : i64 = (jnew (deref jcid_UserTag) (deref jsize_UserTag))
    (UserTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserTag__m_setRole_1__pS i64 i64 -> i64
fn UserTag__m_setRole_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (UserTag__uset_role this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (UserRoleData__sget_NAME) (UserTag__uget_role this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserTag__m_doStartTag_0 i64 -> i64
fn UserTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jr_concat (GLOBALS2__sget_EDIT) (GLOBALS2__sget_EDIT))) == 0:i64)))
                (jm_setName_1__hS this (jr_str "Edit Session Validation User View - i.e. User Profile Edit"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setObjectFile_1__hS this (jr_str "views.generic.user.EditValidationView"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_NEW)) == 0:i64)))
                (jm_setName_1__hS this (jr_str "New User View"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setObjectFile_1__hS this (jr_str "views.generic.user.NewUserView"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (UserTag__uget_commonStrings this))) == 0:i64)))
                    (jm_setName_1__hS this (jr_str "Add Validation User View"))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setObjectFile_1__hS this (jr_str "views.generic.user.AddValidationUserView"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                        (jm_setName_1__hS this (jr_str "Validation User View"))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setObjectFile_1__hS this (jr_str "views.generic.user.ViewValidationUserView"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_EDIT)) == 0:i64)))
                            (jm_setName_1__hS this (jr_str "Validation User View"))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setObjectFile_1__hS this (jr_str "views.generic.user.EditValidationUserView"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (UserTag__uget_commonStrings this))) == 0:i64)))
                                (jm_setName_1__hS this (jr_str "Update Validation User View"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jm_setObjectFile_1__hS this (jr_str "views.generic.user.UpdateValidationUserView"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (UserTag__uget_commonStrings this))) == 0:i64)))
                                    (jm_setName_1__hS this (jr_str "Delete Validation User View"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_setObjectFile_1__hS this (jr_str "views.generic.user.DeleteValidationUserView"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_BACKUP)) == 0:i64)))
                                        (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    else
                                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_RESTORE)) == 0:i64)))
                                            (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            _;
                                        else
                                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DROP (UserTag__uget_commonStrings this))) == 0:i64)))
                                                (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                                if ((deref jexc) != 0:i64)
                                                    break;
                                                _;
                                            else
                                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_CREATE (UserTag__uget_commonStrings this))) == 0:i64)))
                                                    (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                                    if ((deref jexc) != 0:i64)
                                                        break;
                                                    _;
                                                else
                                                    (jthrow (Exception__new_1 (jr_concat (jr_str "No Such View Command: ") (jr_strOf (jm_getCommand_0 this)))))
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
            return (StoreValidationTransformTag__m_doStartTag_0 this)
        (jthrow (Exception__new_1 (jr_str "Command Null")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (UserTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (UserTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

