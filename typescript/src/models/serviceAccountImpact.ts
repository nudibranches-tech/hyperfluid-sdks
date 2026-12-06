// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type PersonName, PersonNameSerializer } from "./personName.js";
/** The service account a `service_account_access` request is for. */
export interface ServiceAccountImpact {
  /** Members who can use the account's credentials or change it. */
  canActAs: number;
  id: string;
  name: string;
  sponsor?: PersonName | null | undefined;
  /**
   * Today's allows of the sponsor cover everything the request asks, for
   * as long as it asks.
   */
  withinSponsorAccess: boolean;
}

/** Converts `ServiceAccountImpact` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceAccountImpactSerializer = {
  parse(json: any, path = "$"): ServiceAccountImpact {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_act_as",
        "id",
        "name",
        "sponsor",
        "within_sponsor_access",
      ]),
      canActAs: decodeInteger(json["can_act_as"], path, "can_act_as"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      sponsor:
        json["sponsor"] != null
          ? PersonNameSerializer.parse(json["sponsor"], decodePath(path, "sponsor"))
          : json["sponsor"],
      withinSponsorAccess: decodeBoolean(
        json["within_sponsor_access"],
        path,
        "within_sponsor_access"
      ),
    };
  },

  serialize(value: ServiceAccountImpact): any {
    return {
      ...extraProperties(value, [
        "canActAs",
        "id",
        "name",
        "sponsor",
        "withinSponsorAccess",
      ]),
      can_act_as: value.canActAs,
      id: value.id,
      name: value.name,
      sponsor:
        value.sponsor != null
          ? PersonNameSerializer.serialize(value.sponsor)
          : value.sponsor,
      within_sponsor_access: value.withinSponsorAccess,
    };
  },
};
