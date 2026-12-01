// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CodePrincipalKindDto,
  CodePrincipalKindDtoSerializer,
} from "./codePrincipalKindDto.js";
/** A principal: a member named by email, or a service account by its name. */
export interface CodeOwnerDto {
  /** What the UI shows; absent when the console could not resolve it. */
  displayName?: string | null | undefined;
  kind: CodePrincipalKindDto | (string & {});
  /** The member's email, or the service account's name. */
  name: string;
}

/** Converts `CodeOwnerDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeOwnerDtoSerializer = {
  parse(json: any, path = "$"): CodeOwnerDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display_name", "kind", "name"]),
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      kind: CodePrincipalKindDtoSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CodeOwnerDto): any {
    return {
      ...extraProperties(value, ["displayName", "kind", "name"]),
      display_name: value.displayName,
      kind: CodePrincipalKindDtoSerializer.serialize(value.kind),
      name: value.name,
    };
  },
};
