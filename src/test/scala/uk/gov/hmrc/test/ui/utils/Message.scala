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

package uk.gov.hmrc.test.ui.utils

import play.api.libs.json.__
import play.api.libs.ws.StandaloneWSResponse

sealed trait Message {
  val endpoint: String

  def updateIds(response: StandaloneWSResponse): Unit = ()
}

object Message {

  def apply(value: String): Message = value match {
    case "IE007" => IE007
    case "IE015" => IE015
    case "IE014" => IE014(World.departureId)
    case "IE028" => IE028(World.departureId)
    case "IE029" => IE029(World.departureId)
    case "IE928" => IE928(World.departureId)
    case "IE060" => IE060(World.departureId)
    case "IE056" => IE056(World.departureId)
    case "IE022" => IE022(World.departureId)
    case "IE035" => IE035(World.departureId)
    case "IE051" => IE051(World.departureId)
    case "IE057" => IE057(World.arrivalId)
    case "IE043" => IE043(World.arrivalId)
    case "IE044" => IE044(World.arrivalId)
    case "IE013" => IE013(World.departureId)
    case "IE004" => IE004(World.departureId)
    case "IE055" => IE055(World.departureId)
    case "IE170" => IE170(World.departureId)
    case _       => throw new RuntimeException(s"$value not recognised")
  }

}

sealed trait OutboundMessage extends Message with JsonHelper

sealed trait DepartureInboundMessage extends Message {
  val departureId: String
  override val endpoint: String = s"$departureId/departure-inbound"
}

sealed trait ArrivalInboundMessage extends Message {
  val arrivalId: String
  override val endpoint: String = s"$arrivalId/arrival-inbound"
}

case object IE007 extends OutboundMessage {
  override val endpoint: String = "arrival-outbound"

  override def updateIds(response: StandaloneWSResponse): Unit =
    World.arrivalId = response.pick(__ \ "arrivalId")

}

case object IE015 extends OutboundMessage {
  override val endpoint: String = "departure-outbound"

  override def updateIds(response: StandaloneWSResponse): Unit =
    World.departureId = response.pick(__ \ "departureId")

}

case class IE014(departureId: String) extends Message {
  override val endpoint: String = s"$departureId/departure-outbound-message"
}

case class IE170(departureId: String) extends Message {
  override val endpoint: String = s"$departureId/departure-outbound-message"
}

case class IE060(departureId: String) extends DepartureInboundMessage
case class IE056(departureId: String) extends DepartureInboundMessage
case class IE035(departureId: String) extends DepartureInboundMessage
case class IE051(departureId: String) extends DepartureInboundMessage
case class IE028(departureId: String) extends DepartureInboundMessage
case class IE029(departureId: String) extends DepartureInboundMessage
case class IE928(departureId: String) extends DepartureInboundMessage
case class IE013(departureId: String) extends DepartureInboundMessage
case class IE004(departureId: String) extends DepartureInboundMessage
case class IE055(departureId: String) extends DepartureInboundMessage
case class IE022(departureId: String) extends DepartureInboundMessage

case class IE057(arrivalId: String) extends ArrivalInboundMessage
case class IE043(arrivalId: String) extends ArrivalInboundMessage
case class IE044(arrivalId: String) extends ArrivalInboundMessage
