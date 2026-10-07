// this file is @generated
import { extraProperties } from "../json.js";

export interface PaginationMeta {
  currentPage: number;
  firstPage: number;
  firstPageUrl: string;
  lastPage: number;
  lastPageUrl: string;
  nextPage: number;
  nextPageUrl?: string | null | undefined;
  perPage: number;
  previousPageUrl?: string | null | undefined;
  total: number;
}

/** Converts `PaginationMeta` values from (`parse`) and to (`serialize`) their JSON form. */
export const PaginationMetaSerializer = {
  parse(json: any): PaginationMeta {
    return {
      ...extraProperties(json, [
        "current_page",
        "first_page",
        "first_page_url",
        "last_page",
        "last_page_url",
        "next_page",
        "next_page_url",
        "per_page",
        "previous_page_url",
        "total",
      ]),
      currentPage: json["current_page"],
      firstPage: json["first_page"],
      firstPageUrl: json["first_page_url"],
      lastPage: json["last_page"],
      lastPageUrl: json["last_page_url"],
      nextPage: json["next_page"],
      nextPageUrl: json["next_page_url"],
      perPage: json["per_page"],
      previousPageUrl: json["previous_page_url"],
      total: json["total"],
    };
  },

  serialize(value: PaginationMeta): any {
    return {
      ...extraProperties(value, [
        "currentPage",
        "firstPage",
        "firstPageUrl",
        "lastPage",
        "lastPageUrl",
        "nextPage",
        "nextPageUrl",
        "perPage",
        "previousPageUrl",
        "total",
      ]),
      current_page: value.currentPage,
      first_page: value.firstPage,
      first_page_url: value.firstPageUrl,
      last_page: value.lastPage,
      last_page_url: value.lastPageUrl,
      next_page: value.nextPage,
      next_page_url: value.nextPageUrl,
      per_page: value.perPage,
      previous_page_url: value.previousPageUrl,
      total: value.total,
    };
  },
};
