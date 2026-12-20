# this file is @generated
"""Deferred inference async jobs API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    LlmAsyncJobKind,
    LlmAsyncJobKindLiteral,
    LlmAsyncJobList,
    LlmAsyncJobState,
    LlmAsyncJobStateLiteral,
    LlmAsyncJobView,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncDeferredInferenceAsyncJobs(ApiBaseAsync):
    """Deferred inference async jobs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDeferredInferenceAsyncJobsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDeferredInferenceAsyncJobsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        state: LlmAsyncJobState | LlmAsyncJobStateLiteral | None = None,
        kind: LlmAsyncJobKind | LlmAsyncJobKindLiteral | None = None,
        after: UUID | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncJobList:
        """Batches and async requests of the organization, newest first.

        Metadata only. `kind` separates batches from async requests; `state` narrows to one state.
        Pass the last `id` as `after` for the next page.

        :param state: Only jobs in this state.
        :param kind: Only batches, or only async requests.
        :param after: `id` of the last job of the previous page.
        :param limit: Page size, 1 to 100, default 20."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-jobs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "state": state,
                        "kind": kind,
                        "after": after,
                        "limit": limit,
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
        return decode_response(response, LlmAsyncJobList)

    async def retrieve(
        self,
        organization_id: UUID,
        job_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncJobView:
        """One batch or async request: progress counters, tokens, errors of a rejected batch and the
        ids of its files."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "job_id": encode_path_param("job_id", job_id, "simple", False),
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
        return decode_response(response, LlmAsyncJobView)

    async def cancel(
        self,
        organization_id: UUID,
        job_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncJobView:
        """Ask a batch or an async request to stop. Requires `llm_async_job:cancel`.

        Items not started are cancelled; items already running finish and are kept. Asking again, or
        asking for a job that already stopped, answers the job as it is."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}/cancel",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "job_id": encode_path_param("job_id", job_id, "simple", False),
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
        return decode_response(response, LlmAsyncJobView)


class AsyncDeferredInferenceAsyncJobsWithRawResponse:
    """The methods of :class:`AsyncDeferredInferenceAsyncJobs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDeferredInferenceAsyncJobs) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.cancel = async_to_raw_response_wrapper(resource.cancel)


class DeferredInferenceAsyncJobs(ApiBaseSync):
    """Deferred inference async jobs API."""

    @property
    def with_raw_response(self) -> DeferredInferenceAsyncJobsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DeferredInferenceAsyncJobsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        state: LlmAsyncJobState | LlmAsyncJobStateLiteral | None = None,
        kind: LlmAsyncJobKind | LlmAsyncJobKindLiteral | None = None,
        after: UUID | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncJobList:
        """Batches and async requests of the organization, newest first.

        Metadata only. `kind` separates batches from async requests; `state` narrows to one state.
        Pass the last `id` as `after` for the next page.

        :param state: Only jobs in this state.
        :param kind: Only batches, or only async requests.
        :param after: `id` of the last job of the previous page.
        :param limit: Page size, 1 to 100, default 20."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-jobs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "state": state,
                        "kind": kind,
                        "after": after,
                        "limit": limit,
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
        return decode_response(response, LlmAsyncJobList)

    def retrieve(
        self,
        organization_id: UUID,
        job_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncJobView:
        """One batch or async request: progress counters, tokens, errors of a rejected batch and the
        ids of its files."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "job_id": encode_path_param("job_id", job_id, "simple", False),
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
        return decode_response(response, LlmAsyncJobView)

    def cancel(
        self,
        organization_id: UUID,
        job_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncJobView:
        """Ask a batch or an async request to stop. Requires `llm_async_job:cancel`.

        Items not started are cancelled; items already running finish and are kept. Asking again, or
        asking for a job that already stopped, answers the job as it is."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/sapience/async-jobs/{job_id}/cancel",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "job_id": encode_path_param("job_id", job_id, "simple", False),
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
        return decode_response(response, LlmAsyncJobView)


class DeferredInferenceAsyncJobsWithRawResponse:
    """The methods of :class:`DeferredInferenceAsyncJobs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DeferredInferenceAsyncJobs) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.cancel = to_raw_response_wrapper(resource.cancel)
