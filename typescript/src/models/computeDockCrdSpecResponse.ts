// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ComputeDockCrdPartition,
  ComputeDockCrdPartitionSerializer,
} from "./computeDockCrdPartition.js";

export interface ComputeDockCrdSpecResponse {
  accountingEnabled: boolean;
  autoSuspendEnabled: boolean;
  autoSuspendIdleMinutes?: number | null | undefined;
  enabled: boolean;
  engine: string;
  homeSize: string;
  homeStorageClass?: string | null | undefined;
  loginEnabled: boolean;
  loginReplicas: number;
  partitions: ComputeDockCrdPartition[];
  restApiEnabled: boolean;
  restApiReplicas: number;
  version?: string | null | undefined;
}

/** Converts `ComputeDockCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComputeDockCrdSpecResponseSerializer = {
  parse(json: any): ComputeDockCrdSpecResponse {
    return {
      ...extraProperties(json, [
        "accounting_enabled",
        "auto_suspend_enabled",
        "auto_suspend_idle_minutes",
        "enabled",
        "engine",
        "home_size",
        "home_storage_class",
        "login_enabled",
        "login_replicas",
        "partitions",
        "rest_api_enabled",
        "rest_api_replicas",
        "version",
      ]),
      accountingEnabled: json["accounting_enabled"],
      autoSuspendEnabled: json["auto_suspend_enabled"],
      autoSuspendIdleMinutes: json["auto_suspend_idle_minutes"],
      enabled: json["enabled"],
      engine: json["engine"],
      homeSize: json["home_size"],
      homeStorageClass: json["home_storage_class"],
      loginEnabled: json["login_enabled"],
      loginReplicas: json["login_replicas"],
      partitions: json["partitions"].map((item: any) =>
        ComputeDockCrdPartitionSerializer.parse(item)
      ),
      restApiEnabled: json["rest_api_enabled"],
      restApiReplicas: json["rest_api_replicas"],
      version: json["version"],
    };
  },

  serialize(value: ComputeDockCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "accountingEnabled",
        "autoSuspendEnabled",
        "autoSuspendIdleMinutes",
        "enabled",
        "engine",
        "homeSize",
        "homeStorageClass",
        "loginEnabled",
        "loginReplicas",
        "partitions",
        "restApiEnabled",
        "restApiReplicas",
        "version",
      ]),
      accounting_enabled: value.accountingEnabled,
      auto_suspend_enabled: value.autoSuspendEnabled,
      auto_suspend_idle_minutes: value.autoSuspendIdleMinutes,
      enabled: value.enabled,
      engine: value.engine,
      home_size: value.homeSize,
      home_storage_class: value.homeStorageClass,
      login_enabled: value.loginEnabled,
      login_replicas: value.loginReplicas,
      partitions: value.partitions.map((item: any) =>
        ComputeDockCrdPartitionSerializer.serialize(item)
      ),
      rest_api_enabled: value.restApiEnabled,
      rest_api_replicas: value.restApiReplicas,
      version: value.version,
    };
  },
};
