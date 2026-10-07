# this file is @generated
"""Faker delete table preview API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DeletePreviewResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncFakerDeleteTablePreview(ApiBaseAsync):
    """Faker delete table preview API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerDeleteTablePreviewWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerDeleteTablePreviewWithRawResponse(self)

    async def delete_preview_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeletePreviewResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "table_id": encode_path_param(
                        "table_id", table_id, "simple", False
                    ),
                },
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
        return decode_response(response, DeletePreviewResponse)


class AsyncFakerDeleteTablePreviewWithRawResponse:
    """The methods of :class:`AsyncFakerDeleteTablePreview`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerDeleteTablePreview) -> None:
        self.delete_preview_data_container_faker_table = async_to_raw_response_wrapper(
            resource.delete_preview_data_container_faker_table
        )


class FakerDeleteTablePreview(ApiBaseSync):
    """Faker delete table preview API."""

    @property
    def with_raw_response(self) -> FakerDeleteTablePreviewWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerDeleteTablePreviewWithRawResponse(self)

    def delete_preview_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeletePreviewResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "table_id": encode_path_param(
                        "table_id", table_id, "simple", False
                    ),
                },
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
        return decode_response(response, DeletePreviewResponse)


class FakerDeleteTablePreviewWithRawResponse:
    """The methods of :class:`FakerDeleteTablePreview`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerDeleteTablePreview) -> None:
        self.delete_preview_data_container_faker_table = to_raw_response_wrapper(
            resource.delete_preview_data_container_faker_table
        )
