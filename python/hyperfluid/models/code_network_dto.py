# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_network_access_dto import (
        CodeNetworkAccessDto,
        CodeNetworkAccessDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class CodeNetworkDto(BaseModel):
    """The `CodeNetworkDto` object."""

    access: CodeNetworkAccessDto | None = None

    allowed_domains: list[str] | None = None

    package_managers: bool | None = None
    """`limited` only; absent = on."""


class CodeNetworkDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`CodeNetworkDto` as a dict, keyed by its JSON names: methods take either."""

    access: CodeNetworkAccessDto | CodeNetworkAccessDtoLiteral | None

    allowed_domains: list[str]

    package_managers: bool | None
    """`limited` only; absent = on."""
