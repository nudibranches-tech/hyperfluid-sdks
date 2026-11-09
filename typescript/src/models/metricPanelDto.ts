// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type MetricSeriesDto, MetricSeriesDtoSerializer } from "./metricSeriesDto.js";
import { type PanelKind, PanelKindSerializer } from "./panelKind.js";
import { type Unit, UnitSerializer } from "./unit.js";

export interface MetricPanelDto {
  id: string;
  kind: PanelKind | (string & {});
  series: MetricSeriesDto[];
  title: string;
  unit: Unit | (string & {});
}

/** Converts `MetricPanelDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetricPanelDtoSerializer = {
  parse(json: any, path = "$"): MetricPanelDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind", "series", "title", "unit"]),
      id: decodeString(json["id"], path, "id"),
      kind: PanelKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      series: decodeList(
        json["series"],
        path,
        "series",
        (item: any, p: string, i: number) =>
          MetricSeriesDtoSerializer.parse(item, decodePath(p, i))
      ),
      title: decodeString(json["title"], path, "title"),
      unit: UnitSerializer.parse(json["unit"], decodePath(path, "unit")),
    };
  },

  serialize(value: MetricPanelDto): any {
    return {
      ...extraProperties(value, ["id", "kind", "series", "title", "unit"]),
      id: value.id,
      kind: PanelKindSerializer.serialize(value.kind),
      series: value.series.map((item: any) => MetricSeriesDtoSerializer.serialize(item)),
      title: value.title,
      unit: UnitSerializer.serialize(value.unit),
    };
  },
};
