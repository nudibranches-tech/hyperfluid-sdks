# this file is @generated
"""Harbors crd API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateHarborCrdRequestBody,
    Harbor,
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


class AsyncHarborsCrd(ApiBaseAsync):
    """Harbors crd API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHarborsCrdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHarborsCrdWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        *,
        name: str,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Harbor:
        """`POST /api/v1/organizations/{organization_id}/harbors/crd`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHarborCrdRequestBody(
                        name=name,
                        slug=slug,
                    ),
                    CreateHarborCrdRequestBody,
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
        return decode_response(response, Harbor)

    async def delete(
        self,
        organization_id: UUID,
        harbor_slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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


class AsyncHarborsCrdWithRawResponse:
    """The methods of :class:`AsyncHarborsCrd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHarborsCrd) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class HarborsCrd(ApiBaseSync):
    """Harbors crd API."""

    @property
    def with_raw_response(self) -> HarborsCrdWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HarborsCrdWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        *,
        name: str,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Harbor:
        """`POST /api/v1/organizations/{organization_id}/harbors/crd`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHarborCrdRequestBody(
                        name=name,
                        slug=slug,
                    ),
                    CreateHarborCrdRequestBody,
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
        return decode_response(response, Harbor)

    def delete(
        self,
        organization_id: UUID,
        harbor_slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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


class HarborsCrdWithRawResponse:
    """The methods of :class:`HarborsCrd`, returning an :class:`APIResponse`."""

    def __init__(self, resource: HarborsCrd) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
