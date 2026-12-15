# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .code_repository_provider_dto import (
        CodeRepositoryProviderDto,
        CodeRepositoryProviderDtoLiteral,
    )
    from .code_secret_ref_dto import CodeSecretRefDto, CodeSecretRefDtoParam


@dataclasses.dataclass(kw_only=True)
class CodeRepositoryInput(BaseModel):
    """The `CodeRepositoryInput` object."""

    provider: CodeRepositoryProviderDto | CodeRepositoryProviderDtoLiteral

    url: str

    base_ref: str | None | Unset = UNSET
    """Branch to start from; absent = the remote default."""

    branch: str | None | Unset = UNSET
    """The working branch, created from `base_ref` when it does not exist
    yet; absent = a branch the operator generates. A git ref: letters,
    digits, `.`, `_`, `-` and `/`, at most 255 characters, not starting
    with `-`, not holding `..`, not ending in `.lock` or `/`."""

    credential: CodeSecretRefDto | CodeSecretRefDtoParam | None | Unset = UNSET

    name: str | None | Unset = UNSET
    """The clone directory, a DNS label unique in the session; absent =
    derived from the URL's last segment."""


class _CodeRepositoryInputParamRequired(t.TypedDict):
    provider: CodeRepositoryProviderDto | CodeRepositoryProviderDtoLiteral

    url: str


class CodeRepositoryInputParam(_CodeRepositoryInputParamRequired, total=False):
    """The JSON of :class:`CodeRepositoryInput` as a dict, keyed by its JSON names: methods take either."""

    base_ref: str | None
    """Branch to start from; absent = the remote default."""

    branch: str | None
    """The working branch, created from `base_ref` when it does not exist
    yet; absent = a branch the operator generates. A git ref: letters,
    digits, `.`, `_`, `-` and `/`, at most 255 characters, not starting
    with `-`, not holding `..`, not ending in `.lock` or `/`."""

    credential: CodeSecretRefDto | CodeSecretRefDtoParam | None

    name: str | None
    """The clone directory, a DNS label unique in the session; absent =
    derived from the URL's last segment."""
