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
# jpackage org.allbinary.input.automation.robot.osgi
# jclass InputAutomationRobotOSGIServiceVisitor extends Object implements OSGIServiceVisitorInterface
# jfield InputAutomationRobotOSGIServiceVisitor logUtil commonStrings
global InputAutomationRobotOSGIServiceVisitor__sinit = 0:i64
# jsig InputAutomationRobotOSGIServiceVisitor__clinit -> i64
fn InputAutomationRobotOSGIServiceVisitor__clinit ()
    returning i64
    if ((deref InputAutomationRobotOSGIServiceVisitor__sinit) != 0:i64)
        return 0:i64
    InputAutomationRobotOSGIServiceVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationRobotOSGIServiceVisitor__initFields i64 -> i64
fn InputAutomationRobotOSGIServiceVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationRobotOSGIServiceVisitor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationRobotOSGIServiceVisitor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationRobotOSGIServiceVisitor__init_0 i64 -> i64
fn InputAutomationRobotOSGIServiceVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationRobotOSGIServiceVisitor__initFields this)
    return 0:i64
# jsig InputAutomationRobotOSGIServiceVisitor__new_0 -> i64
fn InputAutomationRobotOSGIServiceVisitor__new_0 ()
    returning i64
    (InputAutomationRobotOSGIServiceVisitor__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationRobotOSGIServiceVisitor) (deref jsize_InputAutomationRobotOSGIServiceVisitor))
    (InputAutomationRobotOSGIServiceVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationRobotOSGIServiceVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn InputAutomationRobotOSGIServiceVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jm_visit_1__hO__xOSGIServiceInterface this (deref l_anyType))
# jsig InputAutomationRobotOSGIServiceVisitor__m_visit_1__pO__xOSGIServiceInterface i64 i64 -> i64
fn InputAutomationRobotOSGIServiceVisitor__m_visit_1__pO__xOSGIServiceInterface (this p_osgiServiceInterface)
    returning i64
    let this = (jI this)
    let p_osgiServiceInterface = (jI p_osgiServiceInterface)
    local l_osgiServiceInterface : i64 = p_osgiServiceInterface
    loop ()
        (jm_putF_3__hSOS (InputAutomationRobotOSGIServiceVisitor__uget_logUtil this) (jgetf_START (InputAutomationRobotOSGIServiceVisitor__uget_commonStrings this)) this (jr_str "visit"))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputAutomationRobotServiceInterface : i64 = (deref l_osgiServiceInterface)
        local l_inputRobotInterfaceArray : i64 = (jm_getInputRobotInterfaceArray_0 (deref l_inputAutomationRobotServiceInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N68955 : bool = true
        loop ()
            if (not (deref jfirst_N68955))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68955 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_inputRobotInterfaceArray))))))
                break;
            (jm_putF_3__hSOS (InputAutomationRobotOSGIServiceVisitor__uget_logUtil this) (jr_concat (jr_str "Adding: ") (jm_getName_0 (jr_aget (deref l_inputRobotInterfaceArray) (deref l_index)))) this (jr_str "visit"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO (InputRobotFactory__s_getInstance_0) (jr_aget (deref l_inputRobotInterfaceArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationRobotOSGIServiceVisitor__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationRobotOSGIServiceVisitor__uget_commonStrings this)) this (jr_str "visit") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

