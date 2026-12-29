// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type FlinkSqlColumnDto,
  FlinkSqlColumnDtoSerializer,
} from "./flinkSqlColumnDto.js";
/** One page of an operation's results. */
export interface FlinkSqlResultsResponse {
  columns: FlinkSqlColumnDto[];
  endOfStream: boolean;
  /** Pass it as `token` to fetch the next page; absent when there is no next page. */
  nextToken?: string | null | undefined;
  /** One array per row, one JSON value per column. At most 1000 rows per operation. */
  rows: { [key: string]: unknown }[][];
  /** Rows were dropped to stay within the 1000-row cap. No page follows. */
  truncated: boolean;
}

/** Converts `FlinkSqlResultsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkSqlResultsResponseSerializer = {
  parse(json: any, path = "$"): FlinkSqlResultsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "columns",
        "end_of_stream",
        "next_token",
        "rows",
        "truncated",
      ]),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          FlinkSqlColumnDtoSerializer.parse(item, decodePath(p, i))
      ),
      endOfStream: decodeBoolean(json["end_of_stream"], path, "end_of_stream"),
      nextToken:
        json["next_token"] != null
          ? decodeString(json["next_token"], path, "next_token")
          : json["next_token"],
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        decodeList(item, p, i, (item: any, p: string, i: number) =>
          decodeMap(item, p, i, (entry: any) => entry)
        )
      ),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: FlinkSqlResultsResponse): any {
    return {
      ...extraProperties(value, [
        "columns",
        "endOfStream",
        "nextToken",
        "rows",
        "truncated",
      ]),
      columns: value.columns.map((item: any) =>
        FlinkSqlColumnDtoSerializer.serialize(item)
      ),
      end_of_stream: value.endOfStream,
      next_token: value.nextToken,
      rows: value.rows,
      truncated: value.truncated,
    };
  },
};
