# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_secret_scope_dto import CodeSecretScopeDto, CodeSecretScopeDtoLiteral


@dataclasses.dataclass(kw_only=True)
class CodeSecretRefDto(BaseModel):
    """A secret of the organization's secret manager, by name."""

    name: str

    scope: CodeSecretScopeDto | None = None


class _CodeSecretRefDtoParamRequired(t.TypedDict):
    name: str


class CodeSecretRefDtoParam(_CodeSecretRefDtoParamRequired, total=False):
    """The JSON of :class:`CodeSecretRefDto` as a dict, keyed by its JSON names: methods take either."""

    scope: CodeSecretScopeDto | CodeSecretScopeDtoLiteral | None
