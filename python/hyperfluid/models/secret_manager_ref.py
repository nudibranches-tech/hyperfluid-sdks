# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_manager_type import SecretManagerType, SecretManagerTypeLiteral


@dataclasses.dataclass(kw_only=True)
class SecretManagerRef(BaseModel):
    """Reference to a secret stored in an external secret manager."""

    name: str
    """Name identifying the secret in the control plane"""

    type: SecretManagerType


class SecretManagerRefParam(t.TypedDict):
    """The JSON of :class:`SecretManagerRef` as a dict, keyed by its JSON names: methods take either."""

    name: str
    """Name identifying the secret in the control plane"""

    type: SecretManagerType | SecretManagerTypeLiteral
