// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type PublicSignupSizeOption,
  PublicSignupSizeOptionSerializer,
} from "./publicSignupSizeOption.js";
import { type SignupFieldMode, SignupFieldModeSerializer } from "./signupFieldMode.js";
import {
  type SignupIntendedUseOption,
  SignupIntendedUseOptionSerializer,
} from "./signupIntendedUseOption.js";
import {
  type SignupRequesterKindOption,
  SignupRequesterKindOptionSerializer,
} from "./signupRequesterKindOption.js";
/** The public read the landing, signup and invitation pages make on load. */
export interface PublicSignupPageSettings {
  /**
   * Strength of the glow behind the public pages, in percent: 0 draws no
   * glow, 100 the strongest.
   */
  backgroundIntensity: number;
  /**
   * `#rrggbb` colour of the soft glow behind the public pages, or null for
   * the theme colour.
   */
  backgroundTint?: string | null | undefined;
  intendedUseMode: SignupFieldMode | (string & {});
  /**
   * The choices of "How do you plan to use the trial?", in display order.
   * 1 to 5.
   */
  intendedUseOptions: SignupIntendedUseOption[];
  /**
   * External https images shown after the Hyperfluid logo, in display
   * order. At most 4, possibly none.
   */
  partnerLogoUrls: string[];
  requesterKindMode: SignupFieldMode | (string & {});
  /** The choices of "You are signing up as", in display order. 1 to 5. */
  requesterKindOptions: SignupRequesterKindOption[];
  /** The sizes to pick from, in display order. Never empty. */
  sizeOptions: PublicSignupSizeOption[];
  useCaseMode: SignupFieldMode | (string & {});
}

/** Converts `PublicSignupPageSettings` values from (`parse`) and to (`serialize`) their JSON form. */
export const PublicSignupPageSettingsSerializer = {
  parse(json: any, path = "$"): PublicSignupPageSettings {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "background_intensity",
        "background_tint",
        "intended_use_mode",
        "intended_use_options",
        "partner_logo_urls",
        "requester_kind_mode",
        "requester_kind_options",
        "size_options",
        "use_case_mode",
      ]),
      backgroundIntensity: decodeInteger(
        json["background_intensity"],
        path,
        "background_intensity"
      ),
      backgroundTint:
        json["background_tint"] != null
          ? decodeString(json["background_tint"], path, "background_tint")
          : json["background_tint"],
      intendedUseMode: SignupFieldModeSerializer.parse(
        json["intended_use_mode"],
        decodePath(path, "intended_use_mode")
      ),
      intendedUseOptions: decodeList(
        json["intended_use_options"],
        path,
        "intended_use_options",
        (item: any, p: string, i: number) =>
          SignupIntendedUseOptionSerializer.parse(item, decodePath(p, i))
      ),
      partnerLogoUrls: decodeList(
        json["partner_logo_urls"],
        path,
        "partner_logo_urls",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      requesterKindMode: SignupFieldModeSerializer.parse(
        json["requester_kind_mode"],
        decodePath(path, "requester_kind_mode")
      ),
      requesterKindOptions: decodeList(
        json["requester_kind_options"],
        path,
        "requester_kind_options",
        (item: any, p: string, i: number) =>
          SignupRequesterKindOptionSerializer.parse(item, decodePath(p, i))
      ),
      sizeOptions: decodeList(
        json["size_options"],
        path,
        "size_options",
        (item: any, p: string, i: number) =>
          PublicSignupSizeOptionSerializer.parse(item, decodePath(p, i))
      ),
      useCaseMode: SignupFieldModeSerializer.parse(
        json["use_case_mode"],
        decodePath(path, "use_case_mode")
      ),
    };
  },

  serialize(value: PublicSignupPageSettings): any {
    return {
      ...extraProperties(value, [
        "backgroundIntensity",
        "backgroundTint",
        "intendedUseMode",
        "intendedUseOptions",
        "partnerLogoUrls",
        "requesterKindMode",
        "requesterKindOptions",
        "sizeOptions",
        "useCaseMode",
      ]),
      background_intensity: value.backgroundIntensity,
      background_tint: value.backgroundTint,
      intended_use_mode: SignupFieldModeSerializer.serialize(value.intendedUseMode),
      intended_use_options: value.intendedUseOptions.map((item: any) =>
        SignupIntendedUseOptionSerializer.serialize(item)
      ),
      partner_logo_urls: value.partnerLogoUrls,
      requester_kind_mode: SignupFieldModeSerializer.serialize(value.requesterKindMode),
      requester_kind_options: value.requesterKindOptions.map((item: any) =>
        SignupRequesterKindOptionSerializer.serialize(item)
      ),
      size_options: value.sizeOptions.map((item: any) =>
        PublicSignupSizeOptionSerializer.serialize(item)
      ),
      use_case_mode: SignupFieldModeSerializer.serialize(value.useCaseMode),
    };
  },
};
