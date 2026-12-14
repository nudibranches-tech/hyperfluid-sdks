# this file is @generated
"""Yggdrasil releases API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ApproveChangeRequest,
    ReleaseRules,
    ReleaseView,
    SignOffRequest,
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


class AsyncYggdrasilReleases(ApiBaseAsync):
    """Yggdrasil releases API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilReleasesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilReleasesWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseView:
        """A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off and
        what it waits for."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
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
        return decode_response(response, ReleaseView)

    async def approve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        rule_id: UUID,
        rule_version: int,
        subject_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseRules:
        """Approve, on the release itself, an approval its Production pin asks that the Changes it carries
        do not hold (a rule edited since, an approval given on an earlier content): the rule at the
        version `GET .../rules` gave, on its `subject_hash`, by someone the rule names who wrote none of
        what the release carries.

        :param rule_id: The rule whose approval is given, at the version `can_approve` gives.
        :param subject_hash: The subject the caller saw: an approval of anything else is 409 `approval_not_current`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/approvals",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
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
        return decode_response(response, ReleaseRules)

    async def list_rules(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseRules:
        """What the Production pin of a release asks under the catalog's approval rules, against what
        Production runs: every approval it needs, the ones neither its Changes nor the release itself
        hold (`unmet`: the pin is refused with `rules_not_approved` until they are given), the subject an
        approval of the release binds to, and the rules the caller may approve on it."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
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
        return decode_response(response, ReleaseRules)

    async def sign_off(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        accept_failing: list[str] | None = None,
        accepted_unchecked: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseView:
        """Sign off the release running on Staging ("Validation"): an approval of layer `release` on its
        `content_hash` by the product's owner team, while Staging runs it live with its checks recorded,
        listing every failing Example it accepts and every Example no check ran."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/sign-off",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SignOffRequest(
                        accept_failing=accept_failing,
                        accepted_unchecked=accepted_unchecked,
                    ),
                    SignOffRequest,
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
        return decode_response(response, ReleaseView)


class AsyncYggdrasilReleasesWithRawResponse:
    """The methods of :class:`AsyncYggdrasilReleases`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilReleases) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.approve = async_to_raw_response_wrapper(resource.approve)
        self.list_rules = async_to_raw_response_wrapper(resource.list_rules)
        self.sign_off = async_to_raw_response_wrapper(resource.sign_off)


class YggdrasilReleases(ApiBaseSync):
    """Yggdrasil releases API."""

    @property
    def with_raw_response(self) -> YggdrasilReleasesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilReleasesWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseView:
        """A release: its stage, commit, digests, tag, the Changes it carries, its notes, its sign-off and
        what it waits for."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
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
        return decode_response(response, ReleaseView)

    def approve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        rule_id: UUID,
        rule_version: int,
        subject_hash: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseRules:
        """Approve, on the release itself, an approval its Production pin asks that the Changes it carries
        do not hold (a rule edited since, an approval given on an earlier content): the rule at the
        version `GET .../rules` gave, on its `subject_hash`, by someone the rule names who wrote none of
        what the release carries.

        :param rule_id: The rule whose approval is given, at the version `can_approve` gives.
        :param subject_hash: The subject the caller saw: an approval of anything else is 409 `approval_not_current`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/approvals",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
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
        return decode_response(response, ReleaseRules)

    def list_rules(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseRules:
        """What the Production pin of a release asks under the catalog's approval rules, against what
        Production runs: every approval it needs, the ones neither its Changes nor the release itself
        hold (`unmet`: the pin is refused with `rules_not_approved` until they are given), the subject an
        approval of the release binds to, and the rules the caller may approve on it."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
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
        return decode_response(response, ReleaseRules)

    def sign_off(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        release_id: UUID,
        *,
        accept_failing: list[str] | None = None,
        accepted_unchecked: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ReleaseView:
        """Sign off the release running on Staging ("Validation"): an approval of layer `release` on its
        `content_hash` by the product's owner team, while Staging runs it live with its checks recorded,
        listing every failing Example it accepts and every Example no check ran."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/releases/{release_id}/sign-off",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "release_id": encode_path_param(
                        "release_id", release_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SignOffRequest(
                        accept_failing=accept_failing,
                        accepted_unchecked=accepted_unchecked,
                    ),
                    SignOffRequest,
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
        return decode_response(response, ReleaseView)


class YggdrasilReleasesWithRawResponse:
    """The methods of :class:`YggdrasilReleases`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilReleases) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.approve = to_raw_response_wrapper(resource.approve)
        self.list_rules = to_raw_response_wrapper(resource.list_rules)
        self.sign_off = to_raw_response_wrapper(resource.sign_off)
