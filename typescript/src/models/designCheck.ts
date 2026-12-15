// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One check over the renders: "Contrast · 1 finding", or not run. */
export interface DesignCheck {
  /** `contrast`, `keyboard`, `tokens`, `translations`, `vocabulary`. */
  check: string;
  findings: number;
  /** The capture ran it: false while nothing was captured (shown "—"). */
  ran: boolean;
}

/** Converts `DesignCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignCheckSerializer = {
  parse(json: any, path = "$"): DesignCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["check", "findings", "ran"]),
      check: decodeString(json["check"], path, "check"),
      findings: decodeInteger(json["findings"], path, "findings"),
      ran: decodeBoolean(json["ran"], path, "ran"),
    };
  },

  serialize(value: DesignCheck): any {
    return {
      ...extraProperties(value, ["check", "findings", "ran"]),
      check: value.check,
      findings: value.findings,
      ran: value.ran,
    };
  },
};
