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
    from .code_repository_input import CodeRepositoryInput, CodeRepositoryInputParam
    from .code_visibility_dto import CodeVisibilityDto, CodeVisibilityDtoLiteral


@dataclasses.dataclass(kw_only=True)
class UpdateCodeSessionRequest(BaseModel):
    """The `UpdateCodeSessionRequest` object."""

    add_repositories: (
        t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam] | None
    ) = None
    """Repositories to add, validated as on create (10 in all at most, each
    with a credential serving its host). The sandbox clones them when it
    next starts, between turns; `repositories[].cloned` reports it."""

    permission_mode: (
        CodePermissionModeDto | CodePermissionModeDtoLiteral | None | Unset
    ) = UNSET

    suspended: bool | None | Unset = UNSET
    """`true` puts the sandbox to sleep, `false` wakes it."""

    title: str | None | Unset = UNSET
    """A rename: the title opencode generates never replaces it."""

    visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None | Unset = UNSET


class UpdateCodeSessionRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateCodeSessionRequest` as a dict, keyed by its JSON names: methods take either."""

    add_repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam]
    """Repositories to add, validated as on create (10 in all at most, each
    with a credential serving its host). The sandbox clones them when it
    next starts, between turns; `repositories[].cloned` reports it."""

    permission_mode: CodePermissionModeDto | CodePermissionModeDtoLiteral | None

    suspended: bool | None
    """`true` puts the sandbox to sleep, `false` wakes it."""

    title: str | None
    """A rename: the title opencode generates never replaces it."""

    visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None
