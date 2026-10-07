# this file is @generated
"""Faker delete schema preview API."""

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


class AsyncFakerDeleteSchemaPreview(ApiBaseAsync):
    """Faker delete schema preview API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerDeleteSchemaPreviewWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerDeleteSchemaPreviewWithRawResponse(self)

    async def delete_preview_data_container_faker_schema(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeletePreviewResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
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


class AsyncFakerDeleteSchemaPreviewWithRawResponse:
    """The methods of :class:`AsyncFakerDeleteSchemaPreview`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerDeleteSchemaPreview) -> None:
        self.delete_preview_data_container_faker_schema = async_to_raw_response_wrapper(
            resource.delete_preview_data_container_faker_schema
        )


class FakerDeleteSchemaPreview(ApiBaseSync):
    """Faker delete schema preview API."""

    @property
    def with_raw_response(self) -> FakerDeleteSchemaPreviewWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerDeleteSchemaPreviewWithRawResponse(self)

    def delete_preview_data_container_faker_schema(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DeletePreviewResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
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


class FakerDeleteSchemaPreviewWithRawResponse:
    """The methods of :class:`FakerDeleteSchemaPreview`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerDeleteSchemaPreview) -> None:
        self.delete_preview_data_container_faker_schema = to_raw_response_wrapper(
            resource.delete_preview_data_container_faker_schema
        )
