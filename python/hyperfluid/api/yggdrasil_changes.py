# this file is @generated
"""Yggdrasil changes API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ApproveChangeRequest,
    ChangeDesignView,
    ChangeView,
    CodeCompare,
    CommentRequest,
    DraftPreviewView,
    Layer,
    LayerLiteral,
    PreviewEntry,
    PreviewFrameView,
    Readiness,
    RequestChangesRequest,
    ShipResult,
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
    serialize_query_params,
)
from .yggdrasil_changes_build import (
    AsyncYggdrasilChangesBuild,
    AsyncYggdrasilChangesBuildWithRawResponse,
    YggdrasilChangesBuild,
    YggdrasilChangesBuildWithRawResponse,
)
from .yggdrasil_changes_describe import (
    AsyncYggdrasilChangesDescribe,
    AsyncYggdrasilChangesDescribeWithRawResponse,
    YggdrasilChangesDescribe,
    YggdrasilChangesDescribeWithRawResponse,
)
from .yggdrasil_changes_instructions import (
    AsyncYggdrasilChangesInstructions,
    AsyncYggdrasilChangesInstructionsWithRawResponse,
    YggdrasilChangesInstructions,
    YggdrasilChangesInstructionsWithRawResponse,
)
from .yggdrasil_changes_plan import (
    AsyncYggdrasilChangesPlan,
    AsyncYggdrasilChangesPlanWithRawResponse,
    YggdrasilChangesPlan,
    YggdrasilChangesPlanWithRawResponse,
)
from .yggdrasil_changes_proposal import (
    AsyncYggdrasilChangesProposal,
    AsyncYggdrasilChangesProposalWithRawResponse,
    YggdrasilChangesProposal,
    YggdrasilChangesProposalWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncYggdrasilChanges(ApiBaseAsync):
    """Yggdrasil changes API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilChangesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilChangesWithRawResponse(self)

    @functools.cached_property
    def build(self) -> AsyncYggdrasilChangesBuild:
        """The build API."""
        return AsyncYggdrasilChangesBuild(self._cfg, self._httpx_client)

    @functools.cached_property
    def describe(self) -> AsyncYggdrasilChangesDescribe:
        """The describe API."""
        return AsyncYggdrasilChangesDescribe(self._cfg, self._httpx_client)

    @functools.cached_property
    def instructions(self) -> AsyncYggdrasilChangesInstructions:
        """The instructions API."""
        return AsyncYggdrasilChangesInstructions(self._cfg, self._httpx_client)

    @functools.cached_property
    def plan(self) -> AsyncYggdrasilChangesPlan:
        """The plan API."""
        return AsyncYggdrasilChangesPlan(self._cfg, self._httpx_client)

    @functools.cached_property
    def proposal(self) -> AsyncYggdrasilChangesProposal:
        """The proposal API."""
        return AsyncYggdrasilChangesProposal(self._cfg, self._httpx_client)

    async def retrieve(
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
    ) -> ChangeView:
        """A Change with its item deltas, its Plan, its approvals and what the caller may do."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}",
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
        return decode_response(response, ChangeView)

    async def approve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        rule_id: UUID,
        rule_version: int,
        subject_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at the
        version the caller saw, on the subject they saw. By who the rule names (the app's owner, a team,
        the catalog admins), never by the Change's author. Two rules naming the same person are two
        approvals.

        :param rule_id: The rule whose approval is given, at the version `can_approve` gives.
        :param subject_hash: The subject the caller saw: an approval of anything else is 409 `approval_not_current`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/approvals",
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
                    ApproveChangeRequest(
                        rule_id=rule_id,
                        rule_version=rule_version,
                        subject_hash=subject_hash,
                    ),
                    ApproveChangeRequest,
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

    async def close(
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
    ) -> ChangeView:
        """Close a Change without merging it. Its author or the product's owner team may."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/close",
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
        return decode_response(response, ChangeView)

    async def create_comment(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        body: str,
        item: str | None | Unset = UNSET,
        layer: Layer | LayerLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Comment on a live Change, one of its layers or one of its Spec items: a `comment` line of its
        activity, by any person of the catalog.

        :param body: 1 to 4000 characters once trimmed.
        :param item: The key of the Spec item it is about (`<node>/<kind>/<id>`), when it is about one."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/comments",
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
                    CommentRequest(
                        body=body,
                        item=item,
                        layer=layer,
                    ),
                    CommentRequest,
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

    async def retrieve_compare(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        run_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeCompare:
        """The commits and files a Change brings, from the commit of `main` it started from to its head (to
        the commit it merged as, once applied); with `run_id`, what one of its runs pushed. Each file's
        diff is read with the product's `code/diff` and the `base` and `head` this answers with.

        :param run_id: One run of the Change: the commits it pushed, instead of the whole Change."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/compare",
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
                query_params=serialize_query_params(
                    {
                        "run_id": run_id,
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
        return decode_response(response, CodeCompare)

    async def retrieve_design(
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
    ) -> ChangeDesignView:
        """A Change's screens before (`main` at its base) and after (its head), one row per screen-state
        and width, with the findings each side adds or fixes."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/design",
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
        return decode_response(response, ChangeDesignView)

    async def merge(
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
    ) -> ChangeView:
        """Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job brings
        the branch up to date when it is behind (a clean merge only), waits for that head's Build and
        checks, and fast-forwards `main`, or sends the Change back with the reason (`code_conflict`,
        `build_failed`, `checks_failed`, `item_conflict`, `approvals_moved`). In continuous mode it then
        cuts the release and puts it on Staging as the person who applied."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/merge",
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
        return decode_response(response, ChangeView)

    async def preview_draft(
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
    ) -> DraftPreviewView:
        """The live draft of a Change for the caller: the app the Builder keeps running in the Code
        session of the caller's active run, its port, and whether the sandbox runs. Framed through the
        session's preview (`POST …/code/sessions/{code_session_id}/preview-authorize/{port}`), which
        only the session's owner may open; absent for anyone else, and once the run ended."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/draft",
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
        return decode_response(response, DraftPreviewView)

    async def preview_frame(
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
    ) -> PreviewFrameView:
        """What the Change's Preview answers about being framed: its `X-Frame-Options` and the
        `frame-ancestors` of its policy, read from one `GET /` of the running app."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/frame",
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
        return decode_response(response, PreviewFrameView)

    async def preview_start(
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
    ) -> PreviewEntry:
        """Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a request.
        The same people as Stop. Recorded in the Change's activity."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/start",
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
        return decode_response(response, PreviewEntry)

    async def preview_stop(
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
    ) -> PreviewEntry:
        """Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
        it). Whoever writes the Change, or the product's owner or steward team; the caller also needs
        the update right on the app. Recorded in the Change's activity."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/stop",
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
        return decode_response(response, PreviewEntry)

    async def retrieve_readiness(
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
    ) -> Readiness:
        """Whether a live Change can be put in use now (slice S7): what the catalog's approval rules ask of
        it against what Production runs, which approvals are given and by whom, the checks of the Build
        of its head, and what still stops Apply or Ship. A read."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/readiness",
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
        return decode_response(response, Readiness)

    async def create_request_change(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        body: str,
        rule_id: UUID,
        subject_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Request changes on one layer of a Change in review, at the hash the reviewer read: the Change
        goes back to its author as a draft, the reason recorded in its activity. By someone who may
        approve that layer.

        :param body: What has to change, 1 to 4000 characters once trimmed.
        :param rule_id: The rule whose approval the reviewer would give.
        :param subject_hash: The subject the reviewer read: a request about anything else is 409 `approval_not_current`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/request-changes",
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
                    RequestChangesRequest(
                        body=body,
                        rule_id=rule_id,
                        subject_hash=subject_hash,
                    ),
                    RequestChangesRequest,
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

    async def ship(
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
    ) -> ShipResult:
        """Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the release,
        Staging, the sign-off and Production, in order and through the same gates. What can be done now
        is done; the console carries the rest as the caller. Answers where it got and what stopped it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/ship",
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
        return decode_response(response, ShipResult)

    async def submit(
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
    ) -> ChangeView:
        """Ask for review: the draft is complete. Clears every current-draft pointer to it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/submit",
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
        return decode_response(response, ChangeView)

    async def update(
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
    ) -> ChangeView:
        """Bring the branch up to date: `main` is merged into it and the Change keeps its own commits."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/update",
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
        return decode_response(response, ChangeView)

    async def withdraw(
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
    ) -> ChangeView:
        """Take a Change in review back to draft."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/withdraw",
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
        return decode_response(response, ChangeView)


class AsyncYggdrasilChangesWithRawResponse:
    """The methods of :class:`AsyncYggdrasilChanges`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilChanges) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.approve = async_to_raw_response_wrapper(resource.approve)
        self.close = async_to_raw_response_wrapper(resource.close)
        self.create_comment = async_to_raw_response_wrapper(resource.create_comment)
        self.retrieve_compare = async_to_raw_response_wrapper(resource.retrieve_compare)
        self.retrieve_design = async_to_raw_response_wrapper(resource.retrieve_design)
        self.merge = async_to_raw_response_wrapper(resource.merge)
        self.preview_draft = async_to_raw_response_wrapper(resource.preview_draft)
        self.preview_frame = async_to_raw_response_wrapper(resource.preview_frame)
        self.preview_start = async_to_raw_response_wrapper(resource.preview_start)
        self.preview_stop = async_to_raw_response_wrapper(resource.preview_stop)
        self.retrieve_readiness = async_to_raw_response_wrapper(
            resource.retrieve_readiness
        )
        self.create_request_change = async_to_raw_response_wrapper(
            resource.create_request_change
        )
        self.ship = async_to_raw_response_wrapper(resource.ship)
        self.submit = async_to_raw_response_wrapper(resource.submit)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.withdraw = async_to_raw_response_wrapper(resource.withdraw)

    @property
    def build(self) -> AsyncYggdrasilChangesBuildWithRawResponse:
        """The build API."""
        return AsyncYggdrasilChangesBuildWithRawResponse(self._resource.build)

    @property
    def describe(self) -> AsyncYggdrasilChangesDescribeWithRawResponse:
        """The describe API."""
        return AsyncYggdrasilChangesDescribeWithRawResponse(self._resource.describe)

    @property
    def instructions(self) -> AsyncYggdrasilChangesInstructionsWithRawResponse:
        """The instructions API."""
        return AsyncYggdrasilChangesInstructionsWithRawResponse(
            self._resource.instructions
        )

    @property
    def plan(self) -> AsyncYggdrasilChangesPlanWithRawResponse:
        """The plan API."""
        return AsyncYggdrasilChangesPlanWithRawResponse(self._resource.plan)

    @property
    def proposal(self) -> AsyncYggdrasilChangesProposalWithRawResponse:
        """The proposal API."""
        return AsyncYggdrasilChangesProposalWithRawResponse(self._resource.proposal)


class YggdrasilChanges(ApiBaseSync):
    """Yggdrasil changes API."""

    @property
    def with_raw_response(self) -> YggdrasilChangesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilChangesWithRawResponse(self)

    @functools.cached_property
    def build(self) -> YggdrasilChangesBuild:
        """The build API."""
        return YggdrasilChangesBuild(self._cfg, self._httpx_client)

    @functools.cached_property
    def describe(self) -> YggdrasilChangesDescribe:
        """The describe API."""
        return YggdrasilChangesDescribe(self._cfg, self._httpx_client)

    @functools.cached_property
    def instructions(self) -> YggdrasilChangesInstructions:
        """The instructions API."""
        return YggdrasilChangesInstructions(self._cfg, self._httpx_client)

    @functools.cached_property
    def plan(self) -> YggdrasilChangesPlan:
        """The plan API."""
        return YggdrasilChangesPlan(self._cfg, self._httpx_client)

    @functools.cached_property
    def proposal(self) -> YggdrasilChangesProposal:
        """The proposal API."""
        return YggdrasilChangesProposal(self._cfg, self._httpx_client)

    def retrieve(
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
    ) -> ChangeView:
        """A Change with its item deltas, its Plan, its approvals and what the caller may do."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}",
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
        return decode_response(response, ChangeView)

    def approve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        rule_id: UUID,
        rule_version: int,
        subject_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at the
        version the caller saw, on the subject they saw. By who the rule names (the app's owner, a team,
        the catalog admins), never by the Change's author. Two rules naming the same person are two
        approvals.

        :param rule_id: The rule whose approval is given, at the version `can_approve` gives.
        :param subject_hash: The subject the caller saw: an approval of anything else is 409 `approval_not_current`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/approvals",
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
                    ApproveChangeRequest(
                        rule_id=rule_id,
                        rule_version=rule_version,
                        subject_hash=subject_hash,
                    ),
                    ApproveChangeRequest,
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

    def close(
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
    ) -> ChangeView:
        """Close a Change without merging it. Its author or the product's owner team may."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/close",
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
        return decode_response(response, ChangeView)

    def create_comment(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        body: str,
        item: str | None | Unset = UNSET,
        layer: Layer | LayerLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Comment on a live Change, one of its layers or one of its Spec items: a `comment` line of its
        activity, by any person of the catalog.

        :param body: 1 to 4000 characters once trimmed.
        :param item: The key of the Spec item it is about (`<node>/<kind>/<id>`), when it is about one."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/comments",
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
                    CommentRequest(
                        body=body,
                        item=item,
                        layer=layer,
                    ),
                    CommentRequest,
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

    def retrieve_compare(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        run_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeCompare:
        """The commits and files a Change brings, from the commit of `main` it started from to its head (to
        the commit it merged as, once applied); with `run_id`, what one of its runs pushed. Each file's
        diff is read with the product's `code/diff` and the `base` and `head` this answers with.

        :param run_id: One run of the Change: the commits it pushed, instead of the whole Change."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/compare",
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
                query_params=serialize_query_params(
                    {
                        "run_id": run_id,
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
        return decode_response(response, CodeCompare)

    def retrieve_design(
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
    ) -> ChangeDesignView:
        """A Change's screens before (`main` at its base) and after (its head), one row per screen-state
        and width, with the findings each side adds or fixes."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/design",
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
        return decode_response(response, ChangeDesignView)

    def merge(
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
    ) -> ChangeView:
        """Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job brings
        the branch up to date when it is behind (a clean merge only), waits for that head's Build and
        checks, and fast-forwards `main`, or sends the Change back with the reason (`code_conflict`,
        `build_failed`, `checks_failed`, `item_conflict`, `approvals_moved`). In continuous mode it then
        cuts the release and puts it on Staging as the person who applied."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/merge",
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
        return decode_response(response, ChangeView)

    def preview_draft(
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
    ) -> DraftPreviewView:
        """The live draft of a Change for the caller: the app the Builder keeps running in the Code
        session of the caller's active run, its port, and whether the sandbox runs. Framed through the
        session's preview (`POST …/code/sessions/{code_session_id}/preview-authorize/{port}`), which
        only the session's owner may open; absent for anyone else, and once the run ended."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/draft",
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
        return decode_response(response, DraftPreviewView)

    def preview_frame(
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
    ) -> PreviewFrameView:
        """What the Change's Preview answers about being framed: its `X-Frame-Options` and the
        `frame-ancestors` of its policy, read from one `GET /` of the running app."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/frame",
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
        return decode_response(response, PreviewFrameView)

    def preview_start(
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
    ) -> PreviewEntry:
        """Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a request.
        The same people as Stop. Recorded in the Change's activity."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/start",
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
        return decode_response(response, PreviewEntry)

    def preview_stop(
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
    ) -> PreviewEntry:
        """Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
        it). Whoever writes the Change, or the product's owner or steward team; the caller also needs
        the update right on the app. Recorded in the Change's activity."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/stop",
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
        return decode_response(response, PreviewEntry)

    def retrieve_readiness(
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
    ) -> Readiness:
        """Whether a live Change can be put in use now (slice S7): what the catalog's approval rules ask of
        it against what Production runs, which approvals are given and by whom, the checks of the Build
        of its head, and what still stops Apply or Ship. A read."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/readiness",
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
        return decode_response(response, Readiness)

    def create_request_change(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        body: str,
        rule_id: UUID,
        subject_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ChangeView:
        """Request changes on one layer of a Change in review, at the hash the reviewer read: the Change
        goes back to its author as a draft, the reason recorded in its activity. By someone who may
        approve that layer.

        :param body: What has to change, 1 to 4000 characters once trimmed.
        :param rule_id: The rule whose approval the reviewer would give.
        :param subject_hash: The subject the reviewer read: a request about anything else is 409 `approval_not_current`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/request-changes",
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
                    RequestChangesRequest(
                        body=body,
                        rule_id=rule_id,
                        subject_hash=subject_hash,
                    ),
                    RequestChangesRequest,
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

    def ship(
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
    ) -> ShipResult:
        """Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the release,
        Staging, the sign-off and Production, in order and through the same gates. What can be done now
        is done; the console carries the rest as the caller. Answers where it got and what stopped it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/ship",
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
        return decode_response(response, ShipResult)

    def submit(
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
    ) -> ChangeView:
        """Ask for review: the draft is complete. Clears every current-draft pointer to it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/submit",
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
        return decode_response(response, ChangeView)

    def update(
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
    ) -> ChangeView:
        """Bring the branch up to date: `main` is merged into it and the Change keeps its own commits."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/update",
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
        return decode_response(response, ChangeView)

    def withdraw(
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
    ) -> ChangeView:
        """Take a Change in review back to draft."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/withdraw",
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
        return decode_response(response, ChangeView)


class YggdrasilChangesWithRawResponse:
    """The methods of :class:`YggdrasilChanges`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilChanges) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.approve = to_raw_response_wrapper(resource.approve)
        self.close = to_raw_response_wrapper(resource.close)
        self.create_comment = to_raw_response_wrapper(resource.create_comment)
        self.retrieve_compare = to_raw_response_wrapper(resource.retrieve_compare)
        self.retrieve_design = to_raw_response_wrapper(resource.retrieve_design)
        self.merge = to_raw_response_wrapper(resource.merge)
        self.preview_draft = to_raw_response_wrapper(resource.preview_draft)
        self.preview_frame = to_raw_response_wrapper(resource.preview_frame)
        self.preview_start = to_raw_response_wrapper(resource.preview_start)
        self.preview_stop = to_raw_response_wrapper(resource.preview_stop)
        self.retrieve_readiness = to_raw_response_wrapper(resource.retrieve_readiness)
        self.create_request_change = to_raw_response_wrapper(
            resource.create_request_change
        )
        self.ship = to_raw_response_wrapper(resource.ship)
        self.submit = to_raw_response_wrapper(resource.submit)
        self.update = to_raw_response_wrapper(resource.update)
        self.withdraw = to_raw_response_wrapper(resource.withdraw)

    @property
    def build(self) -> YggdrasilChangesBuildWithRawResponse:
        """The build API."""
        return YggdrasilChangesBuildWithRawResponse(self._resource.build)

    @property
    def describe(self) -> YggdrasilChangesDescribeWithRawResponse:
        """The describe API."""
        return YggdrasilChangesDescribeWithRawResponse(self._resource.describe)

    @property
    def instructions(self) -> YggdrasilChangesInstructionsWithRawResponse:
        """The instructions API."""
        return YggdrasilChangesInstructionsWithRawResponse(self._resource.instructions)

    @property
    def plan(self) -> YggdrasilChangesPlanWithRawResponse:
        """The plan API."""
        return YggdrasilChangesPlanWithRawResponse(self._resource.plan)

    @property
    def proposal(self) -> YggdrasilChangesProposalWithRawResponse:
        """The proposal API."""
        return YggdrasilChangesProposalWithRawResponse(self._resource.proposal)
