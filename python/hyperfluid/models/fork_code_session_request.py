# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .code_permission_mode_dto import (
        CodePermissionModeDto,
        CodePermissionModeDtoLiteral,
    )
    from .code_secret_ref_dto import CodeSecretRefDto, CodeSecretRefDtoParam


@dataclasses.dataclass(kw_only=True)
class ForkCodeSessionRequest(BaseModel):
    """A fork carries the source's conversation and repository list, nothing
    else: its workspace is a fresh one, each repository cloned on a new working
    branch with the forker's own credentials, under the forker's own profile."""

    agent: str | None | Unset = UNSET

    credentials: t.Mapping[str, CodeSecretRefDto | CodeSecretRefDtoParam] | None = None
    """Your own credential per repository name. Required for each
    credentialed repository of another member's session (theirs never
    follows the fork) unless it is on the in-cluster forge; the owner's
    fork keeps the source's."""

    effort: str | None | Unset = UNSET

    model: str | None | Unset = UNSET

    permission_mode: (
        CodePermissionModeDto | CodePermissionModeDtoLiteral | None | Unset
    ) = UNSET

    profile: str | None | Unset = UNSET
    """Sandbox profile name, one the caller may use; absent = the built-in
    Default, never the source's."""

    prompt: str | None | Unset = UNSET
    """Optional first prompt of the fork, queued until it is ready."""


class ForkCodeSessionRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ForkCodeSessionRequest` as a dict, keyed by its JSON names: methods take either."""

    agent: str | None

    credentials: t.Mapping[str, CodeSecretRefDto | CodeSecretRefDtoParam]
    """Your own credential per repository name. Required for each
    credentialed repository of another member's session (theirs never
    follows the fork) unless it is on the in-cluster forge; the owner's
    fork keeps the source's."""

    effort: str | None

    model: str | None

    permission_mode: CodePermissionModeDto | CodePermissionModeDtoLiteral | None

    profile: str | None
    """Sandbox profile name, one the caller may use; absent = the built-in
    Default, never the source's."""

    prompt: str | None
    """Optional first prompt of the fork, queued until it is ready."""
