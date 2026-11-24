// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeChange, CodeChangeSerializer } from "./codeChange.js";

export interface Remediation {
  codeChanges?: CodeChange[] | null | undefined;
  strategy: string;
}

/** Converts `Remediation` values from (`parse`) and to (`serialize`) their JSON form. */
export const RemediationSerializer = {
  parse(json: any, path = "$"): Remediation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code_changes", "strategy"]),
      codeChanges:
        json["code_changes"] != null
          ? decodeList(
              json["code_changes"],
              path,
              "code_changes",
              (item: any, p: string, i: number) =>
                CodeChangeSerializer.parse(item, decodePath(p, i))
            )
          : json["code_changes"],
      strategy: decodeString(json["strategy"], path, "strategy"),
    };
  },

  serialize(value: Remediation): any {
    return {
      ...extraProperties(value, ["codeChanges", "strategy"]),
      code_changes:
        value.codeChanges != null
          ? value.codeChanges.map((item: any) => CodeChangeSerializer.serialize(item))
          : value.codeChanges,
      strategy: value.strategy,
    };
  },
};
