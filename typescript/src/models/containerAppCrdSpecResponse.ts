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
import {
  type BucketRefSpecResponse,
  BucketRefSpecResponseSerializer,
} from "./bucketRefSpecResponse.js";
import {
  type ContainerAppAuthStatus,
  ContainerAppAuthStatusSerializer,
} from "./containerAppAuthStatus.js";
import {
  type ContainerAppMetrics,
  ContainerAppMetricsSerializer,
} from "./containerAppMetrics.js";
import {
  type ContainerAppPortResponse,
  ContainerAppPortResponseSerializer,
} from "./containerAppPortResponse.js";
import { type CronJobResponse, CronJobResponseSerializer } from "./cronJobResponse.js";
import {
  type CustomDomainResponse,
  CustomDomainResponseSerializer,
} from "./customDomainResponse.js";
import {
  type EnvVarSpecResponse,
  EnvVarSpecResponseSerializer,
} from "./envVarSpecResponse.js";
import {
  type ExternalNetworkAttachment,
  ExternalNetworkAttachmentSerializer,
} from "./externalNetworkAttachment.js";
import {
  type ExternalNetworkAttachmentStatus,
  ExternalNetworkAttachmentStatusSerializer,
} from "./externalNetworkAttachmentStatus.js";
import {
  type FileMountResponse,
  FileMountResponseSerializer,
} from "./fileMountResponse.js";
import { type ImageSource, ImageSourceSerializer } from "./imageSource.js";
import {
  type ImageSourceStatus,
  ImageSourceStatusSerializer,
} from "./imageSourceStatus.js";
import {
  type InitContainerResponse,
  InitContainerResponseSerializer,
} from "./initContainerResponse.js";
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
   * With `image_source`: whether the default "Git sync failed" alert rule
   * is wanted.
   */
  alertOnSyncFailure?: boolean | null | undefined;
  /** Main container arguments override. Empty = the image's CMD. */
  args?: string[] | undefined;
  auth?: AuthSpec | null | undefined;
  authStatus?: ContainerAppAuthStatus | null | undefined;
  autoscaling?: AutoscalingSpec | null | undefined;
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
  /** Main container entrypoint override. Empty = the image's ENTRYPOINT. */
  command?: string[] | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  cronJob?: CronJobResponse | null | undefined;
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
  /**
   * The external networks (ADR-0093) the app is attached to, as written in
   * `spec.network.externalNetworks`. Absent when none.
   */
  externalNetworks?: ExternalNetworkAttachment[] | null | undefined;
  /**
   * What the operator observes of each attachment
   * (`status.externalNetworks`): the range carved, the pods' addresses, the
   * rules digest and the `Attached` condition. Absent until it reports.
   */
  externalNetworksStatus?: ExternalNetworkAttachmentStatus[] | null | undefined;
  fileMounts: FileMountResponse[];
  healthCheckPath?: string | null | undefined;
  healthCheckPort?: number | null | undefined;
  /** Digest the main image is pinned to, when there is one. */
  imageDigest?: string | null | undefined;
  imagePullSecrets: string[];
  imageRepository: string;
  imageSource?: ImageSource | null | undefined;
  imageSourceStatus?: ImageSourceStatus | null | undefined;
  imageTag: string;
  /**
   * Init containers, run to completion (in order) before the main
   * container starts. Defaults to empty so a newer hfctl (or any other
   * generated client) talking to a server that predates this field does
   * not fail to deserialize the response.
   */
  initContainers?: InitContainerResponse[] | undefined;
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
   * The placement group the owner chose (ADR-0070 D5), `spec.placementGroup`.
   * `None`: the app takes the defaults (where it runs is in the app's
   * `placement`).
   */
  placementGroup?: string | null | undefined;
  /**
   * **Deprecated — read `ports`.** The primary port, or the raw
   * `network.port` for an app that predates `ports`. `null` once neither
   * exists — a raw TCP/UDP app has no port to single out.
   */
  port?: number | null | undefined;
  /**
   * Whether port forwarding (`spec.portForward`, ADR-0062) is on for this
   * app: principals holding `container_app:port_forward` on it can open
   * tunnels to its TCP ports. Tunnels open only while the platform's rules
   * allow them too (`port_forward_allowed`). Absent (an older console)
   * reads as off.
   */
  portForward?: boolean | undefined;
  /**
   * Whether the platform allows port forwarding for this app's
   * organization: the effective `container_apps_port_forward` security
   * rule, which folds in the platform-wide `port_forward` rule and the
   * availability. Off means a platform administrator must allow it before
   * the owner's flag (`port_forward`) can take effect. Read-only, never
   * accepted as input. An older console does not send it.
   */
  portForwardAllowed?: boolean | undefined;
  /**
   * Every port the app publishes, with the deprecated single-`port` form
   * already folded in — an app that has never been edited since `ports`
   * landed still reports one entry here.
   */
  ports: ContainerAppPortResponse[];
  /**
   * Replicas of a Deployment app; 0 for a CronJob app, which keeps none
   * running between its runs.
   */
  replicas: number;
  resourceMode: ResourceMode | (string & {});
  resourceTier?: (ResourceTier | (string & {})) | null | undefined;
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
  /**
   * Whether the app's volumes are backed up (ADR-0063 D2): its `volumeBackup` choice, or
   * always for the source-control forge.
   */
  volumeBackupEnabled?: boolean | undefined;
  /**
   * The backup target (its name) the app's volume points go to, `null` for the platform's
   * placement. Never set for the source-control forge.
   */
  volumeBackupTarget?: string | null | undefined;
}

/** Converts `ContainerAppCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): ContainerAppCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alert_on_sync_failure",
        "args",
        "auth",
        "auth_status",
        "autoscaling",
        "bonus_cpu_millis",
        "bucket_refs",
        "command",
        "cpu_limit",
        "cpu_request",
        "cron_job",
        "custom_domains",
        "enabled",
        "entitlement_cpu_millis",
        "env",
        "expose_to_internet",
        "external_networks",
        "external_networks_status",
        "file_mounts",
        "health_check_path",
        "health_check_port",
        "image_digest",
        "image_pull_secrets",
        "image_repository",
        "image_source",
        "image_source_status",
        "image_tag",
        "init_containers",
        "memory_limit",
        "memory_limit_bytes",
        "memory_request",
        "memory_request_bytes",
        "metrics",
        "persistence",
        "placement_group",
        "port",
        "port_forward",
        "port_forward_allowed",
        "ports",
        "replicas",
        "resource_mode",
        "resource_tier",
        "resource_version",
        "rightsizing",
        "secret_refs",
        "tag_is_floating",
        "volume_backup_enabled",
        "volume_backup_target",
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
      auth:
        json["auth"] != null
          ? AuthSpecSerializer.parse(json["auth"], decodePath(path, "auth"))
          : json["auth"],
      authStatus:
        json["auth_status"] != null
          ? ContainerAppAuthStatusSerializer.parse(
              json["auth_status"],
              decodePath(path, "auth_status")
            )
          : json["auth_status"],
      autoscaling:
        json["autoscaling"] != null
          ? AutoscalingSpecSerializer.parse(
              json["autoscaling"],
              decodePath(path, "autoscaling")
            )
          : json["autoscaling"],
      bonusCpuMillis:
        json["bonus_cpu_millis"] != null
          ? decodeInteger(json["bonus_cpu_millis"], path, "bonus_cpu_millis")
          : json["bonus_cpu_millis"],
      bucketRefs: decodeList(
        json["bucket_refs"],
        path,
        "bucket_refs",
        (item: any, p: string, i: number) =>
          BucketRefSpecResponseSerializer.parse(item, decodePath(p, i))
      ),
      command:
        json["command"] != null
          ? decodeList(
              json["command"],
              path,
              "command",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      cpuLimit:
        json["cpu_limit"] != null
          ? decodeString(json["cpu_limit"], path, "cpu_limit")
          : json["cpu_limit"],
      cpuRequest:
        json["cpu_request"] != null
          ? decodeString(json["cpu_request"], path, "cpu_request")
          : json["cpu_request"],
      cronJob:
        json["cron_job"] != null
          ? CronJobResponseSerializer.parse(
              json["cron_job"],
              decodePath(path, "cron_job")
            )
          : json["cron_job"],
      customDomains: decodeList(
        json["custom_domains"],
        path,
        "custom_domains",
        (item: any, p: string, i: number) =>
          CustomDomainResponseSerializer.parse(item, decodePath(p, i))
      ),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      entitlementCpuMillis:
        json["entitlement_cpu_millis"] != null
          ? decodeInteger(json["entitlement_cpu_millis"], path, "entitlement_cpu_millis")
          : json["entitlement_cpu_millis"],
      env: decodeList(json["env"], path, "env", (item: any, p: string, i: number) =>
        EnvVarSpecResponseSerializer.parse(item, decodePath(p, i))
      ),
      exposeToInternet: decodeBoolean(
        json["expose_to_internet"],
        path,
        "expose_to_internet"
      ),
      externalNetworks:
        json["external_networks"] != null
          ? decodeList(
              json["external_networks"],
              path,
              "external_networks",
              (item: any, p: string, i: number) =>
                ExternalNetworkAttachmentSerializer.parse(item, decodePath(p, i))
            )
          : json["external_networks"],
      externalNetworksStatus:
        json["external_networks_status"] != null
          ? decodeList(
              json["external_networks_status"],
              path,
              "external_networks_status",
              (item: any, p: string, i: number) =>
                ExternalNetworkAttachmentStatusSerializer.parse(item, decodePath(p, i))
            )
          : json["external_networks_status"],
      fileMounts: decodeList(
        json["file_mounts"],
        path,
        "file_mounts",
        (item: any, p: string, i: number) =>
          FileMountResponseSerializer.parse(item, decodePath(p, i))
      ),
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
      imagePullSecrets: decodeList(
        json["image_pull_secrets"],
        path,
        "image_pull_secrets",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      imageRepository: decodeString(json["image_repository"], path, "image_repository"),
      imageSource:
        json["image_source"] != null
          ? ImageSourceSerializer.parse(
              json["image_source"],
              decodePath(path, "image_source")
            )
          : json["image_source"],
      imageSourceStatus:
        json["image_source_status"] != null
          ? ImageSourceStatusSerializer.parse(
              json["image_source_status"],
              decodePath(path, "image_source_status")
            )
          : json["image_source_status"],
      imageTag: decodeString(json["image_tag"], path, "image_tag"),
      initContainers:
        json["init_containers"] != null
          ? decodeList(
              json["init_containers"],
              path,
              "init_containers",
              (item: any, p: string, i: number) =>
                InitContainerResponseSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      memoryLimit:
        json["memory_limit"] != null
          ? decodeString(json["memory_limit"], path, "memory_limit")
          : json["memory_limit"],
      memoryLimitBytes:
        json["memory_limit_bytes"] != null
          ? decodeInteger(json["memory_limit_bytes"], path, "memory_limit_bytes")
          : json["memory_limit_bytes"],
      memoryRequest:
        json["memory_request"] != null
          ? decodeString(json["memory_request"], path, "memory_request")
          : json["memory_request"],
      memoryRequestBytes:
        json["memory_request_bytes"] != null
          ? decodeInteger(json["memory_request_bytes"], path, "memory_request_bytes")
          : json["memory_request_bytes"],
      metrics:
        json["metrics"] != null
          ? ContainerAppMetricsSerializer.parse(
              json["metrics"],
              decodePath(path, "metrics")
            )
          : json["metrics"],
      persistence: decodeList(
        json["persistence"],
        path,
        "persistence",
        (item: any, p: string, i: number) =>
          PersistenceResponseSerializer.parse(item, decodePath(p, i))
      ),
      placementGroup:
        json["placement_group"] != null
          ? decodeString(json["placement_group"], path, "placement_group")
          : json["placement_group"],
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : undefined,
      portForwardAllowed:
        json["port_forward_allowed"] != null
          ? decodeBoolean(json["port_forward_allowed"], path, "port_forward_allowed")
          : undefined,
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        ContainerAppPortResponseSerializer.parse(item, decodePath(p, i))
      ),
      replicas: decodeInteger(json["replicas"], path, "replicas"),
      resourceMode: ResourceModeSerializer.parse(
        json["resource_mode"],
        decodePath(path, "resource_mode")
      ),
      resourceTier:
        json["resource_tier"] != null
          ? ResourceTierSerializer.parse(
              json["resource_tier"],
              decodePath(path, "resource_tier")
            )
          : json["resource_tier"],
      resourceVersion: decodeString(json["resource_version"], path, "resource_version"),
      rightsizing:
        json["rightsizing"] != null
          ? RightsizingSuggestionResponseSerializer.parse(
              json["rightsizing"],
              decodePath(path, "rightsizing")
            )
          : json["rightsizing"],
      secretRefs: decodeList(
        json["secret_refs"],
        path,
        "secret_refs",
        (item: any, p: string, i: number) =>
          SecretRefSpecResponseSerializer.parse(item, decodePath(p, i))
      ),
      tagIsFloating: decodeBoolean(json["tag_is_floating"], path, "tag_is_floating"),
      volumeBackupEnabled:
        json["volume_backup_enabled"] != null
          ? decodeBoolean(json["volume_backup_enabled"], path, "volume_backup_enabled")
          : undefined,
      volumeBackupTarget:
        json["volume_backup_target"] != null
          ? decodeString(json["volume_backup_target"], path, "volume_backup_target")
          : json["volume_backup_target"],
    };
  },

  serialize(value: ContainerAppCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "alertOnSyncFailure",
        "args",
        "auth",
        "authStatus",
        "autoscaling",
        "bonusCpuMillis",
        "bucketRefs",
        "command",
        "cpuLimit",
        "cpuRequest",
        "cronJob",
        "customDomains",
        "enabled",
        "entitlementCpuMillis",
        "env",
        "exposeToInternet",
        "externalNetworks",
        "externalNetworksStatus",
        "fileMounts",
        "healthCheckPath",
        "healthCheckPort",
        "imageDigest",
        "imagePullSecrets",
        "imageRepository",
        "imageSource",
        "imageSourceStatus",
        "imageTag",
        "initContainers",
        "memoryLimit",
        "memoryLimitBytes",
        "memoryRequest",
        "memoryRequestBytes",
        "metrics",
        "persistence",
        "placementGroup",
        "port",
        "portForward",
        "portForwardAllowed",
        "ports",
        "replicas",
        "resourceMode",
        "resourceTier",
        "resourceVersion",
        "rightsizing",
        "secretRefs",
        "tagIsFloating",
        "volumeBackupEnabled",
        "volumeBackupTarget",
      ]),
      alert_on_sync_failure: value.alertOnSyncFailure,
      args: value.args,
      auth: value.auth != null ? AuthSpecSerializer.serialize(value.auth) : value.auth,
      auth_status:
        value.authStatus != null
          ? ContainerAppAuthStatusSerializer.serialize(value.authStatus)
          : value.authStatus,
      autoscaling:
        value.autoscaling != null
          ? AutoscalingSpecSerializer.serialize(value.autoscaling)
          : value.autoscaling,
      bonus_cpu_millis: value.bonusCpuMillis,
      bucket_refs: value.bucketRefs.map((item: any) =>
        BucketRefSpecResponseSerializer.serialize(item)
      ),
      command: value.command,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      cron_job:
        value.cronJob != null
          ? CronJobResponseSerializer.serialize(value.cronJob)
          : value.cronJob,
      custom_domains: value.customDomains.map((item: any) =>
        CustomDomainResponseSerializer.serialize(item)
      ),
      enabled: value.enabled,
      entitlement_cpu_millis: value.entitlementCpuMillis,
      env: value.env.map((item: any) => EnvVarSpecResponseSerializer.serialize(item)),
      expose_to_internet: value.exposeToInternet,
      external_networks:
        value.externalNetworks != null
          ? value.externalNetworks.map((item: any) =>
              ExternalNetworkAttachmentSerializer.serialize(item)
            )
          : value.externalNetworks,
      external_networks_status:
        value.externalNetworksStatus != null
          ? value.externalNetworksStatus.map((item: any) =>
              ExternalNetworkAttachmentStatusSerializer.serialize(item)
            )
          : value.externalNetworksStatus,
      file_mounts: value.fileMounts.map((item: any) =>
        FileMountResponseSerializer.serialize(item)
      ),
      health_check_path: value.healthCheckPath,
      health_check_port: value.healthCheckPort,
      image_digest: value.imageDigest,
      image_pull_secrets: value.imagePullSecrets,
      image_repository: value.imageRepository,
      image_source:
        value.imageSource != null
          ? ImageSourceSerializer.serialize(value.imageSource)
          : value.imageSource,
      image_source_status:
        value.imageSourceStatus != null
          ? ImageSourceStatusSerializer.serialize(value.imageSourceStatus)
          : value.imageSourceStatus,
      image_tag: value.imageTag,
      init_containers:
        value.initContainers != null
          ? value.initContainers.map((item: any) =>
              InitContainerResponseSerializer.serialize(item)
            )
          : undefined,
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
      placement_group: value.placementGroup,
      port: value.port,
      port_forward: value.portForward,
      port_forward_allowed: value.portForwardAllowed,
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
      volume_backup_enabled: value.volumeBackupEnabled,
      volume_backup_target: value.volumeBackupTarget,
    };
  },
};
