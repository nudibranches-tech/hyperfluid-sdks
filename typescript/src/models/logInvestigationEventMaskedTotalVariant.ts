// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type MaskedCount, MaskedCountSerializer } from "./maskedCount.js";

export interface LogInvestigationEventMaskedTotalVariant {
  kind: "masked_total";
  masked: MaskedCount;
}

/** Converts `LogInvestigationEventMaskedTotalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationEventMaskedTotalVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationEventMaskedTotalVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "masked"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "masked_total")
          : "masked_total",
      masked: MaskedCountSerializer.parse(json["masked"], decodePath(path, "masked")),
    };
  },

  serialize(value: LogInvestigationEventMaskedTotalVariant): any {
    return {
      ...extraProperties(value, ["kind", "masked"]),
      kind: value.kind ?? "masked_total",
      masked: MaskedCountSerializer.serialize(value.masked),
    };
  },
};
