// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  state: DomainVerificationStateDto;
  /** Timestamp at which ownership was successfully verified. */
  verifiedAt?: Date | null | undefined;
}

/** Converts `DomainVerificationResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DomainVerificationResponseSerializer = {
  parse(json: any): DomainVerificationResponse {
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
      apex: json["apex"],
      appsUsing:
        json["appsUsing"] != null
          ? json["appsUsing"].map((item: any) => AppUsageRefSerializer.parse(item))
          : undefined,
      createdAt: parseDateTime(json["createdAt"]),
      expectedTxtRecord: json["expectedTxtRecord"],
      expectedTxtValue: json["expectedTxtValue"],
      id: json["id"],
      lastCheckError: json["lastCheckError"],
      lastCheckedAt:
        json["lastCheckedAt"] != null
          ? parseDateTime(json["lastCheckedAt"])
          : json["lastCheckedAt"],
      organizationId: json["organizationId"],
      state: DomainVerificationStateDtoSerializer.parse(json["state"]),
      verifiedAt:
        json["verifiedAt"] != null
          ? parseDateTime(json["verifiedAt"])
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
