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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
# jclass PaymentTransactionKeysFactory extends Object
# jfield PaymentTransactionKeysFactory TRXTYPE TENDER ACCT EXPDATE AMT AUTHCODE MICR CHECKNUM NAME STREET CITY STATE ZIP DL EMAIL COMMENT1 COMMENT2 ORIGID PONUM DESC DESC1TO4 INVNUM SHIPTOZIP SWIPE TAXAMT COMMCARD DUTYAMT FRIEGHTAMT ORDERDATE TAXEXEMPT COUNTRYCODE CUSTCODE CVV2 ABA ACCTTYPE DISCOUNT FIRSTNAME LASTNAME SHIPFROMZIP PRENOTE CHKTYPE DOB PHONENUM SS COMPANYNAME COUNTRY FREIGHTAMT SHIPTOCITY SHIPTOFIRSTNAME SHIPTOLASTNAME SHIPTOSTATE SHIPTOSTREET SPECIAL1 SPECIAL2 SPECIAL3 PARTNER VENDOR USER PWD CHKNUM AVSADDR AVSZIP PNREF RESPMSG RESULT ORIGRESULT STATUS FRAUDCODE FRAUDMSG ERRCODE SCORE REASON1 REASON2 REASON3 EXCEPTION1 EXCEPTION2 EXCEPTION3 EXCEPTION4 EXCEPTION5 EXCEPTION6 EXCEPTION7
global PaymentTransactionKeysFactory__sinit = 0:i64
global PaymentTransactionKeysFactory__sv_instance = 0:i64
# jsig PaymentTransactionKeysFactory__sget_instance -> i64
fn PaymentTransactionKeysFactory__sget_instance ()
    returning i64
    (PaymentTransactionKeysFactory__clinit)
    return (deref PaymentTransactionKeysFactory__sv_instance)
# jsig PaymentTransactionKeysFactory__sset_instance i64 -> i64
fn PaymentTransactionKeysFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PaymentTransactionKeysFactory__clinit)
    PaymentTransactionKeysFactory__sv_instance = v
    return v
# jsig PaymentTransactionKeysFactory__clinit -> i64
fn PaymentTransactionKeysFactory__clinit ()
    returning i64
    if ((deref PaymentTransactionKeysFactory__sinit) != 0:i64)
        return 0:i64
    PaymentTransactionKeysFactory__sinit = 1:i64
    (Object__clinit)
    PaymentTransactionKeysFactory__sv_instance = (PaymentTransactionKeysFactory__new_0)
    return 0:i64
# jsig PaymentTransactionKeysFactory__initFields i64 -> i64
fn PaymentTransactionKeysFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentTransactionKeysFactory__uset_TRXTYPE this (PaymentTransactionKeys__new_1 (jr_str "TRXTYPE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_TENDER this (PaymentTransactionKeys__new_1 (jr_str "TENDER")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ACCT this (PaymentTransactionKeys__new_1 (jr_str "ACCT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXPDATE this (PaymentTransactionKeys__new_1 (jr_str "EXPDATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_AMT this (PaymentTransactionKeys__new_1 (jr_str "AMT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_AUTHCODE this (PaymentTransactionKeys__new_1 (jr_str "AUTHCODE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_MICR this (PaymentTransactionKeys__new_1 (jr_str "MICR")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_CHECKNUM this (PaymentTransactionKeys__new_1 (jr_str "CHECKNUM")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_NAME this (PaymentTransactionKeys__new_1 (jr_str "NAME")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_STREET this (PaymentTransactionKeys__new_1 (jr_str "STREET")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_CITY this (PaymentTransactionKeys__new_1 (jr_str "CITY")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_STATE this (PaymentTransactionKeys__new_1 (jr_str "STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ZIP this (PaymentTransactionKeys__new_1 (jr_str "ZIP")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_DL this (PaymentTransactionKeys__new_1 (jr_str "DL")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EMAIL this (PaymentTransactionKeys__new_1 (jr_str "EMAIL")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_COMMENT1 this (PaymentTransactionKeys__new_1 (jr_str "COMMENT1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_COMMENT2 this (PaymentTransactionKeys__new_1 (jr_str "COMMENT2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ORIGID this (PaymentTransactionKeys__new_1 (jr_str "ORIGID")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_PONUM this (PaymentTransactionKeys__new_1 (jr_str "PONUM")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_DESC this (PaymentTransactionKeys__new_1 (jr_str "PaymentTransactionDESC")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_DESC1TO4 this (PaymentTransactionKeys__new_1 (jr_str "DESC1TO4")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_INVNUM this (PaymentTransactionKeys__new_1 (jr_str "INVNUM")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SHIPTOZIP this (PaymentTransactionKeys__new_1 (jr_str "SHIPTOZIP")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SWIPE this (PaymentTransactionKeys__new_1 (jr_str "SWIPE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_TAXAMT this (PaymentTransactionKeys__new_1 (jr_str "TAXAMT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_COMMCARD this (PaymentTransactionKeys__new_1 (jr_str "COMMCARD")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_DUTYAMT this (PaymentTransactionKeys__new_1 (jr_str "DUTYAMT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_FRIEGHTAMT this (PaymentTransactionKeys__new_1 (jr_str "FRIEGHTAMT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ORDERDATE this (PaymentTransactionKeys__new_1 (jr_str "ORDERDATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_TAXEXEMPT this (PaymentTransactionKeys__new_1 (jr_str "TAXEXEMPT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_COUNTRYCODE this (PaymentTransactionKeys__new_1 (jr_str "COUNTRYCODE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_CUSTCODE this (PaymentTransactionKeys__new_1 (jr_str "CUSTCODE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_CVV2 this (PaymentTransactionKeys__new_1 (jr_str "CVV2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ABA this (PaymentTransactionKeys__new_1 (jr_str "ABA")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ACCTTYPE this (PaymentTransactionKeys__new_1 (jr_str "ACCTTYPE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_DISCOUNT this (PaymentTransactionKeys__new_1 (jr_str "DISCOUNT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_FIRSTNAME this (PaymentTransactionKeys__new_1 (jr_str "FIRSTNAME")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_LASTNAME this (PaymentTransactionKeys__new_1 (jr_str "LASNAME")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SHIPFROMZIP this (PaymentTransactionKeys__new_1 (jr_str "SHIPFROMZIP")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_PRENOTE this (PaymentTransactionKeys__new_1 (jr_str "PRENOTE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_CHKTYPE this (PaymentTransactionKeys__new_1 (jr_str "CHKTYPE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_DOB this (PaymentTransactionKeys__new_1 (jr_str "DOB")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_PHONENUM this (PaymentTransactionKeys__new_1 (jr_str "PHONENUM")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SS this (PaymentTransactionKeys__new_1 (jr_str "SS")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_COMPANYNAME this (PaymentTransactionKeys__new_1 (jr_str "COMPANYNAME")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_COUNTRY this (PaymentTransactionKeys__new_1 (jr_str "COUNTRY")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_FREIGHTAMT this (PaymentTransactionKeys__new_1 (jr_str "FREIGHTAMT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SHIPTOCITY this (PaymentTransactionKeys__new_1 (jr_str "SHIPTOCITY")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SHIPTOFIRSTNAME this (PaymentTransactionKeys__new_1 (jr_str "SHIPTOFIRSTNAME")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SHIPTOLASTNAME this (PaymentTransactionKeys__new_1 (jr_str "SHIPTOLASTNAME")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SHIPTOSTATE this (PaymentTransactionKeys__new_1 (jr_str "SHIPTOSTATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SHIPTOSTREET this (PaymentTransactionKeys__new_1 (jr_str "SHIPTOSTREET")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SPECIAL1 this (PaymentTransactionKeys__new_1 (jr_str "SPECIAL1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SPECIAL2 this (PaymentTransactionKeys__new_1 (jr_str "SPECIAL2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SPECIAL3 this (PaymentTransactionKeys__new_1 (jr_str "SPECIAL3")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_PARTNER this (PaymentTransactionKeys__new_1 (jr_str "PARTNER")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_VENDOR this (PaymentTransactionKeys__new_1 (jr_str "VENDOR")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_USER this (PaymentTransactionKeys__new_1 (jr_str "USER")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_PWD this (PaymentTransactionKeys__new_1 (jr_str "PWD")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_CHKNUM this (PaymentTransactionKeys__new_1 (jr_str "CHKNUM")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_AVSADDR this (PaymentTransactionKeys__new_1 (jr_str "AVSADDR")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_AVSZIP this (PaymentTransactionKeys__new_1 (jr_str "AVSZIP")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_PNREF this (PaymentTransactionKeys__new_1 (jr_str "PNREF")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_RESPMSG this (PaymentTransactionKeys__new_1 (jr_str "RESPMSG")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_RESULT this (PaymentTransactionKeys__new_1 (jr_str "RESULT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ORIGRESULT this (PaymentTransactionKeys__new_1 (jr_str "ORIGRESULT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_STATUS this (PaymentTransactionKeys__new_1 (jr_str "STATUS")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_FRAUDCODE this (PaymentTransactionKeys__new_1 (jr_str "FRAUDCODE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_FRAUDMSG this (PaymentTransactionKeys__new_1 (jr_str "FRAUDMSG")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_ERRCODE this (PaymentTransactionKeys__new_1 (jr_str "ERRCODE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_SCORE this (PaymentTransactionKeys__new_1 (jr_str "SCORE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_REASON1 this (PaymentTransactionKeys__new_1 (jr_str "REASON1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_REASON2 this (PaymentTransactionKeys__new_1 (jr_str "REASON2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_REASON3 this (PaymentTransactionKeys__new_1 (jr_str "REASON3")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXCEPTION1 this (PaymentTransactionKeys__new_1 (jr_str "EXCEPTION1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXCEPTION2 this (PaymentTransactionKeys__new_1 (jr_str "EXCEPTION2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXCEPTION3 this (PaymentTransactionKeys__new_1 (jr_str "EXCEPTION3")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXCEPTION4 this (PaymentTransactionKeys__new_1 (jr_str "EXCEPTION4")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXCEPTION5 this (PaymentTransactionKeys__new_1 (jr_str "EXCEPTION5")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXCEPTION6 this (PaymentTransactionKeys__new_1 (jr_str "EXCEPTION6")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeysFactory__uset_EXCEPTION7 this (PaymentTransactionKeys__new_1 (jr_str "EXCEPTION7")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTransactionKeysFactory__init_0 i64 -> i64
fn PaymentTransactionKeysFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PaymentTransactionKeysFactory__initFields this)
# jsig PaymentTransactionKeysFactory__new_0 -> i64
fn PaymentTransactionKeysFactory__new_0 ()
    returning i64
    (PaymentTransactionKeysFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentTransactionKeysFactory) (deref jsize_PaymentTransactionKeysFactory))
    (PaymentTransactionKeysFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentTransactionKeysFactory__s_getInstance_0 -> i64
fn PaymentTransactionKeysFactory__s_getInstance_0 ()
    returning i64
    (PaymentTransactionKeysFactory__clinit)
    return (PaymentTransactionKeysFactory__sget_instance)

