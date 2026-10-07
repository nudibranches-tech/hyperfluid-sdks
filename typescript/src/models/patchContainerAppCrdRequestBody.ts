// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ContainerAppMetrics,
  ContainerAppMetricsSerializer,
} from "./containerAppMetrics.js";
import {
  type ContainerAppPortInput,
  ContainerAppPortInputSerializer,
} from "./containerAppPortInput.js";
import {
  type CustomDomainInput,
  CustomDomainInputSerializer,
} from "./customDomainInput.js";
import {
  type CustomResourceInput,
  CustomResourceInputSerializer,
} from "./customResourceInput.js";
import { type EnvVarInput, EnvVarInputSerializer } from "./envVarInput.js";
import { type FileMountInput, FileMountInputSerializer } from "./fileMountInput.js";
import { type PersistenceInput, PersistenceInputSerializer } from "./persistenceInput.js";
import { type ResourceMode, ResourceModeSerializer } from "./resourceMode.js";
import { type ResourceTier, ResourceTierSerializer } from "./resourceTier.js";
import { type SecretRefInput, SecretRefInputSerializer } from "./secretRefInput.js";

export interface PatchContainerAppCrdRequestBody {
  /**
   * When `true`, removes any existing health check from the spec. Mutually
   * exclusive with `health_check_path` / `health_check_port`: sending both
   * returns a 400 Bad Request.
   */
  clearHealthCheck?: boolean | null | undefined;
  /**
   * When `true`, removes the metrics declaration. Mutually exclusive with
   * `metrics`.
   */
  clearMetrics?: boolean | null | undefined;
  /**
   * Custom domains to expose the app on. PATCH semantics: `null` (omit)
   * leaves existing entries alone; an empty array clears them; a non-empty
   * array replaces the full list.
   */
  customDomains?: CustomDomainInput[] | null | undefined;
  customResources?: CustomResourceInput | null | undefined;
  /**
   * Stop (`false`) or start (`true`) the application. `false` scales the
   * workload to zero while keeping `replicas` in the spec; `true` runs that
   * count again. Starting an app whose `replicas` is 0 (scaled down by hand)
   * restores one replica unless `replicas` is set in the same call. Omit to
   * leave the current value unchanged.
   */
  enabled?: boolean | null | undefined;
  env?: EnvVarInput[] | null | undefined;
  /**
   * When set, flips internet exposure on or off. `false` removes the platform
   * host route and all custom-domain routes while keeping the ClusterIP Service.
   * `true` restores them. Omit to leave the current value unchanged.
   */
  exposeToInternet?: boolean | null | undefined;
  /**
   * Files to mount into the container. PATCH semantics: `null` (omit) leaves
   * existing entries alone; an empty array clears them; a non-empty array
   * replaces the full list. Subject to the same per-file and total inline
   * size caps as `POST`.
   */
  fileMounts?: FileMountInput[] | null | undefined;
  healthCheckPath?: string | null | undefined;
  healthCheckPort?: number | null | undefined;
  /** Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set. */
  imagePullSecrets?: string[] | null | undefined;
  imageRepository?: string | null | undefined;
  imageTag?: string | null | undefined;
  metrics?: ContainerAppMetrics | null | undefined;
  /**
   * Persistent volumes attached to the container. PATCH semantics: `null`
   * (omit) leaves existing entries alone; an empty array removes every
   * entry from the spec; a non-empty array replaces the full list.
   *
   * Note: removing an entry does NOT delete the underlying PVC. The
   * operator surfaces `PersistenceReady=False` (`OrphanPersistenceVolumes`)
   * listing the now-unreferenced PVCs and leaves them intact so data is
   * never lost by accident. The only way to release the volumes is to
   * delete the `ContainerApp` itself, at which point owner-reference GC
   * releases the underlying PVs per the StorageClass `reclaimPolicy`.
   *
   * `size` and `storageClass` are immutable per entry —
   * the operator surfaces `PersistenceReady=False` (`ImmutablePersistenceChanged`)
   * and refuses to apply the workload until the change is reverted. Adding
   * or removing entries is allowed (subject to the orphan behavior above).
   */
  persistence?: PersistenceInput[] | null | undefined;
  /**
   * **Deprecated — use `ports`.** Ignored by the operator once the spec
   * carries a non-empty `ports`.
   */
  port?: number | null | undefined;
  /**
   * Ports the container listens on. PATCH semantics: `null` (omit) leaves
   * existing entries alone; an empty array clears them, falling back to the
   * deprecated single `port`; a non-empty array replaces the full list.
   */
  ports?: ContainerAppPortInput[] | null | undefined;
  replicas?: number | null | undefined;
  resourceMode?: ResourceMode | null | undefined;
  resourceTier?: ResourceTier | null | undefined;
  /**
   * If set, the patch will be rejected with 409 Conflict when the live object's
   * resourceVersion differs. Recommended for any UI-driven edit to prevent
   * silent last-write-wins on concurrent modifications.
   */
  resourceVersion?: string | null | undefined;
  secretRefs?: SecretRefInput[] | null | undefined;
}

/** Converts `PatchContainerAppCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchContainerAppCrdRequestBodySerializer = {
  parse(json: any): PatchContainerAppCrdRequestBody {
    return {
      ...extraProperties(json, [
        "clear_health_check",
        "clear_metrics",
        "custom_domains",
        "custom_resources",
        "enabled",
        "env",
        "expose_to_internet",
        "file_mounts",
        "health_check_path",
        "health_check_port",
        "image_pull_secrets",
        "image_repository",
        "image_tag",
        "metrics",
        "persistence",
        "port",
        "ports",
        "replicas",
        "resource_mode",
        "resource_tier",
        "resource_version",
        "secret_refs",
      ]),
      clearHealthCheck: json["clear_health_check"],
      clearMetrics: json["clear_metrics"],
      customDomains:
        json["custom_domains"] != null
          ? json["custom_domains"].map((item: any) =>
              CustomDomainInputSerializer.parse(item)
            )
          : json["custom_domains"],
      customResources:
        json["custom_resources"] != null
          ? CustomResourceInputSerializer.parse(json["custom_resources"])
          : json["custom_resources"],
      enabled: json["enabled"],
      env:
        json["env"] != null
          ? json["env"].map((item: any) => EnvVarInputSerializer.parse(item))
          : json["env"],
      exposeToInternet: json["expose_to_internet"],
      fileMounts:
        json["file_mounts"] != null
          ? json["file_mounts"].map((item: any) => FileMountInputSerializer.parse(item))
          : json["file_mounts"],
      healthCheckPath: json["health_check_path"],
      healthCheckPort: json["health_check_port"],
      imagePullSecrets: json["image_pull_secrets"],
      imageRepository: json["image_repository"],
      imageTag: json["image_tag"],
      metrics:
        json["metrics"] != null
          ? ContainerAppMetricsSerializer.parse(json["metrics"])
          : json["metrics"],
      persistence:
        json["persistence"] != null
          ? json["persistence"].map((item: any) => PersistenceInputSerializer.parse(item))
          : json["persistence"],
      port: json["port"],
      ports:
        json["ports"] != null
          ? json["ports"].map((item: any) => ContainerAppPortInputSerializer.parse(item))
          : json["ports"],
      replicas: json["replicas"],
      resourceMode:
        json["resource_mode"] != null
          ? ResourceModeSerializer.parse(json["resource_mode"])
          : json["resource_mode"],
      resourceTier:
        json["resource_tier"] != null
          ? ResourceTierSerializer.parse(json["resource_tier"])
          : json["resource_tier"],
      resourceVersion: json["resource_version"],
      secretRefs:
        json["secret_refs"] != null
          ? json["secret_refs"].map((item: any) => SecretRefInputSerializer.parse(item))
          : json["secret_refs"],
    };
  },

  serialize(value: PatchContainerAppCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "clearHealthCheck",
        "clearMetrics",
        "customDomains",
        "customResources",
        "enabled",
        "env",
        "exposeToInternet",
        "fileMounts",
        "healthCheckPath",
        "healthCheckPort",
        "imagePullSecrets",
        "imageRepository",
        "imageTag",
        "metrics",
        "persistence",
        "port",
        "ports",
        "replicas",
        "resourceMode",
        "resourceTier",
        "resourceVersion",
        "secretRefs",
      ]),
      clear_health_check: value.clearHealthCheck,
      clear_metrics: value.clearMetrics,
      custom_domains:
        value.customDomains != null
          ? value.customDomains.map((item: any) =>
              CustomDomainInputSerializer.serialize(item)
            )
          : value.customDomains,
      custom_resources:
        value.customResources != null
          ? CustomResourceInputSerializer.serialize(value.customResources)
          : value.customResources,
      enabled: value.enabled,
      env:
        value.env != null
          ? value.env.map((item: any) => EnvVarInputSerializer.serialize(item))
          : value.env,
      expose_to_internet: value.exposeToInternet,
      file_mounts:
        value.fileMounts != null
          ? value.fileMounts.map((item: any) => FileMountInputSerializer.serialize(item))
          : value.fileMounts,
      health_check_path: value.healthCheckPath,
      health_check_port: value.healthCheckPort,
      image_pull_secrets: value.imagePullSecrets,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
      metrics:
        value.metrics != null
          ? ContainerAppMetricsSerializer.serialize(value.metrics)
          : value.metrics,
      persistence:
        value.persistence != null
          ? value.persistence.map((item: any) =>
              PersistenceInputSerializer.serialize(item)
            )
          : value.persistence,
      port: value.port,
      ports:
        value.ports != null
          ? value.ports.map((item: any) =>
              ContainerAppPortInputSerializer.serialize(item)
            )
          : value.ports,
      replicas: value.replicas,
      resource_mode:
        value.resourceMode != null
          ? ResourceModeSerializer.serialize(value.resourceMode)
          : value.resourceMode,
      resource_tier:
        value.resourceTier != null
          ? ResourceTierSerializer.serialize(value.resourceTier)
          : value.resourceTier,
      resource_version: value.resourceVersion,
      secret_refs:
        value.secretRefs != null
          ? value.secretRefs.map((item: any) => SecretRefInputSerializer.serialize(item))
          : value.secretRefs,
    };
  },
};
