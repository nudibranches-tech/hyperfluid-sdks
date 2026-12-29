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
import { type ResourceMode, ResourceModeSerializer } from "./resourceMode.js";
import { type ResourceTier, ResourceTierSerializer } from "./resourceTier.js";
import { type SecretRefInput, SecretRefInputSerializer } from "./secretRefInput.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface CreateContainerAppCrdRequestBody {
  /**
   * With `image_source`: whether to create the default "Git sync failed"
   * alert rule. Absent means yes.
   */
  alertOnSyncFailure?: boolean | null | undefined;
  /**
   * Arguments passed to the main container's entrypoint. Empty (or omitted)
   * keeps the image's CMD.
   */
  args?: string[] | undefined;
  autoscaling?: AutoscalingSpec | null | undefined;
  /**
   * Env vars resolved from a bucket of the organization (endpoint, name,
   * credentials…). See `BucketRefInput`.
   */
  bucketRefs?: BucketRefInput[] | undefined;
  /**
   * Entrypoint of the main container. Empty (or omitted) keeps the image's
   * ENTRYPOINT.
   */
  command?: string[] | undefined;
  cronJob?: CronJobInput | null | undefined;
  /**
   * Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
   * `DomainVerification` for the platform to provision a route + cert; otherwise
   * the per-domain status sits in `PendingVerification` until the user completes
   * ownership verification.
   */
  customDomains?: CustomDomainInput[] | undefined;
  customResources?: CustomResourceInput | null | undefined;
  /**
   * Free-text description, at most 1000 characters. A blank value is the
   * same as leaving it out.
   */
  description?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  enabled: boolean;
  env?: EnvVarInput[] | undefined;
  /**
   * Whether to create internet-facing routes (platform host route and custom-domain
   * routes) for this app. Defaults to `false` — new apps are private by default.
   * When `false`, the platform keeps the ClusterIP Service so the app is still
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
  /**
   * Content digest (`sha256:<64 lowercase hex>`) that pins the literal
   * image: the pod runs `image_repository:image_tag@image_digest`, so what
   * runs is exactly what was built even if the tag moves. Refused with
   * `image_source`, whose digest comes from `hyperfluid.toml`. Absent leaves
   * the spec without a digest.
   */
  imageDigest?: string | null | undefined;
  /** Names of secrets from the secret store to use as image pull secrets. */
  imagePullSecrets?: string[] | undefined;
  /** Required unless `image_source` is set, and refused with it. */
  imageRepository?: string | undefined;
  imageSource?: ImageSource | null | undefined;
  /** Required unless `image_source` is set, and refused with it. */
  imageTag?: string | undefined;
  /**
   * Init containers, run to completion (in order) before the main
   * container starts. Each inherits the app's resolved env and persistent
   * volumes by default. Capped at 4 entries.
   */
  initContainers?: InitContainerInput[] | undefined;
  metrics?: ContainerAppMetrics | null | undefined;
  /**
   * Display name shown in the console, at most 255 characters. Several apps
   * may share one; only `slug` is unique.
   */
  name: string;
  network?: ContainerAppNetworkInput | null | undefined;
  /**
   * Persistent volumes attached to the container. Capped at 8
   * entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are
   * immutable after creation in v1 — volume expansion is not yet supported.
   */
  persistence?: PersistenceInput[] | undefined;
  /**
   * The placement group to run in, `shared-pool` included: id
   * from `GET .../placement-groups?product=ContainerApp`. Absent takes the
   * defaults, resolved by the platform when the app is created and never
   * written into the app. A group that does not exist or that the
   * organization may not use is refused with 422
   * `PLACEMENT_GROUP_NOT_USABLE`; a volume that would land on storage not
   * serving the group with 422 `STORAGE_NOT_SERVING`.
   */
  placementGroup?: string | null | undefined;
  /**
   * **Deprecated — use `ports`.** With `ports` omitted, it becomes the
   * app's single `http` port; it is never stored on the app itself.
   */
  port?: number | null | undefined;
  /**
   * Port forwarding: `true` lets principals holding
   * `container_app:port_forward` on this app open tunnels to its TCP ports
   * with `hfctl port-forward app/<slug> <port>`. Omit, or `false`, to keep
   * it off. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the
   * platform administrator keeps the `container_apps_port_forward` rule off.
   */
  portForward?: boolean | null | undefined;
  /**
   * Ports the container listens on. When present this replaces `port`.
   * Omitted along with `port`, or empty, the app listens on no port, which
   * no other application or internet visitor can reach; an empty array is
   * refused beside `port`, and either is refused with a health check that
   * has no port to probe.
   * Only the primary port gets a public route; the others are reachable
   * in-cluster through the app's Service.
   */
  ports?: ContainerAppPortInput[] | null | undefined;
  replicas?: number | undefined;
  resourceMode?: ResourceMode | null | undefined;
  resourceTier?: ResourceTier | null | undefined;
  secretRefs?: SecretRefInput[] | undefined;
  /**
   * The app's identifier, unique in its environment, used in its URL and
   * Kubernetes resource names; it cannot change later. Lowercase letters,
   * digits and single hyphens, not starting or ending with a hyphen, at most
   * 49 characters. Derived from `name` when omitted, so a `name` that is
   * already a valid slug is used as is.
   */
  slug?: string | null | undefined;
  /**
   * Tags shown on the app, under the platform tag rule: at most 20, none
   * blank, each at most 64 bytes, none reserved for the platform.
   */
  tags?: string[] | undefined;
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `CreateContainerAppCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateContainerAppCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateContainerAppCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alert_on_sync_failure",
        "args",
        "autoscaling",
        "bucket_refs",
        "command",
        "cron_job",
        "custom_domains",
        "custom_resources",
        "description",
        "egress",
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
        "name",
        "network",
        "persistence",
        "placement_group",
        "port",
        "port_forward",
        "ports",
        "replicas",
        "resource_mode",
        "resource_tier",
        "secret_refs",
        "slug",
        "tags",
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
          : undefined,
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
          : undefined,
      command:
        json["command"] != null
          ? decodeList(
              json["command"],
              path,
              "command",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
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
          : undefined,
      customResources:
        json["custom_resources"] != null
          ? CustomResourceInputSerializer.parse(
              json["custom_resources"],
              decodePath(path, "custom_resources")
            )
          : json["custom_resources"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      env:
        json["env"] != null
          ? decodeList(json["env"], path, "env", (item: any, p: string, i: number) =>
              EnvVarInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      exposeToInternet:
        json["expose_to_internet"] != null
          ? decodeBoolean(json["expose_to_internet"], path, "expose_to_internet")
          : undefined,
      fileMounts:
        json["file_mounts"] != null
          ? decodeList(
              json["file_mounts"],
              path,
              "file_mounts",
              (item: any, p: string, i: number) =>
                FileMountInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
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
          : undefined,
      imageRepository:
        json["image_repository"] != null
          ? decodeString(json["image_repository"], path, "image_repository")
          : undefined,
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
          : undefined,
      initContainers:
        json["init_containers"] != null
          ? decodeList(
              json["init_containers"],
              path,
              "init_containers",
              (item: any, p: string, i: number) =>
                InitContainerInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      metrics:
        json["metrics"] != null
          ? ContainerAppMetricsSerializer.parse(
              json["metrics"],
              decodePath(path, "metrics")
            )
          : json["metrics"],
      name: decodeString(json["name"], path, "name"),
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
          : undefined,
      placementGroup:
        json["placement_group"] != null
          ? decodeString(json["placement_group"], path, "placement_group")
          : json["placement_group"],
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
          : undefined,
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
      secretRefs:
        json["secret_refs"] != null
          ? decodeList(
              json["secret_refs"],
              path,
              "secret_refs",
              (item: any, p: string, i: number) =>
                SecretRefInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      volumeBackup:
        json["volume_backup"] != null
          ? VolumeBackupInputSerializer.parse(
              json["volume_backup"],
              decodePath(path, "volume_backup")
            )
          : json["volume_backup"],
    };
  },

  serialize(value: CreateContainerAppCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "alertOnSyncFailure",
        "args",
        "autoscaling",
        "bucketRefs",
        "command",
        "cronJob",
        "customDomains",
        "customResources",
        "description",
        "egress",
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
        "name",
        "network",
        "persistence",
        "placementGroup",
        "port",
        "portForward",
        "ports",
        "replicas",
        "resourceMode",
        "resourceTier",
        "secretRefs",
        "slug",
        "tags",
        "volumeBackup",
      ]),
      alert_on_sync_failure: value.alertOnSyncFailure,
      args: value.args,
      autoscaling:
        value.autoscaling != null
          ? AutoscalingSpecSerializer.serialize(value.autoscaling)
          : value.autoscaling,
      bucket_refs:
        value.bucketRefs != null
          ? value.bucketRefs.map((item: any) => BucketRefInputSerializer.serialize(item))
          : undefined,
      command: value.command,
      cron_job:
        value.cronJob != null
          ? CronJobInputSerializer.serialize(value.cronJob)
          : value.cronJob,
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
      description: value.description,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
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
          : undefined,
      metrics:
        value.metrics != null
          ? ContainerAppMetricsSerializer.serialize(value.metrics)
          : value.metrics,
      name: value.name,
      network:
        value.network != null
          ? ContainerAppNetworkInputSerializer.serialize(value.network)
          : value.network,
      persistence:
        value.persistence != null
          ? value.persistence.map((item: any) =>
              PersistenceInputSerializer.serialize(item)
            )
          : undefined,
      placement_group: value.placementGroup,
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
      secret_refs:
        value.secretRefs != null
          ? value.secretRefs.map((item: any) => SecretRefInputSerializer.serialize(item))
          : undefined,
      slug: value.slug,
      tags: value.tags,
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
