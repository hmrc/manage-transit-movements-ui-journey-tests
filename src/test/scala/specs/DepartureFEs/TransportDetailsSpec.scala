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
import specpage.Departures.Transport.Authorisations.AuthorisationAddAnotherPage
import specpage.Departures.Transport.Authorisations.AuthorisationRefNumberPage
import specpage.Departures.Transport.Authorisations.AuthorisationTypePage
import specpage.Departures.Transport.Authorisations.LimitDatePage
import specpage.Departures.Transport.Authorisations.RemoveAuthPage
import specpage.Departures.Transport.Authorisations.WantToAddAuthorisation
import specpage.Departures.Transport.InlandModeOfTransport.AddInlandModeOfTransportPage
import specpage.Departures.Transport.SupplyChainActor.AddAnotherSupplyChainActorPage
import specpage.Departures.Transport.SupplyChainActor.AddSupplyChainActorPage
import specpage.Departures.Transport.SupplyChainActor.EoriTinSupplyChainActorPage
import specpage.Departures.Transport.SupplyChainActor.TypeSupplyChainActorPage
import specpage.Departures.Transport.TransportDetails.ApplyUcrToAllItemsPage
import specpage.Departures.Transport.TransportDetails.ContainersPage
import specpage.Departures.Transport.TransportDetails.CountryOfDispatchPage
import specpage.Departures.Transport.TransportDetails.ItemsBeingTransportedToAnotherCountry
import specpage.Departures.Transport.TransportDetails.ItemsDestinationCountryPage
import specpage.Departures.Transport.TransportDetails.ItemsSameDestinationCountryPage
import specpage.Departures.Transport.TransportDetails.ItemsSameDispatchCountryPage
import specpage.Departures.Transport.TransportDetails.UniqueConsignmentReferencePage
import specpage.Departures.Transport.TransportEquipmentCharges.AddAnotherContainerPage
import specpage.Departures.Transport.TransportEquipmentCharges.AddAnotherSealPage
import specpage.Departures.Transport.TransportEquipmentCharges.AddContainerIdentificationNumberPage
import specpage.Departures.Transport.TransportEquipmentCharges.AddSealPage
import specpage.Departures.Transport.TransportEquipmentCharges.AddTransportEquipmentPage
import specpage.Departures.Transport.TransportEquipmentCharges.ContainerIdentificationNumberPage
import specpage.Departures.Transport.TransportEquipmentCharges.RemoveContainerPage
import specpage.Departures.Transport.TransportEquipmentCharges.SealIdentificationNumberPage
import specpage.CommonPages.AuthorityWizardPage
import specpage.ManageTransitMovementsPage
import specpage.PresentationNotificationActiveMeansOfBorderRemoveBorderMeansOfTransportPage
import specpage.PresentationNotificationAddAnotherSealPage
import specpage.PresentationNotificationRemoveSealPage
import uk.gov.hmrc.test.ui.utils.CacheHelper
import specpage.Departures.AdditionalInformation.AddAnotherPageAdditionalInformationPage
import specpage.Departures.AdditionalInformation.AddCommentAdditionalInformationPage
import specpage.Departures.AdditionalInformation.AddPageAdditionalInformationPage
import specpage.Departures.AdditionalInformation.EnterCommentAdditionalInformationPage
import specpage.Departures.AdditionalInformation.RemovePageAdditionalInformationPage
import specpage.Departures.AdditionalReference.AddAnotherPageAdditionalReferencePage
import specpage.Departures.AdditionalReference.AddPageAdditionalReferencePage
import specpage.Departures.AdditionalReference.AdditionalReferenceAllItemsAddAnotherPage
import specpage.Departures.AdditionalReference.AdditionalReferenceAllItemsRemovePage
import specpage.Departures.Items.AdditionalReferenceAddNumberPage
import specpage.Departures.Items.AdditionalReferenceEnterNumberPage
import specpage.Departures.Items.AdditionalReferenceTypePage
import specpage.Departures.Items.ItemAdditionalInformationTypePage
import specpage.Departures.Items.SupplyChainActorItemRemoveSCAPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddAnotherDepartureMeansOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddNewBorderModeOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.RemoveDepartureMeansOfTransportPage
import specpage.Departures.Transport.InlandModeOfTransport.IdentificationNumberPage
import specpage.Departures.Transport.InlandModeOfTransport.InlandModeOfTransportPage
import specpage.Departures.Transport.InlandModeOfTransport.TransportCountryPage
import specpage.Departures.Transport.InlandModeOfTransport.TransportIdentificationPage
import specpage.ManagedFEDraftDepartureDelcarationsPage
import specpage.CommonPages.CYAPage
import specpage.CommonPages.CommonPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddAnotherBorderMeansOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddConveyanceReferenceNumberPage
import specpage.Departures.Transport.BorderMeansOfTransport.AddVehicleIdentificationBorderMeansOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportCountryPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportIdentificationNumberPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportOfficeOfTransitPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOftransportIdentificationPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderModeOfTransportPage
import specpage.Departures.Transport.BorderMeansOfTransport.ConveyanceReferenceNumberPage
import specpage.Departures.Transport.Carrier.AddCarrierContactNamePage
import specpage.Departures.Transport.Carrier.AddCarrierContactPersonPage
import specpage.Departures.Transport.Carrier.AddCarrierPage
import specpage.Departures.Transport.Carrier.CarrierContactPhoneNumberPage
import specpage.Departures.Transport.Carrier.CarrierEoriNumberOrTinPage
import specs.BaseSpec
import org.scalatest.GivenWhenThen

class TransportDetailsSpec extends BaseSpec with GivenWhenThen {

  override def beforeEach(): Unit = {
    dropCollections()
    deleteCookies()
    Given("I login with ID 1234567890")
    AuthorityWizardPage.loginAs("1234567890")
  }

  Feature("Transport details journey") {

    Scenario(
      "01 Great Britain office of departure"
    ) {
      And("the user has submitted transportDetailsGB.json for LRN 1234567890TDGB and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("transportDetailsGB.json", "1234567890TDGB", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the link for LRN 1234567890TDGB on the 'Draft departure declarations' page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890TDGB")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I click the Add transport details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add transport details")

      And("I choose radio option Yes on the Do you want to use the same UCR for all items? page")
      ApplyUcrToAllItemsPage.selectAndContinue("Yes")

      And("I enter UCR23456 on the What is the UCR? page")
      UniqueConsignmentReferencePage.enterAndContinue("UCR23456")

      And("I choose radio option Yes on the Are all the items being dispatched from the same country? page")
      ItemsSameDispatchCountryPage.selectAndContinue("Yes")

      And("I select United Kingdom on the What is the country of dispatch? page")
      CountryOfDispatchPage.selectAndContinue("United Kingdom")

      //      ## Container indicator
      And(
        "I choose radio option Yes on the Are the goods being transported to another country after the end of this transit movement? page"
      )
      ItemsBeingTransportedToAnotherCountry.selectAndContinue("Yes")

      And("I choose radio option Yes on the Are all the items being transported to the same country? page")
      ItemsSameDestinationCountryPage.selectAndContinue("Yes")

      And("I select Italy on the transport details What country are the items being transported to? page")
      ItemsDestinationCountryPage.selectAndContinue("Italy")

      And("I choose radio option Yes on the Are you using any shipping containers to transport the goods? page")
      ContainersPage.selectAndContinue("Yes")

      //       ## Inland mode of transport
      And("I choose radio option Yes on the Do you want to add an inland mode of transport? page")
      AddInlandModeOfTransportPage.selectAndContinue("Yes")

      And("I choose radio option Maritime on the 'Which inland mode of transport are you using?' page")
      InlandModeOfTransportPage.selectInlandMode("Maritime")

      And(
        "I choose radio option Name of a sea-going vessel on the inland mode 'Which identification do you want to use for this vehicle?' page"
      )
      TransportIdentificationPage.selectIdentificationType("Name of a sea-going vessel")

      And("I enter registration number GB1234567 on the What is the identification number for this? page")
      IdentificationNumberPage.enterRegistrationNumber("GB1234567")

      And("I select United Kingdom on the inland mode What country is this vehicle registered to? page")
      TransportCountryPage.selectCountry("United Kingdom")

      And("I submit on the Check your answers section Departure means of transport page")
      CYAPage.submitAnswers("Departure means of transport")

      And("I select radio option Yes on the You have added 1 departure means of transport page")
      AddAnotherDepartureMeansOfTransportPage.answerAddAnother("Yes", "1")

      And(
        "I choose radio option Name of a sea-going vessel on the inland mode 'Which identification do you want to use for this vehicle?' page"
      )
      TransportIdentificationPage.selectIdentificationType("Name of a sea-going vessel")

      And("I enter registration number GB1234567 on the What is the identification number for this? page")
      IdentificationNumberPage.enterRegistrationNumber("GB1234567")

      And("I select United Kingdom on the inland mode What country is this vehicle registered to? page")
      TransportCountryPage.selectCountry("United Kingdom")

      And("I submit on the Check your answers section Departure means of transport page")
      CYAPage.submitAnswers("Departure means of transport")

      And("I choose to click on the Remove link on the You have added 2 departure means of transport' page")
      AddAnotherDepartureMeansOfTransportPage.followLink("Remove", "2")

      And("I choose radio option Yes for the 'Are you sure you want to remove departure means of transport 1?' page")
      RemoveDepartureMeansOfTransportPage.confirmRemoval("Yes", "1")

      And("I select radio option No on the You have added 1 departure means of transport page")
      AddAnotherDepartureMeansOfTransportPage.answerAddAnother("No", "1")

      //      ## Border means of transport
      And("I choose radio option Yes on Do you want to add a border mode of transport? page")
      AddNewBorderModeOfTransportPage.answerAddBorderMode("Yes")

      And("I choose radio option Sea on the How is the transit crossing the border? page")
      BorderModeOfTransportPage.selectBorderMode("Sea")

      And("I choose radio option Yes on the border means Do you want to add identification for this vehicle? page")
      AddVehicleIdentificationBorderMeansOfTransportPage.answerAddIdentification("Yes")

      And(
        "I choose radio option Name of a sea-going vessel on the border mode 'Which identification do you want to use for this vehicle?' page"
      )
      BorderMeansOftransportIdentificationPage.selectIdentificationType("Name of a sea-going vessel")

      And("I enter identification GB1234567 on the What is the identification number for this? page")
      BorderMeansOfTransportIdentificationNumberPage.enterIdentificationNumber("GB1234567")

      And("I select United Kingdom on the border mode What country is this vehicle registered to? page")
      BorderMeansOfTransportCountryPage.selectCountry("United Kingdom")

      // ## Border means office of transit
      And("I select Basel (DE004058) on the 'Where is the customs office at the border?' page")
      BorderMeansOfTransportOfficeOfTransitPage.selectCustomsOffice("Basel (DE004058)")

      //      ## Conveyance Reference Number
      And("I choose radio option Yes on the Do you want to add a conveyance reference number? page")
      AddConveyanceReferenceNumberPage.answerAddConveyanceReference("Yes")

      And("I enter conveyance number GB123456123456 on the What is the conveyance reference number? page")
      ConveyanceReferenceNumberPage.enterConveyanceReference("GB123456123456")

      And("I submit on the Check your answers section Border means of transport page")
      CYAPage.submitAnswers("Border means of transport")

      And("I choose radio option Yes on the You have added 1 border means of transport page")
      AddAnotherBorderMeansOfTransportPage.answerAddAnother("Yes", "1")

      And(
        "I choose radio option Registration number of the road vehicle on the border mode 'Which identification do you want to use for this vehicle?' page"
      )
      BorderMeansOftransportIdentificationPage.selectIdentificationType("Registration number of the road vehicle")

      And("I enter identification number GB15REG on What is the identification number for this? page")
      BorderMeansOfTransportIdentificationNumberPage.enterIdentificationNumber("GB15REG")

      And("I select United Kingdom on the border mode What country is this vehicle registered to? page")
      BorderMeansOfTransportCountryPage.selectCountry("United Kingdom")

      And("I select Basel (DE004058) on the 'Where is the customs office at the border?' page")
      BorderMeansOfTransportOfficeOfTransitPage.selectCustomsOffice("Basel (DE004058)")

      And("I choose radio option No on the Do you want to add a conveyance reference number? page")
      AddConveyanceReferenceNumberPage.answerAddConveyanceReference("No")

      And("I submit on the Check your answers section Border means of transport page")
      CYAPage.submitAnswers("Border means of transport")

      And("I choose to click on Remove link on the add another border means of transport page")
      AddAnotherBorderMeansOfTransportPage.followLink("Remove")

      And("I select radio option Yes on the 'Are you sure you want to remove border means of transport 1?' page")
      PresentationNotificationActiveMeansOfBorderRemoveBorderMeansOfTransportPage.selectAndContinue("Yes", "1")

      And("I choose radio option No on the You have added 1 border means of transport page")
      AddAnotherBorderMeansOfTransportPage.answerAddAnother("No", "1")

      And("I submit on the Check your answers section Modes and means of transport page")
      CYAPage.submitAnswers("Modes and means of transport")

      //   Supply chain actor
      And("I choose radio option Yes on the Do you want to add a supply chain actor for all items? page")
      AddSupplyChainActorPage.selectAndContinue("Yes")

      And("I choose radio option Consolidator on the Which type of supply chain actor do you want to add? page")
      TypeSupplyChainActorPage.selectAndContinue("Consolidator")

      And(
        "I enter FR98472189002 on the What is the EORI number or Third Country Unique Identification Number TCUIN for the consolidator? page"
      )
      EoriTinSupplyChainActorPage.enterAndContinue("FR98472189002", "consolidator")

      And("I choose radio option Yes on the You have added 1 supply chain actor page")
      AddAnotherSupplyChainActorPage.selectAndContinue("Yes", "1")

      // Supply chain actor 2
      And("I add another supply chain actor and remove")
      TypeSupplyChainActorPage.selectAndContinue("Manufacturer")
      EoriTinSupplyChainActorPage.enterAndContinue("GB0101010101", "manufacturer")
      AddAnotherSupplyChainActorPage.followLink("Remove", "2")
      SupplyChainActorItemRemoveSCAPage.confirmRemoval("Yes")
      AddAnotherSupplyChainActorPage.selectAndContinue("No", "1")

      //      ## Authorisation
      And("I enter ACR123 reference number on the What is the reference number for the ACR authorisation? page")
      AuthorisationRefNumberPage.enterAndContinue("ACR123", "ACR")

      And("I enter TRD123 reference number on the What is the reference number for the TRD authorisation? page")
      AuthorisationRefNumberPage.enterAndContinue("TRD123", "TRD")

      And("I choose radio option Yes on the You have added 2 transport authorisations page")
      AuthorisationAddAnotherPage.selectAndContinue("Yes", "2")

      And("I enter SSE123 reference number on the What is the reference number for the ACR authorisation? page")
      AuthorisationRefNumberPage.enterAndContinue("SSE123", "SSE")

      And("I choose to click on Remove link on the 'You have added 3 authorisations' page")
      AuthorisationAddAnotherPage.followLink("Remove", "3")

      And("I choose radio option Yes for the 'Are you sure you want to remove this SSE authorisation?' page")
      RemoveAuthPage.selectAndContinue("Yes", "SSE")

      And("I choose radio option No on the You have added 2 transport authorisations page")
      AuthorisationAddAnotherPage.selectAndContinue("No", "2")

      And("I enter the date on the When do you expect the transit to arrive in AEROPORTO (IT262101)? page")
      LimitDatePage.enterDate("AEROPORTO (IT262101)")

      //      ## Carrier
      And("I choose radio option Yes on the Do you want to add a carrier? page")
      AddCarrierPage.answerAddCarrier("Yes")

      And(
        "I enter GB123456123456 on the 'What is the carrier’s EORI number or Third Country Unique Identification Number TCUIN?' page"
      )
      CarrierEoriNumberOrTinPage.enterEoriOrTin("GB123456123456")

      And("I choose radio option Yes on the 'Do you want to add a contact for the carrier?' page")
      AddCarrierContactPersonPage.answerAddContact("Yes")

      And("I enter Moseley on the 'Who is the contact for the carrier?' page")
      AddCarrierContactNamePage.enterContactName("Moseley")

      And("I enter +88 888 888 on the 'What is the phone number for the carrier’s contact?' page")
      CarrierContactPhoneNumberPage.enterContactPhoneNumber("+88 888 888 ")

      //      ## Transport Equipment
      And("I enter C001 on the What is the container identification number? page")
      ContainerIdentificationNumberPage.enterAndContinue("C001")

      And("I choose radio option Yes on the Do you want to add a seal? page")
      AddSealPage.selectAndContinue("Yes")

      And("I enter S001 on the 'What is the seal identification number?' page")
      SealIdentificationNumberPage.enterAndContinue("S001")

      And("I choose radio option Yes on the 'You have added 1 seal' page")
      AddAnotherSealPage.selectAndContinue("Yes", "1")

      And("I enter S002 on the 'What is the seal identification number?' page")
      SealIdentificationNumberPage.enterAndContinue("S002")

      And("I click the Remove link on the presentation You have added 2 seals page")
      PresentationNotificationAddAnotherSealPage.followLink("Remove", "2")

      And("I click radio option Yes on the presentation Are you sure you want to remove this seal? page")
      PresentationNotificationRemoveSealPage.selectAndContinue("Yes")

      And("I choose radio option No on the 'You have added 1 seal' page")
      AddAnotherSealPage.selectAndContinue("No", "1")

      And("I submit on the Check your answers section Transport equipment page")
      CYAPage.submitAnswers("Transport equipment")

      And("I choose radio option Yes on the You have added 1 transport equipment page")
      AddAnotherContainerPage.selectAndContinue("Yes", "1")

      // Transport equipment 2

      And("I add another transport equipment and remove")
      AddContainerIdentificationNumberPage.selectAndContinue("Yes")
      ContainerIdentificationNumberPage.enterAndContinue("C002")
      AddSealPage.selectAndContinue("No")
      CYAPage.submitAnswers("Transport equipment")
      AddAnotherContainerPage.followLink("Remove", "2")
      RemoveContainerPage.selectAndContinue("Yes", "1")
      AddAnotherContainerPage.selectAndContinue("No", "1")

      //    ## Additional Reference
      And("I click radio option Yes on the Do you want to add an additional reference for all items? page")
      AddPageAdditionalReferencePage.selectAndContinue("Yes")

      And(
        "I select Y023 - Consignee (AEO certificate number) on the What type of additional reference do you want to add? page"
      )
      AdditionalReferenceTypePage.selectAndContinue("Y023 - Consignee (AEO certificate number)")

      And("I click radio option Yes on the Do you want to add an additional reference number? page")
      AdditionalReferenceAddNumberPage.selectAndContinue("Yes")

      And("I enter 12345 on the 'Enter the additional reference number' page")
      AdditionalReferenceEnterNumberPage.enterAndContinue("12345")

      And("I click radio option Yes on the 'You have added 1 additional reference for all items' page")
      AddAnotherPageAdditionalReferencePage.answerAddAnother("Yes", "1")

      And(
        "I select Y025 - Representative (AEO certificate number) on the What type of additional reference do you want to add? page"
      )
      AdditionalReferenceTypePage.selectAndContinue("Y025 - Representative (AEO certificate number)")

      And("I click radio option No on the Do you want to add an additional reference number? page")
      AdditionalReferenceAddNumberPage.selectAndContinue("No")

      And("I click the Remove link on the 'You have added 2 additional references for all items?' page")
      AdditionalReferenceAllItemsAddAnotherPage.followLink("Remove", "2")

      And(
        "I click radio option Yes on the 'Are you sure you want to remove this additional reference from all items?' page"
      )
      AdditionalReferenceAllItemsRemovePage.confirmRemoval("Yes")

      And("I click radio option Yes on the 'You have added 1 additional reference for all items' page")
      AddAnotherPageAdditionalReferencePage.answerAddAnother("No", "1")

      //  ## Additional Information

      And("I click radio option Yes on the Do you want to add any additional information for all items? page")
      AddPageAdditionalInformationPage.selectAndContinue("Yes")

      And(
        "I select 20100 - Export from one EFTA country subject to restriction or export from the Union subject to restriction on the 'What type of additional information do you want to add?' page"
      )
      ItemAdditionalInformationTypePage.selectAndContinue(
        "20100 - Export from one EFTA country subject to restriction or export from the Union subject to restriction"
      )

      And("I click radio option Yes on the 'Do you want to add any comments for the additional information?' page")
      AddCommentAdditionalInformationPage.selectAndContinue("Yes")

      And("I enter Comment 1 on the 'Enter your comments for the additional information' page")
      EnterCommentAdditionalInformationPage.enterAndContinue("Comment 1")

      And("I click radio option Yes on the 'You have added 1 additional information for all items' page")
      AddAnotherPageAdditionalInformationPage.answerAddAnother("Yes", "1")

      And("I select 20300 - Export on the 'What type of additional information do you want to add?' page")
      ItemAdditionalInformationTypePage.selectAndContinue("20300 - Export")

      And("I click radio option No on the 'Do you want to add any comments for the additional information?' page")
      AddCommentAdditionalInformationPage.selectAndContinue("No")

      And("I choose to click on the Remove link on the 'You have added 2 additional information for all items' page")
      AddAnotherPageAdditionalInformationPage.followLink("Remove", "2")

      And(
        "I click radio option Yes on the 'Are you sure you want to remove this additional information from all items?' page"
      )
      RemovePageAdditionalInformationPage.confirmRemoval("Yes")

      And("I click radio option No on the 'You have added 1 additional information for all items' page")
      AddAnotherPageAdditionalInformationPage.answerAddAnother("No", "1")

      And("I submit on the Check your answers section Transport details page")
      CYAPage.submitAnswers("Transport details")

      Then("I should be on the 'Declaration summary' page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for transport details on the 'Declaration summary' page")
      DeclarationSummaryPage.checkStatus("transport details", "Completed")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("02 Great Britain office of departure - No to optional") {

      And("the user has submitted transportDetailsGB.json for LRN 1234567890TDGB and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("transportDetailsGB.json", "1234567890TDGB", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the link for LRN 1234567890TDGB on the 'Draft departure declarations' page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890TDGB")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I click the Add transport details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add transport details")

      And("I choose radio option No on the Do you want to use the same UCR for all items? page")
      ApplyUcrToAllItemsPage.selectAndContinue("No")

      And("I choose radio option No on the Are all the items being dispatched from the same country? page")
      ItemsSameDispatchCountryPage.selectAndContinue("No")

      //      ## Container indicator
      And(
        "I choose radio option No on the Are the goods being transported to another country after the end of this transit movement? page"
      )
      ItemsBeingTransportedToAnotherCountry.selectAndContinue("No")

      And("I choose radio option No on the Are you using any shipping containers to transport the goods? page")
      ContainersPage.selectAndContinue("No")

      //       ## Inland mode of transport
      And("I choose radio option No on the Do you want to add an inland mode of transport? page")
      AddInlandModeOfTransportPage.selectAndContinue("No")

      And(
        "I choose radio option Name of a sea-going vessel on the inland mode 'Which identification do you want to use for this vehicle?' page"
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

      //      ## Border means of transport
      And("I choose radio option No on Do you want to add a border mode of transport? page")
      AddNewBorderModeOfTransportPage.answerAddBorderMode("No")

      And("I choose radio option No on the border means Do you want to add identification for this vehicle? page")
      AddVehicleIdentificationBorderMeansOfTransportPage.answerAddIdentification("No")

      And("I submit on the Check your answers section Modes and means of transport page")
      CYAPage.submitAnswers("Modes and means of transport")

      //      ## Supply chain actor
      And("I choose radio option No on the Do you want to add a supply chain actor for all items? page")
      AddSupplyChainActorPage.selectAndContinue("No")

      //      ## Authorisation
      And("I enter ACR123 reference number on the What is the reference number for the ACR authorisation? page")
      AuthorisationRefNumberPage.enterAndContinue("ACR123", "ACR")

      And("I enter TRD123 reference number on the What is the reference number for the TRD authorisation? page")
      AuthorisationRefNumberPage.enterAndContinue("TRD123", "TRD")

      And("I choose radio option No on the You have added 2 transport authorisations page")
      AuthorisationAddAnotherPage.selectAndContinue("No", "2")

      And("I enter the date on the When do you expect the transit to arrive in AEROPORTO (IT262101)? page")
      LimitDatePage.enterDate("AEROPORTO (IT262101)")

      //      ## Carrier
      And("I choose radio option No on the Do you want to add a carrier? page")
      AddCarrierPage.answerAddCarrier("No")

      And("I choose radio option Yes on the 'Do you want to add any transport equipment?' page")
      AddTransportEquipmentPage.selectAndContinue("Yes")

      And("I enter S001 on the 'What is the seal identification number?' page")
      SealIdentificationNumberPage.enterAndContinue("S001")

      And("I choose radio option No on the 'You have added 1 seal' page")
      AddAnotherSealPage.selectAndContinue("No", "1")

      And("I submit on the Check your answers section Transport equipment page")
      CYAPage.submitAnswers("Transport equipment")

      And("I choose radio option Yes on the You have added 1 transport equipment page")
      AddAnotherContainerPage.selectAndContinue("Yes", "1")

      And("I enter S0021 on the 'What is the seal identification number?' page")
      SealIdentificationNumberPage.enterAndContinue("S0021")

      And("I choose radio option No on the 'You have added 1 seal' page")
      AddAnotherSealPage.selectAndContinue("No", "1")

      And("I submit on the Check your answers section Transport equipment page")
      CYAPage.submitAnswers("Transport equipment")

      And("I choose radio option No on the You have added 1 transport equipment page")
      AddAnotherContainerPage.selectAndContinue("No", "2")

      //    ## Additional Reference
      And("I click radio option No on the Do you want to add an additional reference for all items? page")
      AddPageAdditionalReferencePage.selectAndContinue("No")

      //  ## Additional Information
      And("I click radio option No on the Do you want to add any additional information for all items? page")
      AddPageAdditionalInformationPage.selectAndContinue("No")

      And("I submit on the Check your answers section Transport details page")
      CYAPage.submitAnswers("Transport details")

      Then("I should be on the 'Declaration summary' page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for transport details on the 'Declaration summary' page")
      DeclarationSummaryPage.checkStatus("transport details", "Completed")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("03 Northern Ireland office of departure with declaration type TIR and additional declaration type D") {

      And("the user has submitted transportDetailsXI.json for LRN 1234567890TDXI and EORI number 1234567890")
      CacheHelper.submitDepartureAnswers("transportDetailsXI.json", "1234567890TDXI", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the link for LRN 1234567890TDXI on the 'Draft departure declarations' page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890TDXI")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I click the Add transport details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add transport details")

      And("I choose radio option Yes on the Do you want to use the same UCR for all items? page")
      ApplyUcrToAllItemsPage.selectAndContinue("Yes")

      And("I enter UCR23456 on the What is the UCR? page")
      UniqueConsignmentReferencePage.enterAndContinue("UCR23456")

      And("I choose radio option Yes on the Are all the items being dispatched from the same country? page")
      ItemsSameDispatchCountryPage.selectAndContinue("Yes")

      And("I select United Kingdom on the What is the country of dispatch? page")
      CountryOfDispatchPage.selectAndContinue("United Kingdom")

      //      ## Container indicator
      And(
        "I choose radio option Not sure on the Are the goods being transported to another country after the end of this transit movement? page"
      )
      ItemsBeingTransportedToAnotherCountry.selectAndContinue("Not sure")

      And("I choose radio option Not sure on the Are you using any shipping containers to transport the goods? page")
      ContainersPage.selectAndContinue("Not sure")

      //       ## Inland mode of transport
      And("I choose radio option Yes on the Do you want to add an inland mode of transport? page")
      AddInlandModeOfTransportPage.selectAndContinue("Yes")

      And("I choose radio option Rail on the 'Which inland mode of transport are you using?' page")
      InlandModeOfTransportPage.selectInlandMode("Rail")

      And(
        "I choose radio option Train number on the inland mode 'Which identification do you want to use for this vehicle?' page"
      )
      TransportIdentificationPage.selectIdentificationType("Train number")

      And("I enter registration number 1234567 on the What is the identification number for this? page")
      IdentificationNumberPage.enterRegistrationNumber("1234567")

      And("I select United Kingdom on the inland mode What country is this vehicle registered to? page")
      TransportCountryPage.selectCountry("United Kingdom")

      And("I submit on the Check your answers section Departure means of transport page")
      CYAPage.submitAnswers("Departure means of transport")

      And("I select radio option No on the You have added 1 departure means of transport page")
      AddAnotherDepartureMeansOfTransportPage.answerAddAnother("No", "1")

      // Border means of transport
      And("I choose radio option Yes on Do you want to add a border mode of transport? page")
      AddNewBorderModeOfTransportPage.answerAddBorderMode("Yes")

      And("I choose radio option Air on the How is the transit crossing the border? page")
      BorderModeOfTransportPage.selectBorderMode("Air")

      And("I choose radio option Yes on the border means Do you want to add identification for this vehicle? page")
      AddVehicleIdentificationBorderMeansOfTransportPage.answerAddIdentification("Yes")

      And(
        "I choose radio option registration number of the aircraft on the border mode 'Which identification do you want to use for this vehicle?' page"
      )
      BorderMeansOftransportIdentificationPage.selectIdentificationType("registration number of the aircraft")

      And("I enter identification GB1234567 on the What is the identification number for this? page")
      BorderMeansOfTransportIdentificationNumberPage.enterIdentificationNumber("GB1234567")

      And("I select United Kingdom on the border mode What country is this vehicle registered to? page")
      BorderMeansOfTransportCountryPage.selectCountry("United Kingdom")

      // ## Border means office of transit
      And("I select BARI on the 'Where is the customs office at the border?' page")
      BorderMeansOfTransportOfficeOfTransitPage.selectCustomsOffice("BARI")

      // Conveyance Reference Number
      And("I choose radio option Yes on the 'Do you want to add a conveyance reference number?' page")
      AddConveyanceReferenceNumberPage.answerAddConveyanceReference("Yes")

      And("And I enter conveyance number GB123456123456 on the 'What is the conveyance reference number?' page")
      ConveyanceReferenceNumberPage.enterConveyanceReference("GB123456123456")

      And("I submit on the Check your answers section Modes and means of transport page")
      CYAPage.submitAnswers("Modes and means of transport")

      //      ## Supply chain actor
      And("I choose radio option No on the Do you want to add a supply chain actor for all items? page")
      AddSupplyChainActorPage.selectAndContinue("No")

      //   ## Authorisation
      And("I choose radio option Yes on the 'Do you want to add an authorisation' page")
      WantToAddAuthorisation.selectAndContinue("Yes")

      And("I choose radio option TRD on the 'Which type of authorisation do you want to add?' page")
      AuthorisationTypePage.selectAndContinue("TRD")

      And("I enter TRD123 reference number on the What is the reference number for the TRD authorisation? page")
      AuthorisationRefNumberPage.enterAndContinue("TRD123", "TRD")

      And("I choose radio option Yes on the You have added 2 transport authorisations page")
      AuthorisationAddAnotherPage.selectAndContinue("Yes", "1")

      And("I enter SSE123 reference number on the What is the reference number for the SSE authorisation? page")
      AuthorisationRefNumberPage.enterAndContinue("SSE123", "SSE")

      And("I choose to click on Continue link on the You have added 2 transport authorisations page")
      AuthorisationAddAnotherPage.continueToNextPage("2")

      //      ## Carrier
      And("I choose radio option No on the Do you want to add a carrier? page")
      AddCarrierPage.answerAddCarrier("No")

      //    ## Additional Reference
      And("I click radio option No on the Do you want to add an additional reference for all items? page")
      AddPageAdditionalReferencePage.selectAndContinue("No")

      //  ## Additional Information
      And("I click radio option No on the Do you want to add any additional information for all items? page")
      AddPageAdditionalInformationPage.selectAndContinue("No")

      And("I submit on the Check your answers section Transport details page")
      CYAPage.submitAnswers("Transport details")

      Then("I should be on the 'Declaration summary' page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for transport details on the 'Declaration summary' page")
      DeclarationSummaryPage.checkStatus("transport details", "Completed")

      And("I sign out")
      CommonPage.signOut()
    }

  }
}
