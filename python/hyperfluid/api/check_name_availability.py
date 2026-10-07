# this file is @generated
"""Check name availability API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CheckNameAvailabilityResponseData,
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


class AsyncCheckNameAvailability(ApiBaseAsync):
    """Check name availability API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCheckNameAvailabilityWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCheckNameAvailabilityWithRawResponse(self)

    async def check_harbor_name_available(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CheckNameAvailabilityResponseData:
        """`GET /api/v1/organizations/{organization_id}/harbors/{name}/available`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{name}/available",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, CheckNameAvailabilityResponseData)


class AsyncCheckNameAvailabilityWithRawResponse:
    """The methods of :class:`AsyncCheckNameAvailability`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCheckNameAvailability) -> None:
        self.check_harbor_name_available = async_to_raw_response_wrapper(
            resource.check_harbor_name_available
        )


class CheckNameAvailability(ApiBaseSync):
    """Check name availability API."""

    @property
    def with_raw_response(self) -> CheckNameAvailabilityWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CheckNameAvailabilityWithRawResponse(self)

    def check_harbor_name_available(
        self,
        organization_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CheckNameAvailabilityResponseData:
        """`GET /api/v1/organizations/{organization_id}/harbors/{name}/available`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{name}/available",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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
        return decode_response(response, CheckNameAvailabilityResponseData)


class CheckNameAvailabilityWithRawResponse:
    """The methods of :class:`CheckNameAvailability`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CheckNameAvailability) -> None:
        self.check_harbor_name_available = to_raw_response_wrapper(
            resource.check_harbor_name_available
        )
