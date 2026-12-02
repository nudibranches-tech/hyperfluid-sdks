// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdOpenRecordKind,
  ArgocdOpenRecordKindSerializer,
} from "./argocdOpenRecordKind.js";
/** A pause or a revision override Hyperfluid still holds open. */
export interface ArgocdOpenRecord {
  argoInstance: string;
  at: Date;
  byName: string;
  harborId: string;
  kind: ArgocdOpenRecordKind | (string & {});
}

/** Converts `ArgocdOpenRecord` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOpenRecordSerializer = {
  parse(json: any, path = "$"): ArgocdOpenRecord {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["argo_instance", "at", "by_name", "harbor_id", "kind"]),
      argoInstance: decodeString(json["argo_instance"], path, "argo_instance"),
      at: decodeDateTime(json["at"], path, "at"),
      byName: decodeString(json["by_name"], path, "by_name"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      kind: ArgocdOpenRecordKindSerializer.parse(json["kind"], decodePath(path, "kind")),
    };
  },

  serialize(value: ArgocdOpenRecord): any {
    return {
      ...extraProperties(value, ["argoInstance", "at", "byName", "harborId", "kind"]),
      argo_instance: value.argoInstance,
      at: value.at,
      by_name: value.byName,
      harbor_id: value.harborId,
      kind: ArgocdOpenRecordKindSerializer.serialize(value.kind),
    };
  },
};
