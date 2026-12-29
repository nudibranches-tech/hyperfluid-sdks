// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceAccountCredentialsAction,
  ServiceAccountCredentialsActionSerializer,
} from "./serviceAccountCredentialsAction.js";
/**
 * Audit payload for a service account's credentials taken or renewed. The caller is the enclosing
 * request's `oauth_id`.
 */
export interface ServiceAccountCredentialsIssuedLog {
  action: ServiceAccountCredentialsAction | (string & {});
  /**
   * The caller as `<kind>:<console id>` (`user:<uuid>`,
   * `service_account:<uuid>`), the way a service link names its creator.
   */
  actor: string;
  organizationId: string;
  /** The service account whose credentials were taken or renewed. */
  serviceAccountId: string;
}

/** Converts `ServiceAccountCredentialsIssuedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountCredentialsIssuedLogSerializer = {
  parse(json: any, path = "$"): ServiceAccountCredentialsIssuedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "actor",
        "organization_id",
        "service_account_id",
      ]),
      action: ServiceAccountCredentialsActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      actor: decodeString(json["actor"], path, "actor"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
    };
  },

  serialize(value: ServiceAccountCredentialsIssuedLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "actor",
        "organizationId",
        "serviceAccountId",
      ]),
      action: ServiceAccountCredentialsActionSerializer.serialize(value.action),
      actor: value.actor,
      organization_id: value.organizationId,
      service_account_id: value.serviceAccountId,
    };
  },
};
