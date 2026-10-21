# this file is @generated
"""Bifrost API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    BifrostFeatureStatusResponse,
    BifrostInfoResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


class AsyncBifrost(ApiBaseAsync):
    """Bifrost API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncBifrostWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncBifrostWithRawResponse(self)

    async def list_features(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostFeatureStatusResponse:
        """Handler to get the current Bifrost feature configuration"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/bifrost/features",
                security=[],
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
        return decode_response(response, BifrostFeatureStatusResponse)

    async def retrieve_info(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostInfoResponse:
        """Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/bifrost/info",
                security=[],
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
        return decode_response(response, BifrostInfoResponse)


class AsyncBifrostWithRawResponse:
    """The methods of :class:`AsyncBifrost`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncBifrost) -> None:
        self.list_features = async_to_raw_response_wrapper(resource.list_features)
        self.retrieve_info = async_to_raw_response_wrapper(resource.retrieve_info)


class Bifrost(ApiBaseSync):
    """Bifrost API."""

    @property
    def with_raw_response(self) -> BifrostWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return BifrostWithRawResponse(self)

    def list_features(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostFeatureStatusResponse:
        """Handler to get the current Bifrost feature configuration"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/bifrost/features",
                security=[],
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
        return decode_response(response, BifrostFeatureStatusResponse)

    def retrieve_info(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostInfoResponse:
        """Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/bifrost/info",
                security=[],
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
        return decode_response(response, BifrostInfoResponse)


class BifrostWithRawResponse:
    """The methods of :class:`Bifrost`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Bifrost) -> None:
        self.list_features = to_raw_response_wrapper(resource.list_features)
        self.retrieve_info = to_raw_response_wrapper(resource.retrieve_info)
