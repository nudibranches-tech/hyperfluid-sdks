// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ArgocdConnectionAction,
  ArgocdConnectionActionSerializer,
} from "./argocdConnectionAction.js";
/**
 * The organization admin created, changed or removed the Argo CD connection.
 * `resource_id` is the organization id.
 */
export interface ArgocdConnectionChangedLog {
  /** Open pause and revision records the request closed as `abandoned`. */
  abandonedRecords: number;
  action: ArgocdConnectionAction | (string & {});
  /** The caller's validated Keycloak subject. */
  actor: string;
  organizationId: string;
  project: string;
  resourceId: string;
  /** Whether the request carried a new token (never the token itself). */
  tokenRotated: boolean;
  /** Host (and port) of the Argo CD URL, nothing else of it. */
  urlHost: string;
}

/** Converts `ArgocdConnectionChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdConnectionChangedLogSerializer = {
  parse(json: any, path = "$"): ArgocdConnectionChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "abandoned_records",
        "action",
        "actor",
        "organization_id",
        "project",
        "resource_id",
        "token_rotated",
        "url_host",
      ]),
      abandonedRecords: decodeInteger(
        json["abandoned_records"],
        path,
        "abandoned_records"
      ),
      action: ArgocdConnectionActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      actor: decodeString(json["actor"], path, "actor"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      project: decodeString(json["project"], path, "project"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      tokenRotated: decodeBoolean(json["token_rotated"], path, "token_rotated"),
      urlHost: decodeString(json["url_host"], path, "url_host"),
    };
  },

  serialize(value: ArgocdConnectionChangedLog): any {
    return {
      ...extraProperties(value, [
        "abandonedRecords",
        "action",
        "actor",
        "organizationId",
        "project",
        "resourceId",
        "tokenRotated",
        "urlHost",
      ]),
      abandoned_records: value.abandonedRecords,
      action: ArgocdConnectionActionSerializer.serialize(value.action),
      actor: value.actor,
      organization_id: value.organizationId,
      project: value.project,
      resource_id: value.resourceId,
      token_rotated: value.tokenRotated,
      url_host: value.urlHost,
    };
  },
};
