/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package specs.DepartureFEs

/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import specpage.Departures.DeclarationSummary.DeclarationSummaryPage
import specpage.Departures.TraderDetails.Consignee.ConsigneeAddressPage
import specpage.Departures.TraderDetails.Consignee.ConsigneeCountryPage
import specpage.Departures.TraderDetails.Consignee.ConsigneeEoriNumberOrTinPage
import specpage.Departures.TraderDetails.Consignee.ConsigneeNamePage
import specpage.Departures.TraderDetails.Consignee.IsConsigneeEoriNumberOrTinKnownPage
import specpage.Departures.TraderDetails.Consignor.AddConsignorContactNamePage
import specpage.Departures.TraderDetails.Consignor.AddConsignorContactPersonPage
import specpage.Departures.TraderDetails.Consignor.AddConsignorContactPhoneNumberPage
import specpage.Departures.TraderDetails.Consignor.ConsignorAddressPage
import specpage.Departures.TraderDetails.Consignor.ConsignorCountryPage
import specpage.Departures.TraderDetails.Consignor.ConsignorEoriNumberOrTinPage
import specpage.Departures.TraderDetails.Consignor.ConsignorNamePage
import specpage.Departures.TraderDetails.Consignor.IsConsignorEoriNumberOrTinKnownPage
import specpage.Departures.TraderDetails.Representative.ActingAsRepresentativePage
import specpage.Departures.TraderDetails.Representative.RepresentativeAddContactPage
import specpage.Departures.TraderDetails.Representative.RepresentativeEoriNumbeOrTinPage
import specpage.Departures.TraderDetails.Representative.RepresentativeNamePage
import specpage.Departures.TraderDetails.Representative.RepresentativePhoneNumberPage
import specpage.Departures.TraderDetails.SetReducedDataSetIndicatorPage
import specpage.Departures.TraderDetails.TransitHolder.AddHolderContactNamePage
import specpage.Departures.TraderDetails.TransitHolder.AddHolderContactPersonPage
import specpage.Departures.TraderDetails.TransitHolder.AddHolderContactPhoneNumberPage
import specpage.Departures.TraderDetails.TransitHolder.HolderAddressPage
import specpage.Departures.TraderDetails.TransitHolder.HolderCountryPage
import specpage.Departures.TraderDetails.TransitHolder.HolderEoriNumberOrTinPage
import specpage.Departures.TraderDetails.TransitHolder.HolderNamePage
import specpage.Departures.TraderDetails.TransitHolder.IsHolderEoriKnownPage
import specpage.Departures.TraderDetails.TransitHolder.TirHolderIdPage
import specpage.CommonPages.AuthorityWizardPage
import specpage.ManageTransitMovementsPage
import uk.gov.hmrc.test.ui.utils.CacheHelper
import specpage.ManagedFEDraftDepartureDelcarationsPage
import specpage.CommonPages.CYAPage
import specpage.CommonPages.CommonPage
import specs.BaseSpec
import org.scalatest.GivenWhenThen

class TraderDetailsSpec extends BaseSpec with GivenWhenThen {

  override def beforeEach(): Unit = {
    dropCollections()
    deleteCookies()
    Given("I login with ID 1234567890")
    AuthorityWizardPage.loginAs("1234567890")
  }

  Feature("Trader details journey") {

    Scenario(
      "01 Great Britain office of departure, T2 declaration type, exitSummaryDeclaration with EORI numbers, Contacts, Representatives"
    ) {
      And("the user has submitted traderDetailsGB.json for LRN 1234567890TDGB and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("traderDetailsGB.json", "1234567890TDGB", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the link for LRN 1234567890TDGB on the 'Draft departure declarations' page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890TDGB")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I click the Add trader details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add trader details")

      // Transit Holder

      And("I choose radio option Yes on the Do you know the transit holder’s EORI number? page")
      IsHolderEoriKnownPage.selectAndContinue("Yes")

      And("I enter GB123456123456 on the What is the transit holder’s EORI number? page")
      HolderEoriNumberOrTinPage.enterAndContinue("GB123456123456")

      And("I choose radio option Yes on the Do you want to add a contact for the transit holder? page")
      AddHolderContactPersonPage.selectAndContinue("Yes")

      And("I enter John contact on the 'What is the contact’s name?' page")
      AddConsignorContactNamePage.enterAndContinue("John")

      And("I enter +2112212112 on the 'What is the phone number for the transit holder’s contact?' page")
      AddHolderContactPhoneNumberPage.enterAndContinue("+2112212112")

      And("I choose radio option Yes on the 'Are you acting as a representative?' page")
      ActingAsRepresentativePage.selectAndContinue("Yes")

      And("I enter FR123123132 on the representative 'What is your EORI number or TIN?' page")
      RepresentativeEoriNumbeOrTinPage.enterAndContinue("FR123123132")

      And("I choose radio option Yes on the representative 'Do you want to add your details?' page")
      RepresentativeAddContactPage.selectAndContinue("Yes")

      And("I enter Marie Rep on the representative 'What is your name?' page")
      RepresentativeNamePage.enterAndContinue("Marie Rep")

      And("I enter +11 1111 1111 on the representative 'What is your phone number?' page")
      RepresentativePhoneNumberPage.enterAndContinue("+11 1111 1111")

//          ## Reduced data set operator (can only be true when security = 0)
      And("I choose radio option Yes on the 'Do you want to use a reduced data set?' page")
      SetReducedDataSetIndicatorPage.selectAndContinue("Yes")

      //      ## Consignor
      And("I choose radio option Yes on the 'Do you know the consignor’s EORI number or TIN?' page")
      IsConsignorEoriNumberOrTinKnownPage.selectAndContinue("Yes")

      And("I enter IT12312313 on the 'What is the consignor’s EORI number or TIN?' page")
      ConsignorEoriNumberOrTinPage.enterAndContinue("IT12312313")

      //      ## Consignor contact
      And("I choose radio option Yes on the 'Do you want to add a contact for the consignor?' page")
      AddConsignorContactPersonPage.selectAndContinue("Yes")

      And("I enter Pip Contact on the 'What is the contact’s name?' page")
      AddHolderContactNamePage.enterAndContinue("Pip Contact")

      And("I enter +123123123213 on the 'What is the phone number for the consignor’s contact?' page")
      AddConsignorContactPhoneNumberPage.enterAndContinue("+123123123213")

      //      ## Consignee
      And("I choose radio option Yes on the 'Do you know the consignee’s EORI number or TIN?' page")
      IsConsigneeEoriNumberOrTinKnownPage.selectAndContinue("Yes")

      And("I enter GE00101001 on the 'What is the consignee’s EORI number or TIN?' page")
      ConsigneeEoriNumberOrTinPage.enterAndContinue("GE00101001")

      And("I submit on the Check your answers section Trader details page")
      CYAPage.submitAnswers("Trader details")

      Then("I should be on the 'Declaration summary' page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for trader details on the 'Declaration summary' page")
      DeclarationSummaryPage.checkStatus("trader details", "Completed")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario(
      "02 Great Britain office of departure, T2 declaration type, exitSummaryDeclaration, no EORI numbers, no Contacts, no Representative"
    ) {

      And("the user has submitted traderDetailsGB.json for LRN 1234567890TDGB and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("traderDetailsGB.json", "1234567890TDGB", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the link for LRN 1234567890TDGB on the 'Draft departure declarations' page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890TDGB")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I click the Add trader details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add trader details")

      //    ## Transit Holder
      And("I choose radio option Yes on the Do you know the transit holder’s EORI number? page")
      IsHolderEoriKnownPage.selectAndContinue("No")

      And("I enter Joe Blog on the 'What is the transit holder’s name?' page")
      HolderNamePage.enterAndContinue("Joe Blog")

      And("I select United Kingdom on the 'Which country is the transit holder based in?' page")
      HolderCountryPage.selectAndContinue("United Kingdom")

      And("I fill in the address on the 'What is the transit holder’s address?' page")
      HolderAddressPage.enterAddress()

      //      ## Transit holder's contact person's details
      And("I choose radio option No on the 'Do you want to add a contact for the transit holder?' page")
      AddHolderContactPersonPage.selectAndContinue("No")

      //      ## Representative details
      And("I choose radio option No on the 'Are you acting as a representative?' page")
      ActingAsRepresentativePage.selectAndContinue("No")

      //      ## Reduced data set operator (can only be true when security = 0)
      And("I choose radio option No on the 'Do you want to use a reduced data set?' page")
      SetReducedDataSetIndicatorPage.selectAndContinue("No")

      //      ## Consignor
      And("I choose radio option No on the 'Do you know the consignor’s EORI number or TIN?' page")
      IsConsignorEoriNumberOrTinKnownPage.selectAndContinue("No")

      And("I enter Pip Consignor on the 'What is the consignor’s name?' page")
      ConsignorNamePage.enterAndContinue("Pip Consignor")

      And("I select United Kingdom on the 'Which country is the consignor based in?' page")
      ConsignorCountryPage.selectAndContinue("United Kingdom")

      And("I fill in the address on the 'What is the consignor’s address?' page")
      ConsignorAddressPage.enterAddress()

      //      ## Consignor contact
      And("I choose radio option No on the 'Do you want to add a contact for the consignor?' page")
      AddConsignorContactPersonPage.selectAndContinue("No")

      //      ## Consignee

      And("I choose radio option No on the 'Do you know the consignee’s EORI number or TIN?' page")
      IsConsigneeEoriNumberOrTinKnownPage.selectAndContinue("No")

      And("I enter Simpson Blog Consignee on the 'What is the consignee’s name?' page")
      ConsigneeNamePage.enterAndContinue("Simpson Blog Consignee")

      And("I select United Kingdom on the 'Which country is the consignee based in?' page")
      ConsigneeCountryPage.selectAndContinue("United Kingdom")

      And("I fill in the address on the 'What is the consignee’s address?' page")
      ConsigneeAddressPage.enterAddress()

      And("I submit on the Check your answers section Trader details page")
      CYAPage.submitAnswers("Trader details")

      Then("I should be on the 'Declaration summary' page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for trader details on the 'Declaration summary' page")
      DeclarationSummaryPage.checkStatus("trader details", "Completed")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario(
      "03 Northern Ireland office of departure, TIR declaration type, entrySummaryDeclaration,  no EORI numbers, no Contacts, no Representative"
    ) {

      And("the user has submitted traderDetailsXI.json for LRN 1234567890TDXI and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("traderDetailsXI.json", "1234567890TDXI", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the link for LRN 1234567890TDXI on the 'Draft departure declarations' page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890TDXI")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I click the Add trader details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add trader details")

      //       ## Transit holder
      And("I choose radio option Yes on the Do you know the transit holder’s EORI number? page")
      IsHolderEoriKnownPage.selectAndContinue("Yes")

      And("I enter GB123456123456 on the What is the transit holder’s EORI number? page")
      HolderEoriNumberOrTinPage.enterAndContinue("GB123456123456")

      //      ## Transit holder's contact person's details
      And("I choose radio option No on the 'Do you want to add a contact for the transit holder?' page")
      AddHolderContactPersonPage.selectAndContinue("No")

      //      ## Transit holder's TIR id
      And("I enter ABC/123/12345 on the 'What is the TIR holder’s identification number?' page")
      TirHolderIdPage.enterAndContinue("ABC/123/12345")

      //      ## Representative details
      And("I choose radio option No on the 'Are you acting as a representative?' page")
      ActingAsRepresentativePage.selectAndContinue("No")

      //      ## Consignor
      And("I choose radio option Yes on the 'Do you know the consignor’s EORI number or TIN?' page")
      IsConsignorEoriNumberOrTinKnownPage.selectAndContinue("Yes")

      And("I enter IT12312313 on the 'What is the consignor’s EORI number or TIN?' page")
      ConsignorEoriNumberOrTinPage.enterAndContinue("IT12312313")

      //      ## Consignor contact
      And("I choose radio option No on the 'Do you want to add a contact for the consignor?' page")
      AddConsignorContactPersonPage.selectAndContinue("No")

      //      ## Consignee at header level
      And("I choose radio option Yes on the 'Do you know the consignee’s EORI number or TIN?' page")
      IsConsigneeEoriNumberOrTinKnownPage.selectAndContinue("Yes")

      And("I enter GE00101001 on the 'What is the consignee’s EORI number or TIN?' page")
      ConsigneeEoriNumberOrTinPage.enterAndContinue("GE00101001")

      And("I submit on the Check your answers section Trader details page")
      CYAPage.submitAnswers("Trader details")

      Then("I should be on the 'Declaration summary' page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for trader details on the 'Declaration summary' page")
      DeclarationSummaryPage.checkStatus("trader details", "Completed")

      And("I sign out")
      CommonPage.signOut()
    }

  }
}
