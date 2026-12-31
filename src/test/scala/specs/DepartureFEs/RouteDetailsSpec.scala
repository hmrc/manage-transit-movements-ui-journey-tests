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
import specpage.Departures.RouteDetails.Routing.AddSpecificCircumstanceIndicatorPage
import specpage.Departures.RouteDetails.Routing.BindingItineraryPage
import specpage.Departures.RouteDetails.Routing.CountryOfDestinationPage
import specpage.Departures.RouteDetails.Routing.OfficeOfDestinationPage
import specpage.Departures.RouteDetails.Routing.SpecificCircumstanceIndicatorPage
import specpage.Departures.RouteDetails.Routing.TransitRouteAddAnotherCountryPage
import specpage.Departures.RouteDetails.Routing.TransitRouteAddCountryPage
import specpage.Departures.RouteDetails.Routing.TransitRouteCountryPage
import specpage.Departures.RouteDetails.Routing.TransitRouteRemoveCountryPage
import specpage.Departures.RouteDetails.Transit.AddAnotherOfficeOfTransitPage
import specpage.Departures.RouteDetails.Transit.ConfirmRemoveOfficeOfTransitPage
import specpage.Departures.RouteDetails.Transit.NoTransitOfficesPage
import specpage.Departures.RouteDetails.Transit.OfficeOfTransitAddEtaPage
import specpage.Departures.RouteDetails.Transit.OfficeOfTransitCountryPage
import specpage.Departures.RouteDetails.Transit.OfficeOfTransitEtaPage
import specpage.Departures.RouteDetails.Transit.OfficeOfTransitPage
import specpage.CommonPages.AuthorityWizardPage
import specpage.Departures.RouteDetails.Exit.AddAnotherOfficeOfExitPage
import specpage.Departures.RouteDetails.Exit.AddCustomsOfficeOfExitPage
import specpage.Departures.RouteDetails.Exit.ConfirmRemoveOfficeOfExitPage
import specpage.Departures.RouteDetails.Exit.OfficeOfExitCountryPage
import specpage.Departures.RouteDetails.Exit.OfficeOfExitPage
import specpage.Departures.RouteDetails.LocationOfGoods.AddLocationOfGoodsPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAddContactPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAddIdentificationPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAdditionalIdentifierPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsAuthorisationNumberPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsContactPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsContactTelephoneNumberPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsCustomsOfficeIdentificationPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsIdentificationPage
import specpage.Departures.RouteDetails.LocationOfGoods.LocationOfGoodsTypePage
import specpage.Departures.RouteDetails.PlaceOfLoading.AddPlaceOfLoading
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingAddExtraInformationPage
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingAddUnLocodePage
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingCountryPage
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingLocationPage
import specpage.Departures.RouteDetails.PlaceOfLoading.PlaceOfLoadingUnLocodePage
import specpage.Departures.RouteDetails.PlaceOfUnloading.AddPlaceOfUnloadingPage
import specpage.Departures.RouteDetails.PlaceOfUnloading.PlaceOfUnloadingAddExtraInformationPage
import specpage.Departures.RouteDetails.PlaceOfUnloading.PlaceOfUnloadingAddUnLocodePage
import specpage.Departures.RouteDetails.PlaceOfUnloading.PlaceOfUnloadingCountryPage
import specpage.Departures.RouteDetails.PlaceOfUnloading.PlaceOfUnloadingLocationPage
import specpage.Departures.RouteDetails.PlaceOfUnloading.PlaceOfUnloadingUnLocodePage
import specpage.ManageTransitMovementsPage
import uk.gov.hmrc.test.ui.utils.CacheHelper
import specpage.ManagedFEDraftDepartureDelcarationsPage
import specpage.CommonPages.CYAPage
import specpage.CommonPages.CommonPage
import specs.BaseSpec
import org.scalatest.GivenWhenThen

class RouteDetailsSpec extends BaseSpec with GivenWhenThen {

  Feature("Route details Journey") {

    Scenario("01 Great Britain office of departure") {

      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      And("The user has submitted RouteDetailsGB.json for LRN 1234567890RDGB and EORI Number 1234567890")
      CacheHelper.submitDepartureAnswers("routeDetailsGB.json", "1234567890RDGB", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And(
        "I click on the link for LRN 1234567890RDGB on the Draft Departure declarations page"
      )
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890RDGB")
      And("I click on the Add route details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add route details")

      // Specific Circumstance Indicator
      And("I choose radio option Yes on the 'Do you want to add a specific circumstance indicator?' page")
      AddSpecificCircumstanceIndicatorPage.selectAndContinue("Yes")
      And(
        "I choose radio option A20 - Express consignments in the context of exit summary declarations on the 'Which specific circumstance indicator do you want to add?' page"
      )
      SpecificCircumstanceIndicatorPage.selectAndContinue(
        "A20 - Express consignments in the context of exit summary declarations"
      )

      // Transit Route
      And("I select Italy on the 'What country is the office of destination in?' page")
      CountryOfDestinationPage.selectAndContinue("Italy")
      And("I select IT on the 'Where in Italy is the office of destination?' page")
      OfficeOfDestinationPage.selectAndContinue("IT", "Italy")

      // Binding Itinerary
      And("I choose radio option Yes on the 'Are you using a binding itinerary?' page")
      BindingItineraryPage.selectAndContinue("Yes")

      // Country of Routing - Adding and Removing a Transit Country
      And("I select Serbia - XS on the 'Which country do you want to add to the transit route?' page")
      TransitRouteCountryPage.selectAndContinue("Serbia - XS")

      And("I choose radio option No on the 'You have added 1 country to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("No", "1")

      And("I submit on the Check your answers section Transit route page")
      CYAPage.submitAnswers("Transit route")

      And("I choose to click on transit route summary page link on the 'No offices of transit' page")
      NoTransitOfficesPage.followLink("transit route summary page")

      And(
        "I choose to click on Add or remove transit route countries link on the Check your answers section Transit route page"
      )
      CYAPage.followLink("Add or remove transit route countries", "Transit route")

      And("I choose radio option Yes on the 'You have added 1 country to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("Yes", "1")

      And("I select Germany on the 'Which country do you want to add to the transit route?' page")
      TransitRouteCountryPage.selectAndContinue("Germany")

      And("I choose radio option Yes on the 'You have added 2 countries to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("Yes", "2")

      And("I select France on the 'Which country do you want to add to the transit route?' page")
      TransitRouteCountryPage.selectAndContinue("France")

      And("And I choose radio option Yes on the 'You have added 3 countries to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("Yes", "3")

      And("I select Andorra on the 'Which country do you want to add to the transit route?' page")
      TransitRouteCountryPage.selectAndContinue("Andorra")

      And("I choose to click on the Remove link on the 'You have added 4 countries to the transit route' page")
      TransitRouteAddAnotherCountryPage.followLink("Remove", "4")

      And(
        "I choose radio option Yes on the 'Are you sure you want to remove this country from the transit route?' page"
      )
      TransitRouteRemoveCountryPage.selectAndContinue("Yes")

      And("I choose radio option Yes on the 'You have added 3 countries to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("Yes", "3")

      And("I select Serbia on the 'Which country do you want to add to the transit route?' page")
      TransitRouteCountryPage.selectAndContinue("Serbia")

      And("I choose radio option No on the 'You have added 4 countries to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("No", "4")

      And("I submit on the Check your answers section Transit route page")
      CYAPage.submitAnswers("Transit route")

      // Office of Transit

      And("I select Andorra on the 'Which country is the office of transit in?' page")
      OfficeOfTransitCountryPage.selectAndContinue("Andorra")
      And(
        "I select CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001) on the 'Where in Andorra is the office of transit?' page"
      )
      OfficeOfTransitPage.selectAndContinue("CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001)", "Andorra")
      And(
        "I choose radio option Yes on the 'Do you want to add a time of arrival in CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001)?' page"
      )
      OfficeOfTransitAddEtaPage.selectAndContinue("Yes", "CUSTOMS OFFICE SANT JULIÀ DE LÒRIA (AD000001)")
      And(
        "I choose fill in the date and time on the 'When do you expect the transit to arrive in CUSTOMS OFFICE SANT JULIÀ DE LÒRIA, Andorra?' page"
      )
      OfficeOfTransitEtaPage.enterDate("CUSTOMS OFFICE SANT JULIÀ DE LÒRIA", "Andorra")

      And("I submit on the Check your answers section Office of transit page")
      CYAPage.submitAnswers("Office of transit")

      And("I choose radio option Yes on the 'You have added 1 office of transit' page")
      AddAnotherOfficeOfTransitPage.selectAndContinue("Yes", "1")

      And("I select France on the 'Which country is the office of transit in?' page")
      OfficeOfTransitCountryPage.selectAndContinue("France")

      And("I select Bastia port (FR000380) on the 'Where in France is the office of transit?' page")
      OfficeOfTransitPage.selectAndContinue("Bastia port (FR000380)", "France")

      And("I choose radio option No on the 'Do you want to add a time of arrival in Bastia port (FR000380)?' page")
      OfficeOfTransitAddEtaPage.selectAndContinue("No", "Bastia port (FR000380)")

      And("I submit on the Check your answers section Office of transit page")
      CYAPage.submitAnswers("Office of transit")

      And("I choose to click on the Remove link on the 'You have added 2 offices of transit' page")
      AddAnotherOfficeOfTransitPage.followLink("Remove", "2")

      And("I choose radio option Yes on the 'Are you sure you want to remove this office of transit?' page")
      ConfirmRemoveOfficeOfTransitPage.selectAndContinue("Yes")

      And("I choose radio option Yes on the 'You have added 1 office of transit' page")
      AddAnotherOfficeOfTransitPage.selectAndContinue("Yes", "1")

      And("I select Germany on the 'Which country is the office of transit in?' page")
      OfficeOfTransitCountryPage.selectAndContinue("Germany")

      And("I select Brake (DE005301) on the 'Where in Germany is the office of transit?' page")
      OfficeOfTransitPage.selectAndContinue("Brake (DE005301)", "Germany")

      And("I choose radio option No on the 'Do you want to add a time of arrival in Brake (DE005301)?' page")
      OfficeOfTransitAddEtaPage.selectAndContinue("No", "Brake (DE005301)")

      And("I submit on the Check your answers section Office of transit page")
      CYAPage.submitAnswers("Office of transit")

      And("I choose radio option Yes on the 'You have added 2 offices of transit' page")
      AddAnotherOfficeOfTransitPage.selectAndContinue("Yes", "2")

      And("I select Serbia on the 'Which country is the office of transit in?' page")
      OfficeOfTransitCountryPage.selectAndContinue("Serbia")

      And("I select CI GRADINA (RS013277) on the 'Where in Serbia is the office of transit?' page")
      OfficeOfTransitPage.selectAndContinue("CI GRADINA (RS013277)", "Serbia")

      And("I choose radio option No on the 'Do you want to add a time of arrival in CI GRADINA (RS013277)?' page")
      OfficeOfTransitAddEtaPage.selectAndContinue("No", "CI GRADINA (RS013277)")

      And("I submit on the Check your answers section Office of transit page")
      CYAPage.submitAnswers("Office of transit")

      And("I choose radio option No on the 'You have added 3 offices of transit' page")
      AddAnotherOfficeOfTransitPage.selectAndContinue("No", "3")

      // Office of Exit

      And("I choose radio option Yes on the 'Do you want to add a customs office of exit?' page")
      AddCustomsOfficeOfExitPage.selectAndContinue("Yes")

      And("I select France on the 'In which country is the office of exit for transit?' page")
      OfficeOfExitCountryPage.selectAndContinue("France")

      And("I select Dijon bureau (FR001170) on the 'Where in France is the office of exit for transit?' page")
      OfficeOfExitPage.selectAndContinue("Dijon bureau (FR001170)", "France")

      And("I submit on the Check your answers section Office of exit for transit page")
      CYAPage.submitAnswers("Office of exit for transit")

      And("I choose radio option Yes on the 'You have added 1 office of exit for transit' page")
      AddAnotherOfficeOfExitPage.selectAndContinue("Yes", "1")

      And("I select France on the 'In which country is the office of exit for transit?' page")
      OfficeOfExitCountryPage.selectAndContinue("France")

      And("I select Brest bureau (FR000690) on the 'Where in France is the office of exit for transit?' page")
      OfficeOfExitPage.selectAndContinue("Brest bureau (FR000690)", "France")

      And("I submit on the Check your answers section Office of exit for transit page")
      CYAPage.submitAnswers("Office of exit for transit")

      And("I choose to click on the Remove link on the 'You have added 2 offices of exit for transit' page")
      AddAnotherOfficeOfExitPage.followLink("Remove", "2")

      And("I choose radio option Yes on the 'Are you sure you want to remove this office of exit for transit?' page")
      ConfirmRemoveOfficeOfExitPage.selectAndContinue("Yes")

      And("I choose radio option No on the 'You have added 1 office of exit for transit' page")
      AddAnotherOfficeOfExitPage.selectAndContinue("No", "1")

      // Location of Goods

      And("I enter 1234567890 on the 'What is the authorisation number for the location of goods?' page")
      LocationOfGoodsAuthorisationNumberPage.enterAndContinue("1234567890")

      And(
        "I choose radio option Yes on the 'Do you want to add an additional identifier for the location of goods?' page"
      )
      LocationOfGoodsAddIdentificationPage.selectAndContinue("Yes")

      And("I enter x9x9 on the 'What is the additional identifier for the location of goods?' page")
      LocationOfGoodsAdditionalIdentifierPage.enterAndContinue("x9x9")

      And("I choose radio option Yes on the 'Do you want to add a contact for the location of goods?' page")
      LocationOfGoodsAddContactPage.selectAndContinue("Yes")

      And("I enter Locator Joe on the 'Who is the contact for the location of goods?' page")
      LocationOfGoodsContactPage.enterAndContinue("Locator Joe")

      And("I enter +432 1212 1212 on the 'What is the phone number for the location of goods’ contact?' page")
      LocationOfGoodsContactTelephoneNumberPage.enterAndContinue("+432 1212 1212")

      And("I submit on the Check your answers section Location of goods page")
      CYAPage.submitAnswers("Location of goods")

      // PLace of Loading/Unloading UNLOCODE

      And("I choose radio option Yes on the 'Do you want to add a UN LOCODE for the place of loading?' page")
      PlaceOfLoadingAddUnLocodePage.selectAndContinue("Yes")

      And("I enter AEFAT on the 'What is the UN LOCODE for the place of loading?' page")
      PlaceOfLoadingUnLocodePage.enterAndContinue("AEFAT")

      And("I choose radio option Yes on the 'Do you want to add extra information for the place of loading?' page")
      PlaceOfLoadingAddExtraInformationPage.selectAndContinue("Yes")

      And("I select United Kingdom on the 'In which country is the place of loading?' page")
      PlaceOfLoadingCountryPage.selectAndContinue("United Kingdom")

      And("I enter London on the 'Where in United Kingdom is the place of loading?' page")
      PlaceOfLoadingLocationPage.enterAndContinue("London", "United Kingdom")

      And("I choose radio option Yes on the 'Do you want to add a place of unloading?' page")
      AddPlaceOfUnloadingPage.selectAndContinue("Yes")

      And("I choose radio option Yes on the 'Do you want to add a UN LOCODE for the place of unloading?' page")
      PlaceOfUnloadingAddUnLocodePage.selectAndContinue("Yes")

      And("I enter DEAAL on the 'What is the UN LOCODE for the place of unloading?' page")
      PlaceOfUnloadingUnLocodePage.enterAndContinue("DEAAL")

      And("I choose radio option Yes on the 'Do you want to add extra information for the place of unloading?' page")
      PlaceOfUnloadingAddExtraInformationPage.selectAndContinue("Yes")

      And("I select Italy on the 'Which country is the place of unloading in?' page")
      PlaceOfUnloadingCountryPage.selectAndContinue("Italy")

      And("I enter Milano on the 'Where in Italy is the place of unloading?' page")
      PlaceOfUnloadingLocationPage.enterAndContinue("Milano", "Italy")

      And("I submit on the Check your answers section Places of loading and unloading page")
      CYAPage.submitAnswers("Places of loading and unloading")

      And("I submit on the Check your answers section Route details page")
      CYAPage.submitAnswers("Route details")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for route details on the Declaration summary page")
      DeclarationSummaryPage.checkStatus("route details", "Completed")

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("02 Northern Ireland office of departure") {

      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      And("The user has submitted RouteDetailsXI.json for LRN 1234567890RDXI and EORI Number 1234567890")
      CacheHelper.submitDepartureAnswers("routeDetailsXI.json", "1234567890RDXI", "1234567890")

      And("I refresh the page")
      CommonPage.refreshPage()

      And("I click on the View draft departure declarations link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View draft departure declarations")

      And("I click on the link for LRN 1234567890RDXI on the Draft Departure declarations page")
      ManagedFEDraftDepartureDelcarationsPage.followDraftLink("1234567890RDXI")

      And("I click on the Add route details link on the Declaration summary page")
      DeclarationSummaryPage.openSection("Add route details")

      // Transit Route
      And("I select Italy on the 'What country is the office of destination in?' page")
      CountryOfDestinationPage.selectAndContinue("Italy")
      And("I select Bari on the 'Where in Italy is the office of destination?' page")
      OfficeOfDestinationPage.selectAndContinue("Bari", "Italy")

      // Binding Itinerary
      And("I choose radio option No on the 'Are you using a binding itinerary?' page")
      BindingItineraryPage.selectAndContinue("No")

      // Country of Routing
      And("And I choose radio option Yes on the 'Do you want to add a country to the transit route?' page")
      TransitRouteAddCountryPage.selectAndContinue("Yes")
      And("I select Andorra on the 'Which country do you want to add to the transit route?' page")
      TransitRouteCountryPage.selectAndContinue("Andorra")
      And("And I choose radio option Yes on the 'You have added 1 country to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("Yes", "1")
      And("I select Argentina on the 'Which country do you want to add to the transit route?' page")
      TransitRouteCountryPage.selectAndContinue("Argentina")
      And("And I choose radio option No on the 'You have added 2 countries to the transit route' page")
      TransitRouteAddAnotherCountryPage.selectAndContinue("No", "2")
      And("I submit on the Check your answers section Transit route page")
      CYAPage.submitAnswers("Transit route")

      // Location of Goods
      And("I choose radio option Yes on the 'Do you want to add a location of goods?' page")
      AddLocationOfGoodsPage.selectAndContinue("Yes")
      And("I choose radio option Designated location on the 'Which type of location is it?' page")
      LocationOfGoodsTypePage.selectAndContinue("Designated location")
      And(
        "I choose radio option Customs office identifier on the 'How do you want to identify the location of goods?' page"
      )
      LocationOfGoodsIdentificationPage.selectAndContinue("Customs office identifier")
      And("I select XI on the departure location of goods customs office identification page")
      LocationOfGoodsCustomsOfficeIdentificationPage.selectAndContinue("XI")
      And("I submit on the Check your answers section Location of goods page")
      CYAPage.submitAnswers("Location of goods")

      // Place of loading
      And("I choose radio option Yes on the 'Do you want to add a place of loading?' page")
      AddPlaceOfLoading.selectAndContinue("Yes")

      And("I choose radio option No on the 'Do you want to add a UN LOCODE for the place of loading?' page")
      PlaceOfLoadingAddUnLocodePage.selectAndContinue("No")

      And("I select United Kingdom on the 'In which country is the place of loading?' page")
      PlaceOfLoadingCountryPage.selectAndContinue("United Kingdom")

      And("I enter London on the 'Where in United Kingdom is the place of loading?' page")
      PlaceOfLoadingLocationPage.enterAndContinue("London", "United Kingdom")

      And("I submit on the Check your answers section Places of loading and unloading page")
      CYAPage.submitAnswers("Places of loading and unloading")

      And("I submit on the Check your answers section Route details page")
      CYAPage.submitAnswers("Route details")

      Then("I should be on the Declaration summary page")
      DeclarationSummaryPage.loadPage()

      And("I should see Completed status for route details on the Declaration summary page")
      DeclarationSummaryPage.checkStatus("route details", "Completed")

      And("I sign out")
      CommonPage.signOut()
    }
  }

}
