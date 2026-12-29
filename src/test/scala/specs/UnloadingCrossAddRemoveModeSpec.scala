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

import specpage.PresentationNotificationTransportEquipmentIncrementPage
import specpage.UnloadingFEAddAdditionalInformationForDocumentPage
import specpage.UnloadingFEAddAnotherDepartureMeansOfTransportHCPage
import specpage.UnloadingFEAddAnotherForTransportEquipmentPage
import specpage.UnloadingFEAddDocumentTypeForHouseConsignmentPage
import specpage.UnloadingFEAddDocumentTypePage
import specpage.UnloadingFEAdditionalInformationPage
import specpage.UnloadingFEAdditionalReferenceAddAnotherHCPage
import specpage.UnloadingFEAdditionalReferenceHouseConsignmentItemTypePage
import specpage.UnloadingFEAdditionalReferenceHouseConsignmentTypePage
import specpage.UnloadingFEConsignmentCrossCheckPage
import specpage.UnloadingFEContainerIdentificationNumberforTransportEquipmentPage
import specpage.UnloadingFECountryOfRoutingAddAnotherPage
import specpage.UnloadingFECountryOfRoutingCountryPage
import specpage.UnloadingFECountryOfRoutingRemoveCountryPage
import specpage.UnloadingFEDepMeansAddAnotherDepartureMeansOfTransportPage
import specpage.UnloadingFEDepMeansAddIdentificationNumberForDepartureMeansOfTransportPage
import specpage.UnloadingFEDepMeansAddIdentificationTypeForDepartureMeansOfTransportPage
import specpage.UnloadingFEDepMeansAddRegisterCountryForDepartureMeansOfTransportPage
import specpage.UnloadingFEDepMeansCountryTypeVehicleRegisteredPage
import specpage.UnloadingFEDepMeansHouseConsignmentIdentificationForDepartureMeansOfTransportPage
import specpage.UnloadingFEDepMeansIdentificationForDepartureMeansOfTransportPage
import specpage.UnloadingFEDepMeansIdentificationNumberForDepartureTransportMeansPage
import specpage.UnloadingFEDepMeansRemoveDepartureMeansOfTransportPage
import specpage.UnloadingFEDifferencesPage
import specpage.UnloadingFEDocumentsAddAnotherDocumentsHCPage
import specpage.UnloadingFEDocumentsAddAnotherDocumentsPage
import specpage.UnloadingFEDocumentsReferenceNumberPage
import specpage.UnloadingFEEnterCUSCodePage
import specpage.UnloadingFEEnterCommodityCodePage
import specpage.UnloadingFEEnterGrossWeightHCPage
import specpage.UnloadingFEEnterGrossWeightPage
import specpage.UnloadingFEEnterNetWeightPage
import specpage.UnloadingFEEnterNomenclatureCodePage
import specpage.UnloadingFEFullyOrPartiallyUnloadedPage
import specpage.UnloadingFEGoodsUnloadedDatePage
import specpage.UnloadingFEHouseConsignmentAddAdditionalReferencePage
import specpage.UnloadingFEHouseConsignmentAddAnotherHCPage
import specpage.UnloadingFEHouseConsignmentAddDepartureTransportMeansPage
import specpage.UnloadingFEHouseConsignmentAddDocumentsPage
import specpage.UnloadingFEHouseConsignmentAddItemPage
import specpage.UnloadingFEHouseConsignmentAdditionalInformationPage
import specpage.UnloadingFEHouseConsignmentAdditionalRefIncrementPage
import specpage.UnloadingFEHouseConsignmentDocumentIncrementPage
import specpage.UnloadingFEHouseConsignmentDocumentRemoveIncrementPage
import specpage.UnloadingFEHouseConsignmentIncrementPage
import specpage.UnloadingFEHouseConsignmentItemAddAdditionalReferenceNumberPage
import specpage.UnloadingFEHouseConsignmentItemAddDocumentTypePage
import specpage.UnloadingFEHouseConsignmentItemAdditionalInformationPage
import specpage.UnloadingFEHouseConsignmentItemDocsReferenceNumberPage
import specpage.UnloadingFEHouseConsignmentItemPackageTypePage
import specpage.UnloadingFEHouseConsignmentItemPackagesShippingMarkPage
import specpage.UnloadingFEHouseConsignmentItemPackagesTypeQuantityPage
import specpage.UnloadingFEHouseConsignmentPackageIncrementPage
import specpage.UnloadingFEHouseConsignmentPackageRemoveIncrementPage
import specpage.UnloadingFEHouseConsignmentPage
import specpage.UnloadingFEHouseConsignmentRemoveHCPage
import specpage.UnloadingFEHouseConsignmentRemoveItemPage
import specpage.UnloadingFEIsRevisedUnloadingProcedurePage
import specpage.UnloadingFEItemTypeForTransportEquipmentPage
import specpage.UnloadingFEOptionToAddContainerIdentificationNumberPage
import specpage.UnloadingFEOptionToAddItemAdditionalReferencePage
import specpage.UnloadingFEOptionToAddItemCombinedNomenclaturePage
import specpage.UnloadingFEOptionToAddItemCommodityCodePage
import specpage.UnloadingFEOptionToAddItemDocumentPage
import specpage.UnloadingFEOptionToAddItemGrossWeightPage
import specpage.UnloadingFEOptionToAddItemNetWeightPage
import specpage.UnloadingFEOptionToAddItemNewCusPage
import specpage.UnloadingFEOptionToAddItemPackagePage
import specpage.UnloadingFEOptionToAddItemPackageQuantityPage
import specpage.UnloadingFEOptionToAddItemsApplyPage
import specpage.UnloadingFEOptionToAddSealPage
import specpage.UnloadingFERemoveDocumentFromAllItemsPage
import specpage.UnloadingFERemoveItemFromTransportEquipmentPage
import specpage.UnloadingFERemoveSealFromTransportEquipmentPage
import specpage.UnloadingFERemoveTransportEquipmentFromCorssCheckPage
import specpage.UnloadingFESealIdentificationNumberForTransportEquipmentPage
import specpage.UnloadingFESealNumbersReadablePage
import specpage.UnloadingFESealsBrokenPage
import specpage.UnloadingFESealsIncrementPage
import specpage.UnloadingFEUCRForNewHouseConsignmentPage
import specpage.UnloadingFEUCRForNewHouseConsignmentYesNoPage
import specpage.UnloadingFEUCRForNewItemInHouseConsignmentPage
import specpage.UnloadingFEUCRForNewItemInHouseConsignmentYesNoPage
import specpage.UnloadingFEUnloadAndNoteDiscrepanciesPage
import specpage.CommonPages.AuthorityWizardPage
import specpage.ManageTransitMovementsPage
import uk.gov.hmrc.test.ui.utils.ApiHelper
import specpage.Departures.Items.AdditionalReferenceAddAnotherPage
import specpage.Departures.Items.AdditionalReferenceAddNumberPage
import specpage.Departures.Items.AdditionalReferenceRemovePage
import specpage.Departures.Items.AdditionalReferenceTypePage
import specpage.Departures.Items.ItemDescriptionPage
import specpage.Departures.Items.PackagesAddShippingMarkPage
import specpage.UnloadingFEAddNewConsignmentAdditionalReferenceNumberPage
import specpage.CommonPages.CommonPage
import specpage.ManagedFEArrivalNotificationsPage
import org.scalatest.{BeforeAndAfterEach, GivenWhenThen}

class UnloadingCrossAddRemoveModeSpec extends BaseSpec with GivenWhenThen with BeforeAndAfterEach {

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

    Scenario("01 - Unloading remarks - Consignment level Cross-check page add and remove journeys") {
      And("I click the Add or remove departure means link for section Departure means of transport 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Add or remove departure means",
        "Departure means of transport",
        "1"
      )

      And("I choose radio option Yes on the You have added 1 departure means of transport page")
      UnloadingFEDepMeansAddAnotherDepartureMeansOfTransportPage.selectAndContinue("Yes", "1")

      And(
        "I choose radio option Yes on the documents Do you want to add the type of identification for the departure means of transport? page"
      )
      UnloadingFEDepMeansAddIdentificationTypeForDepartureMeansOfTransportPage.selectAndContinue("Yes")

      And(
        "I choose radio option IMO Ship Identification Number on the Which identification do you want to use for the departure means of transport? page"
      )
      UnloadingFEDepMeansIdentificationForDepartureMeansOfTransportPage.selectAndContinue(
        "IMO Ship Identification Number"
      )

      And(
        "I choose radio option Yes on the documents Do you want to add an identification number for this vehicle? page"
      )
      UnloadingFEDepMeansAddIdentificationNumberForDepartureMeansOfTransportPage.selectAndContinue("Yes")

      And("I enter identification number Identify1234 on What is the identification number for this vehicle? page")
      UnloadingFEDepMeansIdentificationNumberForDepartureTransportMeansPage.enterAndContinue("Identify1234")

      And("I choose radio option Yes on the documents Do you want to add the registered country for this vehicle? page")
      UnloadingFEDepMeansAddRegisterCountryForDepartureMeansOfTransportPage.selectAndContinue("Yes")

      And("I select Germany - DE on the What country is this vehicle registered to? page")
      UnloadingFEDepMeansCountryTypeVehicleRegisteredPage.selectAndContinue("Germany - DE")

      And("I choose to click on the Remove link on the You have added 2 departure means of transport page")
      UnloadingFEDepMeansAddAnotherDepartureMeansOfTransportPage.followLink("Remove", "2")

      And(
        "I choose radio option Yes on the documents Are you sure you want to remove departure means of transport 1? page"
      )
      UnloadingFEDepMeansRemoveDepartureMeansOfTransportPage.selectAndContinue("Yes", "1")

      And("I choose radio option No on the You have added 1 departure means of transport page")
      UnloadingFEDepMeansAddAnotherDepartureMeansOfTransportPage.selectAndContinue("No", "1")

      And("I click the Add or remove transport equipment link for section Transport equipment 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Add or remove transport equipment",
        "Transport equipment",
        "1"
      )

      And("I choose radio option Yes on the cross check You have added 1 transport equipment page")
      UnloadingFEAddAnotherForTransportEquipmentPage.selectAndContinue("Yes", "1")

      And(
        "I choose radio option Yes on the cross check Do you want to add a container identification number for the transport equipment? page"
      )
      UnloadingFEOptionToAddContainerIdentificationNumberPage.selectAndContinue("Yes")

      And("I enter identification number Container1234 on What is the container identification number? page")
      UnloadingFEContainerIdentificationNumberforTransportEquipmentPage.enterAndContinue("Container1234")

      And("I choose radio option Yes on the cross check Do you want to add a seal for the transport equipment? page")
      UnloadingFEOptionToAddSealPage.selectAndContinue("Yes")

      And("I enter identification number Seal1234 on What is the seal identification number? page")
      UnloadingFESealIdentificationNumberForTransportEquipmentPage.enterAndContinue("Seal1234")

      And("I click Remove on You have added 1 seals to transport equipment 2 page")
      UnloadingFESealsIncrementPage.followLink("Remove", "1", "2")

      And("I choose radio option Yes on Are you sure you want to remove this seal from transport equipment 2? page")
      UnloadingFERemoveSealFromTransportEquipmentPage.selectAndContinue("Yes", "2")

      And("I click radio option No on the You have added 0 seals to transport equipment 2 page")
      UnloadingFESealsIncrementPage.selectAndContinue("No", "0", "2")

      And("I choose radio option Yes on the cross check Do any items apply to this transport equipment? page")
      UnloadingFEOptionToAddItemsApplyPage.selectAndContinue("Yes")

      And("I select 1 on the Which item does this transport equipment apply to? page")
      UnloadingFEItemTypeForTransportEquipmentPage.selectAndContinue("1")

      And("I click Remove on You have applied 1 item to transport equipment 2 page")
      PresentationNotificationTransportEquipmentIncrementPage.followLink("Remove", "1", "2")

      And("I choose radio option Yes on the Are you sure you want to remove this item from transport equipment 2? page")
      UnloadingFERemoveItemFromTransportEquipmentPage.selectAndContinue("Yes", "2")

      And("I click radio option No on the You have applied 0 items to transport equipment 2 page")
      PresentationNotificationTransportEquipmentIncrementPage.selectAndContinue("No", "0", "2")

      And("I choose to click on the Remove link on the You have added 2 transport equipment page")
      UnloadingFEAddAnotherForTransportEquipmentPage.followLink("Remove", "2")

      And("I choose radio option Yes on the documents Are you sure you want to remove transport equipment 1? page")
      UnloadingFERemoveTransportEquipmentFromCorssCheckPage.selectAndContinue("Yes", "1")

      And("I choose radio option No on the cross check You have added 1 transport equipment page")
      UnloadingFEAddAnotherForTransportEquipmentPage.selectAndContinue("No", "1")

      And("I click the Add or remove document link for section Document 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink("Add or remove document", "Document", "1")

      And("I choose radio option Yes on the You have added 2 documents to all items page")
      UnloadingFEDocumentsAddAnotherDocumentsPage.selectAndContinue("Yes", "2")

      And("I Add Supporting - (C651) on the What type of document do you want to add? page")
      UnloadingFEAddDocumentTypePage.selectAndContinue("Supporting - (C651)")

      And("I enter reference number ref1234 on What is the document’s reference number? page")
      UnloadingFEDocumentsReferenceNumberPage.enterAndContinue("ref1234")

      And(
        "I choose radio option Yes on the documents Do you want to add any additional information for this document? page"
      )
      UnloadingFEAddAdditionalInformationForDocumentPage.selectAndContinue("Yes")

      And("I enter additional information 12345 on documents Enter the additional information? page")
      UnloadingFEAdditionalInformationPage.enterAndContinue("12345")

      And("I choose to click on the Remove link on the You have added 3 documents to all items page")
      UnloadingFEDocumentsAddAnotherDocumentsPage.followLink("Remove", "3")

      And(
        "I choose radio option Yes on the documents Are you sure you want to remove this document from all items? page"
      )
      UnloadingFERemoveDocumentFromAllItemsPage.selectAndContinue("Yes")

      And("I choose radio option No on the You have added 2 documents to all items page")
      UnloadingFEDocumentsAddAnotherDocumentsPage.selectAndContinue("No", "2")

      And("I click the Add or remove additional reference link for section Additional reference 1")
      UnloadingFEConsignmentCrossCheckPage.followSectionLink(
        "Add or remove additional reference",
        "Additional reference",
        "1"
      )

      And("I click radio option Yes on the You have added 1 additional reference page")
      AdditionalReferenceAddAnotherPage.answerAddAnother("Yes", "1")

      And(
        "I select Y023 - Consignee (AEO certificate number) on the What type of additional reference do you want to add? page"
      )
      AdditionalReferenceTypePage.selectAndContinue("Y023 - Consignee (AEO certificate number)")

      And("I click radio option Yes on the Do you want to add an additional reference number? page")
      AdditionalReferenceAddNumberPage.selectAndContinue("Yes")

      And("I enter additional reference newRef999 on the What is the additional reference number? page")
      UnloadingFEAddNewConsignmentAdditionalReferenceNumberPage.enterAndContinue("newRef999")

      And("I click the Remove link on the You have added 2 additional references page")
      AdditionalReferenceAddAnotherPage.followLink("Remove", "2")

      And("I click radio option Yes on the Are you sure you want to remove this additional reference? page")
      AdditionalReferenceRemovePage.confirmRemoval("Yes")

      And("I click radio option No on the You have added 1 additional reference page")
      AdditionalReferenceAddAnotherPage.answerAddAnother("No", "1")

      And("I click the add or remove countries of routing link")
      UnloadingFEConsignmentCrossCheckPage.openCountriesOfRouting()

      And("I select radio option Yes on the You have added 0 countries to the transit route page")
      UnloadingFECountryOfRoutingAddAnotherPage.selectAndContinue("Yes", "0")

      And("I select France on the Unloading Which country do you want to add to the transit route? page")
      UnloadingFECountryOfRoutingCountryPage.selectAndContinue("France")

      And("I select radio option Yes on the You have added 1 country to the transit route page")
      UnloadingFECountryOfRoutingAddAnotherPage.selectAndContinue("Yes", "1")

      And("I select Germany on the Unloading Which country do you want to add to the transit route? page")
      UnloadingFECountryOfRoutingCountryPage.selectAndContinue("Germany")

      And("I click on the Remove link on the You have added 2 countries to the transit route page")
      UnloadingFECountryOfRoutingAddAnotherPage.followLink("Remove", "2")

      And("I select radio option Yes on the Are you sure you want to remove this country from the transit route? page")
      UnloadingFECountryOfRoutingRemoveCountryPage.selectAndContinue("Yes")

      And("I select radio option No on the You have added 1 country to the transit route page")
      UnloadingFECountryOfRoutingAddAnotherPage.selectAndContinue("No", "1")

      Then("I return to the cross-check page")
      UnloadingFEConsignmentCrossCheckPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("02 - Unloading remarks - Item level Cross-check page add and remove journeys") {
      Given(
        "I click the More details link for house consignment 1 on the Enter the discrepancies between the transit movement and unloading permission page"
      )
      UnloadingFEConsignmentCrossCheckPage.openHouseConsignment("1")

      And("I should be on the House consignment 1 page")
      UnloadingFEHouseConsignmentPage.loadPage("1")

      And("I click the Add or remove item link on house consignment for section Items 1")
      UnloadingFEHouseConsignmentPage.followItemSectionLink("Add or remove item", "Items", "1")

      And("I click radio option Yes on the You have added 1 item for house consignment 1 page")
      UnloadingFEHouseConsignmentIncrementPage.selectAndContinue("Yes", "1", "1")

      And("I enter testing on the Enter the description of item 2 in house consignment 1 page")
      ItemDescriptionPage.enterDescription("testing", "2")

      And("I choose radio option Yes on the Do you want to add the item’s gross weight? page")
      UnloadingFEOptionToAddItemGrossWeightPage.selectAndContinue("Yes")

      And("enter number 741.56 on What is the gross weight of item 2 in house consignment 1? page")
      UnloadingFEEnterGrossWeightPage.enterAndContinue("741.56", "2")

      And("I choose radio option Yes on the Do you want to add the item’s net weight? page")
      UnloadingFEOptionToAddItemNetWeightPage.selectAndContinue("Yes")

      And("I enter number 5681.22 on What is the net weight of item 2 in house consignment 1? page")
      UnloadingFEEnterNetWeightPage.enterAndContinue("5681.22", "2")

      And("I choose radio option Yes on the Do you want to add a Unique Consignment Reference for this item? page")
      UnloadingFEUCRForNewItemInHouseConsignmentYesNoPage.selectAndContinue("Yes")

      And(
        "I enter reference UCRHC12312 on the What is the Unique Consignment Reference for item 2 in house consignment 1? page"
      )
      UnloadingFEUCRForNewItemInHouseConsignmentPage.enterAndContinue("UCRHC12312", "2")

      And(
        "I choose radio option Yes on the Do you want to add a Customs Union and Statistics (CUS) code for the item? page"
      )
      UnloadingFEOptionToAddItemNewCusPage.selectAndContinue("Yes")

      And(
        "I enter number 0010003-8 on What is the Customs Union and Statistics code for item 2 in house consignment 1? page"
      )
      UnloadingFEEnterCUSCodePage.enterAndContinue("0010003-8", "2", "1")

      And("I choose radio option Yes on the Do you want to add a commodity code for the item? page")
      UnloadingFEOptionToAddItemCommodityCodePage.selectAndContinue("Yes")

      And("I enter number 010130 on What is the commodity code for item 2 in house consignment 1? page")
      UnloadingFEEnterCommodityCodePage.enterAndContinue("010130", "2")

      And("I choose radio option Yes on the Do you want to add a combined nomenclature code for the item? page")
      UnloadingFEOptionToAddItemCombinedNomenclaturePage.selectAndContinue("Yes")

      And("I enter number 84 on What is the combined nomenclature code for item 2 in house consignment 1? page")
      UnloadingFEEnterNomenclatureCodePage.enterAndContinue("84", "2")

      And("I choose radio option Yes on the Do you want to add a document for the item? page")
      UnloadingFEOptionToAddItemDocumentPage.selectAndContinue("Yes")

      And(
        "I Add Supporting - (C651) on the What type of document do you want to add for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemAddDocumentTypePage.selectAndContinue("Supporting - (C651)", "2")

      And(
        "I enter reference number ref1234 on What is the document’s reference number for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemDocsReferenceNumberPage.enterAndContinue("ref1234", "2")

      And(
        "I choose radio option Yes on the documents Do you want to add any additional information for this document? page"
      )
      UnloadingFEAddAdditionalInformationForDocumentPage.selectAndContinue("Yes")

      And(
        "I enter additional information 12345 on documents Enter the additional information for item 2 in house consignment 1 page"
      )
      UnloadingFEHouseConsignmentItemAdditionalInformationPage.enterAndContinue("12345", "2")

      And("I click Yes on house consignment document You have added 1 document to item 2 in house consignment 1 page")
      UnloadingFEHouseConsignmentDocumentIncrementPage.selectAndContinue("Yes", "1", "2")

      And(
        "I Add Supporting - (C651) on the What type of document do you want to add for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemAddDocumentTypePage.selectAndContinue("Supporting - (C651)", "2")

      And(
        "I enter reference number ref1234 on What is the document’s reference number for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemDocsReferenceNumberPage.enterAndContinue("ref1234", "2")

      And(
        "I choose radio option Yes on the documents Do you want to add any additional information for this document? page"
      )
      UnloadingFEAddAdditionalInformationForDocumentPage.selectAndContinue("Yes")

      And(
        "I enter additional information 12345 on documents Enter the additional information for item 2 in house consignment 1 page"
      )
      UnloadingFEHouseConsignmentItemAdditionalInformationPage.enterAndContinue("12345", "2")

      And("I click Remove on You have added 2 documents to item 2 in house consignment 1 page")
      UnloadingFEHouseConsignmentDocumentIncrementPage.followLink("Remove", "2", "2")

      And(
        "I click radio option Yes on the Are you sure you want to remove this document from item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentDocumentRemoveIncrementPage.selectAndContinue("Yes", "2")

      And("I click No on house consignment document You have added 1 documents to item 2 in house consignment 1 page")
      UnloadingFEHouseConsignmentDocumentIncrementPage.selectAndContinue("No", "1", "2")

      And("I choose radio option Yes on the Do you want to add an additional reference for the item? page")
      UnloadingFEOptionToAddItemAdditionalReferencePage.selectAndContinue("Yes")

      And(
        "I select Y023 - Consignee (AEO certificate number) on the What type of additional reference do you want to add for item 2 in house consignment 1? page"
      )
      UnloadingFEAdditionalReferenceHouseConsignmentItemTypePage.selectAndContinue(
        "Y023 - Consignee (AEO certificate number)",
        "2"
      )

      And("I click radio option Yes on the Do you want to add an additional reference number? page")
      AdditionalReferenceAddNumberPage.selectAndContinue("Yes")

      And(
        "I enter additional reference newRef999 on the What is the additional reference number for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemAddAdditionalReferenceNumberPage.enterAndContinue("newRef999", "2")

      And(
        "I click Yes on additional reference You have added 1 additional reference for item 2 in house consignment 1 page"
      )
      UnloadingFEHouseConsignmentAdditionalRefIncrementPage.selectAndContinue("Yes", "1", "2")

      And(
        "I select Y023 - Consignee (AEO certificate number) on the What type of additional reference do you want to add for item 2 in house consignment 1? page"
      )
      UnloadingFEAdditionalReferenceHouseConsignmentItemTypePage.selectAndContinue(
        "Y023 - Consignee (AEO certificate number)",
        "2"
      )

      And("I click radio option Yes on the Do you want to add an additional reference number? page")
      AdditionalReferenceAddNumberPage.selectAndContinue("Yes")

      And(
        "I enter additional reference newRef999 on the What is the additional reference number for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemAddAdditionalReferenceNumberPage.enterAndContinue("newRef999", "2")

      And("I click Remove on the You have added 2 additional references for item 2 in house consignment 1 page")
      UnloadingFEHouseConsignmentAdditionalRefIncrementPage.followLink("Remove", "2", "2")

      And("I click radio option Yes on the Are you sure you want to remove this additional reference? page")
      AdditionalReferenceRemovePage.confirmRemoval("Yes")

      And(
        "I click No on additional reference You have added 1 additional reference for item 2 in house consignment 1 page"
      )
      UnloadingFEHouseConsignmentAdditionalRefIncrementPage.selectAndContinue("No", "1", "2")

      And("I choose radio option Yes on the Do you want to add a package for the item? page")
      UnloadingFEOptionToAddItemPackagePage.selectAndContinue("Yes")

      And("I select (AE) Aerosol on the What type of package are you using for item 2 in house consignment 1? page")
      UnloadingFEHouseConsignmentItemPackageTypePage.selectAndContinue("(AE) Aerosol", "2")

      And("I choose radio option Yes on the Do you want to add the quantity of this package? page")
      UnloadingFEOptionToAddItemPackageQuantityPage.selectAndContinue("Yes")

      And("I enter 2 on the How many of this package are you using for item 2 in house consignment 1? page")
      UnloadingFEHouseConsignmentItemPackagesTypeQuantityPage.enterAndContinue("2", "2")

      And("I click radio option Yes on the Do you want to add a shipping mark? page")
      PackagesAddShippingMarkPage.selectAndContinue("Yes")

      And(
        "I enter This is a description of the cargo 1 on the What is the shipping mark for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemPackagesShippingMarkPage.enterAndContinue(
        "This is a description of the cargo 1",
        "2"
      )

      And(
        "I click Yes on house consignment package You have added 1 type of package for item 2 in house consignment 1 page"
      )
      UnloadingFEHouseConsignmentPackageIncrementPage.selectAndContinue("Yes", "1", "2")

      And(
        "I select (43) Bag, super bulk on the What type of package are you using for item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentItemPackageTypePage.selectAndContinue("(43) Bag", "2")

      And("I choose radio option No on the Do you want to add the quantity of this package? page")
      UnloadingFEOptionToAddItemPackageQuantityPage.selectAndContinue("No")

      And("I click radio option No on the Do you want to add a shipping mark? page")
      PackagesAddShippingMarkPage.selectAndContinue("No")

      And(
        "I click Remove on the house consignment package You have added 2 types of packages for item 2 in house consignment 1 page"
      )
      UnloadingFEHouseConsignmentPackageIncrementPage.followLink("Remove", "2", "2")

      And(
        "I click radio option Yes on the Are you sure you want to remove this package from item 2 in house consignment 1? page"
      )
      UnloadingFEHouseConsignmentPackageRemoveIncrementPage.selectAndContinue("Yes", "2")

      And(
        "I click No on house consignment package You have added 1 type of package for item 2 in house consignment 1 page"
      )
      UnloadingFEHouseConsignmentPackageIncrementPage.selectAndContinue("No", "1", "2")

      And("I click option Remove on the You have added 2 items for house consignment 1 page")
      UnloadingFEHouseConsignmentIncrementPage.followLink("Remove", "2", "1")

      And("I click radio option Yes on item Are you sure you want to remove item 1 from house consignment 1? page")
      UnloadingFEHouseConsignmentRemoveItemPage.selectAndContinue("Yes", "1")

      And("I click radio option No on the You have added 1 item for house consignment 1 page")
      UnloadingFEHouseConsignmentIncrementPage.selectAndContinue("No", "1", "1")

      Then("I return to the House consignment 1 page")
      UnloadingFEHouseConsignmentPage.loadPage("1")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("03 - Unloading remarks - Cross-check page add and remove House Consignment") {
      And("I click the add or remove house consignment link")
      UnloadingFEConsignmentCrossCheckPage.openHouseConsignments()

      And("I click radio option Yes on the You have added 1 house consignment page")
      UnloadingFEHouseConsignmentAddAnotherHCPage.selectAndContinue("Yes", "1")

      And("I enter number 100 on What is the gross weight of House Consignment 2? page")
      UnloadingFEEnterGrossWeightHCPage.enterAndContinue("100", "2")

      And(
        "I choose radio option Yes on the Do you want to add a Unique Consignment Reference for this house consignment? page"
      )
      UnloadingFEUCRForNewHouseConsignmentYesNoPage.selectAndContinue("Yes")

      And("I enter UCRHC12312 on the What is the Unique Consignment Reference for house consignment 2? page")
      UnloadingFEUCRForNewHouseConsignmentPage.enterAndContinue("UCRHC12312", "2")

      And(
        "I choose radio option Yes on the Do you want to add a departure means of transport for house consignment 2? page"
      )
      UnloadingFEHouseConsignmentAddDepartureTransportMeansPage.selectAndContinue("Yes", "2")

      And(
        "I choose radio option IMO Ship Identification Number on the Which identification do you want to use for the departure means of transport in house consignment 2? page"
      )
      UnloadingFEDepMeansHouseConsignmentIdentificationForDepartureMeansOfTransportPage.selectAndContinue(
        "IMO Ship Identification Number",
        "2"
      )

      And("I enter identification number Identify1234 on What is the identification number for this vehicle? page")
      UnloadingFEDepMeansIdentificationNumberForDepartureTransportMeansPage.enterAndContinue("Identify1234")

      And("I select Germany - DE on the What country is this vehicle registered to? page")
      UnloadingFEDepMeansCountryTypeVehicleRegisteredPage.selectAndContinue("Germany - DE")

      And("I choose radio option No on the You have added 1 departure means of transport for house consignment 2 page")
      UnloadingFEAddAnotherDepartureMeansOfTransportHCPage.selectAndContinue("No", "1")

      And("I choose radio option Yes on the Do you want to add any documents for house consignment 2? page")
      UnloadingFEHouseConsignmentAddDocumentsPage.selectAndContinue("Yes", "2")

      And("I select Supporting - (C651) on the What type of document do you want to add for house consignment 2? page")
      UnloadingFEAddDocumentTypeForHouseConsignmentPage.selectAndContinue("Supporting - (C651)", "2")

      And("I enter reference number ref1234 on What is the document’s reference number? page")
      UnloadingFEDocumentsReferenceNumberPage.enterAndContinue("ref1234")

      And(
        "I choose radio option Yes on the documents Do you want to add any additional information for this document? page"
      )
      UnloadingFEAddAdditionalInformationForDocumentPage.selectAndContinue("Yes")

      And(
        "I add additional information 12345 on documents Enter the additional information in house consignment 2 page"
      )
      UnloadingFEHouseConsignmentAdditionalInformationPage.enterAndContinue("12345", "2")

      And("I choose radio option No on the You have added 1 document to all items in house consignment 2 page")
      UnloadingFEDocumentsAddAnotherDocumentsHCPage.selectAndContinue("No", "1")

      And("I choose radio option Yes on the Do you want to add an additional reference for house consignment 2? page")
      UnloadingFEHouseConsignmentAddAdditionalReferencePage.selectAndContinue("Yes", "2")

      And(
        "I choose Y023 - Consignee (AEO certificate number) on the What type of additional reference do you want to add for house consignment 2? page"
      )
      UnloadingFEAdditionalReferenceHouseConsignmentTypePage.selectAndContinue(
        "Y023 - Consignee (AEO certificate number)",
        "2"
      )

      And("I click radio option Yes on the Do you want to add an additional reference number? page")
      AdditionalReferenceAddNumberPage.selectAndContinue("Yes")

      And("I enter additional reference newRef999 on the What is the additional reference number? page")
      UnloadingFEAddNewConsignmentAdditionalReferenceNumberPage.enterAndContinue("newRef999")

      And("I click radio option No on the You have added 1 additional reference for house consignment 2 page")
      UnloadingFEAdditionalReferenceAddAnotherHCPage.selectAndContinue("No", "1")

      And("I choose radio option No on the Do you want to add an item for house consignment 2? page")
      UnloadingFEHouseConsignmentAddItemPage.selectAndContinue("No", "2")

      And("I click the Remove link on the You have added 2 house consignments page")
      UnloadingFEHouseConsignmentAddAnotherHCPage.followLink("Remove", "2")

      And("I click radio option Yes on the Are you sure you want to remove house consignment 1? page")
      UnloadingFEHouseConsignmentRemoveHCPage.selectAndContinue("Yes", "1")

      And("I click radio option No on the You have added 1 house consignment page")
      UnloadingFEHouseConsignmentAddAnotherHCPage.selectAndContinue("No", "1")

      Then("I return to the cross-check page")
      UnloadingFEConsignmentCrossCheckPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }
  }
}
