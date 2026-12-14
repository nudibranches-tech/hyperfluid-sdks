// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CaptureSummary, CaptureSummarySerializer } from "./captureSummary.js";
import { type DesignCheck, DesignCheckSerializer } from "./designCheck.js";
import { type DesignFeature, DesignFeatureSerializer } from "./designFeature.js";
import { type DesignRole, DesignRoleSerializer } from "./designRole.js";
import { type DesignScreen, DesignScreenSerializer } from "./designScreen.js";
import { type DesignSource, DesignSourceSerializer } from "./designSource.js";
import {
  type DesignSourceOption,
  DesignSourceOptionSerializer,
} from "./designSourceOption.js";
import { type DesignSystemFact, DesignSystemFactSerializer } from "./designSystemFact.js";
import { type TemplateFact, TemplateFactSerializer } from "./templateFact.js";
import {
  type TranslationMissing,
  TranslationMissingSerializer,
} from "./translationMissing.js";
/** The Design tab (`GET …/products/{id}/design`). */
export interface DesignView {
  capture?: CaptureSummary | null | undefined;
  checks: DesignCheck[];
  designSystem?: DesignSystemFact | null | undefined;
  /** Pages the last crawl of the app found (Describe what's built); `None`: never crawled. */
  discoveredPages?: number | null | undefined;
  features: DesignFeature[];
  /** What went wrong reading the Spec or `yggdrasil.yaml` at that commit. */
  issues: string[];
  languages: string[];
  roles: DesignRole[];
  screens: DesignScreen[];
  source: DesignSource;
  /** The version bar: the releases, newest first, then the head of `main`. */
  sources: DesignSourceOption[];
  template?: TemplateFact | null | undefined;
  translations: TranslationMissing[];
}

/** Converts `DesignView` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignViewSerializer = {
  parse(json: any, path = "$"): DesignView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capture",
        "checks",
        "design_system",
        "discovered_pages",
        "features",
        "issues",
        "languages",
        "roles",
        "screens",
        "source",
        "sources",
        "template",
        "translations",
      ]),
      capture:
        json["capture"] != null
          ? CaptureSummarySerializer.parse(json["capture"], decodePath(path, "capture"))
          : json["capture"],
      checks: decodeList(
        json["checks"],
        path,
        "checks",
        (item: any, p: string, i: number) =>
          DesignCheckSerializer.parse(item, decodePath(p, i))
      ),
      designSystem:
        json["design_system"] != null
          ? DesignSystemFactSerializer.parse(
              json["design_system"],
              decodePath(path, "design_system")
            )
          : json["design_system"],
      discoveredPages:
        json["discovered_pages"] != null
          ? decodeInteger(json["discovered_pages"], path, "discovered_pages")
          : json["discovered_pages"],
      features: decodeList(
        json["features"],
        path,
        "features",
        (item: any, p: string, i: number) =>
          DesignFeatureSerializer.parse(item, decodePath(p, i))
      ),
      issues: decodeList(
        json["issues"],
        path,
        "issues",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      languages: decodeList(
        json["languages"],
        path,
        "languages",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        DesignRoleSerializer.parse(item, decodePath(p, i))
      ),
      screens: decodeList(
        json["screens"],
        path,
        "screens",
        (item: any, p: string, i: number) =>
          DesignScreenSerializer.parse(item, decodePath(p, i))
      ),
      source: DesignSourceSerializer.parse(json["source"], decodePath(path, "source")),
      sources: decodeList(
        json["sources"],
        path,
        "sources",
        (item: any, p: string, i: number) =>
          DesignSourceOptionSerializer.parse(item, decodePath(p, i))
      ),
      template:
        json["template"] != null
          ? TemplateFactSerializer.parse(json["template"], decodePath(path, "template"))
          : json["template"],
      translations: decodeList(
        json["translations"],
        path,
        "translations",
        (item: any, p: string, i: number) =>
          TranslationMissingSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: DesignView): any {
    return {
      ...extraProperties(value, [
        "capture",
        "checks",
        "designSystem",
        "discoveredPages",
        "features",
        "issues",
        "languages",
        "roles",
        "screens",
        "source",
        "sources",
        "template",
        "translations",
      ]),
      capture:
        value.capture != null
          ? CaptureSummarySerializer.serialize(value.capture)
          : value.capture,
      checks: value.checks.map((item: any) => DesignCheckSerializer.serialize(item)),
      design_system:
        value.designSystem != null
          ? DesignSystemFactSerializer.serialize(value.designSystem)
          : value.designSystem,
      discovered_pages: value.discoveredPages,
      features: value.features.map((item: any) =>
        DesignFeatureSerializer.serialize(item)
      ),
      issues: value.issues,
      languages: value.languages,
      roles: value.roles.map((item: any) => DesignRoleSerializer.serialize(item)),
      screens: value.screens.map((item: any) => DesignScreenSerializer.serialize(item)),
      source: DesignSourceSerializer.serialize(value.source),
      sources: value.sources.map((item: any) =>
        DesignSourceOptionSerializer.serialize(item)
      ),
      template:
        value.template != null
          ? TemplateFactSerializer.serialize(value.template)
          : value.template,
      translations: value.translations.map((item: any) =>
        TranslationMissingSerializer.serialize(item)
      ),
    };
  },
};
