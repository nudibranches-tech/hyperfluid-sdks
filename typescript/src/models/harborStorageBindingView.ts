// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ConditionView, ConditionViewSerializer } from "./conditionView.js";

export interface HarborStorageBindingView {
  /**
   * Full set of `.status.conditions` from the HarborStorageBinding CRD,
   * surfaced to the UI so operators can see per-subsystem state
   * (OrgStorageReady, TenantEnsured, OwnerUserEnsured, StsRoleReady).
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
  parse(json: any): HarborStorageBindingView {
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
          ? json["conditions"].map((item: any) => ConditionViewSerializer.parse(item))
          : undefined,
      harborSlug: json["harbor_slug"],
      lastMessage: json["last_message"],
      lastTransitionTime:
        json["last_transition_time"] != null
          ? parseDateTime(json["last_transition_time"])
          : json["last_transition_time"],
      name: json["name"],
      namespace: json["namespace"],
      ownerCredentialsSecretRef: json["owner_credentials_secret_ref"],
      ownerUserEnsured: json["owner_user_ensured"],
      quotaGb: json["quota_gb"],
      ready: json["ready"],
      rgwUser: json["rgw_user"],
      stsRoleArn: json["sts_role_arn"],
      tenant: json["tenant"],
      tenantEnsured: json["tenant_ensured"],
      zoneId: json["zone_id"],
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
