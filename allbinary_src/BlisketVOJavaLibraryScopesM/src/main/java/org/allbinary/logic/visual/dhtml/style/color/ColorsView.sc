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
# jpackage org.allbinary.logic.visual.dhtml.style.color
# jclass ColorsView extends Object implements DomNodeInterface
# jfield ColorsView commonPhoneStrings HEXRADIX MAX delta
global ColorsView__sinit = 0:i64
# jsig ColorsView__clinit -> i64
fn ColorsView__clinit ()
    returning i64
    if ((deref ColorsView__sinit) != 0:i64)
        return 0:i64
    ColorsView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ColorsView__initFields i64 -> i64
fn ColorsView__initFields (this)
    returning i64
    let this = (jI this)
    (ColorsView__uset_commonPhoneStrings this (CommonPhoneStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorsView__uset_HEXRADIX this 16:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorsView__uset_MAX this 255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorsView__uset_delta this 20:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorsView__init_0 i64 -> i64
fn ColorsView__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorsView__initFields this)
    return 0:i64
# jsig ColorsView__new_0 -> i64
fn ColorsView__new_0 ()
    returning i64
    (ColorsView__clinit)
    local this : i64 = (jnew (deref jcid_ColorsView) (deref jsize_ColorsView))
    (ColorsView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorsView__m_getColorNode_4__pOIII__xDocument_int_int_int i64 i64 i64 i64 i64 -> i64
fn ColorsView__m_getColorNode_4__pOIII__xDocument_int_int_int (this p_document p_redIndex p_greenIndex p_blueIndex)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    let p_redIndex = (jI p_redIndex)
    let p_greenIndex = (jI p_greenIndex)
    let p_blueIndex = (jI p_blueIndex)
    local l_document : i64 = p_document
    local l_redIndex : i64 = p_redIndex
    local l_greenIndex : i64 = p_greenIndex
    local l_blueIndex : i64 = p_blueIndex
    local l_hexColorStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_redIndex) < (ColorsView__uget_HEXRADIX this))))
        (jm_append_1__hS (deref l_hexColorStringBuffer) (jgetf_ZERO (ColorsView__uget_commonPhoneStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_hexColorStringBuffer) (Integer__s_toString_2__hII (deref l_redIndex) (ColorsView__uget_HEXRADIX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_greenIndex) < (ColorsView__uget_HEXRADIX this))))
        (jm_append_1__hS (deref l_hexColorStringBuffer) (jgetf_ZERO (ColorsView__uget_commonPhoneStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_hexColorStringBuffer) (Integer__s_toString_2__hII (deref l_greenIndex) (ColorsView__uget_HEXRADIX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_blueIndex) < (ColorsView__uget_HEXRADIX this))))
        (jm_append_1__hS (deref l_hexColorStringBuffer) (jgetf_ZERO (ColorsView__uget_commonPhoneStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_hexColorStringBuffer) (Integer__s_toString_2__hII (deref l_blueIndex) (ColorsView__uget_HEXRADIX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (ColorData__s_getInstance_0)) (jm_toString_0 (deref l_hexColorStringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_colorNode)
# jsig ColorsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ColorsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (ColorsData__s_getInstance_0)) (jr_str "RGB Colors In Hex"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_blackNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (ColorData__s_getInstance_0)) (jr_str "000000"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_blackNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69451 : bool = true
    loop ()
        if (not (deref jfirst_N69451))
            l_index = (ji ((deref l_index) + (ColorsView__uget_delta this)))
            _;
        jfirst_N69451 = false
        if (not (jt (jb ((deref l_index) < (ColorsView__uget_MAX this)))))
            break;
        local l_hexColorStringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ColorsView__uget_HEXRADIX this))))
            (jm_append_1__hS (deref l_hexColorStringBuffer) (jgetf_ZERO (ColorsView__uget_commonPhoneStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_append_1__hS (deref l_hexColorStringBuffer) (Integer__s_toString_2__hII (deref l_index) (ColorsView__uget_HEXRADIX this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ColorsView__uget_HEXRADIX this))))
            (jm_append_1__hS (deref l_hexColorStringBuffer) (jgetf_ZERO (ColorsView__uget_commonPhoneStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_append_1__hS (deref l_hexColorStringBuffer) (Integer__s_toString_2__hII (deref l_index) (ColorsView__uget_HEXRADIX this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ColorsView__uget_HEXRADIX this))))
            (jm_append_1__hS (deref l_hexColorStringBuffer) (jgetf_ZERO (ColorsView__uget_commonPhoneStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_append_1__hS (deref l_hexColorStringBuffer) (Integer__s_toString_2__hII (deref l_index) (ColorsView__uget_HEXRADIX this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_colorNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (ColorData__s_getInstance_0)) (jm_toString_0 (deref l_hexColorStringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_node) (deref l_colorNode))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_whiteNode : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (ColorData__s_getInstance_0)) (jr_str "FFFFFF"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_whiteNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_blueIndex : i64 = (jidiv (ColorsView__uget_MAX this) 2:i64)
    local jfirst_N70225 : bool = true
    loop ()
        if (not (deref jfirst_N70225))
            l_blueIndex = (ji ((deref l_blueIndex) + (ColorsView__uget_delta this)))
            _;
        jfirst_N70225 = false
        if (not (jt (jb ((deref l_blueIndex) < (ColorsView__uget_MAX this)))))
            break;
        local l_greenIndex : i64 = 0:i64
        local jfirst_N70233 : bool = true
        loop ()
            if (not (deref jfirst_N70233))
                l_greenIndex = (ji ((deref l_greenIndex) + (ColorsView__uget_delta this)))
                _;
            jfirst_N70233 = false
            if (not (jt (jb ((deref l_greenIndex) < (jidiv (ColorsView__uget_MAX this) 2:i64)))))
                break;
            local l_redIndex : i64 = 0:i64
            local jfirst_N70241 : bool = true
            loop ()
                if (not (deref jfirst_N70241))
                    l_redIndex = (ji ((deref l_redIndex) + (ColorsView__uget_delta this)))
                    _;
                jfirst_N70241 = false
                if (not (jt (jb ((deref l_redIndex) < (jidiv (ColorsView__uget_MAX this) 2:i64)))))
                    break;
                (jm_appendChild_1__hO (deref l_node) (jm_getColorNode_4__hOIII__xDocument_int_int_int this (deref l_document) (deref l_redIndex) (deref l_greenIndex) (deref l_blueIndex)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_redIndex : i64 = (jidiv (ColorsView__uget_MAX this) 2:i64)
    local jfirst_N70596 : bool = true
    loop ()
        if (not (deref jfirst_N70596))
            l_redIndex = (ji ((deref l_redIndex) + (ColorsView__uget_delta this)))
            _;
        jfirst_N70596 = false
        if (not (jt (jb ((deref l_redIndex) < (ColorsView__uget_MAX this)))))
            break;
        local l_greenIndex : i64 = 0:i64
        local jfirst_N70604 : bool = true
        loop ()
            if (not (deref jfirst_N70604))
                l_greenIndex = (ji ((deref l_greenIndex) + (ColorsView__uget_delta this)))
                _;
            jfirst_N70604 = false
            if (not (jt (jb ((deref l_greenIndex) < (jidiv (ColorsView__uget_MAX this) 2:i64)))))
                break;
            local l_blueIndex : i64 = 0:i64
            local jfirst_N70612 : bool = true
            loop ()
                if (not (deref jfirst_N70612))
                    l_blueIndex = (ji ((deref l_blueIndex) + (ColorsView__uget_delta this)))
                    _;
                jfirst_N70612 = false
                if (not (jt (jb ((deref l_blueIndex) < (jidiv (ColorsView__uget_MAX this) 2:i64)))))
                    break;
                (jm_appendChild_1__hO (deref l_node) (jm_getColorNode_4__hOIII__xDocument_int_int_int this (deref l_document) (deref l_redIndex) (deref l_greenIndex) (deref l_blueIndex)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_greenIndex : i64 = (jidiv (ColorsView__uget_MAX this) 2:i64)
    local jfirst_N70967 : bool = true
    loop ()
        if (not (deref jfirst_N70967))
            l_greenIndex = (ji ((deref l_greenIndex) + (ColorsView__uget_delta this)))
            _;
        jfirst_N70967 = false
        if (not (jt (jb ((deref l_greenIndex) < (ColorsView__uget_MAX this)))))
            break;
        local l_redIndex : i64 = 0:i64
        local jfirst_N70975 : bool = true
        loop ()
            if (not (deref jfirst_N70975))
                l_redIndex = (ji ((deref l_redIndex) + (ColorsView__uget_delta this)))
                _;
            jfirst_N70975 = false
            if (not (jt (jb ((deref l_redIndex) < (jidiv (ColorsView__uget_MAX this) 2:i64)))))
                break;
            local l_blueIndex : i64 = 0:i64
            local jfirst_N70983 : bool = true
            loop ()
                if (not (deref jfirst_N70983))
                    l_blueIndex = (ji ((deref l_blueIndex) + (ColorsView__uget_delta this)))
                    _;
                jfirst_N70983 = false
                if (not (jt (jb ((deref l_blueIndex) < (jidiv (ColorsView__uget_MAX this) 2:i64)))))
                    break;
                (jm_appendChild_1__hO (deref l_node) (jm_getColorNode_4__hOIII__xDocument_int_int_int this (deref l_document) (deref l_redIndex) (deref l_greenIndex) (deref l_blueIndex)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_greenIndex : i64 = 0:i64
    local jfirst_N71338 : bool = true
    loop ()
        if (not (deref jfirst_N71338))
            l_greenIndex = (ji ((deref l_greenIndex) + (ji (2:i64 * (ColorsView__uget_delta this)))))
            _;
        jfirst_N71338 = false
        if (not (jt (jb ((deref l_greenIndex) < (ColorsView__uget_MAX this)))))
            break;
        local l_redIndex : i64 = 0:i64
        local jfirst_N71346 : bool = true
        loop ()
            if (not (deref jfirst_N71346))
                l_redIndex = (ji ((deref l_redIndex) + (ji (2:i64 * (ColorsView__uget_delta this)))))
                _;
            jfirst_N71346 = false
            if (not (jt (jb ((deref l_redIndex) < (ColorsView__uget_MAX this)))))
                break;
            local l_blueIndex : i64 = 0:i64
            local jfirst_N71354 : bool = true
            loop ()
                if (not (deref jfirst_N71354))
                    l_blueIndex = (ji ((deref l_blueIndex) + (ji (2:i64 * (ColorsView__uget_delta this)))))
                    _;
                jfirst_N71354 = false
                if (not (jt (jb ((deref l_blueIndex) < (ColorsView__uget_MAX this)))))
                    break;
                (jm_appendChild_1__hO (deref l_node) (jm_getColorNode_4__hOIII__xDocument_int_int_int this (deref l_document) (deref l_redIndex) (deref l_greenIndex) (deref l_blueIndex)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

