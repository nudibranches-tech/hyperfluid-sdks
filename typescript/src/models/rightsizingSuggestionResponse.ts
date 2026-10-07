// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ResourceTier, ResourceTierSerializer } from "./resourceTier.js";
import {
  type RightsizingDirection,
  RightsizingDirectionSerializer,
} from "./rightsizingDirection.js";
/**
 * The CPU rightsizing suggestion for one app (#3635 measures it, #3636
 * surfaces it). `None` on `ContainerAppCrdSpecResponse` when this app has
 * never been measured, has fewer than 48h of history, or
 * `resource_mode != Advisory` — see [`classify_rightsizing`].
 */
export interface RightsizingSuggestionResponse {
  direction?: RightsizingDirection | null | undefined;
  /**
   * The entitlement this app sold at measurement time — what "sized at"
   * in the over-sized banner refers to. Deliberately the snapshot the
   * measurement was actually taken against, not the (possibly since
   * changed) live `entitlement_cpu_millis` above.
   */
  entitlementCpuMillisAtMeasurement: number;
  /** When the #3635 job last measured this app. */
  measuredAt: Date;
  /**
   * p95 CPU usage over the trailing 7 days, millicores. `None` when the
   * job ran but the query returned no series.
   */
  p95CpuMillis?: number | null | undefined;
  recommendedAt?: Date | null | undefined;
  /**
   * The #3635 policy's last recommended `reserved_vcpu_millis`. `None`
   * until 48h of history has cleared the guard for this app.
   */
  recommendedReservedCpuMillis?: number | null | undefined;
  /**
   * The guaranteed reservation the measurement was classified against —
   * `ResourceTier::cpu_request_millis` for the tier matching
   * `entitlement_cpu_millis_at_measurement`, under this deployment's
   * `CaasTierConfig`. What the under-sized banner's "guaranteed only …"
   * figure is. `None` when `direction` is `None` (nothing was classified,
   * so there is nothing this number would explain).
   */
  reservationCpuMillisAtMeasurement?: number | null | undefined;
  suggestedTier?: ResourceTier | null | undefined;
}

/** Converts `RightsizingSuggestionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RightsizingSuggestionResponseSerializer = {
  parse(json: any): RightsizingSuggestionResponse {
    return {
      ...extraProperties(json, [
        "direction",
        "entitlement_cpu_millis_at_measurement",
        "measured_at",
        "p95_cpu_millis",
        "recommended_at",
        "recommended_reserved_cpu_millis",
        "reservation_cpu_millis_at_measurement",
        "suggested_tier",
      ]),
      direction:
        json["direction"] != null
          ? RightsizingDirectionSerializer.parse(json["direction"])
          : json["direction"],
      entitlementCpuMillisAtMeasurement: json["entitlement_cpu_millis_at_measurement"],
      measuredAt: parseDateTime(json["measured_at"]),
      p95CpuMillis: json["p95_cpu_millis"],
      recommendedAt:
        json["recommended_at"] != null
          ? parseDateTime(json["recommended_at"])
          : json["recommended_at"],
      recommendedReservedCpuMillis: json["recommended_reserved_cpu_millis"],
      reservationCpuMillisAtMeasurement: json["reservation_cpu_millis_at_measurement"],
      suggestedTier:
        json["suggested_tier"] != null
          ? ResourceTierSerializer.parse(json["suggested_tier"])
          : json["suggested_tier"],
    };
  },

  serialize(value: RightsizingSuggestionResponse): any {
    return {
      ...extraProperties(value, [
        "direction",
        "entitlementCpuMillisAtMeasurement",
        "measuredAt",
        "p95CpuMillis",
        "recommendedAt",
        "recommendedReservedCpuMillis",
        "reservationCpuMillisAtMeasurement",
        "suggestedTier",
      ]),
      direction:
        value.direction != null
          ? RightsizingDirectionSerializer.serialize(value.direction)
          : value.direction,
      entitlement_cpu_millis_at_measurement: value.entitlementCpuMillisAtMeasurement,
      measured_at: value.measuredAt,
      p95_cpu_millis: value.p95CpuMillis,
      recommended_at: value.recommendedAt,
      recommended_reserved_cpu_millis: value.recommendedReservedCpuMillis,
      reservation_cpu_millis_at_measurement: value.reservationCpuMillisAtMeasurement,
      suggested_tier:
        value.suggestedTier != null
          ? ResourceTierSerializer.serialize(value.suggestedTier)
          : value.suggestedTier,
    };
  },
};
