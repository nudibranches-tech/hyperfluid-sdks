# this file is @generated
"""Get signup page settings API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    PublicSignupPageSettings,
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


class AsyncGetSignupPageSettings(ApiBaseAsync):
    """Get signup page settings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncGetSignupPageSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncGetSignupPageSettingsWithRawResponse(self)

    async def list_signup_page_settings(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PublicSignupPageSettings:
        """What the public pages show besides their copy: the partner logos, the
        background, how the signup form asks each field with the choices it offers,
        and the environment sizes offered.

        Unauthenticated: an anonymous visitor reads it before any account exists.
        It never says which plan backs a size."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/signup-page-settings",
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
        return decode_response(response, PublicSignupPageSettings)


class AsyncGetSignupPageSettingsWithRawResponse:
    """The methods of :class:`AsyncGetSignupPageSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncGetSignupPageSettings) -> None:
        self.list_signup_page_settings = async_to_raw_response_wrapper(
            resource.list_signup_page_settings
        )


class GetSignupPageSettings(ApiBaseSync):
    """Get signup page settings API."""

    @property
    def with_raw_response(self) -> GetSignupPageSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return GetSignupPageSettingsWithRawResponse(self)

    def list_signup_page_settings(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PublicSignupPageSettings:
        """What the public pages show besides their copy: the partner logos, the
        background, how the signup form asks each field with the choices it offers,
        and the environment sizes offered.

        Unauthenticated: an anonymous visitor reads it before any account exists.
        It never says which plan backs a size."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/signup-page-settings",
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
        return decode_response(response, PublicSignupPageSettings)


class GetSignupPageSettingsWithRawResponse:
    """The methods of :class:`GetSignupPageSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: GetSignupPageSettings) -> None:
        self.list_signup_page_settings = to_raw_response_wrapper(
            resource.list_signup_page_settings
        )
