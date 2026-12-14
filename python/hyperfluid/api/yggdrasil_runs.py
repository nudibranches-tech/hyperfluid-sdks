# this file is @generated
"""Yggdrasil runs API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RetryRequest,
    RunTimelineView,
    RunTranscriptView,
    RunView,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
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


class AsyncYggdrasilRuns(ApiBaseAsync):
    """Yggdrasil runs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilRunsWithRawResponse(self)

    async def retry(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunView:
        """Try again, with a note if need be: the note becomes a review note of a Plan revision and the
        last paragraph of the prompt."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/retry",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    RetryRequest(
                        note=note,
                    ),
                    RetryRequest,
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
        return decode_response(response, RunView)

    async def stop(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunView:
        """Stop a run: the agent's turn is aborted and its Tasks go back to do."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/stop",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RunView)

    async def retrieve_timeline(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunTimelineView:
        """Where the time and the tokens of a run went: each change of its status or stage with its time,
        the Build of the commit it pushed and the moment its Preview was up, and the usage split into
        fresh input, prompt cache read, prompt cache write and output, with the cost. The steps of the
        Builder, with their duration, are the parts of the run's transcript."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/timeline",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RunTimelineView)

    async def retrieve_transcript(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunTranscriptView:
        """What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands it ran
        with their output, the files it edited with their diff. Kept every 10 seconds while the run works and
        at its end, so it reads after the workstation is gone. Empty, with no `kept_at`, while nothing
        was kept. Answers with an `ETag`; a matching `If-None-Match` gets a 304."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/transcript",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RunTranscriptView)


class AsyncYggdrasilRunsWithRawResponse:
    """The methods of :class:`AsyncYggdrasilRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilRuns) -> None:
        self.retry = async_to_raw_response_wrapper(resource.retry)
        self.stop = async_to_raw_response_wrapper(resource.stop)
        self.retrieve_timeline = async_to_raw_response_wrapper(
            resource.retrieve_timeline
        )
        self.retrieve_transcript = async_to_raw_response_wrapper(
            resource.retrieve_transcript
        )


class YggdrasilRuns(ApiBaseSync):
    """Yggdrasil runs API."""

    @property
    def with_raw_response(self) -> YggdrasilRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilRunsWithRawResponse(self)

    def retry(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunView:
        """Try again, with a note if need be: the note becomes a review note of a Plan revision and the
        last paragraph of the prompt."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/retry",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    RetryRequest(
                        note=note,
                    ),
                    RetryRequest,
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
        return decode_response(response, RunView)

    def stop(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunView:
        """Stop a run: the agent's turn is aborted and its Tasks go back to do."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/stop",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RunView)

    def retrieve_timeline(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunTimelineView:
        """Where the time and the tokens of a run went: each change of its status or stage with its time,
        the Build of the commit it pushed and the moment its Preview was up, and the usage split into
        fresh input, prompt cache read, prompt cache write and output, with the cost. The steps of the
        Builder, with their duration, are the parts of the run's transcript."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/timeline",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RunTimelineView)

    def retrieve_transcript(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RunTranscriptView:
        """What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands it ran
        with their output, the files it edited with their diff. Kept every 10 seconds while the run works and
        at its end, so it reads after the workstation is gone. Empty, with no `kept_at`, while nothing
        was kept. Answers with an `ETag`; a matching `If-None-Match` gets a 304."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/transcript",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, RunTranscriptView)


class YggdrasilRunsWithRawResponse:
    """The methods of :class:`YggdrasilRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilRuns) -> None:
        self.retry = to_raw_response_wrapper(resource.retry)
        self.stop = to_raw_response_wrapper(resource.stop)
        self.retrieve_timeline = to_raw_response_wrapper(resource.retrieve_timeline)
        self.retrieve_transcript = to_raw_response_wrapper(resource.retrieve_transcript)
