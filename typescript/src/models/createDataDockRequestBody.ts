// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DataDockKindRequest,
  DataDockKindRequestSerializer,
} from "./dataDockKindRequest.js";

export interface CreateDataDockRequestBody {
  connectionKind: DataDockKindRequest;
  harborId: string;
  name: string;
  slug: string;
}

/** Converts `CreateDataDockRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDataDockRequestBodySerializer = {
  parse(json: any, path = "$"): CreateDataDockRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["connection_kind", "harbor_id", "name", "slug"]),
      connectionKind: DataDockKindRequestSerializer.parse(
        json["connection_kind"],
        decodePath(path, "connection_kind")
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: CreateDataDockRequestBody): any {
    return {
      ...extraProperties(value, ["connectionKind", "harborId", "name", "slug"]),
      connection_kind: DataDockKindRequestSerializer.serialize(value.connectionKind),
      harbor_id: value.harborId,
      name: value.name,
      slug: value.slug,
    };
  },
};
