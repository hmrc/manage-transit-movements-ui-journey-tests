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

import specpage.UnloadingFEIsRevisedUnloadingProcedurePage
import specpage.CommonPages.AuthorityWizardPage
import specpage.ManageTransitMovementsPage
import uk.gov.hmrc.test.ui.utils.ApiHelper
import specpage.CommonPages.CommonPage
import specpage.ManagedFEArrivalNotificationsPage
import specpage.ManagedFEReviewNotificationErrorsPage
import specpage.ManagedFEReviewUnloadingRemarksErrorsPage
import org.scalatest.GivenWhenThen

class ManageTransitMovementsArrivalsP6Spec extends BaseSpec with GivenWhenThen {

  Feature("Manage transit movements frontend tests for Arrivals") {

    Scenario("01 - Trader is able to view and make unloading remarks") {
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

      Then("I should be on the Do you want to use the revised unloading procedure? page")
      UnloadingFEIsRevisedUnloadingProcedurePage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("02 - Trader is able to view unloading remarks for all errors") {
      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      When("I submit an Phase6 IE007 Arrival Notification")
      ApiHelper.insertXML("Phase6 IE007 Arrival Notification")

      And("I submit an IE043 Unloading Permission With Seals")
      ApiHelper.insertXML("IE043 Unloading Permission With Seals")

      And("I submit an IE044 Unloading Remarks Notification With Seals")
      ApiHelper.insertXML("IE044 Unloading Remarks Notification With Seals")

      And("I submit an IE057 Unloading Remarks Rejection")
      ApiHelper.insertXML("IE057 Unloading Remarks Rejection")

      When("I click on the View arrival notifications link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View arrival notifications")

      Then("I should be on the Arrival notifications page")
      ManagedFEArrivalNotificationsPage.loadPage()

      And("I click on the View errors link for MRN 25GB000246TK0E6WJ1 on the Arrival notifications page")
      ManagedFEArrivalNotificationsPage.openArrival("View errors", "25GB000246TK0E6WJ1")

      Then("I should be on the Review unloading remarks errors page")
      ManagedFEReviewUnloadingRemarksErrorsPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }

    Scenario("03 - Trader is able to view arrival notification rejections for all errors") {
      Given("I login with ID 1234567890")
      AuthorityWizardPage.loginAs("1234567890")

      When("I submit an Phase6 IE007 Arrival Notification")
      ApiHelper.insertXML("Phase6 IE007 Arrival Notification")

      And("I submit an IE057 Arrival Notification Rejection")
      ApiHelper.insertXML("IE057 Arrival Notification Rejection")

      When("I click on the View arrival notifications link on the Manage your transit movements page")
      ManageTransitMovementsPage.followLink("View arrival notifications")

      Then("I should be on the Arrival notifications page")
      ManagedFEArrivalNotificationsPage.loadPage()

      And("I click on the View errors link for MRN 25GB000246TK0E6WJ1 on the Arrival notifications page")
      ManagedFEArrivalNotificationsPage.openArrival("View errors", "25GB000246TK0E6WJ1")

      Then("I should be on the Review notification errors page")
      ManagedFEReviewNotificationErrorsPage.loadPage()

      And("I sign out")
      CommonPage.signOut()

    }
  }

}
