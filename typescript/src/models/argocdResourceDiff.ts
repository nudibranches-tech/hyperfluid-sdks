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
  type ArgocdFieldChange,
  ArgocdFieldChangeSerializer,
} from "./argocdFieldChange.js";

export interface ArgocdResourceDiff {
  changes: ArgocdFieldChange[];
  containerAppId?: string | null | undefined;
  group: string;
  kind: string;
  name: string;
  namespace: string;
  /** A Secret: it differs, and nothing of it is shown. */
  secret: boolean;
  /** The resource has more changes than were kept. */
  truncated: boolean;
}

/** Converts `ArgocdResourceDiff` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdResourceDiffSerializer = {
  parse(json: any, path = "$"): ArgocdResourceDiff {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "changes",
        "container_app_id",
        "group",
        "kind",
        "name",
        "namespace",
        "secret",
        "truncated",
      ]),
      changes: decodeList(
        json["changes"],
        path,
        "changes",
        (item: any, p: string, i: number) =>
          ArgocdFieldChangeSerializer.parse(item, decodePath(p, i))
      ),
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      group: decodeString(json["group"], path, "group"),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
      secret: decodeBoolean(json["secret"], path, "secret"),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: ArgocdResourceDiff): any {
    return {
      ...extraProperties(value, [
        "changes",
        "containerAppId",
        "group",
        "kind",
        "name",
        "namespace",
        "secret",
        "truncated",
      ]),
      changes: value.changes.map((item: any) =>
        ArgocdFieldChangeSerializer.serialize(item)
      ),
      container_app_id: value.containerAppId,
      group: value.group,
      kind: value.kind,
      name: value.name,
      namespace: value.namespace,
      secret: value.secret,
      truncated: value.truncated,
    };
  },
};
