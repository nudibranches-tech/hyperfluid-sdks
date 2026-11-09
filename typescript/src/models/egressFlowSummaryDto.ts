// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EgressDestinationKindDto,
  EgressDestinationKindDtoSerializer,
} from "./egressDestinationKindDto.js";
import { type EgressVerdictDto, EgressVerdictDtoSerializer } from "./egressVerdictDto.js";
/** One aggregated (destination, verdict, port) row. */
export interface EgressFlowSummaryDto {
  count: number;
  destination: string;
  kind: EgressDestinationKindDto | (string & {});
  lastSeen: Date;
  /**
   * Destination port shared by every flow counted in this row — the same
   * host on two ports is two rows. `null` when the L4 protocol was neither
   * TCP nor UDP.
   */
  port?: number | null | undefined;
  verdict: EgressVerdictDto | (string & {});
}

/** Converts `EgressFlowSummaryDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressFlowSummaryDtoSerializer = {
  parse(json: any, path = "$"): EgressFlowSummaryDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "count",
        "destination",
        "kind",
        "last_seen",
        "port",
        "verdict",
      ]),
      count: decodeInteger(json["count"], path, "count"),
      destination: decodeString(json["destination"], path, "destination"),
      kind: EgressDestinationKindDtoSerializer.parse(
        json["kind"],
        decodePath(path, "kind")
      ),
      lastSeen: decodeDateTime(json["last_seen"], path, "last_seen"),
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      verdict: EgressVerdictDtoSerializer.parse(
        json["verdict"],
        decodePath(path, "verdict")
      ),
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
