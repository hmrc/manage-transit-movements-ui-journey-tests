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
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAdditionalIdentifierPage
import specpage.ManageTransitMovementsPage
import specpage.PresentationNotificationActiveMeansOfBorderAddAnotherBorderMeansOfTransportPage
import specpage.PresentationNotificationActiveMeansOfBorderAddConveyanceReferenceNumberPage
import specpage.PresentationNotificationActiveMeansOfBorderRemoveBorderMeansOfTransportPage
import specpage.PresentationNotificationActiveMeansOfBorderTransportCountryPage
import specpage.PresentationNotificationActiveMeansOfBorderTransportIdentificationPage
import specpage.PresentationNotificationActiveMenasOfBorderConveyanceReferenceNumberPage
import specpage.PresentationNotificationAddAnotherSealPage
import specpage.PresentationNotificationAddAnotherTransportEquipmentPage
import specpage.PresentationNotificationAddContainerIdentificationNumberPage
import specpage.PresentationNotificationAddSealPage
import specpage.PresentationNotificationAddTransportEquipmentPage
import specpage.PresentationNotificationBorderMeansOfTransportTransitCrossingAtBorderPage
import specpage.PresentationNotificationContainerIdentificationNumberPage
import specpage.PresentationNotificationContainersPage
import specpage.PresentationNotificationInformationSentPage
import specpage.PresentationNotificationLimitDatePage
import specpage.PresentationNotificationLocationOfGoodsAddContactPage
import specpage.PresentationNotificationLocationOfGoodsAddIdentificationPage
import specpage.PresentationNotificationLocationOfGoodsAddressPage
import specpage.PresentationNotificationLocationOfGoodsAuthorisationNumberPage
import specpage.PresentationNotificationLocationOfGoodsContactPage
import specpage.PresentationNotificationLocationOfGoodsContactTelephoneNumberPage
import specpage.PresentationNotificationLocationOfGoodsCountryPage
import specpage.PresentationNotificationLocationOfGoodsIdentificationPage
import specpage.PresentationNotificationLocationOfGoodsTypePage
import specpage.PresentationNotificationMoreInformationPage
import specpage.PresentationNotificationPlaceOfLoadingAddExtraInformationPage
import specpage.PresentationNotificationPlaceOfLoadingAddUnLocodePage
import specpage.PresentationNotificationPlaceOfLoadingCountryPage
import specpage.PresentationNotificationPlaceOfLoadingLocationPage
import specpage.PresentationNotificationPlaceOfLoadingUnLocodePage
import specpage.PresentationNotificationRemoveSealPage
import specpage.PresentationNotificationRemoveTransportEquipmentItemPage
import specpage.PresentationNotificationRemoveTransportEquipmentPage
import specpage.PresentationNotificationSealIdentificationNumberPage
import specpage.PresentationNotificationTransportEquipmentIncrementPage
import specpage.PresentationNotificationTransportEquipmentPage
import uk.gov.hmrc.test.ui.utils.ApiHelper
import specpage.ManagedFEDepartureDeclarationsPage
import specpage.ManagedFEPreLodgeCYAPage
import specpage.CommonPages.CommonPage
import specpage.Departures.PreTaskList.GenericCYAPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportIdentificationNumberPage
import specpage.Departures.Transport.BorderMeansOfTransport.BorderMeansOfTransportOfficeOfTransitPage
import specsteps.UnloadingStepDefSteps.*
import org.scalatest.GivenWhenThen

class PresentationNotificationE2EP6Spec extends BaseSpec with GivenWhenThen {

  Feature("Trader completes a departure declaration that was previously pre-lodged") {

    Scenario(
      "01 Full Simplified e2e journey with security type 1 - answer 'YES' to all optional questions - Add and Remove"
    ) {
      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      When("I submit an IE015 Simplified Prelodged Departure Declaration")
      ApiHelper.insertXML("IE015 Simplified Prelodged Departure Declaration")

      Then("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And(
        "I click on the Complete pre lodged declaration link for LRN 25GB000246TK0E6WJ1 on the Departure declarations page"
      )
      ManagedFEDepartureDeclarationsPage.openDeparture("Complete pre lodged declaration", "25GB000246TK0E6WJ1")

      And(
        "I click the Continue button on the presentation More information needed to complete pre-lodged declaration page"
      )
      PresentationNotificationMoreInformationPage.continueToNextPage()

      And("I enter GBDEPE201HZ on the presentation What is the authorisation number for the location of goods? page")
      PresentationNotificationLocationOfGoodsAuthorisationNumberPage.enterAndContinue("GBDEPE201HZ")

      And(
        "I choose radio option Yes on the presentation Do you want to add an additional identifier for the location of goods? page"
      )
      PresentationNotificationLocationOfGoodsAddIdentificationPage.selectAndContinue("Yes")

      And("I enter x9x9 on the presentation What is the additional identifier for the location of goods? page")
      LocationOfGoodsAdditionalIdentifierPage.enterAndContinue("x9x9")

      And("I choose radio option Yes on the presentation Do you want to add a contact for the location of goods? page")
      PresentationNotificationLocationOfGoodsAddContactPage.selectAndContinue("Yes")

      And("I enter Locator Joe on the presentation Who is the contact for the location of goods? page")
      PresentationNotificationLocationOfGoodsContactPage.enterAndContinue("Locator Joe")

      And(
        "I enter +432 1212 1212 on the presentation What is the phone number for the location of goods’ contact? page"
      )
      PresentationNotificationLocationOfGoodsContactTelephoneNumberPage.enterAndContinue("+432 1212 1212")

      And("I choose radio option Yes on the presentation Do you want to add a UN LOCODE for the place of loading? page")
      PresentationNotificationPlaceOfLoadingAddUnLocodePage.selectAndContinue("Yes")

      And("I enter DEAAL on the presentation What is the UN LOCODE for the place of loading? page")
      PresentationNotificationPlaceOfLoadingUnLocodePage.enterAndContinue("DEAAL")

      And(
        "I choose radio option Yes on the presentation Do you want to add extra information for the place of loading? page"
      )
      PresentationNotificationPlaceOfLoadingAddExtraInformationPage.selectAndContinue("Yes")

      And("I select United Kingdom on the presentation In which country is the place of loading? page")
      PresentationNotificationPlaceOfLoadingCountryPage.selectAndContinue("United Kingdom")

      And("I enter London on the presentation Where in United Kingdom is the place of loading? page")
      PresentationNotificationPlaceOfLoadingLocationPage.enterAndContinue("London", "United Kingdom")

      And(
        "I enter the date on the presentation When do you expect the transit to arrive in Nancy bureau (FR003000)? page"
      )
      PresentationNotificationLimitDatePage.enterDate("Nancy bureau (FR003000)")

      And(
        "I choose radio option Yes on the presentation Are you using any shipping containers to transport the goods? page"
      )
      PresentationNotificationContainersPage.selectAndContinue("Yes")

      And("I choose radio Maritime Transport on the presentation How is the transit crossing the border? page")
      PresentationNotificationBorderMeansOfTransportTransitCrossingAtBorderPage.selectAndContinue("Maritime Transport")

      And(
        "I choose radio Name of the sea-going vessel on the presentation inland mode Which identification do you want to use for this vehicle? page"
      )
      PresentationNotificationActiveMeansOfBorderTransportIdentificationPage.selectAndContinue(
        "Name of the sea-going vessel"
      )

      And("I enter identification number 5h1p1nn on What is the identification number for this? page")
      BorderMeansOfTransportIdentificationNumberPage.enterIdentificationNumber("5h1p1nn")

      And("I select United Kingdom on the active border mode What country is this vehicle registered to? page")
      PresentationNotificationActiveMeansOfBorderTransportCountryPage.selectAndContinue("United Kingdom")

      And("I select Nancy bureau (FR003000) on Where is the customs office at the border? page")
      BorderMeansOfTransportOfficeOfTransitPage.selectCustomsOffice("Nancy bureau (FR003000)")

      And("I choose radio Yes on the presentation Do you want to add a conveyance reference number? page")
      PresentationNotificationActiveMeansOfBorderAddConveyanceReferenceNumberPage.selectAndContinue("Yes")

      And("I enter conveyance reference number 123456123456 on the What is the conveyance reference number? page")
      PresentationNotificationActiveMenasOfBorderConveyanceReferenceNumberPage.enterAndContinue("123456123456")

      And("I choose radio Yes on the presentation You have added 1 border means of transport page")
      PresentationNotificationActiveMeansOfBorderAddAnotherBorderMeansOfTransportPage.selectAndContinue("Yes", "1")

      And(
        "I choose radio IATA flight number on the presentation inland mode Which identification do you want to use for this vehicle? page"
      )
      PresentationNotificationActiveMeansOfBorderTransportIdentificationPage.selectAndContinue("IATA flight number")

      And("I enter identification number YATA010 on What is the identification number for this? page")
      BorderMeansOfTransportIdentificationNumberPage.enterIdentificationNumber("YATA010")

      And("I select United Kingdom on the active border mode What country is this vehicle registered to? page")
      PresentationNotificationActiveMeansOfBorderTransportCountryPage.selectAndContinue("United Kingdom")

      And("I select Nancy bureau (FR003000) on Where is the customs office at the border? page")
      BorderMeansOfTransportOfficeOfTransitPage.selectCustomsOffice("Nancy bureau (FR003000)")

      And("I choose radio No on the presentation Do you want to add a conveyance reference number? page")
      PresentationNotificationActiveMeansOfBorderAddConveyanceReferenceNumberPage.selectAndContinue("No")

      And("I click the Remove link on the You have added 2 border means of transport page")
      PresentationNotificationActiveMeansOfBorderAddAnotherBorderMeansOfTransportPage.followLink("Remove", "2")

      And("I click radio Yes on the Are you sure you want to remove border means of transport 1? page")
      PresentationNotificationActiveMeansOfBorderRemoveBorderMeansOfTransportPage.selectAndContinue("Yes", "1")

      And("I choose radio No on the presentation You have added 1 border means of transport page")
      PresentationNotificationActiveMeansOfBorderAddAnotherBorderMeansOfTransportPage.selectAndContinue("No", "1")

      And("I enter C001 on the presentation What is the container identification number? page")
      PresentationNotificationContainerIdentificationNumberPage.enterAndContinue("C001")

      And("I click radio Yes on the presentation Do you want to add a seal? page")
      PresentationNotificationAddSealPage.selectAndContinue("Yes")

      And("I enter S001 on the presentation What is the seal identification number? page")
      PresentationNotificationSealIdentificationNumberPage.enterAndContinue("S001")

      And("I choose radio Yes on the presentation You have added 1 seal page")
      PresentationNotificationAddAnotherSealPage.selectAndContinue("Yes", "1")

      And("I enter S002 on the presentation What is the seal identification number? page")
      PresentationNotificationSealIdentificationNumberPage.enterAndContinue("S002")

      And("I click the Remove link on the presentation You have added 2 seals page")
      PresentationNotificationAddAnotherSealPage.followLink("Remove", "2")

      And("I click radio option Yes on the presentation Are you sure you want to remove this seal? page")
      PresentationNotificationRemoveSealPage.selectAndContinue("Yes")

      And("I choose radio No on the presentation You have added 1 seal page")
      PresentationNotificationAddAnotherSealPage.selectAndContinue("No", "1")

      And("I select item1 on the presentation Which items does this transport equipment apply to? page")
      PresentationNotificationTransportEquipmentPage.selectAndContinue("item1")

      And("I choose radio Yes on the presentation You have applied 1 item to transport equipment 1 page")
      PresentationNotificationTransportEquipmentIncrementPage.selectAndContinue("Yes", "1", "1")

      And("I select item2 on the presentation Which items does this transport equipment apply to? page")
      PresentationNotificationTransportEquipmentPage.selectAndContinue("item2")

      And("I click the Remove link on the You have applied 2 item to transport equipment 1 page")
      andIclickXOnYouHaveAppliedXItemToTransportEquipmentXPage("Remove", "2", "1")

      And(
        "I choose radio option Yes for the Are you sure you want to remove this item from transport equipment 1? page"
      )
      PresentationNotificationRemoveTransportEquipmentItemPage.selectAndContinue("Yes", "1")

      And("I choose radio No on the presentation You have applied 1 item to transport equipment 1 page")
      PresentationNotificationTransportEquipmentIncrementPage.selectAndContinue("No", "1", "1")

      And("I choose radio option Yes on the presentation You have added 1 transport equipment page")
      PresentationNotificationAddAnotherTransportEquipmentPage.selectAndContinue("Yes", "1")

      And("I click radio No on the presentation Do you want to add a container identification number? page")
      PresentationNotificationAddContainerIdentificationNumberPage.selectAndContinue("No")

      And("I click radio No on the presentation Do you want to add a seal? page")
      PresentationNotificationAddSealPage.selectAndContinue("No")

      And("I select item3 on the presentation Which items does this transport equipment apply to? page")
      PresentationNotificationTransportEquipmentPage.selectAndContinue("item3")

      And("I choose radio No on the presentation You have applied 1 item to transport equipment 2 page")
      PresentationNotificationTransportEquipmentIncrementPage.selectAndContinue("No", "1", "2")

      And("I click the Remove link on the presentation You have added 2 transport equipment page")
      PresentationNotificationAddAnotherTransportEquipmentPage.followLink("Remove", "2")

      And("I click radio option Yes on the presentation Are you sure you want to remove transport equipment 1? page")
      PresentationNotificationRemoveTransportEquipmentPage.selectAndContinue("Yes", "1")

      And("I choose radio option No on the presentation You have added 1 transport equipment page")
      PresentationNotificationAddAnotherTransportEquipmentPage.selectAndContinue("No", "1")

      Then("I should be on the Presentation Notification Check your answers page")
      ManagedFEPreLodgeCYAPage.loadPage()

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      Then("I should be on the Information sent page")
      PresentationNotificationInformationSentPage.loadPage()

    }

    Scenario("02 'Normal' short journey with security type 1;  answer 'No' to all optional questions") {
      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      When("I submit an IE015 Prelodged Departure Declaration")
      ApiHelper.insertXML("IE015 Prelodged Departure Declaration")

      Then("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And(
        "I click on the Complete pre lodged declaration link for LRN 25GB000246TK0E6WJ1 on the Departure declarations page"
      )
      ManagedFEDepartureDeclarationsPage.openDeparture("Complete pre lodged declaration", "25GB000246TK0E6WJ1")

      And(
        "I click the Continue button on the presentation More information needed to complete pre-lodged declaration page"
      )
      PresentationNotificationMoreInformationPage.continueToNextPage()

      And("I choose radio option Approved place on the presentation Which type of location are the goods in? page")
      PresentationNotificationLocationOfGoodsTypePage.selectAndContinue("Approved place")

      And("I choose a radio option Address on the presentation How do you want to identify the location of goods? page")
      PresentationNotificationLocationOfGoodsIdentificationPage.selectAndContinue("Address")

      And("I select United Kingdom on the presentation In which country is the location of goods? page")
      PresentationNotificationLocationOfGoodsCountryPage.selectAndContinue("United Kingdom")

      And("I fill in the address on the presentation What is the address for the location of goods? page")
      PresentationNotificationLocationOfGoodsAddressPage.enterAddress()

      And("I choose radio option No on the presentation Do you want to add a contact for the location of goods? page")
      PresentationNotificationLocationOfGoodsAddContactPage.selectAndContinue("No")

      And("I choose radio option No on the presentation Do you want to add a UN LOCODE for the place of loading? page")
      PresentationNotificationPlaceOfLoadingAddUnLocodePage.selectAndContinue("No")

      And("I select United Kingdom on the presentation In which country is the place of loading? page")
      PresentationNotificationPlaceOfLoadingCountryPage.selectAndContinue("United Kingdom")

      And("I enter London on the presentation Where in United Kingdom is the place of loading? page")
      PresentationNotificationPlaceOfLoadingLocationPage.enterAndContinue("London", "United Kingdom")

      And(
        "I choose radio option No on the presentation Are you using any shipping containers to transport the goods? page"
      )
      PresentationNotificationContainersPage.selectAndContinue("No")

      And("I choose radio Air transport on the presentation How is the transit crossing the border? page")
      PresentationNotificationBorderMeansOfTransportTransitCrossingAtBorderPage.selectAndContinue("Air transport")

      And(
        "I choose radio Registration Number of the Aircraft on the presentation inland mode Which identification do you want to use for this vehicle? page"
      )
      PresentationNotificationActiveMeansOfBorderTransportIdentificationPage.selectAndContinue(
        "Registration Number of the Aircraft"
      )

      And("I enter identification number GB1234567 on What is the identification number for this? page")
      BorderMeansOfTransportIdentificationNumberPage.enterIdentificationNumber("GB1234567")

      And("I select United Kingdom on the active border mode What country is this vehicle registered to? page")
      PresentationNotificationActiveMeansOfBorderTransportCountryPage.selectAndContinue("United Kingdom")

      And("I select Belfast Docks,Unit 2 Block C (XI000142) on Where is the customs office at the border? page")
      BorderMeansOfTransportOfficeOfTransitPage.selectCustomsOffice("Belfast Docks,Unit 2 Block C (XI000142)")

      And("I enter conveyance reference number GB123456123456 on the What is the conveyance reference number? page")
      PresentationNotificationActiveMenasOfBorderConveyanceReferenceNumberPage.enterAndContinue("GB123456123456")

      And("I choose radio option No on the presentation Do you want to add any transport equipment? page")
      PresentationNotificationAddTransportEquipmentPage.selectAndContinue("No")

      Then("I should be on the Presentation Notification Check your answers page")
      ManagedFEPreLodgeCYAPage.loadPage()

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      Then("I should be on the Information sent page")
      PresentationNotificationInformationSentPage.loadPage()

    }

    Scenario(
      "03 'Normal' short journey with security type 0 and location of goods in IE015;  answer 'No' to all optional questions"
    ) {
      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      When("I submit an IE015 Prelodged Departure Declaration With Location Of Goods")
      ApiHelper.insertXML("IE015 Prelodged Departure Declaration With Location Of Goods")

      Then("I submit an IE928 Positive Acknowledgment")
      ApiHelper.insertXML("IE928 Positive Acknowledgment")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View departure declarations")

      And(
        "I click on the Complete pre lodged declaration link for LRN 25GB000246TK0E6WJ1 on the Departure declarations page"
      )
      ManagedFEDepartureDeclarationsPage.openDeparture("Complete pre lodged declaration", "25GB000246TK0E6WJ1")

      And(
        "I click the Continue button on the presentation More information needed to complete pre-lodged declaration page"
      )
      PresentationNotificationMoreInformationPage.continueToNextPage()

      And("I choose radio option No on the presentation Do you want to add a UN LOCODE for the place of loading? page")
      PresentationNotificationPlaceOfLoadingAddUnLocodePage.selectAndContinue("No")

      And("I select United Kingdom on the presentation In which country is the place of loading? page")
      PresentationNotificationPlaceOfLoadingCountryPage.selectAndContinue("United Kingdom")

      And("I enter London on the presentation Where in United Kingdom is the place of loading? page")
      PresentationNotificationPlaceOfLoadingLocationPage.enterAndContinue("London", "United Kingdom")

      And(
        "I choose radio option No on the presentation Are you using any shipping containers to transport the goods? page"
      )
      PresentationNotificationContainersPage.selectAndContinue("No")

      And("I choose radio option No on the presentation Do you want to add any transport equipment? page")
      PresentationNotificationAddTransportEquipmentPage.selectAndContinue("No")

      Then("I should be on the Presentation Notification Check your answers page")
      ManagedFEPreLodgeCYAPage.loadPage()

      And("I submit the Check your answers page")
      GenericCYAPage.submitAnswers()

      Then("I should be on the Information sent page")
      PresentationNotificationInformationSentPage.loadPage()

    }
  }
}
