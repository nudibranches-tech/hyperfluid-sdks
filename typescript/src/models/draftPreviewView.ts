// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type DraftPreview, DraftPreviewSerializer } from "./draftPreview.js";
/** The live draft of a Change for the caller, when there is one. */
export interface DraftPreviewView {
  draftPreview?: DraftPreview | null | undefined;
}

/** Converts `DraftPreviewView` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftPreviewViewSerializer = {
  parse(json: any, path = "$"): DraftPreviewView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["draft_preview"]),
      draftPreview:
        json["draft_preview"] != null
          ? DraftPreviewSerializer.parse(
              json["draft_preview"],
              decodePath(path, "draft_preview")
            )
          : json["draft_preview"],
    };
  },

  serialize(value: DraftPreviewView): any {
    return {
      ...extraProperties(value, ["draftPreview"]),
      draft_preview:
        value.draftPreview != null
          ? DraftPreviewSerializer.serialize(value.draftPreview)
          : value.draftPreview,
    };
  },
};
