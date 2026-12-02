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
# jpackage org.allbinary.string
# jclass CommonSeps extends Object
# jfield CommonSeps NEW_LINE SEMICOLON EQUALS SPACE COMMA COLON PERIOD UNDERSCORE COLON_SEP COMMA_SEP PARENTHESIS_OPEN PARENTHESIS_CLOSE BRACE_OPEN BRACE_CLOSE BRACKET_OPEN BRACKET_CLOSE DASH PERCENT AMPERSAND FORWARD_SLASH BACK_SLASH QUESTION QUOTE QUOTE_END COMMENT INDENT
global CommonSeps__sinit = 0:i64
global CommonSeps__sv_instance = 0:i64
# jsig CommonSeps__sget_instance -> i64
fn CommonSeps__sget_instance ()
    returning i64
    (CommonSeps__clinit)
    return (deref CommonSeps__sv_instance)
# jsig CommonSeps__sset_instance i64 -> i64
fn CommonSeps__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommonSeps__clinit)
    CommonSeps__sv_instance = v
    return v
# jsig CommonSeps__clinit -> i64
fn CommonSeps__clinit ()
    returning i64
    if ((deref CommonSeps__sinit) != 0:i64)
        return 0:i64
    CommonSeps__sinit = 1:i64
    (Object__clinit)
    CommonSeps__sv_instance = (CommonSeps__new_0)
    return 0:i64
# jsig CommonSeps__initFields i64 -> i64
fn CommonSeps__initFields (this)
    returning i64
    let this = (jI this)
    (CommonSeps__uset_NEW_LINE this (jr_str "\x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_SEMICOLON this (jr_str ";"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_EQUALS this (jr_str "="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_SPACE this (jr_str " "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_COMMA this (jr_str ","))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_COLON this (jr_str ":"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_PERIOD this (jr_str "."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_UNDERSCORE this (jr_str "_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_COLON_SEP this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CommonSeps__uget_COLON this)) (CommonSeps__uget_SPACE this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_COMMA_SEP this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CommonSeps__uget_COMMA this)) (CommonSeps__uget_SPACE this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_PARENTHESIS_OPEN this (jr_str "("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_PARENTHESIS_CLOSE this (jr_str ")"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_BRACE_OPEN this (jr_str "{"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_BRACE_CLOSE this (jr_str "}"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_BRACKET_OPEN this (jr_str "["))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_BRACKET_CLOSE this (jr_str "]"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_DASH this (jr_str "-"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_PERCENT this (jr_str "%"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_AMPERSAND this (jr_str "&"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_FORWARD_SLASH this (jr_str "/"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_BACK_SLASH this (jr_str "\\"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_QUESTION this (jr_str "?"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_QUOTE this (jr_str "\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_QUOTE_END this (jr_str "\","))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_COMMENT this (jr_str "//"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonSeps__uset_INDENT this (jr_str "    "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonSeps__init_0 i64 -> i64
fn CommonSeps__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommonSeps__initFields this)
# jsig CommonSeps__new_0 -> i64
fn CommonSeps__new_0 ()
    returning i64
    (CommonSeps__clinit)
    local this : i64 = (jnew (deref jcid_CommonSeps) (deref jsize_CommonSeps))
    (CommonSeps__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommonSeps__s_getInstance_0 -> i64
fn CommonSeps__s_getInstance_0 ()
    returning i64
    (CommonSeps__clinit)
    return (CommonSeps__sget_instance)

