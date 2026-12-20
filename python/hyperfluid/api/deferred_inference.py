# this file is @generated
"""Deferred inference API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    LlmAsyncUsageView,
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
)
from .deferred_inference_async_files import (
    AsyncDeferredInferenceAsyncFiles,
    AsyncDeferredInferenceAsyncFilesWithRawResponse,
    DeferredInferenceAsyncFiles,
    DeferredInferenceAsyncFilesWithRawResponse,
)
from .deferred_inference_async_jobs import (
    AsyncDeferredInferenceAsyncJobs,
    AsyncDeferredInferenceAsyncJobsWithRawResponse,
    DeferredInferenceAsyncJobs,
    DeferredInferenceAsyncJobsWithRawResponse,
)


class AsyncDeferredInference(ApiBaseAsync):
    """Deferred inference API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDeferredInferenceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDeferredInferenceWithRawResponse(self)

    @functools.cached_property
    def async_files(self) -> AsyncDeferredInferenceAsyncFiles:
        """The async files API."""
        return AsyncDeferredInferenceAsyncFiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def async_jobs(self) -> AsyncDeferredInferenceAsyncJobs:
        """The async jobs API."""
        return AsyncDeferredInferenceAsyncJobs(self._cfg, self._httpx_client)

    async def retrieve_organization_sapience_async_usage(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncUsageView:
        """Stored bytes and queued items of the organization against the platform's limits."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-usage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, LlmAsyncUsageView)


class AsyncDeferredInferenceWithRawResponse:
    """The methods of :class:`AsyncDeferredInference`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDeferredInference) -> None:
        self._resource = resource
        self.retrieve_organization_sapience_async_usage = async_to_raw_response_wrapper(
            resource.retrieve_organization_sapience_async_usage
        )

    @property
    def async_files(self) -> AsyncDeferredInferenceAsyncFilesWithRawResponse:
        """The async files API."""
        return AsyncDeferredInferenceAsyncFilesWithRawResponse(
            self._resource.async_files
        )

    @property
    def async_jobs(self) -> AsyncDeferredInferenceAsyncJobsWithRawResponse:
        """The async jobs API."""
        return AsyncDeferredInferenceAsyncJobsWithRawResponse(self._resource.async_jobs)


class DeferredInference(ApiBaseSync):
    """Deferred inference API."""

    @property
    def with_raw_response(self) -> DeferredInferenceWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DeferredInferenceWithRawResponse(self)

    @functools.cached_property
    def async_files(self) -> DeferredInferenceAsyncFiles:
        """The async files API."""
        return DeferredInferenceAsyncFiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def async_jobs(self) -> DeferredInferenceAsyncJobs:
        """The async jobs API."""
        return DeferredInferenceAsyncJobs(self._cfg, self._httpx_client)

    def retrieve_organization_sapience_async_usage(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncUsageView:
        """Stored bytes and queued items of the organization against the platform's limits."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-usage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, LlmAsyncUsageView)


class DeferredInferenceWithRawResponse:
    """The methods of :class:`DeferredInference`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DeferredInference) -> None:
        self._resource = resource
        self.retrieve_organization_sapience_async_usage = to_raw_response_wrapper(
            resource.retrieve_organization_sapience_async_usage
        )

    @property
    def async_files(self) -> DeferredInferenceAsyncFilesWithRawResponse:
        """The async files API."""
        return DeferredInferenceAsyncFilesWithRawResponse(self._resource.async_files)

    @property
    def async_jobs(self) -> DeferredInferenceAsyncJobsWithRawResponse:
        """The async jobs API."""
        return DeferredInferenceAsyncJobsWithRawResponse(self._resource.async_jobs)
