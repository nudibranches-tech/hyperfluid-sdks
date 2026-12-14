// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
import { type SpecRole, SpecRoleSerializer } from "./specRole.js";
/** A Role of the product: who uses it and what they come to do. `role` is absent for a remove. */
export interface DraftEventRoleVariant {
  id: string;
  op: EditOp | (string & {});
  role?: SpecRole | null | undefined;
  type: "role";
}

/** Converts `DraftEventRoleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventRoleVariantSerializer = {
  parse(json: any, path = "$"): DraftEventRoleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "op", "role", "type"]),
      id: decodeString(json["id"], path, "id"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      role:
        json["role"] != null
          ? SpecRoleSerializer.parse(json["role"], decodePath(path, "role"))
          : json["role"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "role")
          : "role",
    };
  },

  serialize(value: DraftEventRoleVariant): any {
    return {
      ...extraProperties(value, ["id", "op", "role", "type"]),
      id: value.id,
      op: EditOpSerializer.serialize(value.op),
      role: value.role != null ? SpecRoleSerializer.serialize(value.role) : value.role,
      type: value.type ?? "role",
    };
  },
};
