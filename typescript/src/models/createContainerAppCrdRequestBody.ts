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

export interface CreateContainerAppCrdRequestBody {
  /**
   * Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
   * `DomainVerification` for the operator to provision a route + cert; otherwise
   * the per-domain status sits in `PendingVerification` until the user completes
   * ownership verification.
   */
  customDomains?: CustomDomainInput[] | undefined;
  customResources?: CustomResourceInput | null | undefined;
  enabled: boolean;
  env?: EnvVarInput[] | undefined;
  /**
   * Whether to create internet-facing routes (platform host route and custom-domain
   * routes) for this app. Defaults to `false` — new apps are private by default.
   * When `false`, the operator keeps the ClusterIP Service so the app is still
   * reachable in-cluster. Set to `true` to opt into a public endpoint explicitly.
   */
  exposeToInternet?: boolean | undefined;
  /**
   * Files to mount into the container at startup. Each entry is either an
   * inline literal or a reference to a platform secret. Inline content is
   * hard-capped at 8 KiB per file and 32 KiB total across all entries —
   * file mounts are for small configs, not data.
   */
  fileMounts?: FileMountInput[] | undefined;
  healthCheckPath?: string | null | undefined;
  healthCheckPort?: number | null | undefined;
  /** Names of secrets from the secret store to use as image pull secrets. */
  imagePullSecrets?: string[] | undefined;
  imageRepository: string;
  imageTag: string;
  metrics?: ContainerAppMetrics | null | undefined;
  /** Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen. */
  name: string;
  /**
   * Persistent volumes attached to the container. Each entry is reconciled
   * into a `PersistentVolumeClaim` owned by the `ContainerApp`. Capped at 8
   * entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are
   * immutable after creation in v1 — volume expansion is not yet supported.
   */
  persistence?: PersistenceInput[] | undefined;
  /**
   * **Deprecated — use `ports`.** Written to the CR only when supplied, so
   * a request that omits it leaves the field off the spec entirely.
   */
  port?: number | null | undefined;
  /**
   * Ports the container listens on. When non-empty this replaces `port`.
   * Only the primary port gets a public route; the others are reachable
   * in-cluster through the app's Service.
   */
  ports?: ContainerAppPortInput[] | undefined;
  replicas?: number | undefined;
  resourceMode?: ResourceMode | null | undefined;
  resourceTier?: ResourceTier | null | undefined;
  secretRefs?: SecretRefInput[] | undefined;
}

/** Converts `CreateContainerAppCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateContainerAppCrdRequestBodySerializer = {
  parse(json: any): CreateContainerAppCrdRequestBody {
    return {
      ...extraProperties(json, [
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
        "name",
        "persistence",
        "port",
        "ports",
        "replicas",
        "resource_mode",
        "resource_tier",
        "secret_refs",
      ]),
      customDomains:
        json["custom_domains"] != null
          ? json["custom_domains"].map((item: any) =>
              CustomDomainInputSerializer.parse(item)
            )
          : undefined,
      customResources:
        json["custom_resources"] != null
          ? CustomResourceInputSerializer.parse(json["custom_resources"])
          : json["custom_resources"],
      enabled: json["enabled"],
      env:
        json["env"] != null
          ? json["env"].map((item: any) => EnvVarInputSerializer.parse(item))
          : undefined,
      exposeToInternet: json["expose_to_internet"],
      fileMounts:
        json["file_mounts"] != null
          ? json["file_mounts"].map((item: any) => FileMountInputSerializer.parse(item))
          : undefined,
      healthCheckPath: json["health_check_path"],
      healthCheckPort: json["health_check_port"],
      imagePullSecrets: json["image_pull_secrets"],
      imageRepository: json["image_repository"],
      imageTag: json["image_tag"],
      metrics:
        json["metrics"] != null
          ? ContainerAppMetricsSerializer.parse(json["metrics"])
          : json["metrics"],
      name: json["name"],
      persistence:
        json["persistence"] != null
          ? json["persistence"].map((item: any) => PersistenceInputSerializer.parse(item))
          : undefined,
      port: json["port"],
      ports:
        json["ports"] != null
          ? json["ports"].map((item: any) => ContainerAppPortInputSerializer.parse(item))
          : undefined,
      replicas: json["replicas"],
      resourceMode:
        json["resource_mode"] != null
          ? ResourceModeSerializer.parse(json["resource_mode"])
          : json["resource_mode"],
      resourceTier:
        json["resource_tier"] != null
          ? ResourceTierSerializer.parse(json["resource_tier"])
          : json["resource_tier"],
      secretRefs:
        json["secret_refs"] != null
          ? json["secret_refs"].map((item: any) => SecretRefInputSerializer.parse(item))
          : undefined,
    };
  },

  serialize(value: CreateContainerAppCrdRequestBody): any {
    return {
      ...extraProperties(value, [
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
        "name",
        "persistence",
        "port",
        "ports",
        "replicas",
        "resourceMode",
        "resourceTier",
        "secretRefs",
      ]),
      custom_domains:
        value.customDomains != null
          ? value.customDomains.map((item: any) =>
              CustomDomainInputSerializer.serialize(item)
            )
          : undefined,
      custom_resources:
        value.customResources != null
          ? CustomResourceInputSerializer.serialize(value.customResources)
          : value.customResources,
      enabled: value.enabled,
      env:
        value.env != null
          ? value.env.map((item: any) => EnvVarInputSerializer.serialize(item))
          : undefined,
      expose_to_internet: value.exposeToInternet,
      file_mounts:
        value.fileMounts != null
          ? value.fileMounts.map((item: any) => FileMountInputSerializer.serialize(item))
          : undefined,
      health_check_path: value.healthCheckPath,
      health_check_port: value.healthCheckPort,
      image_pull_secrets: value.imagePullSecrets,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
      metrics:
        value.metrics != null
          ? ContainerAppMetricsSerializer.serialize(value.metrics)
          : value.metrics,
      name: value.name,
      persistence:
        value.persistence != null
          ? value.persistence.map((item: any) =>
              PersistenceInputSerializer.serialize(item)
            )
          : undefined,
      port: value.port,
      ports:
        value.ports != null
          ? value.ports.map((item: any) =>
              ContainerAppPortInputSerializer.serialize(item)
            )
          : undefined,
      replicas: value.replicas,
      resource_mode:
        value.resourceMode != null
          ? ResourceModeSerializer.serialize(value.resourceMode)
          : value.resourceMode,
      resource_tier:
        value.resourceTier != null
          ? ResourceTierSerializer.serialize(value.resourceTier)
          : value.resourceTier,
      secret_refs:
        value.secretRefs != null
          ? value.secretRefs.map((item: any) => SecretRefInputSerializer.serialize(item))
          : undefined,
    };
  },
};
