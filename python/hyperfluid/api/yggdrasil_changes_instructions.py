# this file is @generated
"""Yggdrasil changes instructions API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ChooseRequest,
    InstructionEntry,
    InstructionView,
    InstructRequest,
    InstructScope,
    InstructScopeLiteral,
    InstructTarget,
    ProposalKind,
    ProposalKindLiteral,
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
        InstructTargetParam,
    )


class AsyncYggdrasilChangesInstructions(ApiBaseAsync):
    """Yggdrasil changes instructions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilChangesInstructionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilChangesInstructionsWithRawResponse(self)

    async def list(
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
    ) -> builtins.list[InstructionEntry]:
        """The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
        proposed and kept, the run it started, the files that run changed and the tests of the Build of
        what it pushed."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions",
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
        return decode_response(response, list[InstructionEntry])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        text: str,
        kind: ProposalKind | ProposalKindLiteral | None | Unset = UNSET,
        scope: InstructScope | InstructScopeLiteral | None | Unset = UNSET,
        target: InstructTarget | InstructTargetParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InstructionView:
        """Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
        instruction kept in `reading`; the AI then reads it against the Change's Spec in the
        background: code-only, it becomes a Plan revision with a Task for it, then a run (`building`);
        a change of behaviour comes back as Spec edits proposed in the Change (`proposed`), which the
        person keeps, edits or drops before anything runs; edits reaching a feature the Change does not
        touch wait for `scope` (`needs_choice`); a question is answered (`answered`), even while a
        proposal waits or building is blocked; a refusal is kept on the row (`failed`, `error`:
        `proposal_pending` for an instruction while a proposal waits). `GET …/instructions` follows it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions",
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
                    InstructRequest(
                        kind=kind,
                        scope=scope,
                        target=target,
                        text=text,
                    ),
                    InstructRequest,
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
        return decode_response(response, InstructionView)

    async def choose(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        instruction_id: UUID,
        *,
        choice: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InstructionView:
        """Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A choice
        that changes something is sent as an instruction of its own, pointing where the question
        pointed, and answered like `POST …/instructions` (202, the new instruction being read); a
        "not now" changes nothing and the question comes back (200).

        :param choice: The choice, 0-based, as the question lists them."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions/{instruction_id}/choose",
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
                    "instruction_id": encode_path_param(
                        "instruction_id", instruction_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ChooseRequest(
                        choice=choice,
                    ),
                    ChooseRequest,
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
        return decode_response(response, InstructionView)


class AsyncYggdrasilChangesInstructionsWithRawResponse:
    """The methods of :class:`AsyncYggdrasilChangesInstructions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilChangesInstructions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.choose = async_to_raw_response_wrapper(resource.choose)


class YggdrasilChangesInstructions(ApiBaseSync):
    """Yggdrasil changes instructions API."""

    @property
    def with_raw_response(self) -> YggdrasilChangesInstructionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilChangesInstructionsWithRawResponse(self)

    def list(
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
    ) -> builtins.list[InstructionEntry]:
        """The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
        proposed and kept, the run it started, the files that run changed and the tests of the Build of
        what it pushed."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions",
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
        return decode_response(response, list[InstructionEntry])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        text: str,
        kind: ProposalKind | ProposalKindLiteral | None | Unset = UNSET,
        scope: InstructScope | InstructScopeLiteral | None | Unset = UNSET,
        target: InstructTarget | InstructTargetParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InstructionView:
        """Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
        instruction kept in `reading`; the AI then reads it against the Change's Spec in the
        background: code-only, it becomes a Plan revision with a Task for it, then a run (`building`);
        a change of behaviour comes back as Spec edits proposed in the Change (`proposed`), which the
        person keeps, edits or drops before anything runs; edits reaching a feature the Change does not
        touch wait for `scope` (`needs_choice`); a question is answered (`answered`), even while a
        proposal waits or building is blocked; a refusal is kept on the row (`failed`, `error`:
        `proposal_pending` for an instruction while a proposal waits). `GET …/instructions` follows it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions",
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
                    InstructRequest(
                        kind=kind,
                        scope=scope,
                        target=target,
                        text=text,
                    ),
                    InstructRequest,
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
        return decode_response(response, InstructionView)

    def choose(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        instruction_id: UUID,
        *,
        choice: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InstructionView:
        """Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A choice
        that changes something is sent as an instruction of its own, pointing where the question
        pointed, and answered like `POST …/instructions` (202, the new instruction being read); a
        "not now" changes nothing and the question comes back (200).

        :param choice: The choice, 0-based, as the question lists them."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions/{instruction_id}/choose",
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
                    "instruction_id": encode_path_param(
                        "instruction_id", instruction_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    ChooseRequest(
                        choice=choice,
                    ),
                    ChooseRequest,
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
        return decode_response(response, InstructionView)


class YggdrasilChangesInstructionsWithRawResponse:
    """The methods of :class:`YggdrasilChangesInstructions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilChangesInstructions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.choose = to_raw_response_wrapper(resource.choose)
