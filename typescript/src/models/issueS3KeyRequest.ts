// this file is @generated
import { extraProperties } from "../json.js";

export interface IssueS3KeyRequest {
  label?: string | null | undefined;
  /**
   * Without this a re-issue returns the same credential: a derived key is a
   * pure function of `(ring, tenant, subject, epoch)`.
   */
  rotate?: boolean | undefined;
  serviceAccountId: string;
  zoneId?: string | null | undefined;
}

/** Converts `IssueS3KeyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const IssueS3KeyRequestSerializer = {
  parse(json: any): IssueS3KeyRequest {
    return {
      ...extraProperties(json, ["label", "rotate", "service_account_id", "zone_id"]),
      label: json["label"],
      rotate: json["rotate"],
      serviceAccountId: json["service_account_id"],
      zoneId: json["zone_id"],
    };
  },

  serialize(value: IssueS3KeyRequest): any {
    return {
      ...extraProperties(value, ["label", "rotate", "serviceAccountId", "zoneId"]),
      label: value.label,
      rotate: value.rotate,
      service_account_id: value.serviceAccountId,
      zone_id: value.zoneId,
    };
  },
};
