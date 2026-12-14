// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type ApproverAppOwnerVariant,
  ApproverAppOwnerVariantSerializer,
} from "./approverAppOwnerVariant.js";
import {
  type ApproverCatalogAdminsVariant,
  ApproverCatalogAdminsVariantSerializer,
} from "./approverCatalogAdminsVariant.js";
import {
  type ApproverGroupVariant,
  ApproverGroupVariantSerializer,
} from "./approverGroupVariant.js";

export interface ApproverGroup extends ApproverGroupVariant {
  type: "group";
}
export interface ApproverAppOwner extends ApproverAppOwnerVariant {
  type: "app_owner";
}
export interface ApproverCatalogAdmins extends ApproverCatalogAdminsVariant {
  type: "catalog_admins";
}

/** Who agrees when a rule fires. */
export type Approver = ApproverGroup | ApproverAppOwner | ApproverCatalogAdmins;

/** Converts `Approver` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproverSerializer = {
  parse(json: any, path = "$"): Approver {
    decodeObject(json, path);
    switch (json["type"]) {
      case "group":
        return {
          ...ApproverGroupVariantSerializer.parse(json, path),
          type: "group",
        };
      case "app_owner":
        return {
          ...ApproverAppOwnerVariantSerializer.parse(json, path),
          type: "app_owner",
        };
      case "catalog_admins":
        return {
          ...ApproverCatalogAdminsVariantSerializer.parse(json, path),
          type: "catalog_admins",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: Approver): any {
    switch (value.type) {
      case "group":
        return {
          ...ApproverGroupVariantSerializer.serialize(value),
          type: "group",
        };
      case "app_owner":
        return {
          ...ApproverAppOwnerVariantSerializer.serialize(value),
          type: "app_owner",
        };
      case "catalog_admins":
        return {
          ...ApproverCatalogAdminsVariantSerializer.serialize(value),
          type: "catalog_admins",
        };
      default:
        return value;
    }
  },
};
