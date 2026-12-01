// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EffectiveVolumeBackend,
  EffectiveVolumeBackendSerializer,
} from "./effectiveVolumeBackend.js";
import { type HfVolumePhase, HfVolumePhaseSerializer } from "./hfVolumePhase.js";
import {
  type VolumeAttachmentDto,
  VolumeAttachmentDtoSerializer,
} from "./volumeAttachmentDto.js";

export interface VolumeResponse {
  attachment?: VolumeAttachmentDto | null | undefined;
  /** Usable capacity of the claim in bytes, once the claim is bound. */
  capacityBytes?: number | null | undefined;
  /** The conditions the operator last reported. */
  conditions: unknown;
  createdAt: Date;
  description?: string | null | undefined;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
  /**
   * Whether the volume's storage class can grow a bound claim. Absent
   * until the operator has found out.
   */
  expandable?: boolean | null | undefined;
  harborId: string;
  id: string;
  name: string;
  organizationId: string;
  phase: HfVolumePhase | (string & {});
  /** The size the volume was created or last grown to, in GiB. */
  sizeGib: number;
  updatedAt: Date;
  /**
   * Whether the volume is backed up (`spec.volumeBackup`). Set by the single-volume read
   * and the patch only; `null` in lists or when the resource could not be read.
   */
  volumeBackupEnabled?: boolean | null | undefined;
  /** The backup target (its name) the volume's points go to, `null` for the platform's. */
  volumeBackupTarget?: string | null | undefined;
}

/** Converts `VolumeResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeResponseSerializer = {
  parse(json: any, path = "$"): VolumeResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attachment",
        "capacity_bytes",
        "conditions",
        "created_at",
        "description",
        "effective_volume_backend",
        "expandable",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "phase",
        "size_gib",
        "updated_at",
        "volume_backup_enabled",
        "volume_backup_target",
      ]),
      attachment:
        json["attachment"] != null
          ? VolumeAttachmentDtoSerializer.parse(
              json["attachment"],
              decodePath(path, "attachment")
            )
          : json["attachment"],
      capacityBytes:
        json["capacity_bytes"] != null
          ? decodeInteger(json["capacity_bytes"], path, "capacity_bytes")
          : json["capacity_bytes"],
      conditions: json["conditions"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      effectiveVolumeBackend:
        json["effective_volume_backend"] != null
          ? EffectiveVolumeBackendSerializer.parse(
              json["effective_volume_backend"],
              decodePath(path, "effective_volume_backend")
            )
          : json["effective_volume_backend"],
      expandable:
        json["expandable"] != null
          ? decodeBoolean(json["expandable"], path, "expandable")
          : json["expandable"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase: HfVolumePhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
      sizeGib: decodeInteger(json["size_gib"], path, "size_gib"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      volumeBackupEnabled:
        json["volume_backup_enabled"] != null
          ? decodeBoolean(json["volume_backup_enabled"], path, "volume_backup_enabled")
          : json["volume_backup_enabled"],
      volumeBackupTarget:
        json["volume_backup_target"] != null
          ? decodeString(json["volume_backup_target"], path, "volume_backup_target")
          : json["volume_backup_target"],
    };
  },

  serialize(value: VolumeResponse): any {
    return {
      ...extraProperties(value, [
        "attachment",
        "capacityBytes",
        "conditions",
        "createdAt",
        "description",
        "effectiveVolumeBackend",
        "expandable",
        "harborId",
        "id",
        "name",
        "organizationId",
        "phase",
        "sizeGib",
        "updatedAt",
        "volumeBackupEnabled",
        "volumeBackupTarget",
      ]),
      attachment:
        value.attachment != null
          ? VolumeAttachmentDtoSerializer.serialize(value.attachment)
          : value.attachment,
      capacity_bytes: value.capacityBytes,
      conditions: value.conditions,
      created_at: value.createdAt,
      description: value.description,
      effective_volume_backend:
        value.effectiveVolumeBackend != null
          ? EffectiveVolumeBackendSerializer.serialize(value.effectiveVolumeBackend)
          : value.effectiveVolumeBackend,
      expandable: value.expandable,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      phase: HfVolumePhaseSerializer.serialize(value.phase),
      size_gib: value.sizeGib,
      updated_at: value.updatedAt,
      volume_backup_enabled: value.volumeBackupEnabled,
      volume_backup_target: value.volumeBackupTarget,
    };
  },
};
