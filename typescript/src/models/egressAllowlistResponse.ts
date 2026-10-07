// this file is @generated
import { extraProperties } from "../json.js";
/** An `EgressAllowlist` CR as returned by the harbor-scoped egress-allowlists API. */
export interface EgressAllowlistResponse {
  /**
   * RFC 3339 creation timestamp, straight off `metadata.creationTimestamp`
   * (same string-passthrough as `buckets::HFBucketView::created_at` — avoids
   * a `k8s_openapi::jiff` <-> `chrono` conversion for a display-only field).
   */
  createdAt?: string | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  fqdns: string[];
  /**
   * Kubernetes CRD name — the identifier referenced from
   * `DevWorkstation.spec.network.allowlists`.
   */
  name: string;
}

/** Converts `EgressAllowlistResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressAllowlistResponseSerializer = {
  parse(json: any): EgressAllowlistResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "description",
        "display_name",
        "fqdns",
        "name",
      ]),
      createdAt: json["created_at"],
      description: json["description"],
      displayName: json["display_name"],
      fqdns: json["fqdns"],
      name: json["name"],
    };
  },

  serialize(value: EgressAllowlistResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "description",
        "displayName",
        "fqdns",
        "name",
      ]),
      created_at: value.createdAt,
      description: value.description,
      display_name: value.displayName,
      fqdns: value.fqdns,
      name: value.name,
    };
  },
};
