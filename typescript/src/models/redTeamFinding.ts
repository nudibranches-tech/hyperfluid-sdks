// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type RedTeamFindingConfirmedVariant,
  RedTeamFindingConfirmedVariantSerializer,
} from "./redTeamFindingConfirmedVariant.js";
import {
  type RedTeamFindingNeedsValidationVariant,
  RedTeamFindingNeedsValidationVariantSerializer,
} from "./redTeamFindingNeedsValidationVariant.js";
import {
  type RedTeamFindingRejectedVariant,
  RedTeamFindingRejectedVariantSerializer,
} from "./redTeamFindingRejectedVariant.js";

export interface RedTeamFindingConfirmed extends RedTeamFindingConfirmedVariant {
  verdict: "confirmed";
}
export interface RedTeamFindingNeedsValidation
  extends RedTeamFindingNeedsValidationVariant {
  verdict: "needs_validation";
}
export interface RedTeamFindingRejected extends RedTeamFindingRejectedVariant {
  verdict: "rejected";
}

/** One record of `findings.json`, keyed by its `verdict`. */
export type RedTeamFinding =
  | RedTeamFindingConfirmed
  | RedTeamFindingNeedsValidation
  | RedTeamFindingRejected;

/** Converts `RedTeamFinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingSerializer = {
  parse(json: any, path = "$"): RedTeamFinding {
    decodeObject(json, path);
    switch (json["verdict"]) {
      case "confirmed":
        return {
          ...RedTeamFindingConfirmedVariantSerializer.parse(json, path),
          verdict: "confirmed",
        };
      case "needs_validation":
        return {
          ...RedTeamFindingNeedsValidationVariantSerializer.parse(json, path),
          verdict: "needs_validation",
        };
      case "rejected":
        return {
          ...RedTeamFindingRejectedVariantSerializer.parse(json, path),
          verdict: "rejected",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: RedTeamFinding): any {
    switch (value.verdict) {
      case "confirmed":
        return {
          ...RedTeamFindingConfirmedVariantSerializer.serialize(value),
          verdict: "confirmed",
        };
      case "needs_validation":
        return {
          ...RedTeamFindingNeedsValidationVariantSerializer.serialize(value),
          verdict: "needs_validation",
        };
      case "rejected":
        return {
          ...RedTeamFindingRejectedVariantSerializer.serialize(value),
          verdict: "rejected",
        };
      default:
        return value;
    }
  },
};
