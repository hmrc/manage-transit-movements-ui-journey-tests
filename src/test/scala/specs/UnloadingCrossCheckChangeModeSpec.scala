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

package specs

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

import specpage.UnloadingFEChangeCUSCodePage
import specpage.UnloadingFEChangeCommodityCodePage
import specpage.UnloadingFEChangeGrossWeightPage
import specpage.UnloadingFEChangeNetWeightPage
import specpage.UnloadingFEChangeNomenclatureCodePage
import specpage.UnloadingFEConsignmentCrossCheckPage
import specpage.UnloadingFECountryForNewDepartureMeansOfTransportPage
import specpage.UnloadingFEDifferencesPage
import specpage.UnloadingFEDocumentsNewReferenceNumberPage
import specpage.UnloadingFEFullyOrPartiallyUnloadedPage
import specpage.UnloadingFEGoodsUnloadedDatePage
import specpage.UnloadingFEHouseConsignmentItemPackagesTypeQuantityPage
import specpage.UnloadingFEHouseConsignmentPage
import specpage.UnloadingFEIdentificationForNewDepartureMeansOfTransportPage
import specpage.UnloadingFEIdentificationNumberForNewDepartureMeansOfTransportPage
import specpage.UnloadingFEIsRevisedUnloadingProcedurePage
import specpage.UnloadingFEItemTypeForTransportEquipmentPage
import specpage.UnloadingFENewAdditionalInformationPage
import specpage.UnloadingFENewAdditionalReferenceNumberPage
import specpage.UnloadingFENewAdditionalReferenceTypePage
import specpage.UnloadingFENewContainerIdentificationNumberPage
import specpage.UnloadingFENewDocumentTypePage
import specpage.UnloadingFENewItemLevelAdditionalReferenceNumberPage
import specpage.UnloadingFENewItemLevelAdditionalReferenceTypePage
import specpage.UnloadingFENewItemLevelPackageShippingMarkPage
import specpage.UnloadingFENewItemLevelPackageTypePage
import specpage.UnloadingFENewSealIdentificationNumberPage
import specpage.UnloadingFERemoveCommodityCodePage
import specpage.UnloadingFERemoveGrossWeightsPage
import specpage.UnloadingFERemoveNetWeightsPage
import specpage.UnloadingFERemoveNomenclatureCodePage
import specpage.UnloadingFESealNumbersReadablePage
import specpage.UnloadingFESealsBrokenPage
import specpage.UnloadingFEUnloadAndNoteDiscrepanciesPage
import specpage.CommonPages.AuthorityWizardPage
import specpage.ManageTransitMovementsPage
import uk.gov.hmrc.test.ui.utils.ApiHelper
import specpage.CommonPages.CommonPage
import specpage.ManagedFEArrivalNotificationsPage
import org.scalatest.{BeforeAndAfterEach, GivenWhenThen}

class UnloadingCrossCheckChangeModeSpec extends BaseSpec with GivenWhenThen with BeforeAndAfterEach {

  override def beforeEach(): Unit = {
    dropCollections()
    deleteCookies()

    Given("I login with ID 1234567890")
    AuthorityWizardPage.loginAs("1234567890")

    When("I submit an Phase6 IE007 Arrival Notification")
    ApiHelper.insertXML("Phase6 IE007 Arrival Notification")

    And("I submit an IE043 Unloading Permission With Seals")
    ApiHelper.insertXML("IE043 Unloading Permission With Seals")

    When("I click on the View arrival notifications link on the Manage your transit movements page")
    ManageTransitMovementsPage.followLink("View arrival notifications")

    And("I click on the Make unloading remarks link for MRN 25GB000246TK0E6WJ1 on the Arrival notifications page")
    ManagedFEArrivalNotificationsPage.openArrival("Make unloading remarks", "25GB000246TK0E6WJ1")

    And("I choose radio option No on the Do you want to use the revised unloading procedure? page")
    UnloadingFEIsRevisedUnloadingProcedurePage.selectAndContinue("No")

    Then("I click the Continue button on the Unload the goods and note any discrepancies page")
    UnloadingFEUnloadAndNoteDiscrepanciesPage.continueToNextPage()

    And("I choose radio option fully on the Have you fully or partially unloaded the goods? page")
    UnloadingFEFullyOrPartiallyUnloadedPage.selectAndContinue("fully")

    And("I fill in the date on the When were the goods unloaded? page")
    UnloadingFEGoodsUnloadedDatePage.enterDate()

    And("I choose radio option Yes on the Are all the seal identification numbers or marks readable? page")
    UnloadingFESealNumbersReadablePage.selectAndContinue("Yes")

    And("I choose radio option No on the Are any of the seals broken? page")
    UnloadingFESealsBrokenPage.selectAndContinue("No")

    And(
      "I choose radio option Yes on the Were there any discrepancies between the transit movement and unloading permission? page"
    )
    UnloadingFEDifferencesPage.selectAndContinue("Yes")
  }

  Feature("Navigating to Pages from Cross-check declaration summary to all individual sections of pages") {

    Scenario("01 - Unloading remarks - Consignment level Cross-check page in change mode") {
      And("I should be on the Enter the discrepancies between the transit movement and unloading permission page")
      UnloadingFEConsignmentCrossCheckPage.loadPage()

      And("I click the Departure means identification type Change link for section Departure means of transport 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Departure means identification type Change",
        "Departure means of transport",
        "1"
      )

      And(
        "I choose radio option Name of the sea-going vessel on the Which identification do you want to use for the new departure means of transport? page"
      )
      UnloadingFEIdentificationForNewDepartureMeansOfTransportPage.selectAndContinue("Name of the sea-going vessel")

      And("I click the Departure identification number Change link for section Departure means of transport 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Departure identification number Change",
        "Departure means of transport",
        "1"
      )

      And(
        "I enter identification number info1234 on the What is the identification number for the new departure means of transport? page"
      )
      UnloadingFEIdentificationNumberForNewDepartureMeansOfTransportPage.enterAndContinue("info1234")

      And("I click the Departure registered country Change link for section Departure means of transport 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Departure registered country Change",
        "Departure means of transport",
        "1"
      )

      And("I select Germany - DE on the What country is the new departure means of transport registered to? page")
      UnloadingFECountryForNewDepartureMeansOfTransportPage.selectAndContinue("Germany - DE")

      And("I click the Container identification number Change link for section Transport equipment 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Container identification number Change",
        "Transport equipment",
        "1"
      )

      And("I enter identification number NewContainer1234 on What is the new container identification number? page")
      UnloadingFENewContainerIdentificationNumberPage.enterAndContinue("NewContainer1234")

      And("I click the Change seal1 link for sub-section Seals of section Transport equipment 1")
      UnloadingFEConsignmentCrossCheckPage.followSubsectionLink("seal1", "Seals", "Transport equipment", "1")

      And("I enter seal identification number Seal1234 on the What is the new seal identification number? page")
      UnloadingFENewSealIdentificationNumberPage.enterAndContinue("Seal1234")

      And("I click the Change item1 link for sub-section Items applied of section Transport equipment 1")
      UnloadingFEConsignmentCrossCheckPage.followSubsectionLink("item1", "Items applied", "Transport equipment", "1")

      And("I select 1 on the Which item does this transport equipment apply to? page")
      UnloadingFEItemTypeForTransportEquipmentPage.selectAndContinue("1")

      And("I click the Document type Change link for section Document 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink("Document type Change", "Document", "1")

      And("I select Supporting - (C641) Dissostichus on the What is the new document type? page")
      UnloadingFENewDocumentTypePage.selectAndContinue("Supporting - (C641) Dissostichus")

      And("I click the Document reference number Change link for section Document 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink("Document reference number Change", "Document", "1")

      And("I enter reference number ref1234 on the What is the document’s new reference number? page")
      UnloadingFEDocumentsNewReferenceNumberPage.enterAndContinue("ref1234")

      And("I click the Document additional information Change link for section Document 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink("Document additional information Change", "Document", "1")

      And("I enter additional information 1234 on the Enter the new additional information? page")
      UnloadingFENewAdditionalInformationPage.enterAndContinue("1234")

      And("I click the Additional reference type Change link for section Additional reference 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Additional reference type Change",
        "Additional reference",
        "1"
      )

      And("I select Y023 - Consignee (AEO certificate number) on the What is the new additional reference type? page")
      UnloadingFENewAdditionalReferenceTypePage.selectAndContinue("Y023 - Consignee (AEO certificate number)")

      And("I click the Additional reference number Change link for section Additional reference 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Additional reference number Change",
        "Additional reference",
        "1"
      )

      And("I enter additional reference additionalRef123 on the What is the new additional reference number? page")
      UnloadingFENewAdditionalReferenceNumberPage.enterAndContinue("additionalRef123")

      And("I sign out")
      CommonPage.signOut()
    }

    Scenario("02 - Unloading remarks - Item level Cross-check page in change mode") {
      Given(
        "I click the More details link for house consignment 1 on the Enter the discrepancies between the transit movement and unloading permission page"
      )
      UnloadingFEConsignmentCrossCheckPage.openHouseConsignment("1")

      And("I should be on the House consignment 1 page")
      UnloadingFEHouseConsignmentPage.loadPage("1")

      And("I click the Change Gross weight link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Change Gross weight", "Item 1", "1")

      And("enter number 741.56 on What is the new gross weight of item 1 in house consignment 1? page")
      UnloadingFEChangeGrossWeightPage.enterAndContinue("741.56", "1")

      And("I click the Remove Gross weight link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Remove Gross weight", "Item 1", "1")

      And(
        "I choose radio option Yes on the Are you sure you want to remove the gross weight from item 1 in house consignment 1? page"
      )
      UnloadingFERemoveGrossWeightsPage.selectAndContinue("Yes")

      And("I click the Change Net weight link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Change Net weight", "Item 1", "1")

      And("I enter number 5681.22 on What is the new net weight of item 1 in house consignment 1? page")
      UnloadingFEChangeNetWeightPage.enterAndContinue("5681.22", "1")

      And("I click the Remove Net weight link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Remove Net weight", "Item 1", "1")

      And(
        "I choose radio option Yes on the Are you sure you want to remove the net weight from item 1 in house consignment 1? page"
      )
      UnloadingFERemoveNetWeightsPage.selectAndContinue("Yes")

      And("I click the Change Cus code link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Change Cus code", "Item 1", "1")

      And(
        "I enter number 0010003-8 on What is the new Customs Union and Statistics CUS code for item 1 in house consignment 1? page"
      )
      UnloadingFEChangeCUSCodePage.enterAndContinue("0010003-8", "1")

      And("I click the Change Commodity code link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Change Commodity code", "Item 1", "1")

      And("I enter number 010130 on What is the new commodity code for item 1 in house consignment 1? page")
      UnloadingFEChangeCommodityCodePage.enterAndContinue("010130", "1")

      And("I click the Remove Commodity code link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Remove Commodity code", "Item 1", "1")

      And(
        "I choose radio option Yes on the Are you sure you want to remove the commodity code from item 1 in house consignment 1? page"
      )
      UnloadingFERemoveCommodityCodePage.selectAndContinue("Yes")

      And("I click the Change Nomenclature code link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Change Nomenclature code", "Item 1", "1")

      And("I enter number 84 on What is the new combined nomenclature code for item 1 in house consignment 1? page")
      UnloadingFEChangeNomenclatureCodePage.enterAndContinue("84", "1")

      And("I click the Remove Nomenclature code link for Item 1 in House consignment 1")
      UnloadingFEHouseConsignmentPage.followItemLink("Remove Nomenclature code", "Item 1", "1")

      And(
        "I choose radio option Yes on the Are you sure you want to remove the combined nomenclature code from item 1 in house consignment 1? page"
      )
      UnloadingFERemoveNomenclatureCodePage.selectAndContinue("Yes")

      And(
        "I click the Change additional reference Type link in House consignment 1 sub-section Additional reference 1 of section Item 1"
      )
      UnloadingFEHouseConsignmentPage.followItemSubsectionLink(
        "Change additional reference Type",
        "1",
        "Additional reference 1",
        "Item 1"
      )

      And(
        "I select Y023 - Consignee (AEO certificate number) on the What is the new additional reference type for item 1 in house consignment 1? page"
      )
      UnloadingFENewItemLevelAdditionalReferenceTypePage.selectAndContinue("Y023 - Consignee (AEO certificate number)")

      And(
        "I click the Change additional reference number link in House consignment 1 sub-section Additional reference 1 of section Item 1"
      )
      UnloadingFEHouseConsignmentPage.followItemSubsectionLink(
        "Change additional reference number",
        "1",
        "Additional reference 1",
        "Item 1"
      )

      And(
        "I enter additional reference NewReference323 on the What is the new additional reference number for item 1 in house consignment 1? page"
      )
      UnloadingFENewItemLevelAdditionalReferenceNumberPage.enterAndContinue("NewReference323")

      And("I click the Change package type link in House consignment 1 sub-section Packages of section Item 1")
      UnloadingFEHouseConsignmentPage.followItemSubsectionLink("Change package type", "1", "Packages", "Item 1")

      And("I select (BG) Bag on the What is the new package type for item 1 in house consignment 1? page")
      UnloadingFENewItemLevelPackageTypePage.selectAndContinue("(BG) Bag")

      And("I click the Change package quantity link in House consignment 1 sub-section Packages of section Item 1")
      UnloadingFEHouseConsignmentPage.followItemSubsectionLink("Change package quantity", "1", "Packages", "Item 1")

      And("I enter 150 on the How many of this package are you using for item 1 in house consignment 1? page")
      UnloadingFEHouseConsignmentItemPackagesTypeQuantityPage.enterAndContinue("150", "1")

      And("I click the Change shipping mark link in House consignment 1 sub-section Packages of section Item 1")
      UnloadingFEHouseConsignmentPage.followItemSubsectionLink("Change shipping mark", "1", "Packages", "Item 1")

      And("I enter shipping mark abc on the What is the new shipping mark for item 1 in house consignment 1? page")
      UnloadingFENewItemLevelPackageShippingMarkPage.enterAndContinue("abc")

      And("I sign out")
      CommonPage.signOut()

    }
  }

}
