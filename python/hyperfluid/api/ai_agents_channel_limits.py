# this file is @generated
"""Ai agents channel limits API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiAgentChannelLimitsDto,
    AiAgentChannelsResponse,
)
from ..serialization import UNSET, Unset, to_json_value, with_nulls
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


class AsyncAiAgentsChannelLimits(ApiBaseAsync):
    """Ai agents channel limits API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAiAgentsChannelLimitsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAiAgentsChannelLimitsWithRawResponse(self)

    async def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        max_concurrent: int | None | Unset = UNSET,
        max_question_length: int | None | Unset = UNSET,
        per_sender_burst: int | None | Unset = UNSET,
        per_sender_refill_seconds: int | None | Unset = UNSET,
        questions_per_day: int | None | Unset = UNSET,
        questions_per_hour: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits`.

        :param max_concurrent: Channel questions answered at once. Default 4.
        :param max_question_length: Longest channel question, in characters, at most 4000. Default 2000.
        :param per_sender_burst: Questions one sender may ask back to back. Default 6.
        :param per_sender_refill_seconds: Seconds for one sender to earn one more question. Default 20.
        :param questions_per_day: Questions answered per sliding 24 hours, per pool. Default 1000.
        :param questions_per_hour: Questions answered per sliding hour, per pool (the widget's, and the chat channels' together). Default 200."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentChannelLimitsDto(
                            max_concurrent=None
                            if isinstance(max_concurrent, Unset)
                            else max_concurrent,
                            max_question_length=None
                            if isinstance(max_question_length, Unset)
                            else max_question_length,
                            per_sender_burst=None
                            if isinstance(per_sender_burst, Unset)
                            else per_sender_burst,
                            per_sender_refill_seconds=None
                            if isinstance(per_sender_refill_seconds, Unset)
                            else per_sender_refill_seconds,
                            questions_per_day=None
                            if isinstance(questions_per_day, Unset)
                            else questions_per_day,
                            questions_per_hour=None
                            if isinstance(questions_per_hour, Unset)
                            else questions_per_hour,
                        ),
                        max_concurrent=max_concurrent,
                        max_question_length=max_question_length,
                        per_sender_burst=per_sender_burst,
                        per_sender_refill_seconds=per_sender_refill_seconds,
                        questions_per_day=questions_per_day,
                        questions_per_hour=questions_per_hour,
                    ),
                    AiAgentChannelLimitsDto,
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
        return decode_response(response, AiAgentChannelsResponse)

    async def delete(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits`."""
        response = await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentChannelsResponse)


class AsyncAiAgentsChannelLimitsWithRawResponse:
    """The methods of :class:`AsyncAiAgentsChannelLimits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAiAgentsChannelLimits) -> None:
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class AiAgentsChannelLimits(ApiBaseSync):
    """Ai agents channel limits API."""

    @property
    def with_raw_response(self) -> AiAgentsChannelLimitsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AiAgentsChannelLimitsWithRawResponse(self)

    def update(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        max_concurrent: int | None | Unset = UNSET,
        max_question_length: int | None | Unset = UNSET,
        per_sender_burst: int | None | Unset = UNSET,
        per_sender_refill_seconds: int | None | Unset = UNSET,
        questions_per_day: int | None | Unset = UNSET,
        questions_per_hour: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits`.

        :param max_concurrent: Channel questions answered at once. Default 4.
        :param max_question_length: Longest channel question, in characters, at most 4000. Default 2000.
        :param per_sender_burst: Questions one sender may ask back to back. Default 6.
        :param per_sender_refill_seconds: Seconds for one sender to earn one more question. Default 20.
        :param questions_per_day: Questions answered per sliding 24 hours, per pool. Default 1000.
        :param questions_per_hour: Questions answered per sliding hour, per pool (the widget's, and the chat channels' together). Default 200."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    with_nulls(
                        AiAgentChannelLimitsDto(
                            max_concurrent=None
                            if isinstance(max_concurrent, Unset)
                            else max_concurrent,
                            max_question_length=None
                            if isinstance(max_question_length, Unset)
                            else max_question_length,
                            per_sender_burst=None
                            if isinstance(per_sender_burst, Unset)
                            else per_sender_burst,
                            per_sender_refill_seconds=None
                            if isinstance(per_sender_refill_seconds, Unset)
                            else per_sender_refill_seconds,
                            questions_per_day=None
                            if isinstance(questions_per_day, Unset)
                            else questions_per_day,
                            questions_per_hour=None
                            if isinstance(questions_per_hour, Unset)
                            else questions_per_hour,
                        ),
                        max_concurrent=max_concurrent,
                        max_question_length=max_question_length,
                        per_sender_burst=per_sender_burst,
                        per_sender_refill_seconds=per_sender_refill_seconds,
                        questions_per_day=questions_per_day,
                        questions_per_hour=questions_per_hour,
                    ),
                    AiAgentChannelLimitsDto,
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
        return decode_response(response, AiAgentChannelsResponse)

    def delete(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentChannelsResponse:
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits`."""
        response = self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/channel-limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentChannelsResponse)


class AiAgentsChannelLimitsWithRawResponse:
    """The methods of :class:`AiAgentsChannelLimits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AiAgentsChannelLimits) -> None:
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
