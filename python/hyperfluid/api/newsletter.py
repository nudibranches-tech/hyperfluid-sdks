# this file is @generated
"""Newsletter API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
)


class AsyncNewsletter(ApiBaseAsync):
    """Newsletter API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncNewsletterWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncNewsletterWithRawResponse(self)

    async def retrieve_unsubscribe(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """Render the confirmation page.

        Deliberately does **not** opt anyone out. Corporate mail scanners, link
        checkers and chat link-preview bots follow every URL in a message before a
        human sees it; acting on the GET would unsubscribe people who never clicked.
        The page's button issues the POST below.

        Answers 200 for an unknown token too. Telling a caller whether a token
        exists turns this route into an oracle for guessing them, and there is
        nothing a real recipient can do with the distinction anyway."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/newsletter/unsubscribe/{token}",
                path_params={
                    "token": token,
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
        return response.text

    async def update_unsubscribe(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """Record the opt-out.

        Serves two callers with one handler: the confirmation form above, and the
        mail provider's RFC 8058 one-click POST (body `List-Unsubscribe=One-Click`,
        which needs no parsing — the URL identifies the person, and there is only
        one thing to do).

        Idempotent, and 200 whether or not the token matched: a recipient who
        clicks twice, or whose provider POSTs after they already used the link, has
        done nothing wrong and should see the same confirmation."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/newsletter/unsubscribe/{token}",
                path_params={
                    "token": token,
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
        return response.text


class AsyncNewsletterWithRawResponse:
    """The methods of :class:`AsyncNewsletter`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncNewsletter) -> None:
        self.retrieve_unsubscribe = async_to_raw_response_wrapper(
            resource.retrieve_unsubscribe
        )
        self.update_unsubscribe = async_to_raw_response_wrapper(
            resource.update_unsubscribe
        )


class Newsletter(ApiBaseSync):
    """Newsletter API."""

    @property
    def with_raw_response(self) -> NewsletterWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return NewsletterWithRawResponse(self)

    def retrieve_unsubscribe(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """Render the confirmation page.

        Deliberately does **not** opt anyone out. Corporate mail scanners, link
        checkers and chat link-preview bots follow every URL in a message before a
        human sees it; acting on the GET would unsubscribe people who never clicked.
        The page's button issues the POST below.

        Answers 200 for an unknown token too. Telling a caller whether a token
        exists turns this route into an oracle for guessing them, and there is
        nothing a real recipient can do with the distinction anyway."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/newsletter/unsubscribe/{token}",
                path_params={
                    "token": token,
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
        return response.text

    def update_unsubscribe(
        self,
        token: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """Record the opt-out.

        Serves two callers with one handler: the confirmation form above, and the
        mail provider's RFC 8058 one-click POST (body `List-Unsubscribe=One-Click`,
        which needs no parsing — the URL identifies the person, and there is only
        one thing to do).

        Idempotent, and 200 whether or not the token matched: a recipient who
        clicks twice, or whose provider POSTs after they already used the link, has
        done nothing wrong and should see the same confirmation."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/newsletter/unsubscribe/{token}",
                path_params={
                    "token": token,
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
        return response.text


class NewsletterWithRawResponse:
    """The methods of :class:`Newsletter`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Newsletter) -> None:
        self.retrieve_unsubscribe = to_raw_response_wrapper(
            resource.retrieve_unsubscribe
        )
        self.update_unsubscribe = to_raw_response_wrapper(resource.update_unsubscribe)
