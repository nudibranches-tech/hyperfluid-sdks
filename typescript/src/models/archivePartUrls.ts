// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type MultipartPartUrl, MultipartPartUrlSerializer } from "./multipartPartUrl.js";

export interface ArchivePartUrls {
  /** Valid for 15 minutes, in the order asked. */
  partUrls: MultipartPartUrl[];
}

/** Converts `ArchivePartUrls` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchivePartUrlsSerializer = {
  parse(json: any, path = "$"): ArchivePartUrls {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["part_urls"]),
      partUrls: decodeList(
        json["part_urls"],
        path,
        "part_urls",
        (item: any, p: string, i: number) =>
          MultipartPartUrlSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ArchivePartUrls): any {
    return {
      ...extraProperties(value, ["partUrls"]),
      part_urls: value.partUrls.map((item: any) =>
        MultipartPartUrlSerializer.serialize(item)
      ),
    };
  },
};
