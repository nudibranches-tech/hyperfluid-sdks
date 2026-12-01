# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_secret_ref_dto import CodeSecretRefDto, CodeSecretRefDtoParam


@dataclasses.dataclass(kw_only=True)
class CodeSecretVariableDto(BaseModel):
    """An environment variable read from a secret; the value is never echoed."""

    name: str

    secret: CodeSecretRefDto


class CodeSecretVariableDtoParam(t.TypedDict):
    """The JSON of :class:`CodeSecretVariableDto` as a dict, keyed by its JSON names: methods take either."""

    name: str

    secret: CodeSecretRefDto | CodeSecretRefDtoParam
