// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AuthSpec, AuthSpecSerializer } from "./authSpec.js";
import { type AutoscalingSpec, AutoscalingSpecSerializer } from "./autoscalingSpec.js";
import { type BucketRefInput, BucketRefInputSerializer } from "./bucketRefInput.js";
import {
  type ContainerAppMetrics,
  ContainerAppMetricsSerializer,
} from "./containerAppMetrics.js";
import {
  type ContainerAppNetworkInput,
  ContainerAppNetworkInputSerializer,
} from "./containerAppNetworkInput.js";
import {
  type ContainerAppPortInput,
  ContainerAppPortInputSerializer,
} from "./containerAppPortInput.js";
import { type CronJobInput, CronJobInputSerializer } from "./cronJobInput.js";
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
import { type ImageSource, ImageSourceSerializer } from "./imageSource.js";
import {
  type InitContainerInput,
  InitContainerInputSerializer,
} from "./initContainerInput.js";
import { type PersistenceInput, PersistenceInputSerializer } from "./persistenceInput.js";
import { type PlacementEditDto, PlacementEditDtoSerializer } from "./placementEditDto.js";
import { type ResourceMode, ResourceModeSerializer } from "./resourceMode.js";
import { type ResourceTier, ResourceTierSerializer } from "./resourceTier.js";
import { type SecretRefInput, SecretRefInputSerializer } from "./secretRefInput.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";

export interface PatchContainerAppCrdRequestBody {
  /**
   * Enable or disable the default "Git sync failed" alert rule of an app
   * with a Git source. Omit to leave it unchanged.
   */
  alertOnSyncFailure?: boolean | null | undefined;
  /**
   * Main container arguments. PATCH semantics: `null` (omit) leaves the
   * current value alone; an empty array clears it back to the image's CMD;
   * a non-empty array replaces it.
   */
  args?: string[] | null | undefined;
  auth?: AuthSpec | null | undefined;
  autoscaling?: AutoscalingSpec | null | undefined;
  /**
   * Env vars resolved from a bucket of the organization. PATCH semantics:
   * `null` (omit) leaves the bucket-sourced entries alone; an array (empty
   * included) replaces them all. Admitted like the create's `bucket_refs`.
   */
  bucketRefs?: BucketRefInput[] | null | undefined;
  /** When `true`, turns sign-in off. Mutually exclusive with `auth`. */
  clearAuth?: boolean | null | undefined;
  /**
   * When `true`, removes the autoscaling: the app runs `replicas` again.
   * Mutually exclusive with `autoscaling`.
   */
  clearAutoscaling?: boolean | null | undefined;
  /**
   * When `true`, turns a CronJob app back into a Deployment of one replica
   * (the same body may set `replicas` and `autoscaling`), on the resources
   * it had. Mutually exclusive with `cron_job`; 400 for an app that is not a
   * CronJob.
   */
  clearCronJob?: boolean | null | undefined;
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
   * Main container entrypoint. PATCH semantics: `null` (omit) leaves the
   * current value alone; an empty array clears it back to the image's
   * ENTRYPOINT; a non-empty array replaces it.
   */
  command?: string[] | null | undefined;
  /**
   * Must be `true` to lower the replica reservation (`replicas`, or
   * `autoscaling.maxReplicas` for an autoscaled app) of an app with a
   * `perReplica` volume: the volumes of the replicas above the new
   * reservation are deleted once those replicas are gone, with their data.
   * Without it such a patch is refused with 400. Stopping the app
   * (`enabled: false`) keeps every volume and needs no confirmation.
   */
  confirmVolumeDeletion?: boolean | null | undefined;
  cronJob?: CronJobInput | null | undefined;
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
  /**
   * Pins the literal image to this content digest (`sha256:<64 lowercase
   * hex>`): the pod runs `repository:tag@digest`. Sent with a new
   * `image_repository` or `image_tag`, it pins the new image; a new image
   * sent without it drops the old pin. Omit to leave the digest as the rest
   * of the patch leaves it. Refused with 409 while a Git source is attached.
   */
  imageDigest?: string | null | undefined;
  /** Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set. */
  imagePullSecrets?: string[] | null | undefined;
  /** Refused with 409 while a Git source is attached: Git owns the image. */
  imageRepository?: string | null | undefined;
  imageSource?: ImageSource | null | undefined;
  /** Refused with 409 while a Git source is attached: Git owns the image. */
  imageTag?: string | null | undefined;
  /**
   * Init containers. PATCH semantics: `null` (omit) leaves existing entries
   * alone, which is what protects a template-provisioned init container
   * (e.g. Forgejo's `bootstrap-oidc`) from an unrelated edit; an empty
   * array clears every entry; a non-empty array replaces the full list.
   */
  initContainers?: InitContainerInput[] | null | undefined;
  metrics?: ContainerAppMetrics | null | undefined;
  network?: ContainerAppNetworkInput | null | undefined;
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
  placement?: PlacementEditDto | null | undefined;
  /**
   * **Deprecated — use `ports`.** On an app without `ports` it becomes the
   * app's single `http` port; once the app has `ports` it is ignored. It is
   * never written to the CR itself.
   */
  port?: number | null | undefined;
  /**
   * Turn port forwarding (ADR-0062) on (`true`) or off (`false`) for this
   * app: while on, principals holding `container_app:port_forward` on it can
   * open tunnels to its TCP ports with `hfctl port-forward app/<slug> <port>`.
   * Omit to leave it unchanged. `true` is refused with 403
   * `PORT_FORWARD_DISABLED` while the platform keeps the
   * `container_apps_port_forward` rule off, and with 400 for an app that
   * backs a dev workstation; `false` is always accepted.
   */
  portForward?: boolean | null | undefined;
  /**
   * Ports the container listens on. PATCH semantics: `null` (omit) leaves
   * existing entries alone; an array replaces the full list and drops the
   * deprecated `port`, an empty one leaving the app listening on no port,
   * which no other application or internet visitor can reach.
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
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `PatchContainerAppCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchContainerAppCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchContainerAppCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alert_on_sync_failure",
        "args",
        "auth",
        "autoscaling",
        "bucket_refs",
        "clear_auth",
        "clear_autoscaling",
        "clear_cron_job",
        "clear_health_check",
        "clear_metrics",
        "command",
        "confirm_volume_deletion",
        "cron_job",
        "custom_domains",
        "custom_resources",
        "enabled",
        "env",
        "expose_to_internet",
        "file_mounts",
        "health_check_path",
        "health_check_port",
        "image_digest",
        "image_pull_secrets",
        "image_repository",
        "image_source",
        "image_tag",
        "init_containers",
        "metrics",
        "network",
        "persistence",
        "placement",
        "port",
        "port_forward",
        "ports",
        "replicas",
        "resource_mode",
        "resource_tier",
        "resource_version",
        "secret_refs",
        "volume_backup",
      ]),
      alertOnSyncFailure:
        json["alert_on_sync_failure"] != null
          ? decodeBoolean(json["alert_on_sync_failure"], path, "alert_on_sync_failure")
          : json["alert_on_sync_failure"],
      args:
        json["args"] != null
          ? decodeList(json["args"], path, "args", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["args"],
      auth:
        json["auth"] != null
          ? AuthSpecSerializer.parse(json["auth"], decodePath(path, "auth"))
          : json["auth"],
      autoscaling:
        json["autoscaling"] != null
          ? AutoscalingSpecSerializer.parse(
              json["autoscaling"],
              decodePath(path, "autoscaling")
            )
          : json["autoscaling"],
      bucketRefs:
        json["bucket_refs"] != null
          ? decodeList(
              json["bucket_refs"],
              path,
              "bucket_refs",
              (item: any, p: string, i: number) =>
                BucketRefInputSerializer.parse(item, decodePath(p, i))
            )
          : json["bucket_refs"],
      clearAuth:
        json["clear_auth"] != null
          ? decodeBoolean(json["clear_auth"], path, "clear_auth")
          : json["clear_auth"],
      clearAutoscaling:
        json["clear_autoscaling"] != null
          ? decodeBoolean(json["clear_autoscaling"], path, "clear_autoscaling")
          : json["clear_autoscaling"],
      clearCronJob:
        json["clear_cron_job"] != null
          ? decodeBoolean(json["clear_cron_job"], path, "clear_cron_job")
          : json["clear_cron_job"],
      clearHealthCheck:
        json["clear_health_check"] != null
          ? decodeBoolean(json["clear_health_check"], path, "clear_health_check")
          : json["clear_health_check"],
      clearMetrics:
        json["clear_metrics"] != null
          ? decodeBoolean(json["clear_metrics"], path, "clear_metrics")
          : json["clear_metrics"],
      command:
        json["command"] != null
          ? decodeList(
              json["command"],
              path,
              "command",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["command"],
      confirmVolumeDeletion:
        json["confirm_volume_deletion"] != null
          ? decodeBoolean(
              json["confirm_volume_deletion"],
              path,
              "confirm_volume_deletion"
            )
          : json["confirm_volume_deletion"],
      cronJob:
        json["cron_job"] != null
          ? CronJobInputSerializer.parse(json["cron_job"], decodePath(path, "cron_job"))
          : json["cron_job"],
      customDomains:
        json["custom_domains"] != null
          ? decodeList(
              json["custom_domains"],
              path,
              "custom_domains",
              (item: any, p: string, i: number) =>
                CustomDomainInputSerializer.parse(item, decodePath(p, i))
            )
          : json["custom_domains"],
      customResources:
        json["custom_resources"] != null
          ? CustomResourceInputSerializer.parse(
              json["custom_resources"],
              decodePath(path, "custom_resources")
            )
          : json["custom_resources"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : json["enabled"],
      env:
        json["env"] != null
          ? decodeList(json["env"], path, "env", (item: any, p: string, i: number) =>
              EnvVarInputSerializer.parse(item, decodePath(p, i))
            )
          : json["env"],
      exposeToInternet:
        json["expose_to_internet"] != null
          ? decodeBoolean(json["expose_to_internet"], path, "expose_to_internet")
          : json["expose_to_internet"],
      fileMounts:
        json["file_mounts"] != null
          ? decodeList(
              json["file_mounts"],
              path,
              "file_mounts",
              (item: any, p: string, i: number) =>
                FileMountInputSerializer.parse(item, decodePath(p, i))
            )
          : json["file_mounts"],
      healthCheckPath:
        json["health_check_path"] != null
          ? decodeString(json["health_check_path"], path, "health_check_path")
          : json["health_check_path"],
      healthCheckPort:
        json["health_check_port"] != null
          ? decodeInteger(json["health_check_port"], path, "health_check_port")
          : json["health_check_port"],
      imageDigest:
        json["image_digest"] != null
          ? decodeString(json["image_digest"], path, "image_digest")
          : json["image_digest"],
      imagePullSecrets:
        json["image_pull_secrets"] != null
          ? decodeList(
              json["image_pull_secrets"],
              path,
              "image_pull_secrets",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["image_pull_secrets"],
      imageRepository:
        json["image_repository"] != null
          ? decodeString(json["image_repository"], path, "image_repository")
          : json["image_repository"],
      imageSource:
        json["image_source"] != null
          ? ImageSourceSerializer.parse(
              json["image_source"],
              decodePath(path, "image_source")
            )
          : json["image_source"],
      imageTag:
        json["image_tag"] != null
          ? decodeString(json["image_tag"], path, "image_tag")
          : json["image_tag"],
      initContainers:
        json["init_containers"] != null
          ? decodeList(
              json["init_containers"],
              path,
              "init_containers",
              (item: any, p: string, i: number) =>
                InitContainerInputSerializer.parse(item, decodePath(p, i))
            )
          : json["init_containers"],
      metrics:
        json["metrics"] != null
          ? ContainerAppMetricsSerializer.parse(
              json["metrics"],
              decodePath(path, "metrics")
            )
          : json["metrics"],
      network:
        json["network"] != null
          ? ContainerAppNetworkInputSerializer.parse(
              json["network"],
              decodePath(path, "network")
            )
          : json["network"],
      persistence:
        json["persistence"] != null
          ? decodeList(
              json["persistence"],
              path,
              "persistence",
              (item: any, p: string, i: number) =>
                PersistenceInputSerializer.parse(item, decodePath(p, i))
            )
          : json["persistence"],
      placement:
        json["placement"] != null
          ? PlacementEditDtoSerializer.parse(
              json["placement"],
              decodePath(path, "placement")
            )
          : json["placement"],
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : json["port_forward"],
      ports:
        json["ports"] != null
          ? decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
              ContainerAppPortInputSerializer.parse(item, decodePath(p, i))
            )
          : json["ports"],
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
      resourceMode:
        json["resource_mode"] != null
          ? ResourceModeSerializer.parse(
              json["resource_mode"],
              decodePath(path, "resource_mode")
            )
          : json["resource_mode"],
      resourceTier:
        json["resource_tier"] != null
          ? ResourceTierSerializer.parse(
              json["resource_tier"],
              decodePath(path, "resource_tier")
            )
          : json["resource_tier"],
      resourceVersion:
        json["resource_version"] != null
          ? decodeString(json["resource_version"], path, "resource_version")
          : json["resource_version"],
      secretRefs:
        json["secret_refs"] != null
          ? decodeList(
              json["secret_refs"],
              path,
              "secret_refs",
              (item: any, p: string, i: number) =>
                SecretRefInputSerializer.parse(item, decodePath(p, i))
            )
          : json["secret_refs"],
      volumeBackup:
        json["volume_backup"] != null
          ? VolumeBackupInputSerializer.parse(
              json["volume_backup"],
              decodePath(path, "volume_backup")
            )
          : json["volume_backup"],
    };
  },

  serialize(value: PatchContainerAppCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "alertOnSyncFailure",
        "args",
        "auth",
        "autoscaling",
        "bucketRefs",
        "clearAuth",
        "clearAutoscaling",
        "clearCronJob",
        "clearHealthCheck",
        "clearMetrics",
        "command",
        "confirmVolumeDeletion",
        "cronJob",
        "customDomains",
        "customResources",
        "enabled",
        "env",
        "exposeToInternet",
        "fileMounts",
        "healthCheckPath",
        "healthCheckPort",
        "imageDigest",
        "imagePullSecrets",
        "imageRepository",
        "imageSource",
        "imageTag",
        "initContainers",
        "metrics",
        "network",
        "persistence",
        "placement",
        "port",
        "portForward",
        "ports",
        "replicas",
        "resourceMode",
        "resourceTier",
        "resourceVersion",
        "secretRefs",
        "volumeBackup",
      ]),
      alert_on_sync_failure: value.alertOnSyncFailure,
      args: value.args,
      auth: value.auth != null ? AuthSpecSerializer.serialize(value.auth) : value.auth,
      autoscaling:
        value.autoscaling != null
          ? AutoscalingSpecSerializer.serialize(value.autoscaling)
          : value.autoscaling,
      bucket_refs:
        value.bucketRefs != null
          ? value.bucketRefs.map((item: any) => BucketRefInputSerializer.serialize(item))
          : value.bucketRefs,
      clear_auth: value.clearAuth,
      clear_autoscaling: value.clearAutoscaling,
      clear_cron_job: value.clearCronJob,
      clear_health_check: value.clearHealthCheck,
      clear_metrics: value.clearMetrics,
      command: value.command,
      confirm_volume_deletion: value.confirmVolumeDeletion,
      cron_job:
        value.cronJob != null
          ? CronJobInputSerializer.serialize(value.cronJob)
          : value.cronJob,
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
      image_digest: value.imageDigest,
      image_pull_secrets: value.imagePullSecrets,
      image_repository: value.imageRepository,
      image_source:
        value.imageSource != null
          ? ImageSourceSerializer.serialize(value.imageSource)
          : value.imageSource,
      image_tag: value.imageTag,
      init_containers:
        value.initContainers != null
          ? value.initContainers.map((item: any) =>
              InitContainerInputSerializer.serialize(item)
            )
          : value.initContainers,
      metrics:
        value.metrics != null
          ? ContainerAppMetricsSerializer.serialize(value.metrics)
          : value.metrics,
      network:
        value.network != null
          ? ContainerAppNetworkInputSerializer.serialize(value.network)
          : value.network,
      persistence:
        value.persistence != null
          ? value.persistence.map((item: any) =>
              PersistenceInputSerializer.serialize(item)
            )
          : value.persistence,
      placement:
        value.placement != null
          ? PlacementEditDtoSerializer.serialize(value.placement)
          : value.placement,
      port: value.port,
      port_forward: value.portForward,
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
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
