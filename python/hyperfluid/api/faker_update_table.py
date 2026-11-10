# this file is @generated
"""Faker update table API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    FakerTableFields,
    FakerTableOverview,
    UpdateFakerTableRequest,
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
    from ..models import (
        FakerTableFieldsParam,
    )


class AsyncFakerUpdateTable(ApiBaseAsync):
    """Faker update table API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerUpdateTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerUpdateTableWithRawResponse(self)

    async def update_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        fields: t.Sequence[FakerTableFields | FakerTableFieldsParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerTableOverview:
        """`PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "table_id": encode_path_param(
                        "table_id", table_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateFakerTableRequest(
                        fields=fields,
                    ),
                    UpdateFakerTableRequest,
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
        return decode_response(response, FakerTableOverview)


class AsyncFakerUpdateTableWithRawResponse:
    """The methods of :class:`AsyncFakerUpdateTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerUpdateTable) -> None:
        self.update_data_container_faker_table = async_to_raw_response_wrapper(
            resource.update_data_container_faker_table
        )


class FakerUpdateTable(ApiBaseSync):
    """Faker update table API."""

    @property
    def with_raw_response(self) -> FakerUpdateTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerUpdateTableWithRawResponse(self)

    def update_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        fields: t.Sequence[FakerTableFields | FakerTableFieldsParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerTableOverview:
        """`PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "table_id": encode_path_param(
                        "table_id", table_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateFakerTableRequest(
                        fields=fields,
                    ),
                    UpdateFakerTableRequest,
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
        return decode_response(response, FakerTableOverview)


class FakerUpdateTableWithRawResponse:
    """The methods of :class:`FakerUpdateTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerUpdateTable) -> None:
        self.update_data_container_faker_table = to_raw_response_wrapper(
            resource.update_data_container_faker_table
        )
