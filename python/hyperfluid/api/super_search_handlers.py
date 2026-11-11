# this file is @generated
"""Super search handlers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DataDockSearchRequest,
    DataDockSearchResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)

if t.TYPE_CHECKING:
    pass


class AsyncSuperSearchHandlers(ApiBaseAsync):
    """Super search handlers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSuperSearchHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSuperSearchHandlersWithRawResponse(self)

    async def search_data_dock(
        self,
        data_dock_id: UUID,
        *,
        catalog: str,
        columns: list[str],
        query: str,
        schema: str,
        table: str,
        limit: int | None | Unset = UNSET,
        max_bytes: int | None | Unset = UNSET,
        return_columns: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockSearchResponse:
        """`POST /api/v1/data-docks/{data_dock_id}/search`.

        :param catalog: Catalog containing the table.
        :param columns: Text columns the index is built over.
        :param limit: Final number of results (default 20, max 100).
        :param max_bytes: Optional byte budget for the returned records. Whole records are dropped from the tail of the ranking until the set fits, while `total` keeps reporting how many matched — so a caller can tell a bounded set from an exhausted one.  Why a byte budget as well as `limit`: rows have no fixed size, so a count cannot express "fit in what I can read". A dozen hits are a few kilobytes on a corpus of notes and 60 KB on a corpus of PDFs. The budget belongs to the consumer — how much context it has — rather than to the data (#3234).  Omit it for the previous behaviour: unbounded, however large the documents are.
        :param query: Text to search for; used for both keyword (BM25) and semantic legs.
        :param return_columns: Columns each returned record carries; defaults to `columns`. List what a reader needs beside the searched text, such as a document name or an id. A row's `rls_labels` are never returned (#3788).
        :param schema: Schema containing the table.
        :param table: Table to search."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/search",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DataDockSearchRequest(
                        catalog=catalog,
                        columns=columns,
                        limit=limit,
                        max_bytes=max_bytes,
                        query=query,
                        return_columns=return_columns,
                        schema=schema,
                        table=table,
                    ),
                    DataDockSearchRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, DataDockSearchResponse)


class AsyncSuperSearchHandlersWithRawResponse:
    """The methods of :class:`AsyncSuperSearchHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSuperSearchHandlers) -> None:
        self.search_data_dock = async_to_raw_response_wrapper(resource.search_data_dock)


class SuperSearchHandlers(ApiBaseSync):
    """Super search handlers API."""

    @property
    def with_raw_response(self) -> SuperSearchHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SuperSearchHandlersWithRawResponse(self)

    def search_data_dock(
        self,
        data_dock_id: UUID,
        *,
        catalog: str,
        columns: list[str],
        query: str,
        schema: str,
        table: str,
        limit: int | None | Unset = UNSET,
        max_bytes: int | None | Unset = UNSET,
        return_columns: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataDockSearchResponse:
        """`POST /api/v1/data-docks/{data_dock_id}/search`.

        :param catalog: Catalog containing the table.
        :param columns: Text columns the index is built over.
        :param limit: Final number of results (default 20, max 100).
        :param max_bytes: Optional byte budget for the returned records. Whole records are dropped from the tail of the ranking until the set fits, while `total` keeps reporting how many matched — so a caller can tell a bounded set from an exhausted one.  Why a byte budget as well as `limit`: rows have no fixed size, so a count cannot express "fit in what I can read". A dozen hits are a few kilobytes on a corpus of notes and 60 KB on a corpus of PDFs. The budget belongs to the consumer — how much context it has — rather than to the data (#3234).  Omit it for the previous behaviour: unbounded, however large the documents are.
        :param query: Text to search for; used for both keyword (BM25) and semantic legs.
        :param return_columns: Columns each returned record carries; defaults to `columns`. List what a reader needs beside the searched text, such as a document name or an id. A row's `rls_labels` are never returned (#3788).
        :param schema: Schema containing the table.
        :param table: Table to search."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-docks/{data_dock_id}/search",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DataDockSearchRequest(
                        catalog=catalog,
                        columns=columns,
                        limit=limit,
                        max_bytes=max_bytes,
                        query=query,
                        return_columns=return_columns,
                        schema=schema,
                        table=table,
                    ),
                    DataDockSearchRequest,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, DataDockSearchResponse)


class SuperSearchHandlersWithRawResponse:
    """The methods of :class:`SuperSearchHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SuperSearchHandlers) -> None:
        self.search_data_dock = to_raw_response_wrapper(resource.search_data_dock)
