// this file is @generated
import { extraProperties } from "../json.js";
import { type MetricSeriesDto, MetricSeriesDtoSerializer } from "./metricSeriesDto.js";
import { type PanelKind, PanelKindSerializer } from "./panelKind.js";
import { type Unit, UnitSerializer } from "./unit.js";

export interface MetricPanelDto {
  id: string;
  kind: PanelKind;
  series: MetricSeriesDto[];
  title: string;
  unit: Unit;
}

/** Converts `MetricPanelDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetricPanelDtoSerializer = {
  parse(json: any): MetricPanelDto {
    return {
      ...extraProperties(json, ["id", "kind", "series", "title", "unit"]),
      id: json["id"],
      kind: PanelKindSerializer.parse(json["kind"]),
      series: json["series"].map((item: any) => MetricSeriesDtoSerializer.parse(item)),
      title: json["title"],
      unit: UnitSerializer.parse(json["unit"]),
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
