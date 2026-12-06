// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PermissionRequest,
  PermissionRequestSerializer,
} from "./permissionRequest.js";
/**
 * Temporary access for a service account (ADR-0077 cycle 2, B19), asked by
 * its sponsor. The access is the one a member would ask for, with a required
 * end; the grant lands on the account, never on the sponsor.
 */
export interface ServiceAccountAccessRequest {
  access: PermissionRequest;
  serviceAccountId: string;
}

/** Converts `ServiceAccountAccessRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountAccessRequestSerializer = {
  parse(json: any, path = "$"): ServiceAccountAccessRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access", "service_account_id"]),
      access: PermissionRequestSerializer.parse(
        json["access"],
        decodePath(path, "access")
      ),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
    };
  },

  serialize(value: ServiceAccountAccessRequest): any {
    return {
      ...extraProperties(value, ["access", "serviceAccountId"]),
      access: PermissionRequestSerializer.serialize(value.access),
      service_account_id: value.serviceAccountId,
    };
  },
};
