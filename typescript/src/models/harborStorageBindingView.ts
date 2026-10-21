// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ConditionView, ConditionViewSerializer } from "./conditionView.js";

export interface HarborStorageBindingView {
  /**
   * Full set of `.status.conditions` from the HarborStorageBinding CRD,
   * surfaced to the UI so operators can see per-subsystem state
   * (OrgStorageReady, TenantEnsured, OwnerUserEnsured, StsRoleReady,
   * OwnerIamCapsRevoked).
   */
  conditions?: ConditionView[] | undefined;
  harborSlug: string;
  lastMessage?: string | null | undefined;
  lastTransitionTime?: Date | null | undefined;
  name: string;
  namespace: string;
  ownerCredentialsSecretRef?: string | null | undefined;
  ownerUserEnsured: boolean;
  quotaGb: number;
  ready: boolean;
  rgwUser?: string | null | undefined;
  /**
   * ARN of the per-Harbor STS IAM role registered in RGW. The console
   * uses this to call `AssumeRoleWithWebIdentity` on behalf of users;
   * surfacing it makes "is STS ready?" trivially diagnosable from the UI.
   */
  stsRoleArn?: string | null | undefined;
  tenant: string;
  tenantEnsured: boolean;
  /** Storage zone this tenant lives in (`"default"` for the primary). */
  zoneId: string;
}

/** Converts `HarborStorageBindingView` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborStorageBindingViewSerializer = {
  parse(json: any, path = "$"): HarborStorageBindingView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "conditions",
        "harbor_slug",
        "last_message",
        "last_transition_time",
        "name",
        "namespace",
        "owner_credentials_secret_ref",
        "owner_user_ensured",
        "quota_gb",
        "ready",
        "rgw_user",
        "sts_role_arn",
        "tenant",
        "tenant_ensured",
        "zone_id",
      ]),
      conditions:
        json["conditions"] != null
          ? decodeList(
              json["conditions"],
              path,
              "conditions",
              (item: any, p: string, i: number) =>
                ConditionViewSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      harborSlug: decodeString(json["harbor_slug"], path, "harbor_slug"),
      lastMessage:
        json["last_message"] != null
          ? decodeString(json["last_message"], path, "last_message")
          : json["last_message"],
      lastTransitionTime:
        json["last_transition_time"] != null
          ? decodeDateTime(json["last_transition_time"], path, "last_transition_time")
          : json["last_transition_time"],
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
      ownerCredentialsSecretRef:
        json["owner_credentials_secret_ref"] != null
          ? decodeString(
              json["owner_credentials_secret_ref"],
              path,
              "owner_credentials_secret_ref"
            )
          : json["owner_credentials_secret_ref"],
      ownerUserEnsured: decodeBoolean(
        json["owner_user_ensured"],
        path,
        "owner_user_ensured"
      ),
      quotaGb: decodeInteger(json["quota_gb"], path, "quota_gb"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      rgwUser:
        json["rgw_user"] != null
          ? decodeString(json["rgw_user"], path, "rgw_user")
          : json["rgw_user"],
      stsRoleArn:
        json["sts_role_arn"] != null
          ? decodeString(json["sts_role_arn"], path, "sts_role_arn")
          : json["sts_role_arn"],
      tenant: decodeString(json["tenant"], path, "tenant"),
      tenantEnsured: decodeBoolean(json["tenant_ensured"], path, "tenant_ensured"),
      zoneId: decodeString(json["zone_id"], path, "zone_id"),
    };
  },

  serialize(value: HarborStorageBindingView): any {
    return {
      ...extraProperties(value, [
        "conditions",
        "harborSlug",
        "lastMessage",
        "lastTransitionTime",
        "name",
        "namespace",
        "ownerCredentialsSecretRef",
        "ownerUserEnsured",
        "quotaGb",
        "ready",
        "rgwUser",
        "stsRoleArn",
        "tenant",
        "tenantEnsured",
        "zoneId",
      ]),
      conditions:
        value.conditions != null
          ? value.conditions.map((item: any) => ConditionViewSerializer.serialize(item))
          : undefined,
      harbor_slug: value.harborSlug,
      last_message: value.lastMessage,
      last_transition_time: value.lastTransitionTime,
      name: value.name,
      namespace: value.namespace,
      owner_credentials_secret_ref: value.ownerCredentialsSecretRef,
      owner_user_ensured: value.ownerUserEnsured,
      quota_gb: value.quotaGb,
      ready: value.ready,
      rgw_user: value.rgwUser,
      sts_role_arn: value.stsRoleArn,
      tenant: value.tenant,
      tenant_ensured: value.tenantEnsured,
      zone_id: value.zoneId,
    };
  },
};
