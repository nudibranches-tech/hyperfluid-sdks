// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type AccessOriginDirectVariant,
  AccessOriginDirectVariantSerializer,
} from "./accessOriginDirectVariant.js";
import {
  type AccessOriginInvitationVariant,
  AccessOriginInvitationVariantSerializer,
} from "./accessOriginInvitationVariant.js";
import {
  type AccessOriginRequestVariant,
  AccessOriginRequestVariantSerializer,
} from "./accessOriginRequestVariant.js";
import {
  type AccessOriginSystemVariant,
  AccessOriginSystemVariantSerializer,
} from "./accessOriginSystemVariant.js";
import {
  type AccessOriginUnknownVariant,
  AccessOriginUnknownVariantSerializer,
} from "./accessOriginUnknownVariant.js";

export interface AccessOriginRequest extends AccessOriginRequestVariant {
  kind: "request";
}
export interface AccessOriginDirect extends AccessOriginDirectVariant {
  kind: "direct";
}
export interface AccessOriginInvitation extends AccessOriginInvitationVariant {
  kind: "invitation";
}
export interface AccessOriginSystem extends AccessOriginSystemVariant {
  kind: "system";
}
export interface AccessOriginUnknown extends AccessOriginUnknownVariant {
  kind: "unknown";
}

/** Who wrote the access, and how. */
export type AccessOrigin =
  | AccessOriginRequest
  | AccessOriginDirect
  | AccessOriginInvitation
  | AccessOriginSystem
  | AccessOriginUnknown;

/** Converts `AccessOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessOriginSerializer = {
  parse(json: any, path = "$"): AccessOrigin {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "request":
        return {
          ...AccessOriginRequestVariantSerializer.parse(json, path),
          kind: "request",
        };
      case "direct":
        return {
          ...AccessOriginDirectVariantSerializer.parse(json, path),
          kind: "direct",
        };
      case "invitation":
        return {
          ...AccessOriginInvitationVariantSerializer.parse(json, path),
          kind: "invitation",
        };
      case "system":
        return {
          ...AccessOriginSystemVariantSerializer.parse(json, path),
          kind: "system",
        };
      case "unknown":
        return {
          ...AccessOriginUnknownVariantSerializer.parse(json, path),
          kind: "unknown",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: AccessOrigin): any {
    switch (value.kind) {
      case "request":
        return {
          ...AccessOriginRequestVariantSerializer.serialize(value),
          kind: "request",
        };
      case "direct":
        return {
          ...AccessOriginDirectVariantSerializer.serialize(value),
          kind: "direct",
        };
      case "invitation":
        return {
          ...AccessOriginInvitationVariantSerializer.serialize(value),
          kind: "invitation",
        };
      case "system":
        return {
          ...AccessOriginSystemVariantSerializer.serialize(value),
          kind: "system",
        };
      case "unknown":
        return {
          ...AccessOriginUnknownVariantSerializer.serialize(value),
          kind: "unknown",
        };
      default:
        return value;
    }
  },
};
