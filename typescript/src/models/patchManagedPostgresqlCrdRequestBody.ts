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
import { type BackupPlacement, BackupPlacementSerializer } from "./backupPlacement.js";
import { type BackupPolicy, BackupPolicySerializer } from "./backupPolicy.js";
import { type Configuration, ConfigurationSerializer } from "./configuration.js";
import { type NodeTier, NodeTierSerializer } from "./nodeTier.js";
import { type PitrRequest, PitrRequestSerializer } from "./pitrRequest.js";
import { type PlacementEditDto, PlacementEditDtoSerializer } from "./placementEditDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface PatchManagedPostgresqlCrdRequestBody {
  backupPlacement?: BackupPlacement | null | undefined;
  backupPolicy?: BackupPolicy | null | undefined;
  /**
   * Attach a backup target (by id) to a database that has none yet, which
   * enables its backups. Refused with 409 once it archives somewhere: moving
   * it would strand its backups on the old target. Re-sending the current
   * target is a no-op. Absent leaves the current target unchanged.
   */
  backupTargetId?: string | null | undefined;
  configuration?: Configuration | null | undefined;
  /** Optional description */
  description?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  /**
   * When false, no external NodePort Service is created and no public endpoint
   * is published. Flippable after creation.
   */
  exposeToInternet?: boolean | null | undefined;
  /**
   * `true` lets the organization's members who hold
   * `managed_postgresql:sql_read` or `managed_postgresql:sql_write` on this
   * database sign in to it with their own account; `false` takes the field
   * off the resource. Either way the instances restart one at a time.
   * Absent leaves it unchanged. `true` needs PostgreSQL or PostGIS 18 and
   * the organization's `managed_postgresql_identity_login` security rule;
   * `false` is always accepted.
   */
  identityLogin?: boolean | null | undefined;
  nodeTier?: NodeTier | null | undefined;
  pitr?: PitrRequest | null | undefined;
  placement?: PlacementEditDto | null | undefined;
  /**
   * `true` lets principals holding
   * `managed_postgresql:port_forward` on this database open
   * `hfctl port-forward` tunnels to its PostgreSQL port; `false` turns it
   * off (written to the resource as `false`). Absent leaves it unchanged.
   * `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform
   * administrator keeps the `managed_postgresql_port_forward` security rule
   * off; `false` is always accepted.
   */
  portForward?: boolean | null | undefined;
  /** Storage capacity in GB (1-30) */
  storageCapacity?: number | null | undefined;
  /** User-defined tags */
  tags?: string[] | null | undefined;
}

/** Converts `PatchManagedPostgresqlCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchManagedPostgresqlCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchManagedPostgresqlCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_placement",
        "backup_policy",
        "backup_target_id",
        "configuration",
        "description",
        "egress",
        "expose_to_internet",
        "identity_login",
        "node_tier",
        "pitr",
        "placement",
        "port_forward",
        "storage_capacity",
        "tags",
      ]),
      backupPlacement:
        json["backup_placement"] != null
          ? BackupPlacementSerializer.parse(
              json["backup_placement"],
              decodePath(path, "backup_placement")
            )
          : json["backup_placement"],
      backupPolicy:
        json["backup_policy"] != null
          ? BackupPolicySerializer.parse(
              json["backup_policy"],
              decodePath(path, "backup_policy")
            )
          : json["backup_policy"],
      backupTargetId:
        json["backup_target_id"] != null
          ? decodeString(json["backup_target_id"], path, "backup_target_id")
          : json["backup_target_id"],
      configuration:
        json["configuration"] != null
          ? ConfigurationSerializer.parse(
              json["configuration"],
              decodePath(path, "configuration")
            )
          : json["configuration"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      exposeToInternet:
        json["expose_to_internet"] != null
          ? decodeBoolean(json["expose_to_internet"], path, "expose_to_internet")
          : json["expose_to_internet"],
      identityLogin:
        json["identity_login"] != null
          ? decodeBoolean(json["identity_login"], path, "identity_login")
          : json["identity_login"],
      nodeTier:
        json["node_tier"] != null
          ? NodeTierSerializer.parse(json["node_tier"], decodePath(path, "node_tier"))
          : json["node_tier"],
      pitr:
        json["pitr"] != null
          ? PitrRequestSerializer.parse(json["pitr"], decodePath(path, "pitr"))
          : json["pitr"],
      placement:
        json["placement"] != null
          ? PlacementEditDtoSerializer.parse(
              json["placement"],
              decodePath(path, "placement")
            )
          : json["placement"],
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : json["port_forward"],
      storageCapacity:
        json["storage_capacity"] != null
          ? decodeInteger(json["storage_capacity"], path, "storage_capacity")
          : json["storage_capacity"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
    };
  },

  serialize(value: PatchManagedPostgresqlCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "backupPlacement",
        "backupPolicy",
        "backupTargetId",
        "configuration",
        "description",
        "egress",
        "exposeToInternet",
        "identityLogin",
        "nodeTier",
        "pitr",
        "placement",
        "portForward",
        "storageCapacity",
        "tags",
      ]),
      backup_placement:
        value.backupPlacement != null
          ? BackupPlacementSerializer.serialize(value.backupPlacement)
          : value.backupPlacement,
      backup_policy:
        value.backupPolicy != null
          ? BackupPolicySerializer.serialize(value.backupPolicy)
          : value.backupPolicy,
      backup_target_id: value.backupTargetId,
      configuration:
        value.configuration != null
          ? ConfigurationSerializer.serialize(value.configuration)
          : value.configuration,
      description: value.description,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      expose_to_internet: value.exposeToInternet,
      identity_login: value.identityLogin,
      node_tier:
        value.nodeTier != null
          ? NodeTierSerializer.serialize(value.nodeTier)
          : value.nodeTier,
      pitr: value.pitr != null ? PitrRequestSerializer.serialize(value.pitr) : value.pitr,
      placement:
        value.placement != null
          ? PlacementEditDtoSerializer.serialize(value.placement)
          : value.placement,
      port_forward: value.portForward,
      storage_capacity: value.storageCapacity,
      tags: value.tags,
    };
  },
};
