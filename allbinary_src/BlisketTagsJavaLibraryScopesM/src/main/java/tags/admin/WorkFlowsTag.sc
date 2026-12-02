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
# jpackage tags.admin
# jclass WorkFlowsTag extends StoreValidationTransformTag
global WorkFlowsTag__sinit = 0:i64
# jsig WorkFlowsTag__clinit -> i64
fn WorkFlowsTag__clinit ()
    returning i64
    if ((deref WorkFlowsTag__sinit) != 0:i64)
        return 0:i64
    WorkFlowsTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig WorkFlowsTag__initFields i64 -> i64
fn WorkFlowsTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkFlowsTag__init_0 i64 -> i64
fn WorkFlowsTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowsTag__initFields this)
    return 0:i64
# jsig WorkFlowsTag__new_0 -> i64
fn WorkFlowsTag__new_0 ()
    returning i64
    (WorkFlowsTag__clinit)
    local this : i64 = (jnew (deref jcid_WorkFlowsTag) (deref jsize_WorkFlowsTag))
    (WorkFlowsTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkFlowsTag__m_doStartTag_0 i64 -> i64
fn WorkFlowsTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_NEW)) == 0:i64)))
                (jm_setName_1__hS this (jr_str "New WorkFlow View"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setObjectFile_1__hS this (jr_str "views.admin.workflow.NewView"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (WorkFlowsTag__uget_commonStrings this))) == 0:i64)))
                    (jm_setName_1__hS this (jr_str "Add Validation WorkFlow View"))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setObjectFile_1__hS this (jr_str "views.admin.workflow.AddValidationView"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                        (jm_setName_1__hS this (jr_str "Validation WorkFlow View"))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setObjectFile_1__hS this (jr_str "views.admin.workflow.WorkflowsValidationView"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_EDIT)) == 0:i64)))
                            (jm_setName_1__hS this (jr_str "Validation WorkFlow View"))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setObjectFile_1__hS this (jr_str "views.admin.workflow.EditValidationView"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (WorkFlowsTag__uget_commonStrings this))) == 0:i64)))
                                (jm_setName_1__hS this (jr_str "Update Validation WorkFlow View"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jm_setObjectFile_1__hS this (jr_str "views.admin.workflow.UpdateValidationView"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (WorkFlowsTag__uget_commonStrings this))) == 0:i64)))
                                    (jm_setName_1__hS this (jr_str "Delete Validation WorkFlow View"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_setObjectFile_1__hS this (jr_str "views.admin.workflow.DeleteValidationView"))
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
                                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DROP (WorkFlowsTag__uget_commonStrings this))) == 0:i64)))
                                                (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                                if ((deref jexc) != 0:i64)
                                                    break;
                                                _;
                                            else
                                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_CREATE (WorkFlowsTag__uget_commonStrings this))) == 0:i64)))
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
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (WorkFlowsTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (WorkFlowsTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

