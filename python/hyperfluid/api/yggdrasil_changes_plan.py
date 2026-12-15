# this file is @generated
"""Yggdrasil changes plan API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DraftEvent,
    EditPlanRequest,
    GeneratePlanRequest,
    PlanDoc,
    PlanView,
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
    from ..models import (
        PlanDocParam,
    )


class AsyncYggdrasilChangesPlan(ApiBaseAsync):
    """Yggdrasil changes plan API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilChangesPlanWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilChangesPlanWithRawResponse(self)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        doc: PlanDoc | PlanDocParam,
        expected_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlanView:
        """Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What a
        machine derives (touched nodes, edges, data, approvals required) is put back as the Change says it.

        :param expected_hash: The hash of the Plan the caller edited: a Plan that moved since is 409 `plan_stale`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan",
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
                    EditPlanRequest(
                        doc=doc,
                        expected_hash=expected_hash,
                    ),
                    EditPlanRequest,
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
        return decode_response(response, PlanView)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        guidance: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncStream[DraftEvent]:
        """Have the Plan of the Change written as it goes: a `task` event per Task, then `done` with the
        stored Plan (derived parts, invariants), or `error`. A Plan that fails an invariant is stored and
        shows it.

        :param guidance: A hint for the AI that writes the Tasks."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan",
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
                    GeneratePlanRequest(
                        guidance=guidance,
                    ),
                    GeneratePlanRequest,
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
        return AsyncStream(response, DraftEvent)

    async def keep(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlanView:
        """Keep the plan: a stale Plan is kept over the items that moved, as a person's revision."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan/keep",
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
        return decode_response(response, PlanView)


class AsyncYggdrasilChangesPlanWithRawResponse:
    """The methods of :class:`AsyncYggdrasilChangesPlan`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilChangesPlan) -> None:
        self.update = async_to_raw_response_wrapper(resource.update)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.keep = async_to_raw_response_wrapper(resource.keep)


class YggdrasilChangesPlan(ApiBaseSync):
    """Yggdrasil changes plan API."""

    @property
    def with_raw_response(self) -> YggdrasilChangesPlanWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilChangesPlanWithRawResponse(self)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        doc: PlanDoc | PlanDocParam,
        expected_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlanView:
        """Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What a
        machine derives (touched nodes, edges, data, approvals required) is put back as the Change says it.

        :param expected_hash: The hash of the Plan the caller edited: a Plan that moved since is 409 `plan_stale`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan",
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
                    EditPlanRequest(
                        doc=doc,
                        expected_hash=expected_hash,
                    ),
                    EditPlanRequest,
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
        return decode_response(response, PlanView)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        guidance: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Stream[DraftEvent]:
        """Have the Plan of the Change written as it goes: a `task` event per Task, then `done` with the
        stored Plan (derived parts, invariants), or `error`. A Plan that fails an invariant is stored and
        shows it.

        :param guidance: A hint for the AI that writes the Tasks."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan",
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
                    GeneratePlanRequest(
                        guidance=guidance,
                    ),
                    GeneratePlanRequest,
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
        return Stream(response, DraftEvent)

    def keep(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlanView:
        """Keep the plan: a stale Plan is kept over the items that moved, as a person's revision."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/plan/keep",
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
        return decode_response(response, PlanView)


class YggdrasilChangesPlanWithRawResponse:
    """The methods of :class:`YggdrasilChangesPlan`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilChangesPlan) -> None:
        self.update = to_raw_response_wrapper(resource.update)
        self.create = to_raw_response_wrapper(resource.create)
        self.keep = to_raw_response_wrapper(resource.keep)
