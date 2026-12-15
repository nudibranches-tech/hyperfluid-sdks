# this file is @generated
"""Yggdrasil changes proposal API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ChangeView,
    DropProposalRequest,
    InstructionResult,
    KeepProposalRequest,
    KeptEdit,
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
    from ..models import (
        KeptEditParam,
    )


class AsyncYggdrasilChangesProposal(ApiBaseAsync):
    """Yggdrasil changes proposal API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilChangesProposalWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilChangesProposalWithRawResponse(self)

    async def drop(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        ids: list[str] | None | Unset = UNSET,
        keys: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Drop proposed Spec edits, or the whole proposal with its instruction.

        :param ids: The edits to drop; the whole proposal when absent.
        :param keys: The items to drop, by the key their delta names; added to `ids`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/drop",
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
                    DropProposalRequest(
                        ids=ids,
                        keys=keys,
                    ),
                    DropProposalRequest,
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
        return decode_response(response, ChangeView)

    async def keep(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        build: bool | None = None,
        edits: t.Sequence[KeptEdit | KeptEditParam] | None | Unset = UNSET,
        keys: list[str] | None | Unset = UNSET,
        version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InstructionResult:
        """Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or "Keep and
        build": the kept edits are written to the branch as the caller, then the instruction becomes a
        Plan revision with a Task and a run.

        :param build: Keep and build: once the edits are written, the edits not kept are dropped and the instruction becomes a Plan revision with a Task for it, then a run.
        :param edits: The edits to keep; every edit still proposed when absent.
        :param keys: The items to keep as the Builder wrote them, by the key their delta names (`<node>/<kind>/<id>`): what a row of the Change's Spec tab sends. Added to `edits`.
        :param version: The proposal's `version` as the person read it. Required to keep every edit (neither `edits` nor `keys`); when given, a proposal whose edits changed since (a run added some, a person dropped some) is refused, 409 `proposal_moved`, so nothing the person never saw is kept, nor dropped by "Keep and build"."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/keep",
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
                    KeepProposalRequest(
                        build=build,
                        edits=edits,
                        keys=keys,
                        version=version,
                    ),
                    KeepProposalRequest,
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
        return decode_response(response, InstructionResult)


class AsyncYggdrasilChangesProposalWithRawResponse:
    """The methods of :class:`AsyncYggdrasilChangesProposal`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilChangesProposal) -> None:
        self.drop = async_to_raw_response_wrapper(resource.drop)
        self.keep = async_to_raw_response_wrapper(resource.keep)


class YggdrasilChangesProposal(ApiBaseSync):
    """Yggdrasil changes proposal API."""

    @property
    def with_raw_response(self) -> YggdrasilChangesProposalWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilChangesProposalWithRawResponse(self)

    def drop(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        ids: list[str] | None | Unset = UNSET,
        keys: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Drop proposed Spec edits, or the whole proposal with its instruction.

        :param ids: The edits to drop; the whole proposal when absent.
        :param keys: The items to drop, by the key their delta names; added to `ids`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/drop",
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
                    DropProposalRequest(
                        ids=ids,
                        keys=keys,
                    ),
                    DropProposalRequest,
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
        return decode_response(response, ChangeView)

    def keep(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        build: bool | None = None,
        edits: t.Sequence[KeptEdit | KeptEditParam] | None | Unset = UNSET,
        keys: list[str] | None | Unset = UNSET,
        version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InstructionResult:
        """Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or "Keep and
        build": the kept edits are written to the branch as the caller, then the instruction becomes a
        Plan revision with a Task and a run.

        :param build: Keep and build: once the edits are written, the edits not kept are dropped and the instruction becomes a Plan revision with a Task for it, then a run.
        :param edits: The edits to keep; every edit still proposed when absent.
        :param keys: The items to keep as the Builder wrote them, by the key their delta names (`<node>/<kind>/<id>`): what a row of the Change's Spec tab sends. Added to `edits`.
        :param version: The proposal's `version` as the person read it. Required to keep every edit (neither `edits` nor `keys`); when given, a proposal whose edits changed since (a run added some, a person dropped some) is refused, 409 `proposal_moved`, so nothing the person never saw is kept, nor dropped by "Keep and build"."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/keep",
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
                    KeepProposalRequest(
                        build=build,
                        edits=edits,
                        keys=keys,
                        version=version,
                    ),
                    KeepProposalRequest,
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
        return decode_response(response, InstructionResult)


class YggdrasilChangesProposalWithRawResponse:
    """The methods of :class:`YggdrasilChangesProposal`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilChangesProposal) -> None:
        self.drop = to_raw_response_wrapper(resource.drop)
        self.keep = to_raw_response_wrapper(resource.keep)
