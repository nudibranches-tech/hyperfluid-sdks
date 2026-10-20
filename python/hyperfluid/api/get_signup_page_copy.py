# this file is @generated
"""Get signup page copy API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    PublicSignupPageCopy,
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


class AsyncGetSignupPageCopy(ApiBaseAsync):
    """Get signup page copy API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncGetSignupPageCopyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncGetSignupPageCopyWithRawResponse(self)

    async def retrieve_signup_page_copy(
        self,
        locale: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PublicSignupPageCopy:
        """The platform's copy overrides for the public pages, shaped as i18next
        resource bundles the SPA merges over its own.

        Unauthenticated by construction: this is what an anonymous visitor reads
        before any account exists. It returns nothing but copy a platform admin
        deliberately published, and an empty object on a deployment that never
        customised it — in which case the pages render the wording shipped in the
        bundle, which is also what happens if this call fails."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/signup-page-copy/{locale}",
                path_params={
                    "locale": locale,
                },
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
        return decode_response(response, PublicSignupPageCopy)


class AsyncGetSignupPageCopyWithRawResponse:
    """The methods of :class:`AsyncGetSignupPageCopy`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncGetSignupPageCopy) -> None:
        self.retrieve_signup_page_copy = async_to_raw_response_wrapper(
            resource.retrieve_signup_page_copy
        )


class GetSignupPageCopy(ApiBaseSync):
    """Get signup page copy API."""

    @property
    def with_raw_response(self) -> GetSignupPageCopyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return GetSignupPageCopyWithRawResponse(self)

    def retrieve_signup_page_copy(
        self,
        locale: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PublicSignupPageCopy:
        """The platform's copy overrides for the public pages, shaped as i18next
        resource bundles the SPA merges over its own.

        Unauthenticated by construction: this is what an anonymous visitor reads
        before any account exists. It returns nothing but copy a platform admin
        deliberately published, and an empty object on a deployment that never
        customised it — in which case the pages render the wording shipped in the
        bundle, which is also what happens if this call fails."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/signup-page-copy/{locale}",
                path_params={
                    "locale": locale,
                },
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
        return decode_response(response, PublicSignupPageCopy)


class GetSignupPageCopyWithRawResponse:
    """The methods of :class:`GetSignupPageCopy`, returning an :class:`APIResponse`."""

    def __init__(self, resource: GetSignupPageCopy) -> None:
        self.retrieve_signup_page_copy = to_raw_response_wrapper(
            resource.retrieve_signup_page_copy
        )
