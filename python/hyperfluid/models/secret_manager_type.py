# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecretManagerType(StrEnum):
    """Type of secret manager backend."""

    CONTROLPLANE = "controlplane"


SecretManagerTypeLiteral: t.TypeAlias = t.Literal["controlplane"]
"""The values of :class:`SecretManagerType`, which arguments take as plain strings too."""
