/*
 * Copyright 2023 HM Revenue & Customs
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

package specpage

import specpage.CommonPages.*

object ManagedFEArrivalNotificationsPage extends StringPage {

  override def title(args: String*): String = "Arrival notifications"

  def selectAction(link: String): this.type = {
    link match {
      case "Make an arrival notification"   => clickById("make-arrival-notification")
      case "Go to manage transit movements" => clickById("go-to-manage-transit-movements")
      case "View all movements"             => clickById("go-to-view-all-movements")
    }
    this
  }

  def selectArrivalAction(linkText: String, mrn: String): Unit = {
    val id = s"${linkText.replace(" ", "-")}-$mrn"
    clickById(id)
  }

  def openArrival(linkText: String, mrn: String): Unit =
    loadPage()
      .selectArrivalAction(linkText, mrn)

  def followLink(link: String): Unit =
    loadPage()
      .selectAction(link)

  def search(searchString: String): Unit =
    loadPage()
      .fillInput(searchString)
      .clickById("submit")

  def checkContent(content: String): Unit =
    loadPage()
      .checkForContent(content)

}
