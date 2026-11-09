// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RabbitMqPlugin, RabbitMqPluginSerializer } from "./rabbitMqPlugin.js";

export interface HfRabbitMqResponse {
  amqpPort?: number | null | undefined;
  createdAt: Date;
  description?: string | null | undefined;
  harborId: string;
  host?: string | null | undefined;
  id: string;
  /** Pinned image; absent when the broker tracks the platform default. */
  image?: string | null | undefined;
  managementPort?: number | null | undefined;
  message?: string | null | undefined;
  name: string;
  organizationId: string;
  phase?: string | null | undefined;
  plugins: (RabbitMqPlugin | (string & {}))[];
  readyReplicas?: number | null | undefined;
  /** Pinned node count; absent when the user did not set it. */
  replicas?: number | null | undefined;
  slug: string;
  /** Pinned volume size; absent when the user did not set it. */
  storage?: string | null | undefined;
  tags: string[];
  updatedAt: Date;
}

/** Converts `HfRabbitMqResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfRabbitMqResponseSerializer = {
  parse(json: any, path = "$"): HfRabbitMqResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "amqp_port",
        "created_at",
        "description",
        "harbor_id",
        "host",
        "id",
        "image",
        "management_port",
        "message",
        "name",
        "organization_id",
        "phase",
        "plugins",
        "ready_replicas",
        "replicas",
        "slug",
        "storage",
        "tags",
        "updated_at",
      ]),
      amqpPort:
        json["amqp_port"] != null
          ? decodeInteger(json["amqp_port"], path, "amqp_port")
          : json["amqp_port"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      host:
        json["host"] != null ? decodeString(json["host"], path, "host") : json["host"],
      id: decodeString(json["id"], path, "id"),
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      managementPort:
        json["management_port"] != null
          ? decodeInteger(json["management_port"], path, "management_port")
          : json["management_port"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      plugins: decodeList(
        json["plugins"],
        path,
        "plugins",
        (item: any, p: string, i: number) =>
          RabbitMqPluginSerializer.parse(item, decodePath(p, i))
      ),
      readyReplicas:
        json["ready_replicas"] != null
          ? decodeInteger(json["ready_replicas"], path, "ready_replicas")
          : json["ready_replicas"],
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
      slug: decodeString(json["slug"], path, "slug"),
      storage:
        json["storage"] != null
          ? decodeString(json["storage"], path, "storage")
          : json["storage"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: HfRabbitMqResponse): any {
    return {
      ...extraProperties(value, [
        "amqpPort",
        "createdAt",
        "description",
        "harborId",
        "host",
        "id",
        "image",
        "managementPort",
        "message",
        "name",
        "organizationId",
        "phase",
        "plugins",
        "readyReplicas",
        "replicas",
        "slug",
        "storage",
        "tags",
        "updatedAt",
      ]),
      amqp_port: value.amqpPort,
      created_at: value.createdAt,
      description: value.description,
      harbor_id: value.harborId,
      host: value.host,
      id: value.id,
      image: value.image,
      management_port: value.managementPort,
      message: value.message,
      name: value.name,
      organization_id: value.organizationId,
      phase: value.phase,
      plugins: value.plugins.map((item: any) => RabbitMqPluginSerializer.serialize(item)),
      ready_replicas: value.readyReplicas,
      replicas: value.replicas,
      slug: value.slug,
      storage: value.storage,
      tags: value.tags,
      updated_at: value.updatedAt,
    };
  },
};
