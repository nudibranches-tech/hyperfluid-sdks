# this file is @generated
"""Log investigations API."""

from __future__ import annotations

import builtins
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateLogInvestigationRequest,
    FollowUpLogInvestigationRequest,
    InvestigationSubject,
    LogInvestigationEvent,
    LogInvestigationFeedbackRequest,
    LogInvestigationResponse,
    LogInvestigationSummary,
    LogView,
    PurgeLogInvestigationsResponse,
    SelectedLogLine,
    SteerLogInvestigationRequest,
    WidenWindowRequest,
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
    serialize_query_params,
)

if t.TYPE_CHECKING:
    from ..models import (
        InvestigationSubjectParam,
        LogViewParam,
        SelectedLogLineParam,
        WidenWindowRequestParam,
    )


class AsyncLogInvestigations(ApiBaseAsync):
    """Log investigations API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncLogInvestigationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncLogInvestigationsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        subject_kind: str | None = None,
        subject_id: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[LogInvestigationSummary]:
        """The caller's own runs, newest first. Someone else's runs are never listed.

        :param subject_kind: `container_app`, `managed_postgresql` or `organization`.
        :param limit: At most 20 (the default)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/log-investigations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "subject_kind": subject_kind,
                        "subject_id": subject_id,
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
        return decode_response(response, list[LogInvestigationSummary])

    async def create(
        self,
        organization_id: UUID,
        *,
        lines: t.Sequence[SelectedLogLine | SelectedLogLineParam],
        subject: InvestigationSubject | InvestigationSubjectParam,
        view: LogView | LogViewParam,
        model: str | None | Unset = UNSET,
        question: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LogInvestigationResponse:
        """Starts an investigation from selected log lines.

        The lines and the question are masked before they are stored. The caller
        needs the same access as the subject's logs view plus the read permission of
        the resource itself. One run per member and five per organization at a
        time.

        :param lines: 1 to 50 lines, at most 2000 characters each.
        :param model: `sapience-logs` (the default) or `sapience-logs@next`; anything else is refused with `MODEL_NOT_ALLOWED_FOR_LOGS`.
        :param question: At most 2000 characters."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateLogInvestigationRequest(
                        lines=lines,
                        model=model,
                        question=question,
                        subject=subject,
                        view=view,
                    ),
                    CreateLogInvestigationRequest,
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
        return decode_response(response, LogInvestigationResponse)

    async def delete_all(
        self,
        organization_id: UUID,
        *,
        owner_id: str | None = None,
        before: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PurgeLogInvestigationsResponse:
        """Deletes members' runs without reading them (organization admins).

        Optionally only one member's, and only those created before an instant.
        Audited with the count. Available with the organization rule off.

        :param owner_id: Only the runs of this member (their OIDC subject).
        :param before: Only the runs created before this instant."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/log-investigations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "owner_id": owner_id,
                        "before": before,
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
        return decode_response(response, PurgeLogInvestigationsResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LogInvestigationResponse:
        """One of the caller's runs, with every event so far and its result.

        Someone else's run, or one of another organization, is a 404. Available
        with the organization rule off."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, LogInvestigationResponse)

    async def delete(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Deletes one of the caller's runs, with its events and history.
        Available with the organization rule off."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    async def credential(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Hands the request's own token to the run's worker, exactly as a stream
        connect does. The console pushes it on every token renewal, so a run never
        waits for a session while the tab is open."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    async def list_events(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        after_seq: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncStream[LogInvestigationEvent]:
        """The events of a run as server-sent events, then live until it ends.

        Each frame is `id: <seq>`, `event: <kind>`, `data: <json>`; a keep-alive
        comment every 15 s. Resume with the `Last-Event-ID` header or `?after_seq=`.
        The stream closes itself after its lifetime with an `event: reconnect`, and
        at once on a finished run. A stream of the owner's moves the run to this
        replica and keeps its token fresh.

        :param after_seq: Resume after this event. The `Last-Event-ID` header does the same, and wins when both are sent."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "after_seq": after_seq,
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
        return AsyncStream(response, LogInvestigationEvent)

    async def feedback(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        useful: bool,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Was the result useful? Available with the rule off."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/feedback",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    LogInvestigationFeedbackRequest(
                        useful=useful,
                    ),
                    LogInvestigationFeedbackRequest,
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

    async def create_follow_up(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        message: str | None = None,
        widen_window: WidenWindowRequest
        | WidenWindowRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Asks a follow-up on a finished run (a fresh budget for the turn, the
        history kept; at most three), or resumes a paused one with no message.

        :param message: 1 to 2000 characters. Empty on a paused run resumes it."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/follow-ups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    FollowUpLogInvestigationRequest(
                        message=message,
                        widen_window=widen_window,
                    ),
                    FollowUpLogInvestigationRequest,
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

    async def steer(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        message: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sends a message to the agent; it reads it at its next step.

        :param message: 1 to 1000 characters; at most 10 per turn."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/steer",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    SteerLogInvestigationRequest(
                        message=message,
                    ),
                    SteerLogInvestigationRequest,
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

    async def stop(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Stops a run. The worker sees it within a second, even during a model call;
        the result stays as far as it got. Available with the rule off."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/stop",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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


class AsyncLogInvestigationsWithRawResponse:
    """The methods of :class:`AsyncLogInvestigations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncLogInvestigations) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete_all = async_to_raw_response_wrapper(resource.delete_all)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.credential = async_to_raw_response_wrapper(resource.credential)
        self.list_events = async_to_raw_response_wrapper(resource.list_events)
        self.feedback = async_to_raw_response_wrapper(resource.feedback)
        self.create_follow_up = async_to_raw_response_wrapper(resource.create_follow_up)
        self.steer = async_to_raw_response_wrapper(resource.steer)
        self.stop = async_to_raw_response_wrapper(resource.stop)


class LogInvestigations(ApiBaseSync):
    """Log investigations API."""

    @property
    def with_raw_response(self) -> LogInvestigationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return LogInvestigationsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        subject_kind: str | None = None,
        subject_id: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[LogInvestigationSummary]:
        """The caller's own runs, newest first. Someone else's runs are never listed.

        :param subject_kind: `container_app`, `managed_postgresql` or `organization`.
        :param limit: At most 20 (the default)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/log-investigations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "subject_kind": subject_kind,
                        "subject_id": subject_id,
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
        return decode_response(response, list[LogInvestigationSummary])

    def create(
        self,
        organization_id: UUID,
        *,
        lines: t.Sequence[SelectedLogLine | SelectedLogLineParam],
        subject: InvestigationSubject | InvestigationSubjectParam,
        view: LogView | LogViewParam,
        model: str | None | Unset = UNSET,
        question: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LogInvestigationResponse:
        """Starts an investigation from selected log lines.

        The lines and the question are masked before they are stored. The caller
        needs the same access as the subject's logs view plus the read permission of
        the resource itself. One run per member and five per organization at a
        time.

        :param lines: 1 to 50 lines, at most 2000 characters each.
        :param model: `sapience-logs` (the default) or `sapience-logs@next`; anything else is refused with `MODEL_NOT_ALLOWED_FOR_LOGS`.
        :param question: At most 2000 characters."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateLogInvestigationRequest(
                        lines=lines,
                        model=model,
                        question=question,
                        subject=subject,
                        view=view,
                    ),
                    CreateLogInvestigationRequest,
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
        return decode_response(response, LogInvestigationResponse)

    def delete_all(
        self,
        organization_id: UUID,
        *,
        owner_id: str | None = None,
        before: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PurgeLogInvestigationsResponse:
        """Deletes members' runs without reading them (organization admins).

        Optionally only one member's, and only those created before an instant.
        Audited with the count. Available with the organization rule off.

        :param owner_id: Only the runs of this member (their OIDC subject).
        :param before: Only the runs created before this instant."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/log-investigations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "owner_id": owner_id,
                        "before": before,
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
        return decode_response(response, PurgeLogInvestigationsResponse)

    def retrieve(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LogInvestigationResponse:
        """One of the caller's runs, with every event so far and its result.

        Someone else's run, or one of another organization, is a 404. Available
        with the organization rule off."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, LogInvestigationResponse)

    def delete(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Deletes one of the caller's runs, with its events and history.
        Available with the organization rule off."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    def credential(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Hands the request's own token to the run's worker, exactly as a stream
        connect does. The console pushes it on every token renewal, so a run never
        waits for a session while the tab is open."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/credential",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    def list_events(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        after_seq: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Stream[LogInvestigationEvent]:
        """The events of a run as server-sent events, then live until it ends.

        Each frame is `id: <seq>`, `event: <kind>`, `data: <json>`; a keep-alive
        comment every 15 s. Resume with the `Last-Event-ID` header or `?after_seq=`.
        The stream closes itself after its lifetime with an `event: reconnect`, and
        at once on a finished run. A stream of the owner's moves the run to this
        replica and keeps its token fresh.

        :param after_seq: Resume after this event. The `Last-Event-ID` header does the same, and wins when both are sent."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "after_seq": after_seq,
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
        return Stream(response, LogInvestigationEvent)

    def feedback(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        useful: bool,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Was the result useful? Available with the rule off."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/feedback",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    LogInvestigationFeedbackRequest(
                        useful=useful,
                    ),
                    LogInvestigationFeedbackRequest,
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

    def create_follow_up(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        message: str | None = None,
        widen_window: WidenWindowRequest
        | WidenWindowRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Asks a follow-up on a finished run (a fresh budget for the turn, the
        history kept; at most three), or resumes a paused one with no message.

        :param message: 1 to 2000 characters. Empty on a paused run resumes it."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/follow-ups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    FollowUpLogInvestigationRequest(
                        message=message,
                        widen_window=widen_window,
                    ),
                    FollowUpLogInvestigationRequest,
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

    def steer(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        message: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sends a message to the agent; it reads it at its next step.

        :param message: 1 to 1000 characters; at most 10 per turn."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/steer",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    SteerLogInvestigationRequest(
                        message=message,
                    ),
                    SteerLogInvestigationRequest,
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

    def stop(
        self,
        organization_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Stops a run. The worker sees it within a second, even during a model call;
        the result stays as far as it got. Available with the rule off."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/log-investigations/{run_id}/stop",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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


class LogInvestigationsWithRawResponse:
    """The methods of :class:`LogInvestigations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: LogInvestigations) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete_all = to_raw_response_wrapper(resource.delete_all)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.credential = to_raw_response_wrapper(resource.credential)
        self.list_events = to_raw_response_wrapper(resource.list_events)
        self.feedback = to_raw_response_wrapper(resource.feedback)
        self.create_follow_up = to_raw_response_wrapper(resource.create_follow_up)
        self.steer = to_raw_response_wrapper(resource.steer)
        self.stop = to_raw_response_wrapper(resource.stop)
