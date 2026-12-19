// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type InvitationScopeEnvironmentsVariant,
  InvitationScopeEnvironmentsVariantSerializer,
} from "./invitationScopeEnvironmentsVariant.js";
import {
  type InvitationScopeOrganizationVariant,
  InvitationScopeOrganizationVariantSerializer,
} from "./invitationScopeOrganizationVariant.js";

export interface InvitationScopeOrganization extends InvitationScopeOrganizationVariant {
  type: "organization";
}
export interface InvitationScopeEnvironments extends InvitationScopeEnvironmentsVariant {
  type: "environments";
}

/**
 * Where a role applies. The client names environments by id only: the server reads the
 * slug it binds to from the environment itself.
 */
export type InvitationScope = InvitationScopeOrganization | InvitationScopeEnvironments;

/** Converts `InvitationScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationScopeSerializer = {
  parse(json: any, path = "$"): InvitationScope {
    decodeObject(json, path);
    switch (json["type"]) {
      case "organization":
        return {
          ...InvitationScopeOrganizationVariantSerializer.parse(json, path),
          type: "organization",
        };
      case "environments":
        return {
          ...InvitationScopeEnvironmentsVariantSerializer.parse(json, path),
          type: "environments",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: InvitationScope): any {
    switch (value.type) {
      case "organization":
        return {
          ...InvitationScopeOrganizationVariantSerializer.serialize(value),
          type: "organization",
        };
      case "environments":
        return {
          ...InvitationScopeEnvironmentsVariantSerializer.serialize(value),
          type: "environments",
        };
      default:
        return value;
    }
  },
};
