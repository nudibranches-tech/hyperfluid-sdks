# this file is @generated
"""Registry API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    RegistryTokenResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    serialize_query_params,
)


class AsyncRegistry(ApiBaseAsync):
    """Registry API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistryWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistryWithRawResponse(self)

    async def retrieve_token(
        self,
        *,
        service: str | None = None,
        scope: str | None = None,
        offline_token: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryTokenResponse:
        """`GET /registry/token`.

        :param service: The registry's advertised service name (echoed into the JWT `aud`).
        :param scope: Requested scope. Docker repeats `scope` once per requested repository; the handler collects **all** occurrences (this doc shows one).
        :param offline_token: Docker requests a refreshable token. v1 mints short-lived tokens only."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/registry/token",
                query_params=serialize_query_params(
                    {
                        "service": service,
                        "scope": scope,
                        "offline_token": offline_token,
                    },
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
        return decode_response(response, RegistryTokenResponse)


class AsyncRegistryWithRawResponse:
    """The methods of :class:`AsyncRegistry`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegistry) -> None:
        self.retrieve_token = async_to_raw_response_wrapper(resource.retrieve_token)


class Registry(ApiBaseSync):
    """Registry API."""

    @property
    def with_raw_response(self) -> RegistryWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistryWithRawResponse(self)

    def retrieve_token(
        self,
        *,
        service: str | None = None,
        scope: str | None = None,
        offline_token: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryTokenResponse:
        """`GET /registry/token`.

        :param service: The registry's advertised service name (echoed into the JWT `aud`).
        :param scope: Requested scope. Docker repeats `scope` once per requested repository; the handler collects **all** occurrences (this doc shows one).
        :param offline_token: Docker requests a refreshable token. v1 mints short-lived tokens only."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/registry/token",
                query_params=serialize_query_params(
                    {
                        "service": service,
                        "scope": scope,
                        "offline_token": offline_token,
                    },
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
        return decode_response(response, RegistryTokenResponse)


class RegistryWithRawResponse:
    """The methods of :class:`Registry`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Registry) -> None:
        self.retrieve_token = to_raw_response_wrapper(resource.retrieve_token)
