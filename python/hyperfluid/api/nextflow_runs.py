# this file is @generated
"""Nextflow runs API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    LaunchNextflowRunRequestBody,
    NextflowRunDetailResponse,
    NextflowRunResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncEventStream,
    EventStream,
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
from .nextflow_runs_tasks import (
    AsyncNextflowRunsTasks,
    AsyncNextflowRunsTasksWithRawResponse,
    NextflowRunsTasks,
    NextflowRunsTasksWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncNextflowRuns(ApiBaseAsync):
    """Nextflow runs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncNextflowRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncNextflowRunsWithRawResponse(self)

    @functools.cached_property
    def tasks(self) -> AsyncNextflowRunsTasks:
        """The tasks API."""
        return AsyncNextflowRunsTasks(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowRunResponse]:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        return decode_response(response, list[NextflowRunResponse])

    async def create(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        pipeline: str,
        cleanup: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        params: str | None | Unset = UNSET,
        profiles: builtins.list[str] | None = None,
        resume_from: str | None | Unset = UNSET,
        revision: str | None | Unset = UNSET,
        timeout_minutes: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowRunResponse:
        """`POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`.

        :param cleanup: Delete intermediate work files when the run succeeds.
        :param name: The run's name (also the `NextflowRun` CR name). When omitted, one is generated from the pipeline's repository slug plus a short random suffix.
        :param params: Pipeline parameters as a JSON object, passed with `-params-file`.
        :param pipeline: A hosted-project shorthand (`nf-core/rnaseq`) or an `https://` repository URL.
        :param profiles: Config profiles (`-profile`).
        :param resume_from: A finished run of the same environment to resume (`-resume`). Must name a run in a terminal phase with a session id.
        :param revision: Branch, tag or commit (`-r`). Omitted runs the default branch.
        :param timeout_minutes: Wall-clock ceiling of the head, in minutes. Omitted resolves to the platform default."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    LaunchNextflowRunRequestBody(
                        cleanup=cleanup,
                        name=name,
                        params=params,
                        pipeline=pipeline,
                        profiles=profiles,
                        resume_from=resume_from,
                        revision=revision,
                        timeout_minutes=timeout_minutes,
                    ),
                    LaunchNextflowRunRequestBody,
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
        return decode_response(response, NextflowRunResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowRunDetailResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, NextflowRunDetailResponse)

    async def delete(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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

    async def cancel(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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

    async def list_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 200)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                    },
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
        return AsyncEventStream(response)


class AsyncNextflowRunsWithRawResponse:
    """The methods of :class:`AsyncNextflowRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncNextflowRuns) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.cancel = async_to_raw_response_wrapper(resource.cancel)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)

    @property
    def tasks(self) -> AsyncNextflowRunsTasksWithRawResponse:
        """The tasks API."""
        return AsyncNextflowRunsTasksWithRawResponse(self._resource.tasks)


class NextflowRuns(ApiBaseSync):
    """Nextflow runs API."""

    @property
    def with_raw_response(self) -> NextflowRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return NextflowRunsWithRawResponse(self)

    @functools.cached_property
    def tasks(self) -> NextflowRunsTasks:
        """The tasks API."""
        return NextflowRunsTasks(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowRunResponse]:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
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
        return decode_response(response, list[NextflowRunResponse])

    def create(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        pipeline: str,
        cleanup: bool | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        params: str | None | Unset = UNSET,
        profiles: builtins.list[str] | None = None,
        resume_from: str | None | Unset = UNSET,
        revision: str | None | Unset = UNSET,
        timeout_minutes: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowRunResponse:
        """`POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`.

        :param cleanup: Delete intermediate work files when the run succeeds.
        :param name: The run's name (also the `NextflowRun` CR name). When omitted, one is generated from the pipeline's repository slug plus a short random suffix.
        :param params: Pipeline parameters as a JSON object, passed with `-params-file`.
        :param pipeline: A hosted-project shorthand (`nf-core/rnaseq`) or an `https://` repository URL.
        :param profiles: Config profiles (`-profile`).
        :param resume_from: A finished run of the same environment to resume (`-resume`). Must name a run in a terminal phase with a session id.
        :param revision: Branch, tag or commit (`-r`). Omitted runs the default branch.
        :param timeout_minutes: Wall-clock ceiling of the head, in minutes. Omitted resolves to the platform default."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    LaunchNextflowRunRequestBody(
                        cleanup=cleanup,
                        name=name,
                        params=params,
                        pipeline=pipeline,
                        profiles=profiles,
                        resume_from=resume_from,
                        revision=revision,
                        timeout_minutes=timeout_minutes,
                    ),
                    LaunchNextflowRunRequestBody,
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
        return decode_response(response, NextflowRunResponse)

    def retrieve(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowRunDetailResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, NextflowRunDetailResponse)

    def delete(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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

    def cancel(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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

    def list_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 200)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                    },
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
        return EventStream(response)


class NextflowRunsWithRawResponse:
    """The methods of :class:`NextflowRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: NextflowRuns) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.cancel = to_raw_response_wrapper(resource.cancel)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)

    @property
    def tasks(self) -> NextflowRunsTasksWithRawResponse:
        """The tasks API."""
        return NextflowRunsTasksWithRawResponse(self._resource.tasks)
