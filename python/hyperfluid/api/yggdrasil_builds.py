# this file is @generated
"""Yggdrasil builds API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BuildDetail,
    BuildLogView,
    CaptureSummary,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncYggdrasilBuilds(ApiBaseAsync):
    """Yggdrasil builds API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilBuildsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilBuildsWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuildDetail:
        """A Build: its status, images and tests, each test bound to the Spec items its name proves (read
        through the Spec at the built commit), those items' text, and the size of its kept log."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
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
        return decode_response(response, BuildDetail)

    async def capture(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CaptureSummary:
        """ "Capture again": renders the image a Build built, building nothing."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/capture",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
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
        return decode_response(response, CaptureSummary)

    async def retrieve_log(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        *,
        from_: int | None = None,
        to: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuildLogView:
        """Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
        the log reads in the console.

        :param from_: The first line (from 1); 1 by default.
        :param to: The last line; 999 lines after `from` by default, never more than 4999 after it."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/log",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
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
        return decode_response(response, BuildLogView)

    async def retrieve_render(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        screen: str,
        state: str,
        file: str,
        *,
        v: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncBinaryResponse:
        """One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as text.
        A render is never generated on read, and a Build's renders never change, so the answer is
        cached for good (the Design tab adds `?v=<dom hash>`).

        :param v: The render's DOM hash: a new capture of the same Build is a new URL, so each is cached for good. Not read."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/renders/{screen}/{state}/{file}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
                    ),
                    "screen": screen,
                    "state": state,
                    "file": file,
                },
                query_params=serialize_query_params(
                    {
                        "v": v,
                    },
                ),
                binary=True,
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
        return AsyncBinaryResponse(response)


class AsyncYggdrasilBuildsWithRawResponse:
    """The methods of :class:`AsyncYggdrasilBuilds`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilBuilds) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.capture = async_to_raw_response_wrapper(resource.capture)
        self.retrieve_log = async_to_raw_response_wrapper(resource.retrieve_log)
        self.retrieve_render = async_to_raw_response_wrapper(resource.retrieve_render)


class YggdrasilBuilds(ApiBaseSync):
    """Yggdrasil builds API."""

    @property
    def with_raw_response(self) -> YggdrasilBuildsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilBuildsWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuildDetail:
        """A Build: its status, images and tests, each test bound to the Spec items its name proves (read
        through the Spec at the built commit), those items' text, and the size of its kept log."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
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
        return decode_response(response, BuildDetail)

    def capture(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CaptureSummary:
        """ "Capture again": renders the image a Build built, building nothing."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/capture",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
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
        return decode_response(response, CaptureSummary)

    def retrieve_log(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        *,
        from_: int | None = None,
        to: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuildLogView:
        """Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
        the log reads in the console.

        :param from_: The first line (from 1); 1 by default.
        :param to: The last line; 999 lines after `from` by default, never more than 4999 after it."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/log",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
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
        return decode_response(response, BuildLogView)

    def retrieve_render(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        build_id: UUID,
        screen: str,
        state: str,
        file: str,
        *,
        v: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BinaryResponse:
        """One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as text.
        A render is never generated on read, and a Build's renders never change, so the answer is
        cached for good (the Design tab adds `?v=<dom hash>`).

        :param v: The render's DOM hash: a new capture of the same Build is a new URL, so each is cached for good. Not read."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/renders/{screen}/{state}/{file}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "build_id": encode_path_param(
                        "build_id", build_id, "simple", False
                    ),
                    "screen": screen,
                    "state": state,
                    "file": file,
                },
                query_params=serialize_query_params(
                    {
                        "v": v,
                    },
                ),
                binary=True,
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
        return BinaryResponse(response)


class YggdrasilBuildsWithRawResponse:
    """The methods of :class:`YggdrasilBuilds`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilBuilds) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.capture = to_raw_response_wrapper(resource.capture)
        self.retrieve_log = to_raw_response_wrapper(resource.retrieve_log)
        self.retrieve_render = to_raw_response_wrapper(resource.retrieve_render)
