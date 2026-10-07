// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type EgressDestinationKindDto,
  EgressDestinationKindDtoSerializer,
} from "./egressDestinationKindDto.js";
import { type EgressVerdictDto, EgressVerdictDtoSerializer } from "./egressVerdictDto.js";
/** One aggregated (destination, verdict, port) row. */
export interface EgressFlowSummaryDto {
  count: number;
  destination: string;
  kind: EgressDestinationKindDto;
  lastSeen: Date;
  /**
   * Destination port shared by every flow counted in this row — the same
   * host on two ports is two rows. `null` when the L4 protocol was neither
   * TCP nor UDP.
   */
  port?: number | null | undefined;
  verdict: EgressVerdictDto;
}

/** Converts `EgressFlowSummaryDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressFlowSummaryDtoSerializer = {
  parse(json: any): EgressFlowSummaryDto {
    return {
      ...extraProperties(json, [
        "count",
        "destination",
        "kind",
        "last_seen",
        "port",
        "verdict",
      ]),
      count: json["count"],
      destination: json["destination"],
      kind: EgressDestinationKindDtoSerializer.parse(json["kind"]),
      lastSeen: parseDateTime(json["last_seen"]),
      port: json["port"],
      verdict: EgressVerdictDtoSerializer.parse(json["verdict"]),
    };
  },

  serialize(value: EgressFlowSummaryDto): any {
    return {
      ...extraProperties(value, [
        "count",
        "destination",
        "kind",
        "lastSeen",
        "port",
        "verdict",
      ]),
      count: value.count,
      destination: value.destination,
      kind: EgressDestinationKindDtoSerializer.serialize(value.kind),
      last_seen: value.lastSeen,
      port: value.port,
      verdict: EgressVerdictDtoSerializer.serialize(value.verdict),
    };
  },
};
