# this file is @generated
"""Nextflow API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateNextflowCrdRequestBody,
    LaunchNextflowRunRequestBody,
    NextflowCrdResponse,
    NextflowDefaultsResponse,
    NextflowEgressRequest,
    NextflowHeadRequest,
    NextflowResponse,
    NextflowRunDetailResponse,
    NextflowRunResponse,
    NextflowRunTaskResponse,
    NextflowScmRequest,
    NextflowStorageRequest,
    NextflowTaskQuotaRequest,
    PatchNextflowCrdRequestBody,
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


class AsyncNextflow(ApiBaseAsync):
    """Nextflow API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncNextflowWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncNextflowWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[NextflowResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        buckets: builtins.list[str] | None = None,
        config: str | None = None,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest | None | Unset = UNSET,
        head: NextflowHeadRequest | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | None | Unset = UNSET,
        storage: NextflowStorageRequest | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        task_quota: NextflowTaskQuotaRequest | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd`.

        :param buckets: Harbor buckets the head may read and write (ADR-0050 §6).
        :param config: Nextflow configuration applied to every run of the environment. Capped at `validation::MAX_CONFIG_BYTES`.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen. Also the environment's CR name, so it must compose into a task namespace under 63 characters.
        :param runtime_image: Override the platform Nextflow runtime image. When omitted, the operator-default image is used. Replaces the platform image wholesale, including its launch wrapper and plugin allowlist.
        :param tags: User-defined tags (DB-only, not stored in the CRD). At most 20, each at most 64 characters."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        name=name,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    CreateNextflowCrdRequestBody,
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
        return decode_response(response, NextflowResponse)

    async def list_defaults(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowDefaultsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, NextflowDefaultsResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}",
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
        return decode_response(response, NextflowResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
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
        return decode_response(response, NextflowCrdResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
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

    async def update_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        buckets: builtins.list[str] | None | Unset = UNSET,
        config: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest | None | Unset = UNSET,
        head: NextflowHeadRequest | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | None | Unset = UNSET,
        storage: NextflowStorageRequest | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        task_quota: NextflowTaskQuotaRequest | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`.

        :param buckets: Replace the environment's bucket list. Omitted = unchanged; an empty list clears it.
        :param config: Replace the environment's Nextflow config text. Omitted = unchanged; `null` (or an empty string) clears it.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param runtime_image: Override the platform Nextflow runtime image. Omitted = unchanged; `null` (or an empty string) clears the pin back to the platform default.
        :param tags: User-defined tags (DB-only, not stored in the CRD). At most 20, each at most 64 characters."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    PatchNextflowCrdRequestBody,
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

    async def list_runs(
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

    async def create_run(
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

    async def retrieve_run(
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

    async def delete_run(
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

    async def cancel_run(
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

    async def list_run_logs(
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

    async def list_run_tasks(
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
    ) -> builtins.list[NextflowRunTaskResponse]:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks",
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
        return decode_response(response, list[NextflowRunTaskResponse])

    async def list_run_task_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 200)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "pod_name": pod_name,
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


class AsyncNextflowWithRawResponse:
    """The methods of :class:`AsyncNextflow`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncNextflow) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.list_defaults = async_to_raw_response_wrapper(resource.list_defaults)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.list_runs = async_to_raw_response_wrapper(resource.list_runs)
        self.create_run = async_to_raw_response_wrapper(resource.create_run)
        self.retrieve_run = async_to_raw_response_wrapper(resource.retrieve_run)
        self.delete_run = async_to_raw_response_wrapper(resource.delete_run)
        self.cancel_run = async_to_raw_response_wrapper(resource.cancel_run)
        self.list_run_logs = async_to_raw_response_wrapper(resource.list_run_logs)
        self.list_run_tasks = async_to_raw_response_wrapper(resource.list_run_tasks)
        self.list_run_task_logs = async_to_raw_response_wrapper(
            resource.list_run_task_logs
        )


class Nextflow(ApiBaseSync):
    """Nextflow API."""

    @property
    def with_raw_response(self) -> NextflowWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return NextflowWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NextflowResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[NextflowResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        buckets: builtins.list[str] | None = None,
        config: str | None = None,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest | None | Unset = UNSET,
        head: NextflowHeadRequest | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | None | Unset = UNSET,
        storage: NextflowStorageRequest | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        task_quota: NextflowTaskQuotaRequest | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd`.

        :param buckets: Harbor buckets the head may read and write (ADR-0050 §6).
        :param config: Nextflow configuration applied to every run of the environment. Capped at `validation::MAX_CONFIG_BYTES`.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen. Also the environment's CR name, so it must compose into a task namespace under 63 characters.
        :param runtime_image: Override the platform Nextflow runtime image. When omitted, the operator-default image is used. Replaces the platform image wholesale, including its launch wrapper and plugin allowlist.
        :param tags: User-defined tags (DB-only, not stored in the CRD). At most 20, each at most 64 characters."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        name=name,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    CreateNextflowCrdRequestBody,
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
        return decode_response(response, NextflowResponse)

    def list_defaults(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowDefaultsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, NextflowDefaultsResponse)

    def retrieve(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}",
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
        return decode_response(response, NextflowResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NextflowCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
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
        return decode_response(response, NextflowCrdResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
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

    def update_crd(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        *,
        buckets: builtins.list[str] | None | Unset = UNSET,
        config: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: NextflowEgressRequest | None | Unset = UNSET,
        head: NextflowHeadRequest | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        scm: NextflowScmRequest | None | Unset = UNSET,
        storage: NextflowStorageRequest | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        task_quota: NextflowTaskQuotaRequest | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`.

        :param buckets: Replace the environment's bucket list. Omitted = unchanged; an empty list clears it.
        :param config: Replace the environment's Nextflow config text. Omitted = unchanged; `null` (or an empty string) clears it.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param runtime_image: Override the platform Nextflow runtime image. Omitted = unchanged; `null` (or an empty string) clears the pin back to the platform default.
        :param tags: User-defined tags (DB-only, not stored in the CRD). At most 20, each at most 64 characters."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchNextflowCrdRequestBody(
                        buckets=buckets,
                        config=config,
                        description=description,
                        egress=egress,
                        head=head,
                        runtime_image=runtime_image,
                        scm=scm,
                        storage=storage,
                        tags=tags,
                        task_quota=task_quota,
                    ),
                    PatchNextflowCrdRequestBody,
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

    def list_runs(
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

    def create_run(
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

    def retrieve_run(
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

    def delete_run(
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

    def cancel_run(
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

    def list_run_logs(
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

    def list_run_tasks(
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
    ) -> builtins.list[NextflowRunTaskResponse]:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks",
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
        return decode_response(response, list[NextflowRunTaskResponse])

    def list_run_task_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 200)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "pod_name": pod_name,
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


class NextflowWithRawResponse:
    """The methods of :class:`Nextflow`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Nextflow) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.list_defaults = to_raw_response_wrapper(resource.list_defaults)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.list_runs = to_raw_response_wrapper(resource.list_runs)
        self.create_run = to_raw_response_wrapper(resource.create_run)
        self.retrieve_run = to_raw_response_wrapper(resource.retrieve_run)
        self.delete_run = to_raw_response_wrapper(resource.delete_run)
        self.cancel_run = to_raw_response_wrapper(resource.cancel_run)
        self.list_run_logs = to_raw_response_wrapper(resource.list_run_logs)
        self.list_run_tasks = to_raw_response_wrapper(resource.list_run_tasks)
        self.list_run_task_logs = to_raw_response_wrapper(resource.list_run_task_logs)
