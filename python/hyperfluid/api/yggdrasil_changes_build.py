# this file is @generated
"""Yggdrasil changes build API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BuildRequest,
    BuildStarted,
    ProgressEvent,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncStream,
    Stream,
)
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


class AsyncYggdrasilChangesBuild(ApiBaseAsync):
    """Yggdrasil changes build API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilChangesBuildWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilChangesBuildWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        task_keys: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuildStarted:
        """Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first makes
        the Plan of a contained Change); with no AI Task left, the head is built.

        :param note: A note for the Builder, the last paragraph of its prompt.
        :param task_keys: Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    BuildRequest(
                        note=note,
                        task_keys=task_keys,
                    ),
                    BuildRequest,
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
        return decode_response(response, BuildStarted)

    async def stream(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        task_keys: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncStream[ProgressEvent]:
        """Start the Builder as `POST .../changes/{change_id}/build` does, step by step: `steps`, a `step`
        as each begins (the plan when there is none yet, then the Builder), `started`, then `done`, or
        `failed` with the refusal of the step under way.

        :param note: A note for the Builder, the last paragraph of its prompt.
        :param task_keys: Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build/stream",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    BuildRequest(
                        note=note,
                        task_keys=task_keys,
                    ),
                    BuildRequest,
                ),
                stream=True,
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
        return AsyncStream(response, ProgressEvent)


class AsyncYggdrasilChangesBuildWithRawResponse:
    """The methods of :class:`AsyncYggdrasilChangesBuild`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilChangesBuild) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.stream = async_to_raw_response_wrapper(resource.stream)


class YggdrasilChangesBuild(ApiBaseSync):
    """Yggdrasil changes build API."""

    @property
    def with_raw_response(self) -> YggdrasilChangesBuildWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilChangesBuildWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        task_keys: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BuildStarted:
        """Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first makes
        the Plan of a contained Change); with no AI Task left, the head is built.

        :param note: A note for the Builder, the last paragraph of its prompt.
        :param task_keys: Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    BuildRequest(
                        note=note,
                        task_keys=task_keys,
                    ),
                    BuildRequest,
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
        return decode_response(response, BuildStarted)

    def stream(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        task_keys: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Stream[ProgressEvent]:
        """Start the Builder as `POST .../changes/{change_id}/build` does, step by step: `steps`, a `step`
        as each begins (the plan when there is none yet, then the Builder), `started`, then `done`, or
        `failed` with the refusal of the step under way.

        :param note: A note for the Builder, the last paragraph of its prompt.
        :param task_keys: Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build/stream",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    BuildRequest(
                        note=note,
                        task_keys=task_keys,
                    ),
                    BuildRequest,
                ),
                stream=True,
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
        return Stream(response, ProgressEvent)


class YggdrasilChangesBuildWithRawResponse:
    """The methods of :class:`YggdrasilChangesBuild`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilChangesBuild) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.stream = to_raw_response_wrapper(resource.stream)
