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

import specpage.CommonPages.AuthorityWizardPage
import specpage.Departures.Documents.Documents.AddAdditionalInformationPage
import specpage.Departures.PreTaskList.AdditionalDeclarationTypePage
import specpage.Departures.PreTaskList.DeclarationTypePage
import specpage.Departures.PreTaskList.LocalReferenceNumberPage
import specpage.Departures.PreTaskList.OfficeOfDeparturePage
import specpage.Departures.PreTaskList.ProcedureTypePage
import specpage.Departures.PreTaskList.SecurityDetailsPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAddContactPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAddIdentificationPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAuthorisationNumberPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsCoordinatesPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsIdentificationPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsTypePage
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingAddUnLocodePage
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingCountryPage
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingLocationPage
import specpage.Departures.RouteDetails.PlaceOfUnloading.AddPlaceOfUnloadingPage
import specpage.ManageTransitMovementsPage
import specpage.Departures.AdditionalInformation.AddPageAdditionalInformationPage
import specpage.Departures.AdditionalReference.AddPageAdditionalReferencePage
import specpage.Departures.Confirmation.DepartureConfirmationPage
import specpage.Departures.Documents.Documents.DocumentAddAnotherPage
import specpage.Departures.Documents.Documents.DocumentPreviousTypePage
import specpage.Departures.Documents.Documents.DocumentReferenceNumberPage
import specpage.Departures.Documents.Documents.DocumentTypePage
import specpage.Departures.Documents.Documents.DocumentsForAllItemsPage
import specpage.Departures.Documents.Supporting.AddLineItemNumberPage
import specpage.Departures.Items.AddCUSCodePage
import specpage.Departures.Items.AddDangerousGoodsPage
import specpage.Departures.Items.AddDocumentsPage
import specpage.Departures.Items.AdditionalInformationAddPage
import specpage.Departures.Items.AdditionalReferenceAddPage
import specpage.Departures.Items.CommodityCodePage
import specpage.Departures.Items.DocumentsAddAnotherPage
import specpage.Departures.Items.DocumentsWhichDocumentPage
import specpage.Departures.Items.ItemCountryOfDestinationPage
import specpage.Departures.Items.ItemCountryOfDispatchPage
import specpage.Departures.Items.ItemDeclarationTypePage
import specpage.Departures.Items.ItemDescriptionPage
import specpage.Departures.Items.ItemTransportEquipmentPage
import specpage.Departures.Items.ItemUCRNumberPage
import specpage.Departures.Items.ItemsAddAnotherPage
import specpage.Departures.Items.MeasurementAddNetWeightPage
import specpage.Departures.Items.MeasurementAddSupplementaryUnitsPage
import specpage.Departures.Items.MeasurementGrossWeightPage
import specpage.Departures.Items.MeasurementGrossWeightWarningPage
import specpage.Departures.Items.PackageTypePage
import specpage.Departures.Items.PackagesAddAnotherPage
import specpage.Departures.Items.PackagesAddShippingMarkPage
import specpage.Departures.Items.PackagesShippingMarkPage
import specpage.Departures.Items.PackagesTypeQuantityPage
import specpage.Departures.Items.SupplyChainActorItemAddPage
import specpage.Departures.Items.YouDoNotHavePreviousDocumentsToAttachPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddAnotherDepartureMeansOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddNewBorderModeOfTransportPage
import specpage.Departures.Transport.InlandModeOfTransport.IdentificationNumberPage
import specpage.Departures.Transport.InlandModeOfTransport.InlandModeOfTransportPage
import specpage.Departures.Transport.InlandModeOfTransport.TransportCountryPage
import specpage.Departures.Transport.InlandModeOfTransport.TransportIdentificationPage
import specpage.CommonPages.CYAPage
import specpage.Departures.Guarantee.AddAnotherGuaranteePage
import specpage.Departures.Guarantee.GuaranteeDefaultLiabilityPage
import specpage.Departures.Guarantee.GuaranteeLiabilityAmountPage
import specpage.Departures.Guarantee.GuaranteeLiabilityCurrencyPage
import specpage.Departures.Guarantee.GuaranteeTypePage
import specpage.Departures.Guarantee.OtherGuarantee3ReferencePage
import specpage.Departures.Guarantee.WantToAddReferenceForGuaranteePage
import specpage.Departures.PreTaskList.GenericCYAPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddAnotherBorderMeansOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddConveyanceReferenceNumberPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddVehicleIdentificationBorderMeansOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportCountryPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportIdentificationNumberPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportOfficeOfTransitPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOftransportIdentificationPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderModeOfTransportPage
import specpage.Departures.Transport.Carrier.AddCarrierPage
import specsteps.RouteDetailsStepDefSteps.*
import specsteps.RouteDetailsTransitStepDefSteps.*
import specsteps.SupplyChainActorStepDefSteps.*
import specsteps.TaskListStepDefSteps.*
import specsteps.TraderDetailsStepDefSteps.*
import specsteps.TransportAuthorisationsStepDefSteps.*
import specsteps.TransportDetailsStepDefSteps.*
import specsteps.TransportEquipmentChargesStepDefSteps.*
import org.scalatest.GivenWhenThen

class DepartureEndToEndGBP6Spec extends BaseSpec with GivenWhenThen {

  override def beforeEach(): Unit = {
    dropCollections()
    deleteCookies()

    Given("I login with ID 1234567890")
    AuthorityWizardPage.loginAs("1234567890")

    When("I click on the Make a departure declaration link on the Manage your transit movements page")
    ManageTransitMovementsPage.followLink("Make a departure declaration")

    And("I input a random LRN on the What is the Local Reference Number page")
    LocalReferenceNumberPage.enterRandomReference()

    And("I choose radio option A on the Is this a standard or pre-lodged declaration page")
    AdditionalDeclarationTypePage.selectAndContinue("A")

    And("I select GB on the Where is the office of departure page")
    OfficeOfDeparturePage.selectAndContinue("GB")

  }

  Feature("End to end journey for Great Britain office of departure") {

    Scenario("01 Procedure 'Simplified' - Declaration 'T2' - Security '2 EXS' - Binding itinerary 1 -") {
      And("I choose radio option Simplified on the Which type of procedure are you using? page")
      ProcedureTypePage.selectAndContinue("Simplified")

      And("I choose radio option T2 on the Which type of declaration do you want to create? page")
      DeclarationTypePage.selectAndContinue("T2")

      And(
        "I choose radio option Exit summary declaration (EXS) on the Which type of safety and security details do you want to add? page"
      )
      SecurityDetailsPage.selectAndContinue("Exit summary declaration (EXS)")

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      // -------------------------Trader details-------------------------
      And("I click the Add trader details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add trader details")

      And("I choose radio option No on the Do you know the transit holder’s EORI number? page")
      andIchooseRadioOptionXOnTheDoYouKnowTheTransitHoldersEORINumberPage("No")

      And("I enter Joe Blog on the What is the transit holder’s name? page")
      andIenterOnTheWhatIsTheTransitHoldersNamePage("Joe Blog")

      And("I select United Kingdom on the Which country is the transit holder based in? page")
      andIselectOnTheWhichCountryIsTheTransitHolderBasedInPage("United Kingdom")

      And("I fill in the address on the What is the transit holder’s address? page")
      andIfillInTheAddressOnTheWhatIsTheTransitHoldersAddressPage()

      And("I choose radio option Yes on the Do you want to add a contact for the transit holder? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAContactForTheTransitHolderPage("Yes")

      And("I enter John contact on the What is the contact’s name? page")
      andIenterNameOnTheWhatIsTheContactsNamePage("John")

      And("I enter +2112212112 on the What is the phone number for the transit holder’s contact? page")
      andIenterOnTheWhatIsThePhoneNumberForTheTransitHoldersContactPage("+2112212112 ")

      And("I choose radio option No on the Are you acting as a representative? page")
      andIchooseRadioOptionXOnTheAreYouActingAsARepresentativePage("No")

      And("I choose radio option Yes on the Do you want to use a reduced data set? page")
      thenIchooseRadioOptionXOnTheDoYouWantToUseAReducedDataSetPage("Yes")

      And("I choose radio option No on the Do you know the consignor’s EORI number or TIN? page")
      andIchooseRadioOptionXOnTheDoYouKnowTheConsignorsEORINumberOrTINPage("No")

      And("I enter Pip Consignor on the What is the consignor’s name? page")
      andIenterOnTheWhatIsTheConsignorsNamePage("Pip Consignor")

      And("I select United Kingdom on the Which country is the consignor based in? page")
      andIselectOnTheWhichCountryIsTheConsignorBasedInPage("United Kingdom")

      And("I fill in the address on the What is the consignor’s address? page")
      andIfillInTheAddressOnTheWhatIsTheConsignorsAddressPage()

      And("I choose radio option No on the Do you want to add a contact for the consignor? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAContactForTheConsignorPage("No")

      And("I choose radio option No on the Do you know the consignee’s EORI number or TIN? page")
      andIchooseRadioOptionXOnTheDoYouKnowTheConsigneesEORINumberOrTINPage("No")

      And("I enter Simpson Blog Consignee on the What is the consignee’s name? page")
      andIenterOnTheWhatIsTheConsigneesNamePage("Simpson Blog Consignee")

      And("I select United Kingdom on the Which country is the consignee based in? page")
      andIselectOnTheWhichCountryIsTheConsigneeBasedInPage("United Kingdom")

      And("I fill in the address on the What is the consignee’s address? page")
      andIfillInTheAddressOnTheWhatIsTheConsigneesAddressPage()

      And("I submit on the Check your answers section Trader details page")
      CYAPage.submitAnswers("Trader details")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      And("I should see Completed status for trader details on the Declaration summary page")
      andIshouldSeeXStatusForOnTheDeclarationSummaryPage("Completed", "trader details")

      // -------------------------Route details-------------------------
      When("I click the Add route details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add route details")

      And("I choose radio option No on the Do you want to add a specific circumstance indicator? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddASpecificCircumstanceIndicatorPage("No")

      And("I select Italy on the What country is the office of destination in? page")
      andIselectOnTheWhatCountryIsTheOfficeOfDestinationInPage("Italy")
      And("I select IT on the Where in Italy is the office of destination? page")
      andIselectOnTheWhereInIsTheOfficeOfDestinationPage("IT", "Italy")

      And("I choose radio option Yes on the Are you using a binding itinerary? page")
      andIchooseRadioOptionXOnTheAreYouUsingABindingItineraryPage("Yes")

      And("I select Germany on the Which country do you want to add to the transit route? page")
      andIselectOnTheWhichCountryDoYouWantToAddToTheTransitRoutePage("Germany")

      And("I choose radio option Yes on the You have added 1 country to the transit route page")
      andIchooseRadioOptionXOnTheYouHaveAddedXCountriestoTheTransitRoutePage("Yes", "1")

      And("I select France on the Which country do you want to add to the transit route? page")
      andIselectOnTheWhichCountryDoYouWantToAddToTheTransitRoutePage("France")

      And("I choose radio option Yes on the You have added 2 countries to the transit route page")
      andIchooseRadioOptionXOnTheYouHaveAddedXCountriestoTheTransitRoutePage("Yes", "2")

      And("I select Andorra on the Which country do you want to add to the transit route? page")
      andIselectOnTheWhichCountryDoYouWantToAddToTheTransitRoutePage("Andorra")

      And("I choose radio option No on the You have added 3 countries to the transit route page")
      andIchooseRadioOptionXOnTheYouHaveAddedXCountriestoTheTransitRoutePage("No", "3")

      And("I submit on the Check your answers section Transit route page")
      CYAPage.submitAnswers("Transit route")

      And("I select Andorra on the Which country is the office of transit in? page")
      andIselectOnTheWhichCountryIsTheOfficeOfTransitInPage("Andorra")

      And(
        "I select CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001) on the Where in Andorra is the office of transit? page"
      )
      andIselectOnTheWhereInXIsTheOfficeOfTransitPage("CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001) ", "Andorra")

      And(
        "I choose radio option Yes on the Do you want to add a time of arrival in CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001)? page"
      )
      andIchooseRadioOptionXOnTheDoYouWantToAddATimeOfArrivalInXPage(
        "Yes",
        "CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001)"
      )

      And(
        "I choose fill in the date and time on the When do you expect the transit to arrive in CUSTOMS OFFICE SANT JULIÀ DE LÒRIA, Andorra? page"
      )
      andIchooseFillInTheDateAndTimeOnTheWhenDoYouExpectTheTransitToArriveInXXPage(
        "CUSTOMS OFFICE SANT JULIÀ DE LÒRIA",
        "Andorra"
      )

      And("I submit on the Check your answers section Office of transit page")
      CYAPage.submitAnswers("Office of transit")

      And("I choose radio option Yes on the You have added 1 office of transit page")
      andIchooseRadioOptionXOnTheYouHaveAddedXOfficesOfTransitPage("Yes", "1")

      And("I select France on the Which country is the office of transit in? page")
      andIselectOnTheWhichCountryIsTheOfficeOfTransitInPage("France")

      And("I select Bastia port (FR000380) on the Where in France is the office of transit? page")
      andIselectOnTheWhereInXIsTheOfficeOfTransitPage("Bastia port (FR000380)", "France")

      And("I choose radio option No on the Do you want to add a time of arrival in Bastia port (FR000380)? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddATimeOfArrivalInXPage("No", "Bastia port (FR000380)")

      And("I submit on the Check your answers section Office of transit page")
      CYAPage.submitAnswers("Office of transit")

      And("I choose radio option No on the You have added 2 offices of transit page")
      andIchooseRadioOptionXOnTheYouHaveAddedXOfficesOfTransitPage("No", "2")

      And("I enter 1234567890 on the What is the authorisation number for the location of goods? page")
      LocationOfGoodsAuthorisationNumberPage.enterAndContinue("1234567890")

      And("I choose radio option No on the Do you want to add an additional identifier for the location of goods? page")
      LocationOfGoodsAddIdentificationPage.selectAndContinue("No")

      And("I choose radio option No on the Do you want to add a contact for the location of goods? page")
      LocationOfGoodsAddContactPage.selectAndContinue("No")

      And("I submit on the Check your answers section Location of goods page")
      CYAPage.submitAnswers("Location of goods")

      And("I choose radio option No on the Do you want to add a UN LOCODE for the place of loading? page")
      PlaceOfLoadingAddUnLocodePage.selectAndContinue("No")

      And("I select United Kingdom on the In which country is the place of loading? page")
      PlaceOfLoadingCountryPage.selectAndContinue("United Kingdom")

      And("I enter London on the Where in United Kingdom is the place of loading? page")
      PlaceOfLoadingLocationPage.enterAndContinue("London", "United Kingdom")

      And("I choose radio option No on the Do you want to add a place of unloading? page")
      AddPlaceOfUnloadingPage.selectAndContinue("No")

      And("I submit on the Check your answers section Places of loading and unloading page")
      CYAPage.submitAnswers("Places of loading and unloading")

      And("I submit on the Check your answers section Route details page")
      CYAPage.submitAnswers("Route details")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      // -------------------------Guarantee details-------------------------
      When("I click the Add guarantee details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add guarantee details")

      And("I choose radio option (A) Guarantee waiver by agreement on the Which type of guarantee is it? page")
      GuaranteeTypePage.selectGuaranteeType("(A) Guarantee waiver by agreement")

      And("I choose radio option No on the You have added 1 guarantee page")
      AddAnotherGuaranteePage.answerAddAnother("No", "1")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      // -------------------------Transport details-------------------------
      When("I click the Add transport details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add transport details")

      And("I choose radio option Yes on the Do you want to use the same UCR for all items? page")
      andIchooseRadioOptionXOnTheDoYouWantToUseTheSameUCRForAllItemsPage("Yes")

      And("I enter GB123456123456 on the What is the UCR? page")
      andIenterOnTheWhatIsTheUCRPage("GB123456123456")

      And("I choose radio option Yes on the Are all the items being dispatched from the same country? page")
      andIchooseRadioOptionXOnTheAreAllTheItemsBeingDispatchedFromTheSameCountryPage("Yes")

      And("I select United Kingdom on the What is the country of dispatch? page")
      andIselectOnTheWhatIsTheCountryOfDispatchPage("United Kingdom")

      And(
        "I choose radio option Yes on the Are the goods being transported to another country after the end of this transit movement? page"
      )
      andIchooseRadioOptionXOnTheAreTheGoodsBeingTransportedToAnotherCountryAfterTheEndOfThisTransitMovementPage("Yes")

      And("I choose radio option Yes on the Are all the items being transported to the same country? page")
      andIchooseRadioOptionXOnTheAreAllTheItemsBeingTransportedToTheSameCountryPage("Yes")

      And("I select Italy on the transport details What country are the items being transported to? page")
      andIselectOnTheTransportDetailsWhatCountryAreTheItemsBeingTransportedToPage("Italy")

      And("I choose radio option Yes on the Are you using any shipping containers to transport the goods? page")
      andIchooseRadioOptionXOnTheAreYouUsingAnyShippingContainersToTransportTheGoodsPage("Yes")

      And("I choose radio option No on the Do you want to add an inland mode of transport? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAnInlandModeOfTransportPage("No")
      And(
        "I choose radio option Name of a sea-going vessel on the inland mode Which identification do you want to use for this vehicle? page"
      )
      TransportIdentificationPage.selectIdentificationType("Name of a sea-going vessel")
      And("I enter registration number GB1234567 on the What is the identification number for this? page")
      IdentificationNumberPage.enterRegistrationNumber("GB1234567")

      And("I select United Kingdom on the inland mode What country is this vehicle registered to? page")
      TransportCountryPage.selectCountry("United Kingdom")

      And("I submit on the Check your answers section Departure means of transport page")
      CYAPage.submitAnswers("Departure means of transport")

      And("I select radio option No on the You have added 1 departure means of transport page")
      AddAnotherDepartureMeansOfTransportPage.answerAddAnother("No", "1")

      And("I choose radio option Sea on the How is the transit crossing the border? page")
      BorderModeOfTransportPage.selectBorderMode("Sea")

      And(
        "I choose radio option Name of a sea-going vessel on the border mode Which identification do you want to use for this vehicle? page"
      )
      BorderMeansOftransportIdentificationPage.selectIdentificationType("Name of a sea-going vessel")
      And("I enter identification GB1234567 on the What is the identification number for this? page")
      BorderMeansOfTransportIdentificationNumberPage.enterIdentificationNumber("GB1234567")

      And("I select United Kingdom on the border mode What country is this vehicle registered to? page")
      BorderMeansOfTransportCountryPage.selectCountry("United Kingdom")

      And("I select Bastia port (FR000380) on the Where is the customs office at the border? page")
      BorderMeansOfTransportOfficeOfTransitPage.selectCustomsOffice("Bastia port (FR000380)")

      And("I choose radio option No on the Do you want to add a conveyance reference number? page")
      AddConveyanceReferenceNumberPage.answerAddConveyanceReference("No")

      And("I submit on the Check your answers section Border means of transport page")
      CYAPage.submitAnswers("Border means of transport")

      And("I choose radio option No on the You have added 1 border means of transport page")
      AddAnotherBorderMeansOfTransportPage.answerAddAnother("No", "1")

      And("I submit on the Check your answers section Modes and means of transport page")
      CYAPage.submitAnswers("Modes and means of transport")

      And("I choose radio option Yes on the Do you want to add a supply chain actor for all items? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddASupplyChainActorForAllItemsPage("Yes")

      And("I choose radio option Consolidator on the Which type of supply chain actor do you want to add? page")
      andIchooseRadioOptionXOnTheWhichTypeOfSupplyChainActorDoYouWantToAddPage("Consolidator")

      And(
        "I enter FR98472189002 on the What is the EORI number or Third Country Unique Identification Number TCUIN for the consolidator? page"
      )
      andIenterOnTheWhatIsTheEORINumberOrThirdCountryUniqueIdentificationNumberTCUINForTheXPage(
        "FR98472189002",
        "consolidator"
      )

      And("I choose radio option No on the You have added 1 supply chain actor page")
      andIchooseRadioOptionXOnTheYouHaveAddedSupplyChainActorsPage("No", "1")

      And("I enter ACR123 reference number on the What is the reference number for the ACR authorisation? page")
      andIenterReferenceNumberOnTheWhatIsTheReferenceNumberForTheAuthorisationPage("ACR123", "ACR")

      And("I enter TRD123 reference number on the What is the reference number for the TRD authorisation? page")
      andIenterReferenceNumberOnTheWhatIsTheReferenceNumberForTheAuthorisationPage("TRD123", "TRD")

      And("I choose radio option No on the You have added 2 transport authorisations page")
      whenIchooseRadioOptionXOnTheYouHaveAddedTransportAuthorisationsPage("No", "2")

      And("I enter the date on the When do you expect the transit to arrive in Abruzzo - Pescara (IT406100)? page")
      andIenterTheDateOnTheWhenDoYouExpectTheTransitToArriveInXPage("Abruzzo - Pescara (IT406100)")

      When("I choose radio option No on the Do you want to add a carrier? page")
      AddCarrierPage.answerAddCarrier("No")

      And("I enter C001 on the What is the container identification number? page")
      andIenterOnTheWhatIsTheContainerIdentificationNumberPage("C001")

      And("I choose radio option No on the Do you want to add a seal? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddASealPage("No")

      And("I submit on the Check your answers section Transport equipment page")
      CYAPage.submitAnswers("Transport equipment")

      And("I choose radio option No on the You have added 1 transport equipment page")
      andIchooseRadioOptionXOnTheYouHaveAddedXTransportEquipmentPage("No", "1")

      And("I choose radio option Yes on the Do you want to add a method of payment for transport charges? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAMethodOfPaymentForTransportChargesPage("Yes")

      And(
        "I choose radio option Credit card on the Which method of payment do you want to use for transport charges? page"
      )
      andIchooseRadioOptionXOnTheWhichMethodOfPaymentDoYouWantToUseForTransportChargesPage("Credit card")

      And("I click radio option No on the Do you want to add an additional reference for all items? page")
      AddPageAdditionalReferencePage.selectAndContinue("No")

      And("I click radio option No on the Do you want to add any additional information for all items? page")
      AddPageAdditionalInformationPage.selectAndContinue("No")

      And("I submit on the Check your answers section Transport details page")
      CYAPage.submitAnswers("Transport details")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      // -------------------------Document details-------------------------
      When("I click the Add documents link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add documents")

      And("I click radio option No on the Do you want to use this document for all items? page")
      DocumentsForAllItemsPage.answerUseForAllItems("No")

      Then("I select Previous - (C605) Information sheet INF3 on the What previous document do you want to add? page")
      DocumentPreviousTypePage.selectPreviousDocumentType("Previous - (C605) Information sheet INF3")

      And("I enter 1234 on the What is the document’s reference number? page")
      DocumentReferenceNumberPage.enterReferenceNumber("1234")

      And("I click radio option No on the Do you want to add any additional information for this document? page")
      AddAdditionalInformationPage.selectAndContinue("No")

      And("I submit on the Check your answers section Documents page")
      CYAPage.submitAnswers("Documents")

      And("I choose radio option Yes on the You have added 1 document page")
      DocumentAddAnotherPage.answerAddAnother("Yes", "1")

      And("I click radio option No on the Do you want to use this document for all items? page")
      DocumentsForAllItemsPage.answerUseForAllItems("No")

      And("I select Supporting - (N003) Certificate of quality on the What type of document do you want to add? page")
      DocumentTypePage.selectDocumentType("Supporting - (N003) Certificate of quality")

      And("I enter 98765 on the What is the document’s reference number? page")
      DocumentReferenceNumberPage.enterReferenceNumber("98765")

      And("I click radio option No on the Do you want to add a line item number? page")
      AddLineItemNumberPage.answerAddLineItemNumber("No")

      And("I click radio option No on the Do you want to add any additional information for this document? page")
      AddAdditionalInformationPage.selectAndContinue("No")

      And("I submit on the Check your answers section Documents page")
      CYAPage.submitAnswers("Documents")

      And("I choose radio option Yes on the You have added 2 documents page")
      DocumentAddAnotherPage.answerAddAnother("Yes", "2")

      And("I click radio option Yes on the Do you want to use this document for all items? page")
      DocumentsForAllItemsPage.answerUseForAllItems("Yes")

      Then("I select Transport - (N741) Master airwaybill on the What type of document do you want to add? page")
      DocumentTypePage.selectDocumentType("Transport - (N741) Master airwaybill")

      And("I enter 1234 on the What is the document’s reference number? page")
      DocumentReferenceNumberPage.enterReferenceNumber("1234")

      And("I submit on the Check your answers section Documents page")
      CYAPage.submitAnswers("Documents")

      Then("I choose radio option No on the You have added 3 documents page")
      DocumentAddAnotherPage.answerAddAnother("No", "3")

      // -------------------------Item details-------------------------
      When("I click the Add items link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add items")

      And("I enter This is a description on the Enter a description of item 1 page")
      ItemDescriptionPage.enterDescription("This is a description", "1")

      And("I select (1) Transport equipment - C001 on the Which transport equipment are you using for this item? page")
      ItemTransportEquipmentPage.selectEquipment("(1) Transport equipment - C001")

      And("I click radio option No on the Do you want to add a Customs Union and Statistics code? page")
      AddCUSCodePage.selectAndContinue("No")

      And("I enter 010130 on the What is the commodity code? page")
      CommodityCodePage.enterAndContinue("010130")

      And("I click radio option No on the Does the item contain any dangerous goods? page")
      AddDangerousGoodsPage.selectAndContinue("No")

      And("I enter 100 on the What is the item’s gross weight? page")
      MeasurementGrossWeightPage.enterGrossWeight("100")

      And("I click radio option No on the Do you want to add supplementary units? page")
      MeasurementAddSupplementaryUnitsPage.selectAndContinue("No")

      And("I select (NE) Unpacked or unpackaged on the What type of package are you using for the item? page")
      PackageTypePage.selectAndContinue("(NE) Unpacked or unpackaged")

      And("I enter 1 on the How many of these are you using? page")
      PackagesTypeQuantityPage.enterAndContinue("1")

      And("I click radio option No on the Do you want to add a shipping mark? page")
      PackagesAddShippingMarkPage.selectAndContinue("No")

      And("I click radio option No on the You have added 1 types of package page")
      PackagesAddAnotherPage.answerAddAnother("No", "1")

      And("I click radio option No on the Do you want to add a supply chain actor for this item? page")
      SupplyChainActorItemAddPage.selectAndContinue("No")

      And("I select Previous - (C605) Information sheet INF3 on the Which document do you want to attach? page")
      DocumentsWhichDocumentPage.selectAndContinue("Previous - (C605) Information sheet INF3")

      And("I click radio option No on the You have attached 2 documents to this item page")
      DocumentsAddAnotherPage.answerAddAnother("No", "2")

      And("I click radio option No on the Do you want to add an additional reference for this item? page")
      AdditionalReferenceAddPage.selectAndContinue("No")

      And("I click radio option No on the Do you want to add any additional information for this item? page")
      AdditionalInformationAddPage.selectAndContinue("No")

      And("I submit on the Check your answers section Items page")
      CYAPage.submitAnswers("Items")

      And("I click radio option Yes on the You have added 1 item page")
      ItemsAddAnotherPage.answerAddAnother("Yes", "1")

      And("I enter This is a description on the Enter a description of item 2 page")
      ItemDescriptionPage.enterDescription("This is a description ", "2")

      And("I select (1) Transport equipment - C001 on the Which transport equipment are you using for this item? page")
      ItemTransportEquipmentPage.selectEquipment("(1) Transport equipment - C001")

      And("I click radio option No on the Do you want to add a Customs Union and Statistics code? page")
      AddCUSCodePage.selectAndContinue("No")

      And("I enter 010130 on the What is the commodity code? page")
      CommodityCodePage.enterAndContinue("010130")

      And("I click radio option No on the Does the item contain any dangerous goods? page")
      AddDangerousGoodsPage.selectAndContinue("No")

      And("I enter 0 on the What is the item’s gross weight? page")
      MeasurementGrossWeightPage.enterGrossWeight("0")

      And("I click the continue button on the Before you continue page")
      MeasurementGrossWeightWarningPage.continueToNextPage()

      And("I click radio option No on the Do you want to add supplementary units? page")
      MeasurementAddSupplementaryUnitsPage.selectAndContinue("No")

      And("I select (NE) Unpacked or unpackaged on the What type of package are you using for the item? page")
      PackageTypePage.selectAndContinue("(NE) Unpacked or unpackaged")

      And("I enter 1 on the How many of these are you using? page")
      PackagesTypeQuantityPage.enterAndContinue("1")

      And("I click radio option No on the Do you want to add a shipping mark? page")
      PackagesAddShippingMarkPage.selectAndContinue("No")

      And("I click radio option No on the You have added 1 types of package page")
      PackagesAddAnotherPage.answerAddAnother("No", "1")

      And("I click radio option No on the Do you want to add a supply chain actor for this item? page")
      SupplyChainActorItemAddPage.selectAndContinue("No")

      And("I select Previous - (C605) Information sheet INF3 - 1234 on the Which document do you want to attach? page")
      DocumentsWhichDocumentPage.selectAndContinue("Previous - (C605) Information sheet INF3 - 1234")

      And("I click radio option No on the You have attached 2 document to this item page")
      DocumentsAddAnotherPage.answerAddAnother("No", "2")

      And("I click radio option No on the Do you want to add an additional reference for this item? page")
      AdditionalReferenceAddPage.selectAndContinue("No")

      And("I click radio option No on the Do you want to add any additional information for this item? page")
      AdditionalInformationAddPage.selectAndContinue("No")

      And("I submit on the Check your answers section Items page")
      CYAPage.submitAnswers("Items")

      And("I click radio option No on the You have added 2 item page")
      ItemsAddAnotherPage.answerAddAnother("No", "2")

      And("I click the Confirm and send button on the Declaration summary page")
      andIclickTheConfirmAndResendConfirmAndSendButtonOnTheDeclarationSummaryPage()

      And("I click the Sign out link on the Departure declaration sent page")
      DepartureConfirmationPage.followConfirmationLink("Sign out")

    }

    Scenario(
      "02 Procedure 'Normal'- Declaration 'T' - Security '0 No security' - Required document is missing - Declaration 'T' - Item declaration type T2 - Item Level Previous document added"
    ) {

      And("I choose radio option Normal on the Which type of procedure are you using? page")
      ProcedureTypePage.selectAndContinue("Normal")

      And("I choose radio option T on the Which type of declaration do you want to create? page")
      DeclarationTypePage.selectAndContinue("T")

      And("I choose radio option No security on the Which type of safety and security details do you want to add? page")
      SecurityDetailsPage.selectAndContinue("No security")

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      And("I click the Add trader details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add trader details")

      And("I choose radio option Yes on the Do you know the transit holder’s EORI number? page")
      andIchooseRadioOptionXOnTheDoYouKnowTheTransitHoldersEORINumberPage("Yes")

      And("I enter GB123456123456 on the What is the transit holder’s EORI number? page")
      andIenterOnTheWhatIsTheTransitHoldersEORINumberPage("GB123456123456")

      And("I choose radio option No on the Do you want to add a contact for the transit holder? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAContactForTheTransitHolderPage("No")

      And("I choose radio option No on the Are you acting as a representative? page")
      andIchooseRadioOptionXOnTheAreYouActingAsARepresentativePage("No")

      And("I choose radio option No on the Do you want to use a reduced data set? page")
      thenIchooseRadioOptionXOnTheDoYouWantToUseAReducedDataSetPage("No")

      And("I choose radio option Yes on the Do you know the consignor’s EORI number or TIN? page")
      andIchooseRadioOptionXOnTheDoYouKnowTheConsignorsEORINumberOrTINPage("Yes")

      And("I enter IT12312313 on the What is the consignor’s EORI number or TIN? page")
      andIenterOnTheWhatIsTheConsignorsEORINumberOrTINPage("IT12312313")

      And("I choose radio option No on the Do you want to add a contact for the consignor? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAContactForTheConsignorPage("No")

      And("I choose radio option Yes on the Do you know the consignee’s EORI number or TIN? page")
      andIchooseRadioOptionXOnTheDoYouKnowTheConsigneesEORINumberOrTINPage("Yes")

      And("I enter GE00101001 on the What is the consignee’s EORI number or TIN? page")
      andIenterOnTheWhatIsTheConsigneesEORINumberOrTINPage("GE00101001")

      And("I submit on the Check your answers section Trader details page")
      CYAPage.submitAnswers("Trader details")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      And("I should see Completed status for trader details on the Declaration summary page")
      andIshouldSeeXStatusForOnTheDeclarationSummaryPage("Completed", "trader details")

      When("I click the Add route details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add route details")

      And("I select Italy on the What country is the office of destination in? page")
      andIselectOnTheWhatCountryIsTheOfficeOfDestinationInPage("Italy")

      And("I select IT on the Where in Italy is the office of destination? page")
      andIselectOnTheWhereInIsTheOfficeOfDestinationPage("IT", "Italy")

      And("I choose radio option No on the Are you using a binding itinerary? page")
      andIchooseRadioOptionXOnTheAreYouUsingABindingItineraryPage("No")

      And("I choose radio option No on the transit route add country page")
      andIchooseRadioOptionXOnTheTransitRouteAddCountryPage("No")

      And("I submit on the Check your answers section Transit route page")
      CYAPage.submitAnswers("Transit route")

      And("I choose radio option Yes on the Does the transit include any T2 declarations? page")
      andIchooseRadioOptionXOnTheDoesTheTransitIncludeAnyT2DeclarationsPage("Yes")

      And("I select France on the Which country is the office of transit in? page")
      andIselectOnTheWhichCountryIsTheOfficeOfTransitInPage("France")

      And("I select Brest bureau (FR000690) on the Where in France is the office of transit? page")
      andIselectOnTheWhereInXIsTheOfficeOfTransitPage("Brest bureau (FR000690)", "France")

      And("I choose radio option No on the Do you want to add a time of arrival in Brest bureau (FR000690)? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddATimeOfArrivalInXPage("No", "Brest bureau (FR000690)")

      And("I submit on the Check your answers section Office of transit page")
      CYAPage.submitAnswers("Office of transit")

      And("I choose radio option No on the You have added 1 office of transit page")
      andIchooseRadioOptionXOnTheYouHaveAddedXOfficesOfTransitPage("No", "1")

      And("I choose radio option Approved place on the Which type of location is it? page")
      LocationOfGoodsTypePage.selectAndContinue("Approved place")

      And("I choose radio option GPS coordinates on the How do you want to identify the location of goods? page")
      LocationOfGoodsIdentificationPage.selectAndContinue("GPS coordinates")

      And("I enter 50.96622 and 1.86211 on the What are the coordinates for the location of goods page")
      LocationOfGoodsCoordinatesPage.enterCoordinates("50.96622", "1.86211")

      And("I choose radio option No on the Do you want to add a contact for the location of goods? page")
      LocationOfGoodsAddContactPage.selectAndContinue("No")

      And("I submit on the Check your answers section Location of goods page")
      CYAPage.submitAnswers("Location of goods")

      And("I choose radio option No on the Do you want to add a UN LOCODE for the place of loading? page")
      PlaceOfLoadingAddUnLocodePage.selectAndContinue("No")

      And("I select United Kingdom on the In which country is the place of loading? page")
      PlaceOfLoadingCountryPage.selectAndContinue("United Kingdom")

      And("I enter London on the Where in United Kingdom is the place of loading? page")
      PlaceOfLoadingLocationPage.enterAndContinue("London", "United Kingdom")

      And("I submit on the Check your answers section Places of loading and unloading page")
      CYAPage.submitAnswers("Places of loading and unloading")

      And("I submit on the Check your answers section Route details page")
      CYAPage.submitAnswers("Route details")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      When("I click the Add guarantee details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add guarantee details")

      And("I choose radio option (3) Individual guarantee in cash on the Which type of guarantee is it? page")
      GuaranteeTypePage.selectGuaranteeType("(3) Individual guarantee in cash")

      And("I choose radio option Yes on the Do you want to add a reference for the guarantee? page")
      WantToAddReferenceForGuaranteePage.answerAddReference("Yes")

      And("I enter 01GB123456789012 on the What is the reference for the guarantee? page")
      OtherGuarantee3ReferencePage.enterReference("01GB123456789012")

      And("I select GBP on the What currency do you want to use for the liability? page")
      GuaranteeLiabilityCurrencyPage.selectLiabilityCurrency("GBP")

      And("I enter 0 on the How much is the liability in pounds? page")
      GuaranteeLiabilityAmountPage.enterLiabilityAmount("0")

      And("I choose radio option No on the Do you want to use the default liability amount of 10000 euros? page")
      GuaranteeDefaultLiabilityPage.answerUseDefaultLiability("No")

      And("I enter 1299.99 on the How much is the liability in pounds? page")
      GuaranteeLiabilityAmountPage.enterLiabilityAmount("1299.99")

      And("I submit on the Check your answers section Guarantee details page")
      CYAPage.submitAnswers("Guarantee details")

      And("I choose radio option No on the You have added 1 guarantee page")
      AddAnotherGuaranteePage.answerAddAnother("No", "1")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      When("I click the Add transport details link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add transport details")

      And("I choose radio option No on the Do you want to use the same UCR for all items? page")
      andIchooseRadioOptionXOnTheDoYouWantToUseTheSameUCRForAllItemsPage("No")

      And("I choose radio option No on the Are all the items being dispatched from the same country? page")
      andIchooseRadioOptionXOnTheAreAllTheItemsBeingDispatchedFromTheSameCountryPage("No")

      And(
        "I choose radio option No on the Are the goods being transported to another country after the end of this transit movement? page"
      )
      andIchooseRadioOptionXOnTheAreTheGoodsBeingTransportedToAnotherCountryAfterTheEndOfThisTransitMovementPage("No")

      And("I choose radio option No on the Are you using any shipping containers to transport the goods? page")
      andIchooseRadioOptionXOnTheAreYouUsingAnyShippingContainersToTransportTheGoodsPage("No")

      And("I choose radio option Yes on the Do you want to add an inland mode of transport? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAnInlandModeOfTransportPage("Yes")

      And("I choose radio option Air on the Which inland mode of transport are you using? page")
      InlandModeOfTransportPage.selectInlandMode("Air")

      And(
        "I choose radio option IATA flight number on the inland mode Which identification do you want to use for this vehicle? page"
      )
      TransportIdentificationPage.selectIdentificationType("IATA flight number")

      And("I enter registration number 1234567 on the What is the identification number for this? page")
      IdentificationNumberPage.enterRegistrationNumber("1234567")

      And("I select United Kingdom on the border mode What country is this vehicle registered to? page")
      BorderMeansOfTransportCountryPage.selectCountry("United Kingdom")

      And("I submit on the Check your answers section Departure means of transport page")
      CYAPage.submitAnswers("Departure means of transport")

      And("I select radio option No on the You have added 1 departure means of transport page")
      AddAnotherDepartureMeansOfTransportPage.answerAddAnother("No", "1")

      And("I choose radio option Yes on Do you want to add a border mode of transport? page")
      AddNewBorderModeOfTransportPage.answerAddBorderMode("Yes")

      And("I choose radio option Air on the How is the transit crossing the border? page")
      BorderModeOfTransportPage.selectBorderMode("Air")

      And("I choose radio option No on the border means Do you want to add identification for this vehicle? page")
      AddVehicleIdentificationBorderMeansOfTransportPage.answerAddIdentification("No")

      And("I submit on the Check your answers section Modes and means of transport page")
      CYAPage.submitAnswers("Modes and means of transport")

      And("I choose radio option No on the Do you want to add a supply chain actor for all items? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddASupplyChainActorForAllItemsPage("No")

      //   ## Authorisation
      And("I choose radio option Yes on the 'Do you want to add an authorisation' page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAnAuthorisationPage("Yes")

      And("I choose radio option TRD on the 'Which type of authorisation do you want to add?' page")
      andIchooseRadioOptionXOnTheWhichTypeOfAuthorisationDoYouWantToAddPage("TRD")

      And("I enter TRD123 reference number on the What is the reference number for the TRD authorisation? page")
      andIenterReferenceNumberOnTheWhatIsTheReferenceNumberForTheAuthorisationPage("TRD123", "TRD")

      And("I choose radio option Yes on the You have added 2 transport authorisations page")
      whenIchooseRadioOptionXOnTheYouHaveAddedTransportAuthorisationsPage("Yes", "1")

      And("I enter SSE123 reference number on the What is the reference number for the SSE authorisation? page")
      andIenterReferenceNumberOnTheWhatIsTheReferenceNumberForTheAuthorisationPage("SSE123", "SSE")

      And("I choose to click on the Remove link on the 'You have added 2 transport authorisations page'")
      whenIchooseToClickOnXLinkOnTheYouHaveAddedXAuthorisationsPage("Remove", "2")

      And("I choose radio option Yes on the 'Are you sure you want to remove this TRD authorisation?' page")
      andIchooseRadioOptionXForTheAreYouSureYouWantToRemoveThisAuthorisationPage("Yes", "TRD")

      And("I choose radio option No on the You have added 2 transport authorisations page")
      whenIchooseRadioOptionXOnTheYouHaveAddedTransportAuthorisationsPage("No", "1")

      And("I choose radio option No on the Do you want to add a carrier? page")
      AddCarrierPage.answerAddCarrier("No")

      And("I choose radio option No on the Do you want to add any transport equipment? page")
      andIchooseRadioOptionXOnTheDoYouWantToAddAnyTransportEquipmentPage("No")

      And("I click radio option No on the Do you want to add an additional reference for all items? page")
      AddPageAdditionalReferencePage.selectAndContinue("No")

      And("I click radio option No on the Do you want to add any additional information for all items? page")
      AddPageAdditionalInformationPage.selectAndContinue("No")

      And("I submit on the Check your answers section Transport details page")
      CYAPage.submitAnswers("Transport details")

      Then("I should be on the Declaration summary page")
      thenIshouldbeOnTheDeclarationSummaryPage()

      Then("I click the Add documents link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add documents")

      And("I click radio option No on the Do you want to add any documents? page")
      AddDocumentsPage.selectAndContinue("No")

      When("I click the Add items link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Add items")

      And("I enter This is a description on the Enter a description of item 1 page")
      ItemDescriptionPage.enterDescription("This is a description ", "1")

      And("I choose radio option T2 on the Which type of declaration do you want to create for this item? page")
      ItemDeclarationTypePage.selectDeclarationType("T2")

      And("I select United Kingdom on the What is the item’s country of dispatch? page")
      ItemCountryOfDispatchPage.selectCountry("United Kingdom")

      And("I select Italy on the What is the item’s country of destination? page")
      ItemCountryOfDestinationPage.selectCountry("Italy")

      And("I enter UCR12312 on the What is the Unique Consignment Reference? page")
      ItemUCRNumberPage.enterAndContinue("UCR12312")

      And("I click radio option No on the Do you want to add a Customs Union and Statistics code? page")
      AddCUSCodePage.selectAndContinue("No")

      And("I enter 010130 on the What is the commodity code? page")
      CommodityCodePage.enterAndContinue("010130")

      And("I click radio option No on the Does the item contain any dangerous goods? page")
      AddDangerousGoodsPage.selectAndContinue("No")

      And("I enter 100 on the What is the item’s gross weight? page")
      MeasurementGrossWeightPage.enterGrossWeight("100")

      And("I click radio option No on the Do you want to add the item’s net weight? page")
      MeasurementAddNetWeightPage.selectAndContinue("No")

      And("I click radio option No on the Do you want to add supplementary units? page")
      MeasurementAddSupplementaryUnitsPage.selectAndContinue("No")

      And("I select (AE) Aerosol on the What type of package are you using for the item? page")
      PackageTypePage.selectAndContinue("(AE) Aerosol")

      And("I enter 10 on the How many of these are you using? page")
      PackagesTypeQuantityPage.enterAndContinue("10")

      And("I enter This is a description on the What is the shipping mark? page")
      PackagesShippingMarkPage.enterAndContinue("This is a description ")

      And("I click radio option No on the You have added 1 type of package page")
      PackagesAddAnotherPage.answerAddAnother("No", "1")

      And("I click radio option No on the Do you want to add a supply chain actor for this item? page")
      SupplyChainActorItemAddPage.selectAndContinue("No")

      And(
        "I click the Go to your Documents section to add another document link on the You do not have any previous documents to attach page"
      )
      YouDoNotHavePreviousDocumentsToAttachPage.goToDocuments()

      Then("I select Previous - (C605) Information sheet INF3 on the What previous document do you want to add? page")
      DocumentPreviousTypePage.selectPreviousDocumentType("Previous - (C605) Information sheet INF3")

      And("I enter 1234 on the What is the document’s reference number? page")
      DocumentReferenceNumberPage.enterReferenceNumber("1234")

      And("I click radio option No on the Do you want to add any additional information for this document? page")
      AddAdditionalInformationPage.selectAndContinue("No")

      And("I submit on the Check your answers section Documents page")
      CYAPage.submitAnswers("Documents")

      And("I choose radio option No on the You have added 1 documents page")
      DocumentAddAnotherPage.answerAddAnother("No", "1")

      And("I click the Edit items link on the Declaration summary page")
      thenIclickTheLinkOnTheDeclarationSummaryPage("Edit items")

      And("I select Previous - (C605) Information sheet INF3 - 1234 on the Which document do you want to attach? page")
      DocumentsWhichDocumentPage.selectAndContinue("Previous - (C605) Information sheet INF3 - 1234")

      And("I click radio option No on the You have attached 1 documents to this item page")
      DocumentsAddAnotherPage.answerAddAnother("No", "1")

      And("I click radio option No on the Do you want to add an additional reference for this item? page")
      AdditionalReferenceAddPage.selectAndContinue("No")

      And("I click radio option No on the Do you want to add any additional information for this item? page")
      AdditionalInformationAddPage.selectAndContinue("No")

      And("I submit on the Check your answers section Items page")
      CYAPage.submitAnswers("Items")

      And("I click radio option No on the You have added 1 item page")
      ItemsAddAnotherPage.answerAddAnother("No", "1")

      And("I click the Confirm and send button on the Declaration summary page")
      andIclickTheConfirmAndResendConfirmAndSendButtonOnTheDeclarationSummaryPage()

      And("I click the Sign out link on the Departure declaration sent page")
      DepartureConfirmationPage.followConfirmationLink("Sign out")
    }
  }
}
