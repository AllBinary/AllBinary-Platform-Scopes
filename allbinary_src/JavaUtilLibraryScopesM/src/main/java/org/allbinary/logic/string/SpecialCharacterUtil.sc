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
# jpackage org.allbinary.logic.string
# jclass SpecialCharacterUtil extends Object
global SpecialCharacterUtil__sinit = 0:i64
# jsig SpecialCharacterUtil__clinit -> i64
fn SpecialCharacterUtil__clinit ()
    returning i64
    if ((deref SpecialCharacterUtil__sinit) != 0:i64)
        return 0:i64
    SpecialCharacterUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SpecialCharacterUtil__initFields i64 -> i64
fn SpecialCharacterUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialCharacterUtil__init_0 i64 -> i64
fn SpecialCharacterUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpecialCharacterUtil__initFields this)
# jsig SpecialCharacterUtil__new_0 -> i64
fn SpecialCharacterUtil__new_0 ()
    returning i64
    (SpecialCharacterUtil__clinit)
    local this : i64 = (jnew (deref jcid_SpecialCharacterUtil) (deref jsize_SpecialCharacterUtil))
    (SpecialCharacterUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialCharacterUtil__s_getHashMap_0 -> i64
fn SpecialCharacterUtil__s_getHashMap_0 ()
    returning i64
    (SpecialCharacterUtil__clinit)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "!") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "@") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_POUND (deref l_commonPhoneStrings)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "$") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "%") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "^") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_AMPERSAND (deref l_commonSeps)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_STAR (deref l_commonPhoneStrings)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_PARENTHESIS_OPEN (deref l_commonSeps)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_PARENTHESIS_CLOSE (deref l_commonSeps)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_DASH (deref l_commonSeps)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_UNDERSCORE (deref l_commonSeps)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_PLUS (MathData__s_getInstance_0)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_EQUALS (deref l_commonSeps)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "\\") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "|") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str ",") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "<") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str ">") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "?") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "~") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "`") (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)

