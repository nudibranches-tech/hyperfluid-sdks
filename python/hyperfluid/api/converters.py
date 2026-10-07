# this file is @generated
"""Converters API."""

from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    FileImportResult,
    FilePreview,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    FileInput,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


@dataclasses.dataclass
class ConvertersFilePreviewBody:
    """Multipart form fields of `file_preview`."""

    data_container_id: UUID
    """The Iceberg data container the file is meant for. Previewing takes
the same permission as importing."""
    file: FileInput
    """The file: CSV, or an `.xlsx`, `.xlsm`, `.xlsb`, `.xls` or `.ods`
workbook."""
    header_row: int | None = None
    """Workbook only: the 1-based header row of `sheet`. Detected when
omitted — and always detected for the other sheets."""
    separator: str | None = None
    """CSV only: the delimiter. Guessed when omitted."""
    sheet: str | None = None
    """Workbook only: the sheet `header_row` applies to. Defaults to the
first worksheet."""


@dataclasses.dataclass
class ConvertersFileToTableBody:
    """Multipart form fields of `file_to_table`."""

    data_container_id: UUID
    """The Iceberg data container (catalog) holding the target schema."""
    file: FileInput
    """The file: CSV, or an `.xlsx`, `.xlsm`, `.xlsb`, `.xls` or `.ods`
workbook. The format is told from the content, not the name."""
    schema_name: str
    """The target schema."""
    header_row: int | None = None
    """Workbook only: the 1-based row number of the header, as the
spreadsheet shows it. Detected when omitted."""
    separator: str | None = None
    """CSV only: the delimiter (a single character, or `\t`). Guessed from
the content when omitted."""
    sheet: str | None = None
    """Workbook only: the sheet to import. Defaults to the first worksheet."""
    table_name: str | None = None
    """The target table: created if it does not exist, appended to if it
does. Defaults to a name derived from the file name."""


class AsyncConverters(ApiBaseAsync):
    """Converters API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncConvertersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncConvertersWithRawResponse(self)

    async def file_preview(
        self,
        body: ConvertersFilePreviewBody,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FilePreview:
        """Preview how a file would import

        Reads the file without writing anything: its format, its sheets, the
        header row detected on each, the columns and types a table would get,
        and the first rows. Send `sheet` + `header_row` to see the effect of
        another header row."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/converters/file-preview",
                multipart=[
                    ("data_container_id", body.data_container_id, False, None),
                    ("file", body.file, True, None),
                    ("header_row", body.header_row, False, None),
                    ("separator", body.separator, False, None),
                    ("sheet", body.sheet, False, None),
                ],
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
        return decode_response(response, FilePreview)

    async def file_to_table(
        self,
        body: ConvertersFileToTableBody,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FileImportResult:
        """Import a CSV file or a spreadsheet into an Iceberg table

        The table is created — with column types inferred from a workbook's
        cells, or all `VARCHAR` for a CSV — or appended to if it exists, each
        column cast to the type the table already has. Either all rows land or
        none do."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/converters/file-to-table",
                multipart=[
                    ("data_container_id", body.data_container_id, False, None),
                    ("file", body.file, True, None),
                    ("header_row", body.header_row, False, None),
                    ("schema_name", body.schema_name, False, None),
                    ("separator", body.separator, False, None),
                    ("sheet", body.sheet, False, None),
                    ("table_name", body.table_name, False, None),
                ],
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
        return decode_response(response, FileImportResult)


class AsyncConvertersWithRawResponse:
    """The methods of :class:`AsyncConverters`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncConverters) -> None:
        self.file_preview = async_to_raw_response_wrapper(resource.file_preview)
        self.file_to_table = async_to_raw_response_wrapper(resource.file_to_table)


class Converters(ApiBaseSync):
    """Converters API."""

    @property
    def with_raw_response(self) -> ConvertersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ConvertersWithRawResponse(self)

    def file_preview(
        self,
        body: ConvertersFilePreviewBody,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FilePreview:
        """Preview how a file would import

        Reads the file without writing anything: its format, its sheets, the
        header row detected on each, the columns and types a table would get,
        and the first rows. Send `sheet` + `header_row` to see the effect of
        another header row."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/converters/file-preview",
                multipart=[
                    ("data_container_id", body.data_container_id, False, None),
                    ("file", body.file, True, None),
                    ("header_row", body.header_row, False, None),
                    ("separator", body.separator, False, None),
                    ("sheet", body.sheet, False, None),
                ],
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
        return decode_response(response, FilePreview)

    def file_to_table(
        self,
        body: ConvertersFileToTableBody,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FileImportResult:
        """Import a CSV file or a spreadsheet into an Iceberg table

        The table is created — with column types inferred from a workbook's
        cells, or all `VARCHAR` for a CSV — or appended to if it exists, each
        column cast to the type the table already has. Either all rows land or
        none do."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/converters/file-to-table",
                multipart=[
                    ("data_container_id", body.data_container_id, False, None),
                    ("file", body.file, True, None),
                    ("header_row", body.header_row, False, None),
                    ("schema_name", body.schema_name, False, None),
                    ("separator", body.separator, False, None),
                    ("sheet", body.sheet, False, None),
                    ("table_name", body.table_name, False, None),
                ],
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
        return decode_response(response, FileImportResult)


class ConvertersWithRawResponse:
    """The methods of :class:`Converters`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Converters) -> None:
        self.file_preview = to_raw_response_wrapper(resource.file_preview)
        self.file_to_table = to_raw_response_wrapper(resource.file_to_table)
