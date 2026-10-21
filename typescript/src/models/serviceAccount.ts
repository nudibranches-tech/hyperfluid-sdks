// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface ServiceAccount {
  createdAt: Date;
  description?: string | null | undefined;
  /** Mirrored from the CRD. `false` means the account cannot obtain new tokens. */
  enabled: boolean;
  /** The client_id of the Keycloak client. */
  iamSaClientId: string;
  /** The secret path in the secret store for the service account credentials. */
  iamSaCredentialsPath: string;
  /** This is the storage ID of the Keycloak client NOT the client_id. */
  iamSaId: string;
  /**
   * Keycloak's id for the client's service-account user — equal to the
   * `sub` claim on tokens the client mints via `client_credentials`.
   * `None` for a public client (which has no service-account user) or a
   * row not yet reconciled by the operator or authenticated since this
   * column was added. Read-time actor enrichment resolves an audited
   * `oauth_id` against this column so a service account's name shows up
   * in the audit trail without querying Keycloak.
   */
  iamSaSubject?: string | null | undefined;
  id: string;
  managedByResourceId?: string | null | undefined;
  /**
   * [`ResourceType`] key of the owning resource
   * (`backup_target` | `registry` | `airflow` | `data_dock`), `null` when
   * customer-owned.
   */
  managedByResourceType?: string | null | undefined;
  name: string;
  organizationId: string;
  /**
   * Mirrored from the `ServiceAccount` CRD by the operator. Kept on the row
   * so the list screen can show and filter the client type without reading
   * custom resources.
   */
  publicClient: boolean;
  updatedAt: Date;
}

/** Converts `ServiceAccount` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountSerializer = {
  parse(json: any, path = "$"): ServiceAccount {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "description",
        "enabled",
        "iam_sa_client_id",
        "iam_sa_credentials_path",
        "iam_sa_id",
        "iam_sa_subject",
        "id",
        "managed_by_resource_id",
        "managed_by_resource_type",
        "name",
        "organization_id",
        "public_client",
        "updated_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      iamSaClientId: decodeString(json["iam_sa_client_id"], path, "iam_sa_client_id"),
      iamSaCredentialsPath: decodeString(
        json["iam_sa_credentials_path"],
        path,
        "iam_sa_credentials_path"
      ),
      iamSaId: decodeString(json["iam_sa_id"], path, "iam_sa_id"),
      iamSaSubject:
        json["iam_sa_subject"] != null
          ? decodeString(json["iam_sa_subject"], path, "iam_sa_subject")
          : json["iam_sa_subject"],
      id: decodeString(json["id"], path, "id"),
      managedByResourceId:
        json["managed_by_resource_id"] != null
          ? decodeString(json["managed_by_resource_id"], path, "managed_by_resource_id")
          : json["managed_by_resource_id"],
      managedByResourceType:
        json["managed_by_resource_type"] != null
          ? decodeString(
              json["managed_by_resource_type"],
              path,
              "managed_by_resource_type"
            )
          : json["managed_by_resource_type"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      publicClient: decodeBoolean(json["public_client"], path, "public_client"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: ServiceAccount): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "description",
        "enabled",
        "iamSaClientId",
        "iamSaCredentialsPath",
        "iamSaId",
        "iamSaSubject",
        "id",
        "managedByResourceId",
        "managedByResourceType",
        "name",
        "organizationId",
        "publicClient",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      description: value.description,
      enabled: value.enabled,
      iam_sa_client_id: value.iamSaClientId,
      iam_sa_credentials_path: value.iamSaCredentialsPath,
      iam_sa_id: value.iamSaId,
      iam_sa_subject: value.iamSaSubject,
      id: value.id,
      managed_by_resource_id: value.managedByResourceId,
      managed_by_resource_type: value.managedByResourceType,
      name: value.name,
      organization_id: value.organizationId,
      public_client: value.publicClient,
      updated_at: value.updatedAt,
    };
  },
};
