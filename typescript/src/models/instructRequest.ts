// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type InstructScope, InstructScopeSerializer } from "./instructScope.js";
import { type InstructTarget, InstructTargetSerializer } from "./instructTarget.js";
import { type ProposalKind, ProposalKindSerializer } from "./proposalKind.js";
/** "Tell the Builder what to change". */
export interface InstructRequest {
  kind?: ProposalKind | null | undefined;
  scope?: InstructScope | null | undefined;
  target?: InstructTarget | null | undefined;
  text: string;
}

/** Converts `InstructRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructRequestSerializer = {
  parse(json: any, path = "$"): InstructRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "scope", "target", "text"]),
      kind:
        json["kind"] != null
          ? ProposalKindSerializer.parse(json["kind"], decodePath(path, "kind"))
          : json["kind"],
      scope:
        json["scope"] != null
          ? InstructScopeSerializer.parse(json["scope"], decodePath(path, "scope"))
          : json["scope"],
      target:
        json["target"] != null
          ? InstructTargetSerializer.parse(json["target"], decodePath(path, "target"))
          : json["target"],
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: InstructRequest): any {
    return {
      ...extraProperties(value, ["kind", "scope", "target", "text"]),
      kind:
        value.kind != null ? ProposalKindSerializer.serialize(value.kind) : value.kind,
      scope:
        value.scope != null
          ? InstructScopeSerializer.serialize(value.scope)
          : value.scope,
      target:
        value.target != null
          ? InstructTargetSerializer.serialize(value.target)
          : value.target,
      text: value.text,
    };
  },
};
