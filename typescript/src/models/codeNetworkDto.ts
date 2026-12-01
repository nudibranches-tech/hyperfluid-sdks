// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CodeNetworkAccessDto,
  CodeNetworkAccessDtoSerializer,
} from "./codeNetworkAccessDto.js";

export interface CodeNetworkDto {
  access?: CodeNetworkAccessDto | null | undefined;
  allowedDomains?: string[] | undefined;
  /** `limited` only; absent = on. */
  packageManagers?: boolean | null | undefined;
}

/** Converts `CodeNetworkDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeNetworkDtoSerializer = {
  parse(json: any, path = "$"): CodeNetworkDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access", "allowed_domains", "package_managers"]),
      access:
        json["access"] != null
          ? CodeNetworkAccessDtoSerializer.parse(
              json["access"],
              decodePath(path, "access")
            )
          : json["access"],
      allowedDomains:
        json["allowed_domains"] != null
          ? decodeList(
              json["allowed_domains"],
              path,
              "allowed_domains",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      packageManagers:
        json["package_managers"] != null
          ? decodeBoolean(json["package_managers"], path, "package_managers")
          : json["package_managers"],
    };
  },

  serialize(value: CodeNetworkDto): any {
    return {
      ...extraProperties(value, ["access", "allowedDomains", "packageManagers"]),
      access:
        value.access != null
          ? CodeNetworkAccessDtoSerializer.serialize(value.access)
          : value.access,
      allowed_domains: value.allowedDomains,
      package_managers: value.packageManagers,
    };
  },
};
