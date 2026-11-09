// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AppUsageRef, AppUsageRefSerializer } from "./appUsageRef.js";
import {
  type DomainVerificationStateDto,
  DomainVerificationStateDtoSerializer,
} from "./domainVerificationStateDto.js";

export interface DomainVerificationResponse {
  /** Apex domain being verified, e.g. `acme.com`. */
  apex: string;
  /**
   * ContainerApps in the same org that have a `customDomain` falling under this apex.
   * Always empty in list responses to avoid N+1 K8s calls — populated on detail only.
   */
  appsUsing?: AppUsageRef[] | undefined;
  createdAt: Date;
  /**
   * Pre-computed DNS record name where the user must place the TXT challenge,
   * e.g. `_hyperfluid-challenge.acme.com`.
   */
  expectedTxtRecord: string;
  /**
   * Pre-computed TXT value the user must publish, e.g.
   * `hyperfluid-domain-verification=ABCD1234...`.
   */
  expectedTxtValue: string;
  id: string;
  /** Error from the most recent failed poll. Cleared on success. */
  lastCheckError?: string | null | undefined;
  /** Timestamp of the most recent poll attempt (regardless of outcome). */
  lastCheckedAt?: Date | null | undefined;
  organizationId: string;
  state: DomainVerificationStateDto | (string & {});
  /** Timestamp at which ownership was successfully verified. */
  verifiedAt?: Date | null | undefined;
}

/** Converts `DomainVerificationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DomainVerificationResponseSerializer = {
  parse(json: any, path = "$"): DomainVerificationResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "apex",
        "appsUsing",
        "createdAt",
        "expectedTxtRecord",
        "expectedTxtValue",
        "id",
        "lastCheckError",
        "lastCheckedAt",
        "organizationId",
        "state",
        "verifiedAt",
      ]),
      apex: decodeString(json["apex"], path, "apex"),
      appsUsing:
        json["appsUsing"] != null
          ? decodeList(
              json["appsUsing"],
              path,
              "appsUsing",
              (item: any, p: string, i: number) =>
                AppUsageRefSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      createdAt: decodeDateTime(json["createdAt"], path, "createdAt"),
      expectedTxtRecord: decodeString(
        json["expectedTxtRecord"],
        path,
        "expectedTxtRecord"
      ),
      expectedTxtValue: decodeString(json["expectedTxtValue"], path, "expectedTxtValue"),
      id: decodeString(json["id"], path, "id"),
      lastCheckError:
        json["lastCheckError"] != null
          ? decodeString(json["lastCheckError"], path, "lastCheckError")
          : json["lastCheckError"],
      lastCheckedAt:
        json["lastCheckedAt"] != null
          ? decodeDateTime(json["lastCheckedAt"], path, "lastCheckedAt")
          : json["lastCheckedAt"],
      organizationId: decodeString(json["organizationId"], path, "organizationId"),
      state: DomainVerificationStateDtoSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
      verifiedAt:
        json["verifiedAt"] != null
          ? decodeDateTime(json["verifiedAt"], path, "verifiedAt")
          : json["verifiedAt"],
    };
  },

  serialize(value: DomainVerificationResponse): any {
    return {
      ...extraProperties(value, [
        "apex",
        "appsUsing",
        "createdAt",
        "expectedTxtRecord",
        "expectedTxtValue",
        "id",
        "lastCheckError",
        "lastCheckedAt",
        "organizationId",
        "state",
        "verifiedAt",
      ]),
      apex: value.apex,
      appsUsing:
        value.appsUsing != null
          ? value.appsUsing.map((item: any) => AppUsageRefSerializer.serialize(item))
          : undefined,
      createdAt: value.createdAt,
      expectedTxtRecord: value.expectedTxtRecord,
      expectedTxtValue: value.expectedTxtValue,
      id: value.id,
      lastCheckError: value.lastCheckError,
      lastCheckedAt: value.lastCheckedAt,
      organizationId: value.organizationId,
      state: DomainVerificationStateDtoSerializer.serialize(value.state),
      verifiedAt: value.verifiedAt,
    };
  },
};
