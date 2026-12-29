// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type EgressModeDto, EgressModeDtoSerializer } from "./egressModeDto.js";

export interface EgressModeResponse {
  tenantMode: EgressModeDto | (string & {});
}

/** Converts `EgressModeResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressModeResponseSerializer = {
  parse(json: any, path = "$"): EgressModeResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["tenant_mode"]),
      tenantMode: EgressModeDtoSerializer.parse(
        json["tenant_mode"],
        decodePath(path, "tenant_mode")
      ),
    };
  },

  serialize(value: EgressModeResponse): any {
    return {
      ...extraProperties(value, ["tenantMode"]),
      tenant_mode: EgressModeDtoSerializer.serialize(value.tenantMode),
    };
  },
};
