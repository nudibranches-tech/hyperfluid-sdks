// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeNumber,
  decodeObject,
  decodeString,
} from "../decode.js";
/** What a caller chooses when it instantiates a template. */
export interface InstantiateAlertRuleTemplateBody {
  /**
   * Channels of the organization to deliver to. Empty or omitted: the
   * organization's default routing.
   */
  channelIds?: string[] | undefined;
  criticalValue?: number | null | undefined;
  /** The template's own duration when omitted. */
  forSeconds?: number | null | undefined;
  /** Display name of the resource on the alert. The id when omitted. */
  resourceName?: string | null | undefined;
  /**
   * The id of the watched resource: the Kafka service, stream connector,
   * Flink deployment or database the template's kind names.
   */
  resourceRef: string;
  /**
   * Omit both tiers for the template's defaults. Setting one sets exactly the
   * tiers given.
   */
  warningValue?: number | null | undefined;
}

/** Converts `InstantiateAlertRuleTemplateBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstantiateAlertRuleTemplateBodySerializer = {
  parse(json: any, path = "$"): InstantiateAlertRuleTemplateBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "channel_ids",
        "critical_value",
        "for_seconds",
        "resource_name",
        "resource_ref",
        "warning_value",
      ]),
      channelIds:
        json["channel_ids"] != null
          ? decodeList(
              json["channel_ids"],
              path,
              "channel_ids",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      criticalValue:
        json["critical_value"] != null
          ? decodeNumber(json["critical_value"], path, "critical_value")
          : json["critical_value"],
      forSeconds:
        json["for_seconds"] != null
          ? decodeInteger(json["for_seconds"], path, "for_seconds")
          : json["for_seconds"],
      resourceName:
        json["resource_name"] != null
          ? decodeString(json["resource_name"], path, "resource_name")
          : json["resource_name"],
      resourceRef: decodeString(json["resource_ref"], path, "resource_ref"),
      warningValue:
        json["warning_value"] != null
          ? decodeNumber(json["warning_value"], path, "warning_value")
          : json["warning_value"],
    };
  },

  serialize(value: InstantiateAlertRuleTemplateBody): any {
    return {
      ...extraProperties(value, [
        "channelIds",
        "criticalValue",
        "forSeconds",
        "resourceName",
        "resourceRef",
        "warningValue",
      ]),
      channel_ids: value.channelIds,
      critical_value: value.criticalValue,
      for_seconds: value.forSeconds,
      resource_name: value.resourceName,
      resource_ref: value.resourceRef,
      warning_value: value.warningValue,
    };
  },
};
