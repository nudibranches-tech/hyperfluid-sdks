// this file is @generated
import { extraProperties } from "../json.js";
import {
  type BucketRefSpecResponse,
  BucketRefSpecResponseSerializer,
} from "./bucketRefSpecResponse.js";
import {
  type ContainerAppMetrics,
  ContainerAppMetricsSerializer,
} from "./containerAppMetrics.js";
import {
  type ContainerAppPortResponse,
  ContainerAppPortResponseSerializer,
} from "./containerAppPortResponse.js";
import {
  type CustomDomainResponse,
  CustomDomainResponseSerializer,
} from "./customDomainResponse.js";
import {
  type EnvVarSpecResponse,
  EnvVarSpecResponseSerializer,
} from "./envVarSpecResponse.js";
import {
  type FileMountResponse,
  FileMountResponseSerializer,
} from "./fileMountResponse.js";
import {
  type PersistenceResponse,
  PersistenceResponseSerializer,
} from "./persistenceResponse.js";
import { type ResourceMode, ResourceModeSerializer } from "./resourceMode.js";
import { type ResourceTier, ResourceTierSerializer } from "./resourceTier.js";
import {
  type RightsizingSuggestionResponse,
  RightsizingSuggestionResponseSerializer,
} from "./rightsizingSuggestionResponse.js";
import {
  type SecretRefSpecResponse,
  SecretRefSpecResponseSerializer,
} from "./secretRefSpecResponse.js";

export interface ContainerAppCrdSpecResponse {
  /**
   * The free burst above the sold envelope, in millicores
   * (`cpu_limit millis - entitlement_cpu_millis`), read directly off the live
   * `cpu_limit`/entitlement — not re-derived from `CaasTierConfig` ratios, which
   * would be undefined for a `resource_tier: null` app. `None` when the spec
   * renders no explicit CPU limit (nothing to compute a ceiling from) or failed
   * to parse.
   */
  bonusCpuMillis?: number | null | undefined;
  bucketRefs: BucketRefSpecResponse[];
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  customDomains: CustomDomainResponse[];
  enabled: boolean;
  /**
   * What this app's live CRD spec sells, in millicores — `resources.entitlement.cpu`
   * via `footprint_from_spec` (ADR-0012 `× replicas`), with the same pre-#3628
   * fallback to `resources.requests.cpu` `footprint_from_spec` applies. Populated
   * even when `resource_tier` is `None` (a legacy CRD or a custom entitlement that
   * doesn't match any tier on the table exactly) — self-sufficient for the detail
   * screen so it never has to invent a sold number from the catalog (#3631).
   * `None` only when the live spec itself failed to parse.
   */
  entitlementCpuMillis?: number | null | undefined;
  env: EnvVarSpecResponse[];
  /**
   * Whether internet-facing routes are enabled for this app. Reflects the live CRD
   * value so the edit dialog can prefill the current state.
   */
  exposeToInternet: boolean;
  fileMounts: FileMountResponse[];
  healthCheckPath?: string | null | undefined;
  healthCheckPort?: number | null | undefined;
  imagePullSecrets: string[];
  imageRepository: string;
  imageTag: string;
  memoryLimit?: string | null | undefined;
  /**
   * `memory_limit` as exact bytes — the ceiling a replica is killed at.
   * Equal to `memory_request_bytes` for every tier (RAM gets no burst
   * headroom: it is incompressible, so headroom above the reservation
   * would only make the pod evictable under pressure); reported separately
   * so a spec where the two do differ is shown as it is. `None` when the
   * spec declares no memory limit or the quantity failed to parse.
   */
  memoryLimitBytes?: number | null | undefined;
  memoryRequest?: string | null | undefined;
  /**
   * `memory_request` as exact bytes — what this replica is guaranteed, and
   * (under the tier model, where memory `limit == request`) what was sold.
   * Same rationale as `entitlement_cpu_millis`: the detail screen draws
   * live working-set bytes against this figure, so it is handed over in
   * the metric's own unit instead of as a `"256Mi"` string the frontend
   * would have to parse. `None` when the spec declares no memory request
   * or the quantity failed to parse.
   */
  memoryRequestBytes?: number | null | undefined;
  metrics?: ContainerAppMetrics | null | undefined;
  persistence: PersistenceResponse[];
  /**
   * **Deprecated — read `ports`.** The primary port, or the raw
   * `network.port` for an app that predates `ports`. `null` once neither
   * exists — a raw TCP/UDP app has no port to single out.
   */
  port?: number | null | undefined;
  /**
   * Every port the app publishes, with the deprecated single-`port` form
   * already folded in — an app that has never been edited since `ports`
   * landed still reports one entry here.
   */
  ports: ContainerAppPortResponse[];
  replicas: number;
  resourceMode: ResourceMode;
  resourceTier?: ResourceTier | null | undefined;
  /**
   * Opaque concurrency token for this object's **spec**, to be round-tripped
   * verbatim as `resource_version` in PATCH requests; the server returns 409
   * Conflict when someone else has edited the spec in the meantime.
   *
   * It carries `metadata.generation`, not `metadata.resourceVersion`, and
   * the difference is the whole point: the operator writes `.status` on
   * every reconcile, which bumps `resourceVersion` without touching the
   * spec. Keying the check on `resourceVersion` meant a busy app — a
   * crashlooping one reconciles every few seconds — invalidated the token
   * between the read and the user pressing Save, so the edit was rejected
   * as a conflict with a change that had never happened. `generation`
   * advances only when `.spec` does, which is exactly the thing two editors
   * can race on. The field name is kept for wire compatibility; treat the
   * value as opaque.
   */
  resourceVersion: string;
  rightsizing?: RightsizingSuggestionResponse | null | undefined;
  secretRefs: SecretRefSpecResponse[];
  /**
   * Whether `image_tag` is a floating tag (`latest`, or a bare major or
   * major.minor tag like `15`/`15.0`) that the upstream image can re-push
   * under the same name. A tag like that never really pins a build: later
   * patches, security fixes included, can land under it silently.
   * Computed on the server, so clients never need their own copy of this
   * check.
   */
  tagIsFloating: boolean;
}

/** Converts `ContainerAppCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppCrdSpecResponseSerializer = {
  parse(json: any): ContainerAppCrdSpecResponse {
    return {
      ...extraProperties(json, [
        "bonus_cpu_millis",
        "bucket_refs",
        "cpu_limit",
        "cpu_request",
        "custom_domains",
        "enabled",
        "entitlement_cpu_millis",
        "env",
        "expose_to_internet",
        "file_mounts",
        "health_check_path",
        "health_check_port",
        "image_pull_secrets",
        "image_repository",
        "image_tag",
        "memory_limit",
        "memory_limit_bytes",
        "memory_request",
        "memory_request_bytes",
        "metrics",
        "persistence",
        "port",
        "ports",
        "replicas",
        "resource_mode",
        "resource_tier",
        "resource_version",
        "rightsizing",
        "secret_refs",
        "tag_is_floating",
      ]),
      bonusCpuMillis: json["bonus_cpu_millis"],
      bucketRefs: json["bucket_refs"].map((item: any) =>
        BucketRefSpecResponseSerializer.parse(item)
      ),
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      customDomains: json["custom_domains"].map((item: any) =>
        CustomDomainResponseSerializer.parse(item)
      ),
      enabled: json["enabled"],
      entitlementCpuMillis: json["entitlement_cpu_millis"],
      env: json["env"].map((item: any) => EnvVarSpecResponseSerializer.parse(item)),
      exposeToInternet: json["expose_to_internet"],
      fileMounts: json["file_mounts"].map((item: any) =>
        FileMountResponseSerializer.parse(item)
      ),
      healthCheckPath: json["health_check_path"],
      healthCheckPort: json["health_check_port"],
      imagePullSecrets: json["image_pull_secrets"],
      imageRepository: json["image_repository"],
      imageTag: json["image_tag"],
      memoryLimit: json["memory_limit"],
      memoryLimitBytes: json["memory_limit_bytes"],
      memoryRequest: json["memory_request"],
      memoryRequestBytes: json["memory_request_bytes"],
      metrics:
        json["metrics"] != null
          ? ContainerAppMetricsSerializer.parse(json["metrics"])
          : json["metrics"],
      persistence: json["persistence"].map((item: any) =>
        PersistenceResponseSerializer.parse(item)
      ),
      port: json["port"],
      ports: json["ports"].map((item: any) =>
        ContainerAppPortResponseSerializer.parse(item)
      ),
      replicas: json["replicas"],
      resourceMode: ResourceModeSerializer.parse(json["resource_mode"]),
      resourceTier:
        json["resource_tier"] != null
          ? ResourceTierSerializer.parse(json["resource_tier"])
          : json["resource_tier"],
      resourceVersion: json["resource_version"],
      rightsizing:
        json["rightsizing"] != null
          ? RightsizingSuggestionResponseSerializer.parse(json["rightsizing"])
          : json["rightsizing"],
      secretRefs: json["secret_refs"].map((item: any) =>
        SecretRefSpecResponseSerializer.parse(item)
      ),
      tagIsFloating: json["tag_is_floating"],
    };
  },

  serialize(value: ContainerAppCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "bonusCpuMillis",
        "bucketRefs",
        "cpuLimit",
        "cpuRequest",
        "customDomains",
        "enabled",
        "entitlementCpuMillis",
        "env",
        "exposeToInternet",
        "fileMounts",
        "healthCheckPath",
        "healthCheckPort",
        "imagePullSecrets",
        "imageRepository",
        "imageTag",
        "memoryLimit",
        "memoryLimitBytes",
        "memoryRequest",
        "memoryRequestBytes",
        "metrics",
        "persistence",
        "port",
        "ports",
        "replicas",
        "resourceMode",
        "resourceTier",
        "resourceVersion",
        "rightsizing",
        "secretRefs",
        "tagIsFloating",
      ]),
      bonus_cpu_millis: value.bonusCpuMillis,
      bucket_refs: value.bucketRefs.map((item: any) =>
        BucketRefSpecResponseSerializer.serialize(item)
      ),
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      custom_domains: value.customDomains.map((item: any) =>
        CustomDomainResponseSerializer.serialize(item)
      ),
      enabled: value.enabled,
      entitlement_cpu_millis: value.entitlementCpuMillis,
      env: value.env.map((item: any) => EnvVarSpecResponseSerializer.serialize(item)),
      expose_to_internet: value.exposeToInternet,
      file_mounts: value.fileMounts.map((item: any) =>
        FileMountResponseSerializer.serialize(item)
      ),
      health_check_path: value.healthCheckPath,
      health_check_port: value.healthCheckPort,
      image_pull_secrets: value.imagePullSecrets,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
      memory_limit: value.memoryLimit,
      memory_limit_bytes: value.memoryLimitBytes,
      memory_request: value.memoryRequest,
      memory_request_bytes: value.memoryRequestBytes,
      metrics:
        value.metrics != null
          ? ContainerAppMetricsSerializer.serialize(value.metrics)
          : value.metrics,
      persistence: value.persistence.map((item: any) =>
        PersistenceResponseSerializer.serialize(item)
      ),
      port: value.port,
      ports: value.ports.map((item: any) =>
        ContainerAppPortResponseSerializer.serialize(item)
      ),
      replicas: value.replicas,
      resource_mode: ResourceModeSerializer.serialize(value.resourceMode),
      resource_tier:
        value.resourceTier != null
          ? ResourceTierSerializer.serialize(value.resourceTier)
          : value.resourceTier,
      resource_version: value.resourceVersion,
      rightsizing:
        value.rightsizing != null
          ? RightsizingSuggestionResponseSerializer.serialize(value.rightsizing)
          : value.rightsizing,
      secret_refs: value.secretRefs.map((item: any) =>
        SecretRefSpecResponseSerializer.serialize(item)
      ),
      tag_is_floating: value.tagIsFloating,
    };
  },
};
